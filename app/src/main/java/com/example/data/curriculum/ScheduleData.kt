package com.example.data.curriculum

import com.example.domain.model.Batch
import com.example.domain.model.PracticalSlot
import com.example.domain.model.StudyDate
import com.example.domain.model.Subject

object ScheduleData {

    val theoryExams: List<Subject> = listOf(
        Subject.CM,
        Subject.FMT,
        Subject.OPHTHA,
        Subject.ENT
    )

    // Pre-loaded Practical Schedule (2027-01-02 to 2027-01-09)
    // 02/01: CM=A, FMT=F, Ophtha=D, ENT=B
    // 04/01: CM=B, FMT=G, Ophtha=E, ENT=C
    // 05/01: CM=C, FMT=A, Ophtha=F, ENT=D
    // 06/01: CM=D, FMT=B, Ophtha=G, ENT=E
    // 07/01: CM=E, FMT=C, Ophtha=A, ENT=F
    // 08/01: CM=F, FMT=D, Ophtha=B, ENT=G
    // 09/01: CM=G, FMT=E, Ophtha=C, ENT=A
    private val practicalMatrix: Map<StudyDate, Map<Subject, Batch>> = linkedMapOf(
        StudyDate(2027, 1, 2) to mapOf(
            Subject.CM to Batch.A,
            Subject.FMT to Batch.F,
            Subject.OPHTHA to Batch.D,
            Subject.ENT to Batch.B
        ),
        StudyDate(2027, 1, 4) to mapOf(
            Subject.CM to Batch.B,
            Subject.FMT to Batch.G,
            Subject.OPHTHA to Batch.E,
            Subject.ENT to Batch.C
        ),
        StudyDate(2027, 1, 5) to mapOf(
            Subject.CM to Batch.C,
            Subject.FMT to Batch.A,
            Subject.OPHTHA to Batch.F,
            Subject.ENT to Batch.D
        ),
        StudyDate(2027, 1, 6) to mapOf(
            Subject.CM to Batch.D,
            Subject.FMT to Batch.B,
            Subject.OPHTHA to Batch.G,
            Subject.ENT to Batch.E
        ),
        StudyDate(2027, 1, 7) to mapOf(
            Subject.CM to Batch.E,
            Subject.FMT to Batch.C,
            Subject.OPHTHA to Batch.A,
            Subject.ENT to Batch.F
        ),
        StudyDate(2027, 1, 8) to mapOf(
            Subject.CM to Batch.F,
            Subject.FMT to Batch.D,
            Subject.OPHTHA to Batch.B,
            Subject.ENT to Batch.G
        ),
        StudyDate(2027, 1, 9) to mapOf(
            Subject.CM to Batch.G,
            Subject.FMT to Batch.E,
            Subject.OPHTHA to Batch.C,
            Subject.ENT to Batch.A
        )
    )

    fun practicalSlotsForBatch(batch: Batch): List<PracticalSlot> {
        val slots = mutableListOf<PracticalSlot>()
        practicalMatrix.forEach { (date, subjectMap) ->
            subjectMap.forEach { (subject, assignedBatch) ->
                if (assignedBatch == batch) {
                    slots.add(PracticalSlot(date = date, subject = subject))
                }
            }
        }
        return slots.sortedBy { it.date }
    }

    fun theoryExamOn(date: StudyDate): Subject? =
        theoryExams.firstOrNull { it.examDate == date }

    fun practicalExamOn(date: StudyDate, batch: Batch): PracticalSlot? =
        practicalSlotsForBatch(batch).firstOrNull { it.date == date }
}
