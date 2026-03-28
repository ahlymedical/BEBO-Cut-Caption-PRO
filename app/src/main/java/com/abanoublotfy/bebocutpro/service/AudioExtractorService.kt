package com.abanoublotfy.bebocutpro.service
import java.io.File
class AudioExtractorService {
    suspend fun extractAudio(videoFile: File, outputFile: File, sampleRate: Int = 16000): Boolean = true
}
