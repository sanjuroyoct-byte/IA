package com.example.data

import com.example.data.ai.ExamNotesRepository
import com.example.data.curriculum.TimesMedicoCurriculum
import com.example.data.local.CompletedQuestionEntity
import com.example.data.local.NoteSerializer
import com.example.data.local.PlanAssignmentEntity
import com.example.data.local.StudyDao
import com.example.data.local.StudyLogEntity
import com.example.data.local.UserPreferences
import com.example.data.local.UserPrefsStore
import com.example.domain.model.Batch
import com.example.domain.model.GeneratedExamNote
import com.example.domain.model.QuestionItem
import com.example.domain.model.StudyDate
import com.example.domain.model.Subject
import com.example.domain.model.ThemeMode
import com.example.domain.planner.StudyPlanEngine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class StudyRepository(
    private val studyDao: StudyDao,
    private val prefsStore: UserPrefsStore,
    private val examNotesRepository: ExamNotesRepository
) {

    val userPreferences: Flow<UserPreferences> = prefsStore.preferences

    val completedQuestionIds: Flow<Set<String>> = studyDao.observeCompletedQuestions()
        .map { list -> list.map { it.questionId }.toSet() }

    val studyLogs: Flow<Map<String, Float>> = studyDao.observeStudyLogs()
        .map { list -> list.associate { it.dateIso to it.hoursLogged } }

    val planAssignments: Flow<List<PlanAssignmentEntity>> = studyDao.observePlanAssignments()

    val revisionBookNotes: Flow<List<GeneratedExamNote>> = studyDao.observeRevisionBookNotes()
        .map { list -> list.map(NoteSerializer::fromEntity) }

    val customNotes: Flow<List<GeneratedExamNote>> = studyDao.observeCustomNotes()
        .map { list -> list.map(NoteSerializer::fromEntity) }

    suspend fun saveStudentProfile(
        name: String,
        college: String,
        year: String,
        rollNumber: String,
        batch: Batch,
        dailyHours: Int
    ) = prefsStore.saveStudentProfile(name, college, year, rollNumber, batch, dailyHours)

    suspend fun selectBatch(batch: Batch) = prefsStore.setBatch(batch)

    suspend fun setDailyHours(hours: Int) = prefsStore.setDailyHours(hours)

    suspend fun setThemeMode(mode: ThemeMode) = prefsStore.setThemeMode(mode)

    suspend fun toggleQuestionCompleted(questionId: String, currentlyCompleted: Boolean) {
        if (currentlyCompleted) {
            studyDao.markIncomplete(questionId)
        } else {
            studyDao.markCompleted(
                CompletedQuestionEntity(
                    questionId = questionId,
                    completedAtMillis = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun updateStudyHoursForDate(date: StudyDate, hours: Float) {
        val clamped = hours.coerceIn(0f, 16f)
        studyDao.upsertStudyLog(
            StudyLogEntity(
                dateIso = date.toIso(),
                hoursLogged = clamped,
                updatedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun makeMyPlan(today: StudyDate, dailyHours: Int) {
        val completed = completedQuestionIds.first()
        val (assignments, notice) = StudyPlanEngine.makePlan(
            startDate = today,
            dailyHours = dailyHours,
            allQuestions = TimesMedicoCurriculum.allQuestions,
            completedIds = completed
        )
        studyDao.replacePlan(assignments)
        prefsStore.setLastPlanNotice(notice)
    }

    suspend fun shiftMissedToday(today: StudyDate, dailyHours: Int) {
        val current = studyDao.getPlanAssignmentsOnce()
        val completed = completedQuestionIds.first()
        val (updated, notice) = StudyPlanEngine.shiftMissedDay(
            today = today,
            dailyHours = dailyHours,
            currentAssignments = current,
            completedIds = completed,
            allQuestions = TimesMedicoCurriculum.allQuestions
        )
        studyDao.replacePlan(updated)
        prefsStore.setLastPlanNotice(notice)
    }

    suspend fun getOrGenerateNote(question: QuestionItem, forceRegenerate: Boolean = false): GeneratedExamNote {
        val cached = studyDao.getNoteByQuestionId(question.id)
        if (!forceRegenerate && cached != null && !cached.isSamplePlaceholder && cached.visualDiagramJson != null) {
            return NoteSerializer.fromEntity(cached)
        }
        val existingInBook = cached?.isInRevisionBook ?: false
        val generated = examNotesRepository.generateNotesForQuestion(question)
            .copy(isInRevisionBook = existingInBook)
        studyDao.upsertNote(NoteSerializer.toEntity(generated))
        return generated
    }

    suspend fun generateCustomNote(subject: Subject, customQuestion: String): GeneratedExamNote {
        val generated = examNotesRepository.generateNotesForCustomQuestion(subject, customQuestion)
        val existing = studyDao.getNoteById(generated.noteId)
        val finalNote = generated.copy(isInRevisionBook = existing?.isInRevisionBook ?: false)
        studyDao.upsertNote(NoteSerializer.toEntity(finalNote))
        return finalNote
    }

    suspend fun getSavedNoteById(noteId: String): GeneratedExamNote? =
        studyDao.getNoteById(noteId)?.let(NoteSerializer::fromEntity)

    suspend fun toggleRevisionBook(noteId: String, currentlySaved: Boolean) {
        studyDao.setRevisionBookFlag(
            noteId = noteId,
            inBook = !currentlySaved,
            updatedAt = System.currentTimeMillis()
        )
    }

    suspend fun resetStudyProgress() {
        val allCompleted = completedQuestionIds.first()
        allCompleted.forEach { studyDao.markIncomplete(it) }
        studyDao.clearPlanAssignments()
        prefsStore.setLastPlanNotice("Progress cleared — ready for a fresh plan.")
    }
}
