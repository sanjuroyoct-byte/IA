package com.example

import com.example.data.curriculum.FlashcardsData
import com.example.data.curriculum.ScheduleData
import com.example.data.curriculum.TimesMedicoCurriculum
import com.example.domain.model.Batch
import com.example.domain.model.StudyDate
import com.example.domain.model.Subject
import com.example.domain.planner.StudyPlanEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class StudyPlanEngineAndScheduleTest {

    @Test
    fun allBatchesHaveExactFourPracticalDates() {
        Batch.entries.forEach { batch ->
            val slots = ScheduleData.practicalSlotsForBatch(batch)
            assertEquals("Batch ${batch.letter} must have 4 practicals", 4, slots.size)
            assertEquals(Subject.entries.toSet(), slots.map { it.subject }.toSet())
        }

        // Verify Batch A exact dates: 02/01 CM, 05/01 FMT, 07/01 Ophtha, 09/01 ENT
        val batchA = ScheduleData.practicalSlotsForBatch(Batch.A).associate { it.subject to it.date }
        assertEquals(StudyDate(2027, 1, 2), batchA[Subject.CM])
        assertEquals(StudyDate(2027, 1, 5), batchA[Subject.FMT])
        assertEquals(StudyDate(2027, 1, 7), batchA[Subject.OPHTHA])
        assertEquals(StudyDate(2027, 1, 9), batchA[Subject.ENT])

        // Verify Batch F exact dates: 02/01 FMT, 05/01 Ophtha, 07/01 ENT, 08/01 CM
        val batchF = ScheduleData.practicalSlotsForBatch(Batch.F).associate { it.subject to it.date }
        assertEquals(StudyDate(2027, 1, 2), batchF[Subject.FMT])
        assertEquals(StudyDate(2027, 1, 5), batchF[Subject.OPHTHA])
        assertEquals(StudyDate(2027, 1, 7), batchF[Subject.ENT])
        assertEquals(StudyDate(2027, 1, 8), batchF[Subject.CM])
    }

    @Test
    fun makePlanAndMissedTodayBalanceWithoutOverload() {
        val start = StudyDate(2026, 12, 1)
        val (plan, _) = StudyPlanEngine.makePlan(
            startDate = start,
            dailyHours = 6,
            allQuestions = TimesMedicoCurriculum.allQuestions,
            completedIds = emptySet()
        )
        assertEquals(TimesMedicoCurriculum.allQuestions.size, plan.size)

        // Ensure every question is scheduled before its theory exam date
        val byId = TimesMedicoCurriculum.allQuestions.associateBy { it.id }
        plan.forEach { item ->
            val q = byId.getValue(item.questionId)
            val date = StudyDate.fromIso(item.dateIso)
            assertTrue("Scheduled before exam", date < q.subject.examDate)
        }

        // Simulate missing today (Dec 1)
        val (shifted, _) = StudyPlanEngine.shiftMissedDay(
            today = start,
            dailyHours = 6,
            currentAssignments = plan,
            completedIds = emptySet(),
            allQuestions = TimesMedicoCurriculum.allQuestions
        )
        assertEquals(TimesMedicoCurriculum.allQuestions.size, shifted.size)
        assertTrue(
            "No unfinished items should remain on missed day",
            shifted.none { StudyDate.fromIso(it.dateIso) == start }
        )
    }

    @Test
    fun everyQuestionHasEstimatedTimeAndEverySubjectHasHighYieldAndFlashcards() {
        assertTrue(
            "All questions must have positive estimatedMinutes",
            TimesMedicoCurriculum.allQuestions.all { it.estimatedMinutes in 10..90 }
        )

        Subject.entries.forEach { subject ->
            val questions = TimesMedicoCurriculum.questionsFor(subject)
            assertTrue(
                "${subject.shortName} should have high-yield questions",
                questions.any { it.isHighYield }
            )
            val cards = FlashcardsData.allFlashcards.filter { it.subject == subject }
            assertTrue(
                "${subject.shortName} should have quick revision flashcards",
                cards.isNotEmpty()
            )
        }
    }
}
