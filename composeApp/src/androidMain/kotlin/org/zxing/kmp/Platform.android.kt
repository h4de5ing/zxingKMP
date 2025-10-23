package org.zxing.kmp

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()


actual fun getClipboardString(): String {
    try {
        val clipboard = AndroidApp.context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager?
        clipboard?.let {
            if (clipboard.hasPrimaryClip()) return clipboard.primaryClip?.getItemAt(0)?.text?.toString() ?: ""
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
    return ""
}

actual fun setClipboardString(message: String) {
    (AndroidApp.context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager).setPrimaryClip(
        ClipData.newPlainText("text", message)
    )
}