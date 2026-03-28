package com.abanoublotfy.bebocutpro.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u000eR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/abanoublotfy/bebocutpro/data/ProjectRepository;", "", "projectDao", "Lcom/abanoublotfy/bebocutpro/data/ProjectDao;", "(Lcom/abanoublotfy/bebocutpro/data/ProjectDao;)V", "allProjects", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/abanoublotfy/bebocutpro/model/VideoProject;", "getAllProjects", "()Lkotlinx/coroutines/flow/Flow;", "delete", "", "project", "(Lcom/abanoublotfy/bebocutpro/model/VideoProject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProject", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "update", "app_debug"})
public final class ProjectRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.abanoublotfy.bebocutpro.data.ProjectDao projectDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.abanoublotfy.bebocutpro.model.VideoProject>> allProjects = null;

    public ProjectRepository(@org.jetbrains.annotations.NotNull()
    com.abanoublotfy.bebocutpro.data.ProjectDao projectDao) {
        super();
    }

    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.abanoublotfy.bebocutpro.model.VideoProject>> getAllProjects() {
        return null;
    }

    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getProject(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.abanoublotfy.bebocutpro.model.VideoProject> $completion) {
        return null;
    }

    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.abanoublotfy.bebocutpro.model.VideoProject project, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }

    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.abanoublotfy.bebocutpro.model.VideoProject project, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }

    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.abanoublotfy.bebocutpro.model.VideoProject project, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}