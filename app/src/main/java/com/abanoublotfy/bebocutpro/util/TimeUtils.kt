package com.abanoublotfy.bebocutpro.util
import java.util.Locale
object TimeUtils {
    fun formatMs(ms: Long): String {
        val s = ms / 1000; return String.format(Locale.US, "%02d:%02d", s / 60, s % 60)
    }
}
