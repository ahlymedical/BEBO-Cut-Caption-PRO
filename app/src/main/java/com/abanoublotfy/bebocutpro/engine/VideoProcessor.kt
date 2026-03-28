package com.abanoublotfy.bebocutpro.engine
import android.content.Context
import com.abanoublotfy.bebocutpro.model.VideoProject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
class VideoProcessor(private val context: Context) {
    fun processVideo(project: VideoProject, resolution: String, quality: String): Flow<Int> = flow { emit(100) }
}
