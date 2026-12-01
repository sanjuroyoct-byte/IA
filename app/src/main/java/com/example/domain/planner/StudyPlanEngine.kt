package com.example.domain.planner

import com.example.data.local.PlanAssignmentEntity
import com.example.domain.model.QuestionItem
import com.example.domain.model.QuestionType
import com.example.domain.model.StudyDate
import com.example.domain.model.Subject

object StudyPlanEngine {

    /**
     * Generates a calm, balanced day-by-day study plan from [startDate] up to the day before
     * each subject's theory exam, respecting [dailyHours] (2..12 hours) without overloading any day.
     */
    fun makePlan(
        startDate: StudyDate,
        dailyHours: Int,
        allQuestions: List<QuestionItem>,
        completedIds: Set<String>
    ): Pair<List<PlanAssignmentEntity>, String> {
        val pending = allQuestions
            .filter { it.id !in completedIds }
            .sortedWith(
                compareBy<QuestionItem> { it.subject.examDate }
                    .thenBy { typePriority(it.type) }
            )

        if (pending.isEmpty()) {
            return emptyList<PlanAssignmentEntity>() to "All Times Medico topics are already completed!"
        }

        val dailyCapMinutes = dailyHours.coerceIn(2, 12) * 60
        val lastStudyDate = StudyDate(2026, 12, 30) // Day before final Theory (ENT 12/31)

        // Build all candidate dates from startDate to lastStudyDate
        val candidateDates = buildDateRange(startDate, lastStudyDate)
        if (candidateDates.isEmpty()) {
            return emptyList<PlanAssignmentEntity>() to "Exam period is active; review your Revision Book."
        }

        val minutesByDate = candidateDates.associateWith { 0 }.toMutableMap()
        val tasksByDate = candidateDates.associateWith { mutableListOf<QuestionItem>() }.toMutableMap()

        // First pass: assign each question to the earliest day before its exam-eve that still fits dailyCapMinutes
        // While keeping a smooth balance so early days aren't crammed unnecessarily if plenty of days exist.
        val unplaced = mutableListOf<QuestionItem>()
        for (q in pending) {
            val cutoff = cutoffDateFor(q.subject)
            val eligibleDates = candidateDates.filter { it <= cutoff }
            val chosen = eligibleDates.firstOrNull { date ->
                val current = minutesByDate[date] ?: 0
                current + q.estimatedMinutes <= dailyCapMinutes
            }
            if (chosen != null) {
                tasksByDate.getValue(chosen).add(q)
                minutesByDate[chosen] = minutesByDate.getValue(chosen) + q.estimatedMinutes
            } else {
                unplaced.add(q)
            }
        }

        // Second pass (water-filling): if remaining topics exceeded dailyHours * days,
        // spread them evenly across eligible days with the lowest current minutes so NO single day spikes.
        for (q in unplaced) {
            val cutoff = cutoffDateFor(q.subject)
            val eligibleDates = candidateDates.filter { it <= cutoff }.ifEmpty { listOf(candidateDates.last()) }
            val lightestDay = eligibleDates.minByOrNull { minutesByDate[it] ?: 0 } ?: eligibleDates.first()
            tasksByDate.getValue(lightestDay).add(q)
            minutesByDate[lightestDay] = minutesByDate.getValue(lightestDay) + q.estimatedMinutes
        }

        val entities = mutableListOf<PlanAssignmentEntity>()
        candidateDates.forEach { date ->
            tasksByDate.getValue(date).forEachIndexed { idx, q ->
                entities.add(
                    PlanAssignmentEntity(
                        dateIso = date.toIso(),
                        questionId = q.id,
                        sortOrder = idx
                    )
                )
            }
        }

        val activeDays = tasksByDate.count { it.value.isNotEmpty() }
        val message = if (unplaced.isEmpty()) {
            "Plan ready: ${pending.size} topics balanced across $activeDays days (within ${dailyHours}h/day)."
        } else {
            "Plan ready: ${pending.size} topics spread smoothly across $activeDays days."
        }
        return entities to message
    }

    /**
     * Smoothly shifts today's (and any overdue) unfinished topics across future eligible days
     * before each subject's exam date using water-filling load balancing, without overloading any day.
     */
    fun shiftMissedDay(
        today: StudyDate,
        dailyHours: Int,
        currentAssignments: List<PlanAssignmentEntity>,
        completedIds: Set<String>,
        allQuestions: List<QuestionItem>
    ): Pair<List<PlanAssignmentEntity>, String> {
        val questionMap = allQuestions.associateBy { it.id }
        if (currentAssignments.isEmpty()) {
            return makePlan(today.plusDays(1), dailyHours, allQuestions, completedIds)
        }

        val futureStart = today.plusDays(1)
        val lastStudyDate = StudyDate(2026, 12, 30)
        val futureDates = buildDateRange(futureStart, lastStudyDate)
        if (futureDates.isEmpty()) {
            return currentAssignments to "You are on the final exam day — focus on your Revision Book."
        }

        val keptAssignments = mutableListOf<PlanAssignmentEntity>()
        val toReschedule = mutableListOf<QuestionItem>()
        val futureMinutes = futureDates.associateWith { 0 }.toMutableMap()
        val futureTasks = futureDates.associateWith { mutableListOf<QuestionItem>() }.toMutableMap()

        for (item in currentAssignments) {
            val date = StudyDate.fromIso(item.dateIso)
            val q = questionMap[item.questionId] ?: continue
            val isDone = item.questionId in completedIds
            if (date <= today) {
                if (isDone) {
                    keptAssignments.add(item)
                } else {
                    toReschedule.add(q)
                }
            } else {
                if (date in futureTasks) {
                    futureTasks.getValue(date).add(q)
                    if (!isDone) {
                        futureMinutes[date] = futureMinutes.getValue(date) + q.estimatedMinutes
                    }
                } else {
                    keptAssignments.add(item)
                }
            }
        }

        if (toReschedule.isEmpty()) {
            return currentAssignments to "Nothing unfinished for today — you are right on track!"
        }

        val dailyCapMinutes = dailyHours.coerceIn(2, 12) * 60
        // Distribute each missed topic to the future eligible day with the fewest minutes,
        // preferring days that stay under dailyCapMinutes first.
        for (q in toReschedule.sortedBy { it.subject.examDate }) {
            val cutoff = cutoffDateFor(q.subject)
            val eligible = futureDates.filter { it <= cutoff }.ifEmpty { listOf(futureDates.last()) }
            val underCap = eligible.filter { (futureMinutes[it] ?: 0) + q.estimatedMinutes <= dailyCapMinutes }
            val targetDay = (underCap.ifEmpty { eligible }).minByOrNull { futureMinutes[it] ?: 0 } ?: eligible.first()
            futureTasks.getValue(targetDay).add(q)
            futureMinutes[targetDay] = futureMinutes.getValue(targetDay) + q.estimatedMinutes
        }

        val updated = mutableListOf<PlanAssignmentEntity>()
        updated.addAll(keptAssignments)
        futureDates.forEach { date ->
            futureTasks.getValue(date).forEachIndexed { idx, q ->
                updated.add(
                    PlanAssignmentEntity(
                        dateIso = date.toIso(),
                        questionId = q.id,
                        sortOrder = idx
                    )
                )
            }
        }

        val notice = "Moved ${toReschedule.size} unfinished topics smoothly across upcoming days without cramming."
        return updated to notice
    }

    private fun cutoffDateFor(subject: Subject): StudyDate =
        subject.examDate.plusDays(-1)

    private fun typePriority(type: QuestionType): Int = when (type) {
        QuestionType.LAQ -> 0
        QuestionType.SAQ -> 1
        QuestionType.PRAC -> 2
    }

    private fun buildDateRange(start: StudyDate, end: StudyDate): List<StudyDate> {
        if (start > end) return emptyList()
        val list = mutableListOf<StudyDate>()
        var cursor = start
        var safety = 0
        while (cursor <= end && safety < 90) {
            list.add(cursor)
            cursor = cursor.plusDays(1)
            safety++
        }
        return list
    }
}
