package com.abanoublotfy.bebocutpro.util
import android.content.Context
import java.io.File
object FileUtils {
    fun deleteFile(path: String?) { if (!path.isNullOrEmpty()) File(path).takeIf { it.exists() }?.delete() }
}
