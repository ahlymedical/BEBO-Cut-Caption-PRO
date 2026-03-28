package com.abanoublotfy.bebocutpro.model
data class VideoClip(val id: String, val filePath: String, val startTimeMs: Long, val endTimeMs: Long, val trimStartMs: Long, val trimEndMs: Long, val speed: Float, val volume: Float, val isMuted: Boolean, val isReversed: Boolean, val filterName: String?, val transitionIn: String?, val transitionOut: String?)
