package com.abanoublotfy.bebocutpro.model
data class AudioTrack(val id: String, val filePath: String, val startTimeMs: Long, val trimStartMs: Long, val trimEndMs: Long, val volume: Float, val fadeInMs: Long, val fadeOutMs: Long, val isMuted: Boolean)
