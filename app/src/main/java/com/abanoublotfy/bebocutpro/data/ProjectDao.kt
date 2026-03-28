package com.abanoublotfy.bebocutpro.data
import androidx.room.*
import com.abanoublotfy.bebocutpro.model.VideoProject
import kotlinx.coroutines.flow.Flow
@Dao interface ProjectDao {
    @Query("SELECT * FROM projects ORDER BY lastModified DESC") fun getAllProjectsFlow(): Flow<List<VideoProject>>
    @Query("SELECT * FROM projects WHERE id = :projectId LIMIT 1") suspend fun getProjectById(projectId: String): VideoProject?
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertProject(project: VideoProject)
    @Update suspend fun updateProject(project: VideoProject)
    @Delete suspend fun deleteProject(project: VideoProject)
}
