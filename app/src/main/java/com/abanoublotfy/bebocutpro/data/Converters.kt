package com.abanoublotfy.bebocutpro.data
import androidx.room.TypeConverter
import com.abanoublotfy.bebocutpro.model.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
class Converters {
    private val gson = Gson()
    @TypeConverter fun fromClipList(value: List<VideoClip>): String = gson.toJson(value)
    @TypeConverter fun toClipList(value: String): List<VideoClip> = gson.fromJson(value, object : TypeToken<List<VideoClip>>() {}.type)
    @TypeConverter fun fromAudioTrackList(value: List<AudioTrack>): String = gson.toJson(value)
    @TypeConverter fun toAudioTrackList(value: String): List<AudioTrack> = gson.fromJson(value, object : TypeToken<List<AudioTrack>>() {}.type)
    @TypeConverter fun fromCaptionSegmentList(value: List<CaptionSegment>): String = gson.toJson(value)
    @TypeConverter fun toCaptionSegmentList(value: String): List<CaptionSegment> = gson.fromJson(value, object : TypeToken<List<CaptionSegment>>() {}.type)
    @TypeConverter fun fromCaptionStyle(value: CaptionStyle): String = gson.toJson(value)
    @TypeConverter fun toCaptionStyle(value: String): CaptionStyle = gson.fromJson(value, CaptionStyle::class.java)
}
