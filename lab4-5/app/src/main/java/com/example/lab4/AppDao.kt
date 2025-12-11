package com.example.lab4

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {

    // Subjects
    @Query("SELECT * FROM subjects")
    fun getSubjects(): Flow<List<SubjectEntity>>

    @Insert
    suspend fun insertSubject(subject: SubjectEntity): Long

    // Labs
    @Query("SELECT * FROM labs WHERE subjectId = :subjectId")
    fun getLabsForSubject(subjectId: Long): Flow<List<LabEntity>>

    @Update
    suspend fun updateLab(lab: LabEntity)

    @Insert
    suspend fun insertLab(lab: LabEntity): Long
}
