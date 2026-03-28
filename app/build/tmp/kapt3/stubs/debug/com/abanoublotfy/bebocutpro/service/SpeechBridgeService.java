package com.abanoublotfy.bebocutpro.service;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0011B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/abanoublotfy/bebocutpro/service/SpeechBridgeService;", "", "context", "Landroid/content/Context;", "apiSettings", "Lcom/abanoublotfy/bebocutpro/util/ApiSettings;", "(Landroid/content/Context;Lcom/abanoublotfy/bebocutpro/util/ApiSettings;)V", "processAudio", "", "audioFile", "Ljava/io/File;", "language", "", "mode", "callback", "Lcom/abanoublotfy/bebocutpro/service/SpeechBridgeService$SpeechCallback;", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Lcom/abanoublotfy/bebocutpro/service/SpeechBridgeService$SpeechCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SpeechCallback", "app_debug"})
public final class SpeechBridgeService {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.abanoublotfy.bebocutpro.util.ApiSettings apiSettings = null;

    public SpeechBridgeService(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.abanoublotfy.bebocutpro.util.ApiSettings apiSettings) {
        super();
    }

    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object processAudio(@org.jetbrains.annotations.NotNull()
    java.io.File audioFile, @org.jetbrains.annotations.NotNull()
    java.lang.String language, @org.jetbrains.annotations.NotNull()
    java.lang.String mode, @org.jetbrains.annotations.NotNull()
    com.abanoublotfy.bebocutpro.service.SpeechBridgeService.SpeechCallback callback, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }

    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&\u00a8\u0006\u000e"}, d2 = {"Lcom/abanoublotfy/bebocutpro/service/SpeechBridgeService$SpeechCallback;", "", "onError", "", "error", "", "onProgress", "percent", "", "status", "onResult", "segments", "", "Lcom/abanoublotfy/bebocutpro/model/CaptionSegment;", "app_debug"})
    public static abstract interface SpeechCallback {

        public abstract void onProgress(int percent, @org.jetbrains.annotations.NotNull()
        java.lang.String status);

        public abstract void onResult(@org.jetbrains.annotations.NotNull()
        java.util.List<com.abanoublotfy.bebocutpro.model.CaptionSegment> segments);

        public abstract void onError(@org.jetbrains.annotations.NotNull()
        java.lang.String error);
    }
}