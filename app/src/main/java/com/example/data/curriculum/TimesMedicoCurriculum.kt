package com.example.data.curriculum

import com.example.domain.model.QuestionItem
import com.example.domain.model.Subject

object TimesMedicoCurriculum {

    val allQuestions: List<QuestionItem> =
        CmAndFmtQuestions.communityMedicine +
            CmAndFmtQuestions.forensicMedicine +
            OphthaAndEntQuestions.ophthalmology +
            OphthaAndEntQuestions.entEarFull

    private val byIdMap: Map<String, QuestionItem> = allQuestions.associateBy { it.id }

    fun questionsFor(subject: Subject): List<QuestionItem> = when (subject) {
        Subject.CM -> CmAndFmtQuestions.communityMedicine
        Subject.FMT -> CmAndFmtQuestions.forensicMedicine
        Subject.OPHTHA -> OphthaAndEntQuestions.ophthalmology
        Subject.ENT -> OphthaAndEntQuestions.entEarFull
    }

    fun findById(id: String): QuestionItem? = byIdMap[id]
}
