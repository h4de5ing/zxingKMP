package org.zxing.kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

/**
 * 获取剪贴板的内容
 */
expect fun getClipboardString(): String

/**
 * 复制内容到剪贴板
 */
expect fun setClipboardString(message: String)