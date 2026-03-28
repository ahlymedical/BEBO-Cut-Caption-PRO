package com.abanoublotfy.bebocutpro.model
data class CaptionSegment(val id: String, val text: String, val startTimeMs: Long, val endTimeMs: Long, val confidence: Float, val isEdited: Boolean = false, val originalText: String? = null)
