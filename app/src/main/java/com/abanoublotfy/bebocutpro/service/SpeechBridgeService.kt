package com.abanoublotfy.bebocutpro.service
import android.content.Context
import com.abanoublotfy.bebocutpro.model.CaptionSegment
import com.abanoublotfy.bebocutpro.util.ApiSettings
import java.io.File
class SpeechBridgeService(private val context: Context, private val apiSettings: ApiSettings) {
    interface SpeechCallback {
        fun onProgress(percent: Int, status: String)
        fun onResult(segments: List<CaptionSegment>)
        fun onError(error: String)
    }
    suspend fun processAudio(audioFile: File, language: String, mode: String, callback: SpeechCallback) {
        callback.onResult(emptyList())
    }
}
