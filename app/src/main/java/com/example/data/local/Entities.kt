package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "completed_questions")
data class CompletedQuestionEntity(
    @PrimaryKey val questionId: String,
    val completedAtMillis: Long
)

@Entity(tableName = "saved_notes")
data class SavedNoteEntity(
    @PrimaryKey val noteId: String,
    val questionId: String,
    val subjectCode: String,
    val title: String,
    val questionTypeLabel: String,
    val isCustomQuestion: Boolean,
    val isSamplePlaceholder: Boolean,
    val isInRevisionBook: Boolean,
    val simpleExplanation: String,
    val sectionsJson: String,
    val flowchartTitle: String,
    val flowchartAscii: String,
    val flowchartStepsJson: String = "[]",
    val comparisonTableJson: String?,
    val diagramGuideJson: String,
    val visualDiagramJson: String? = null,
    val updatedAtMillis: Long
)

@Entity(tableName = "study_logs")
data class StudyLogEntity(
    @PrimaryKey val dateIso: String,
    val hoursLogged: Float,
    val updatedAtMillis: Long
)

@Entity(tableName = "plan_assignments")
data class PlanAssignmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val dateIso: String,
    val questionId: String,
    val sortOrder: Int
)
