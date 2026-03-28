package com.abanoublotfy.bebocutpro.data
import com.abanoublotfy.bebocutpro.model.VideoProject
import kotlinx.coroutines.flow.Flow
class ProjectRepository(private val projectDao: ProjectDao) {
    val allProjects: Flow<List<VideoProject>> = projectDao.getAllProjectsFlow()
    suspend fun getProject(id: String): VideoProject? = projectDao.getProjectById(id)
    suspend fun insert(project: VideoProject) = projectDao.insertProject(project)
    suspend fun update(project: VideoProject) = projectDao.updateProject(project)
    suspend fun delete(project: VideoProject) = projectDao.deleteProject(project)
}
