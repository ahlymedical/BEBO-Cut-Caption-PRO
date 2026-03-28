package com.abanoublotfy.bebocutpro.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007J\u0016\u0010\n\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0007J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\rH\u0007J\u0016\u0010\u000e\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u0007J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/abanoublotfy/bebocutpro/data/Converters;", "", "()V", "gson", "Lcom/google/gson/Gson;", "fromAudioTrackList", "", "value", "", "Lcom/abanoublotfy/bebocutpro/model/AudioTrack;", "fromCaptionSegmentList", "Lcom/abanoublotfy/bebocutpro/model/CaptionSegment;", "fromCaptionStyle", "Lcom/abanoublotfy/bebocutpro/model/CaptionStyle;", "fromClipList", "Lcom/abanoublotfy/bebocutpro/model/VideoClip;", "toAudioTrackList", "toCaptionSegmentList", "toCaptionStyle", "toClipList", "app_debug"})
public final class Converters {
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;

    public Converters() {
        super();
    }

    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String fromClipList(@org.jetbrains.annotations.NotNull()
    java.util.List<com.abanoublotfy.bebocutpro.model.VideoClip> value) {
        return null;
    }

    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.abanoublotfy.bebocutpro.model.VideoClip> toClipList(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }

    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String fromAudioTrackList(@org.jetbrains.annotations.NotNull()
    java.util.List<com.abanoublotfy.bebocutpro.model.AudioTrack> value) {
        return null;
    }

    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.abanoublotfy.bebocutpro.model.AudioTrack> toAudioTrackList(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }

    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String fromCaptionSegmentList(@org.jetbrains.annotations.NotNull()
    java.util.List<com.abanoublotfy.bebocutpro.model.CaptionSegment> value) {
        return null;
    }

    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.abanoublotfy.bebocutpro.model.CaptionSegment> toCaptionSegmentList(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }

    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String fromCaptionStyle(@org.jetbrains.annotations.NotNull()
    com.abanoublotfy.bebocutpro.model.CaptionStyle value) {
        return null;
    }

    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.NotNull()
    public final com.abanoublotfy.bebocutpro.model.CaptionStyle toCaptionStyle(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
        return null;
    }
}