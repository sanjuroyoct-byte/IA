package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyDao {

    @Query("SELECT * FROM completed_questions")
    fun observeCompletedQuestions(): Flow<List<CompletedQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markCompleted(entity: CompletedQuestionEntity)

    @Query("DELETE FROM completed_questions WHERE questionId = :questionId")
    suspend fun markIncomplete(questionId: String)

    @Query("SELECT * FROM saved_notes WHERE questionId = :questionId LIMIT 1")
    suspend fun getNoteByQuestionId(questionId: String): SavedNoteEntity?

    @Query("SELECT * FROM saved_notes WHERE noteId = :noteId LIMIT 1")
    suspend fun getNoteById(noteId: String): SavedNoteEntity?

    @Query("SELECT * FROM saved_notes WHERE isInRevisionBook = 1 ORDER BY updatedAtMillis DESC")
    fun observeRevisionBookNotes(): Flow<List<SavedNoteEntity>>

    @Query("SELECT * FROM saved_notes WHERE isCustomQuestion = 1 ORDER BY updatedAtMillis DESC")
    fun observeCustomNotes(): Flow<List<SavedNoteEntity>>

    @Query("SELECT * FROM saved_notes")
    fun observeAllSavedNotes(): Flow<List<SavedNoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertNote(note: SavedNoteEntity)

    @Query("UPDATE saved_notes SET isInRevisionBook = :inBook, updatedAtMillis = :updatedAt WHERE noteId = :noteId")
    suspend fun setRevisionBookFlag(noteId: String, inBook: Boolean, updatedAt: Long)

    @Query("SELECT * FROM study_logs ORDER BY dateIso DESC")
    fun observeStudyLogs(): Flow<List<StudyLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStudyLog(log: StudyLogEntity)

    @Query("SELECT * FROM plan_assignments ORDER BY dateIso ASC, sortOrder ASC")
    fun observePlanAssignments(): Flow<List<PlanAssignmentEntity>>

    @Query("SELECT * FROM plan_assignments ORDER BY dateIso ASC, sortOrder ASC")
    suspend fun getPlanAssignmentsOnce(): List<PlanAssignmentEntity>

    @Query("DELETE FROM plan_assignments")
    suspend fun clearPlanAssignments()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlanAssignments(items: List<PlanAssignmentEntity>)

    @Transaction
    suspend fun replacePlan(items: List<PlanAssignmentEntity>) {
        clearPlanAssignments()
        if (items.isNotEmpty()) {
            insertPlanAssignments(items)
        }
    }
}
