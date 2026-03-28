package com.abanoublotfy.bebocutpro.model
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "projects")
data class VideoProject(@PrimaryKey val id: String, val name: String, val dateCreated: Long, val lastModified: Long, val durationMs: Long, val thumbnailPath: String, val clips: List<VideoClip>, val audioTracks: List<AudioTrack>, val captionSegments: List<CaptionSegment>, val captionStyle: CaptionStyle, val ratio: String, val backgroundColor: String)
