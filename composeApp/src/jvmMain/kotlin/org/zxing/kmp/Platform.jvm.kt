package org.zxing.kmp

import java.awt.Toolkit
import java.awt.datatransfer.DataFlavor
import java.awt.datatransfer.StringSelection

class JVMPlatform : Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getPlatform(): Platform = JVMPlatform()

actual fun getClipboardString(): String {
    val clipboard = Toolkit.getDefaultToolkit().systemClipboard
    val trans = clipboard.getContents(null)
    if (trans != null) {
        if (trans.isDataFlavorSupported(DataFlavor.stringFlavor)) {
            try {
                return (trans.getTransferData(DataFlavor.stringFlavor) as String)
            } catch (_: Exception) {
            }
        }
    }
    return ""
}

actual fun setClipboardString(message: String) {
    val clipboard = Toolkit.getDefaultToolkit().systemClipboard
    clipboard.setContents(StringSelection(message), null)
}