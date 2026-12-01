package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.StudyRepository
import com.example.data.ai.FirebaseExamNotesRepository
import com.example.data.curriculum.ScheduleData
import com.example.data.curriculum.TimesMedicoCurriculum
import com.example.data.local.AppDatabase
import com.example.data.local.UserPreferences
import com.example.data.local.UserPrefsStore
import com.example.domain.model.Batch
import com.example.domain.model.GeneratedExamNote
import com.example.domain.model.PlannedDay
import com.example.domain.model.PlannedTaskItem
import com.example.domain.model.PracticalSlot
import com.example.domain.model.QuestionItem
import com.example.domain.model.StudyDate
import com.example.domain.model.Subject
import com.example.domain.model.ThemeMode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface NoteDetailUiState {
    data object Idle : NoteDetailUiState
    data class Loading(val title: String) : NoteDetailUiState
    data class Success(val note: GeneratedExamNote) : NoteDetailUiState
    data class Error(val message: String) : NoteDetailUiState
}

data class SubjectProgress(
    val subject: Subject,
    val completedCount: Int,
    val totalCount: Int
)

data class MainDashboardState(
    val today: StudyDate = StudyDate.todayOrAssessmentStart(),
    val prefs: UserPreferences = UserPreferences(),
    val practicalSlots: List<PracticalSlot> = ScheduleData.practicalSlotsForBatch(Batch.A),
    val completedIds: Set<String> = emptySet(),
    val revisionQuestionIds: Set<String> = emptySet(),
    val subjectProgress: List<SubjectProgress> = emptyList(),
    val plannedDays: List<PlannedDay> = emptyList(),
    val todayStudyHoursLogged: Float = 0f,
    val totalStudyHoursLogged: Float = 0f,
    val revisionBookNotes: List<GeneratedExamNote> = emptyList(),
    val customNotes: List<GeneratedExamNote> = emptyList()
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: StudyRepository by lazy {
        val db = AppDatabase.getInstance(application)
        StudyRepository(
            studyDao = db.studyDao(),
            prefsStore = UserPrefsStore(application),
            examNotesRepository = FirebaseExamNotesRepository()
        )
    }

    private val todayDate = StudyDate.todayOrAssessmentStart()

    private val _noteDetailState = MutableStateFlow<NoteDetailUiState>(NoteDetailUiState.Idle)
    val noteDetailState: StateFlow<NoteDetailUiState> = _noteDetailState.asStateFlow()

    val dashboardState: StateFlow<MainDashboardState> = combine(
        repository.userPreferences,
        repository.completedQuestionIds,
        repository.planAssignments,
        repository.studyLogs,
        repository.revisionBookNotes,
        repository.customNotes
    ) { values ->
        val prefs = values[0] as UserPreferences
        @Suppress("UNCHECKED_CAST")
        val completedIds = values[1] as Set<String>
        @Suppress("UNCHECKED_CAST")
        val assignments = values[2] as List<com.example.data.local.PlanAssignmentEntity>
        @Suppress("UNCHECKED_CAST")
        val logs = values[3] as Map<String, Float>
        @Suppress("UNCHECKED_CAST")
        val revisionNotes = values[4] as List<GeneratedExamNote>
        @Suppress("UNCHECKED_CAST")
        val customNotes = values[5] as List<GeneratedExamNote>

        val subjectProgress = Subject.entries.map { subject ->
            val questions = TimesMedicoCurriculum.questionsFor(subject)
            val done = questions.count { it.id in completedIds }
            SubjectProgress(
                subject = subject,
                completedCount = done,
                totalCount = questions.size
            )
        }

        val grouped = assignments.groupBy { StudyDate.fromIso(it.dateIso) }
        val allTimelineDates = buildTimelineDates(todayDate, prefs.selectedBatch, grouped.keys)
        val plannedDays = allTimelineDates.map { date ->
            val dayTasks = grouped[date].orEmpty().mapNotNull { assignment ->
                val q = TimesMedicoCurriculum.findById(assignment.questionId) ?: return@mapNotNull null
                PlannedTaskItem(
                    question = q,
                    isCompleted = q.id in completedIds
                )
            }
            PlannedDay(
                date = date,
                targetMinutes = prefs.dailyStudyHours * 60,
                tasks = dayTasks,
                theoryExam = ScheduleData.theoryExamOn(date),
                practicalExam = ScheduleData.practicalExamOn(date, prefs.selectedBatch)
            )
        }

        val todayLogged = logs[todayDate.toIso()] ?: 0f
        val totalLogged = logs.values.sum()

        MainDashboardState(
            today = todayDate,
            prefs = prefs,
            practicalSlots = ScheduleData.practicalSlotsForBatch(prefs.selectedBatch),
            completedIds = completedIds,
            revisionQuestionIds = revisionNotes.map { it.questionId }.toSet(),
            subjectProgress = subjectProgress,
            plannedDays = plannedDays,
            todayStudyHoursLogged = todayLogged,
            totalStudyHoursLogged = totalLogged,
            revisionBookNotes = revisionNotes,
            customNotes = customNotes
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainDashboardState(today = todayDate)
    )

    fun saveStudentProfile(
        name: String,
        college: String,
        year: String,
        rollNumber: String,
        batch: Batch,
        dailyHours: Int
    ) {
        viewModelScope.launch {
            repository.saveStudentProfile(name, college, year, rollNumber, batch, dailyHours)
        }
    }

    fun selectBatch(batch: Batch) {
        viewModelScope.launch { repository.selectBatch(batch) }
    }

    fun setDailyHours(hours: Int) {
        viewModelScope.launch { repository.setDailyHours(hours) }
    }

    fun cycleThemeMode() {
        val current = dashboardState.value.prefs.themeMode
        val next = when (current) {
            ThemeMode.SYSTEM -> ThemeMode.LIGHT
            ThemeMode.LIGHT -> ThemeMode.DARK
            ThemeMode.DARK -> ThemeMode.SYSTEM
        }
        viewModelScope.launch { repository.setThemeMode(next) }
    }

    fun makeMyPlan() {
        viewModelScope.launch {
            repository.makeMyPlan(todayDate, dashboardState.value.prefs.dailyStudyHours)
        }
    }

    fun missedToday() {
        viewModelScope.launch {
            repository.shiftMissedToday(todayDate, dashboardState.value.prefs.dailyStudyHours)
        }
    }

    fun adjustTodayStudyHours(delta: Float) {
        viewModelScope.launch {
            val current = dashboardState.value.todayStudyHoursLogged
            repository.updateStudyHoursForDate(todayDate, current + delta)
        }
    }

    fun toggleQuestionCompleted(questionId: String) {
        viewModelScope.launch {
            val isDone = questionId in dashboardState.value.completedIds
            repository.toggleQuestionCompleted(questionId, isDone)
        }
    }

    fun resetProgress() {
        viewModelScope.launch { repository.resetStudyProgress() }
    }

    private var activeNoteJob: Job? = null
    private var lastRequestedQuestion: QuestionItem? = null
    private var lastCustomRequest: Pair<Subject, String>? = null

    fun openQuestionNote(question: QuestionItem, forceRegenerate: Boolean = false) {
        lastRequestedQuestion = question
        lastCustomRequest = null
        activeNoteJob?.cancel()
        activeNoteJob = viewModelScope.launch {
            _noteDetailState.value = NoteDetailUiState.Loading(question.title)
            try {
                val note = repository.getOrGenerateNote(question, forceRegenerate)
                _noteDetailState.value = NoteDetailUiState.Success(note)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _noteDetailState.value = NoteDetailUiState.Error(
                    e.localizedMessage ?: "Unable to prepare note right now."
                )
            }
        }
    }

    fun generateExtraQuestionNote(subject: Subject, customQuestion: String) {
        if (customQuestion.isBlank()) return
        lastRequestedQuestion = null
        lastCustomRequest = subject to customQuestion
        activeNoteJob?.cancel()
        activeNoteJob = viewModelScope.launch {
            _noteDetailState.value = NoteDetailUiState.Loading(customQuestion.trim())
            try {
                val note = repository.generateCustomNote(subject, customQuestion)
                _noteDetailState.value = NoteDetailUiState.Success(note)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _noteDetailState.value = NoteDetailUiState.Error(
                    e.localizedMessage ?: "Unable to generate answer note."
                )
            }
        }
    }

    fun regenerateCurrentOrRetry(note: GeneratedExamNote? = null) {
        val question = lastRequestedQuestion ?: note?.let { TimesMedicoCurriculum.findById(it.questionId) }
        if (question != null) {
            openQuestionNote(question, forceRegenerate = true)
            return
        }
        val custom = lastCustomRequest ?: note?.takeIf { it.isCustomQuestion }?.let { it.subject to it.title }
        if (custom != null) {
            generateExtraQuestionNote(custom.first, custom.second)
        }
    }

    fun openSavedNote(note: GeneratedExamNote) {
        _noteDetailState.value = NoteDetailUiState.Success(note)
    }

    fun toggleRevisionBookForNote(note: GeneratedExamNote) {
        viewModelScope.launch {
            repository.toggleRevisionBook(note.noteId, note.isInRevisionBook)
            val updated = repository.getSavedNoteById(note.noteId)
            val currentDetail = _noteDetailState.value
            if (updated != null && currentDetail is NoteDetailUiState.Success && currentDetail.note.noteId == note.noteId) {
                _noteDetailState.value = NoteDetailUiState.Success(updated)
            }
        }
    }

    fun closeNoteDetail() {
        activeNoteJob?.cancel()
        _noteDetailState.value = NoteDetailUiState.Idle
    }

    private fun buildTimelineDates(
        today: StudyDate,
        batch: Batch,
        plannedDates: Set<StudyDate>
    ): List<StudyDate> {
        val dates = linkedSetOf<StudyDate>()
        dates.add(today)
        dates.addAll(plannedDates)
        ScheduleData.theoryExams.forEach { dates.add(it.examDate) }
        ScheduleData.practicalSlotsForBatch(batch).forEach { dates.add(it.date) }
        return dates.filter { it >= today }.sorted()
    }
}
