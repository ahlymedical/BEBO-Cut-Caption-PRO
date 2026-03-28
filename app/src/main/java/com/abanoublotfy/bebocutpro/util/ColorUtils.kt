package com.abanoublotfy.bebocutpro.util
import android.graphics.Color
object ColorUtils {
    fun parseColor(hexString: String, defaultColor: Int = Color.BLACK): Int = try { Color.parseColor(hexString) } catch (e: Exception) { defaultColor }
}
