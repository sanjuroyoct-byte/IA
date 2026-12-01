package com.example.data.ai

import com.example.domain.model.GeneratedExamNote
import com.example.domain.model.QuestionItem
import com.example.domain.model.Subject

interface ExamNotesRepository {
    suspend fun generateNotesForQuestion(question: QuestionItem): GeneratedExamNote
    suspend fun generateNotesForCustomQuestion(subject: Subject, customQuestion: String): GeneratedExamNote
}
