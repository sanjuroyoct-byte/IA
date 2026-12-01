package com.example.data.ai

import android.util.Log
import com.example.domain.model.ComparisonTable
import com.example.domain.model.DiagramElement
import com.example.domain.model.DiagramGuide
import com.example.domain.model.DiagramLayoutType
import com.example.domain.model.DiagramRole
import com.example.domain.model.ExamSection
import com.example.domain.model.FlowchartStep
import com.example.domain.model.GeneratedExamNote
import com.example.domain.model.QuestionItem
import com.example.domain.model.Subject
import com.example.domain.model.VisualDiagramSpec
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONObject

private const val TAG = "FirebaseExamNotesRepo"

class FirebaseExamNotesRepository : ExamNotesRepository {

    // Flat, lightweight schema that also powers rich colorful visual flowcharts and labeled diagrams
    private val noteSchema = Schema.obj(
        properties = mapOf(
            "simpleExplanation" to Schema.string(
                description = "2 to 3 short sentences explaining the topic in very simple everyday English."
            ),
            "examSections" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "heading" to Schema.string(description = "Numbered exam heading, e.g., '1. Definition'"),
                        "bullets" to Schema.array(
                            items = Schema.string(),
                            description = "2 to 4 short, high-yield exam bullet points."
                        ),
                        "keywordsToUnderline" to Schema.array(
                            items = Schema.string(),
                            description = "2 to 3 key medical terms or legal sections to underline."
                        )
                    )
                ),
                description = "3 to 4 structured exam answer sections."
            ),
            "flowchartTitle" to Schema.string(description = "Short title for the colorful flowchart"),
            "flowchartSteps" to Schema.array(
                items = Schema.string(),
                description = "4 to 6 sequential flowchart nodes formatted strictly as 'Title | Short 6-10 word detail | ROLE' where ROLE is one of: CAUSE, MECHANISM, SIGN, TEST, TREATMENT, OUTCOME."
            ),
            "flowchartAscii" to Schema.string(
                description = "Compact ASCII text version of the flowchart for print/export, 5 to 8 lines, max 48 chars per line."
            ),
            "comparisonTitle" to Schema.string(
                description = "Comparison table title if comparing 2+ items, or 'NONE' if not applicable."
            ),
            "comparisonRows" to Schema.array(
                items = Schema.string(),
                description = "Pipe-separated rows ('Feature | A | B') starting with header row, or empty list if comparisonTitle is 'NONE'."
            ),
            "diagramTitle" to Schema.string(description = "Title of the colorful labeled medical diagram"),
            "diagramLayoutType" to Schema.enumeration(
                values = listOf(
                    "ANATOMY_LAYERS",
                    "ANATOMY_ORGAN",
                    "OPTICS_RAYS",
                    "CYCLE_OR_TRIAD",
                    "GRAPH_CURVE",
                    "PATHWAY_TREE",
                    "SCHEMATIC_ZONES"
                ),
                description = "Best matching visual diagram template: OPTICS_RAYS for refractive errors/lenses; ANATOMY_LAYERS for layered cross-sections like cornea/eyelid/sand filter/ear layers; ANATOMY_ORGAN for eye/ear/skull/bullet wound anatomy; CYCLE_OR_TRIAD for cycles/triads/iceberg; GRAPH_CURVE for bell curves/audiogram/tympanometry/break-point/rigor timeline; PATHWAY_TREE for classifications/decisions like inquest/hearing loss; SCHEMATIC_ZONES for quadrants/2x2 grids/TM quadrants."
            ),
            "diagramSubtitle" to Schema.string(description = "Short 1-line subtitle explaining what the diagram illustrates"),
            "diagramElements" to Schema.array(
                items = Schema.string(),
                description = "4 to 6 labeled diagram parts formatted strictly as 'Part Label | Short indication of what it shows | ROLE' where ROLE is CAUSE, MECHANISM, SIGN, TEST, TREATMENT, or OUTCOME."
            ),
            "diagramSteps" to Schema.array(
                items = Schema.string(),
                description = "3 simple steps to draw this diagram on an exam paper."
            )
        )
    )

    private val primaryModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = noteSchema
                maxOutputTokens = 1800
            }
        )
    }

    private val fallbackModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.8-flash",
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = noteSchema
                maxOutputTokens = 1800
            }
        )
    }

    override suspend fun generateNotesForQuestion(question: QuestionItem): GeneratedExamNote {
        val prompt = buildPrompt(
            subject = question.subject,
            questionTitle = question.title,
            questionType = question.type.badge,
            chapter = question.chapter
        )
        return callGeminiAndParse(
            noteId = "note_${question.id}",
            questionId = question.id,
            subject = question.subject,
            title = question.title,
            typeLabel = question.type.badge,
            isCustom = false,
            prompt = prompt
        )
    }

    override suspend fun generateNotesForCustomQuestion(
        subject: Subject,
        customQuestion: String
    ): GeneratedExamNote {
        val cleanTitle = customQuestion.trim()
        val id = "custom_${cleanTitle.lowercase().hashCode()}"
        val prompt = buildPrompt(
            subject = subject,
            questionTitle = cleanTitle,
            questionType = "EXTRA",
            chapter = "Custom Exam Question"
        )
        return callGeminiAndParse(
            noteId = "note_$id",
            questionId = id,
            subject = subject,
            title = cleanTitle,
            typeLabel = "EXTRA",
            isCustom = true,
            prompt = prompt
        )
    }

    private fun buildPrompt(
        subject: Subject,
        questionTitle: String,
        questionType: String,
        chapter: String
    ): String = """
        Write concise MBBS 1st Internal Assessment exam notes in VERY SIMPLE English.
        Subject: ${subject.fullName} | Chapter: $chapter | Type: $questionType
        Question: "$questionTitle"

        Rules:
        - No quizzes, no MCQs, no test scores.
        - simpleExplanation: 2-3 very easy everyday English sentences.
        - examSections: 3-4 exam-ready headings with short bullets & keywordsToUnderline (include Indian legal sections for FMT, WHO/program names for CM, signs/tests for Ophtha/ENT).
        - flowchartSteps: 4-6 clear steps in format "Step Title | Short detail | ROLE" (ROLE: CAUSE, MECHANISM, SIGN, TEST, TREATMENT, OUTCOME).
        - diagramLayoutType & diagramElements: Pick the exact visual template and 4-6 parts in format "Label | Clear indication | ROLE" specifically matching THIS question so the colorful labeled diagram makes the concept crystal clear.
        - comparisonTitle & comparisonRows: pipe-separated rows if comparing 2+ items, else comparisonTitle="NONE" and comparisonRows=[].
    """.trimIndent()

    private suspend fun callGeminiAndParse(
        noteId: String,
        questionId: String,
        subject: Subject,
        title: String,
        typeLabel: String,
        isCustom: Boolean,
        prompt: String
    ): GeneratedExamNote {
        try {
            val response = withTimeout(60_000L) {
                try {
                    primaryModel.generateContent(prompt)
                } catch (primaryError: CancellationException) {
                    throw primaryError
                } catch (primaryError: Exception) {
                    val primaryCause = formatCauseChain(primaryError)
                    Log.w(
                        TAG,
                        "Primary model failed (${primaryError.javaClass.simpleName}: ${primaryError.message}$primaryCause), retrying with gemini-3.8-flash",
                        primaryError
                    )
                    fallbackModel.generateContent(prompt)
                }
            }
            val jsonString = response.text?.trim().orEmpty()
            if (jsonString.isBlank()) {
                throw IllegalStateException("Gemini returned an empty response.")
            }
            return parseNoteJson(
                jsonString = jsonString,
                noteId = noteId,
                questionId = questionId,
                subject = subject,
                title = title,
                typeLabel = typeLabel,
                isCustom = isCustom
            )
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Gemini note generation timed out after 60s", e)
            throw IllegalStateException(
                "Generation timed out after 60 seconds. Please check your internet connection and tap Try Again.",
                e
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val causeChain = formatCauseChain(e)
            Log.e(TAG, "Gemini note generation failed: ${e.javaClass.simpleName}: ${e.message}$causeChain", e)
            val detailedMessage = if (e.cause != null && e.message == "Something unexpected happened.") {
                "${e.message} (${e.cause?.javaClass?.simpleName}: ${e.cause?.localizedMessage ?: e.cause?.message ?: "unknown cause"})"
            } else {
                e.localizedMessage ?: "Failed to generate exam note (${e.javaClass.simpleName})."
            }
            throw IllegalStateException(detailedMessage, e)
        }
    }

    private fun formatCauseChain(error: Throwable): String {
        val causes = generateSequence(error.cause) { it.cause }
            .take(5)
            .map { "${it.javaClass.simpleName}: ${it.message}" }
            .toList()
        return if (causes.isEmpty()) "" else " | causes=[${causes.joinToString(" -> ")}]"
    }

    private fun parseNoteJson(
        jsonString: String,
        noteId: String,
        questionId: String,
        subject: Subject,
        title: String,
        typeLabel: String,
        isCustom: Boolean
    ): GeneratedExamNote {
        val root = JSONObject(jsonString)

        val simpleExplanation = root.optString("simpleExplanation").trim()
            .ifEmpty { "Explanation unavailable." }

        val sectionsArr = root.optJSONArray("examSections") ?: JSONArray()
        val examSections = (0 until sectionsArr.length()).map { idx ->
            val obj = sectionsArr.getJSONObject(idx)
            val bulletsArr = obj.optJSONArray("bullets") ?: JSONArray()
            val kwArr = obj.optJSONArray("keywordsToUnderline") ?: JSONArray()
            ExamSection(
                heading = obj.optString("heading"),
                bullets = (0 until bulletsArr.length()).map { bulletsArr.getString(it) },
                keywordsToUnderline = (0 until kwArr.length()).map { kwArr.getString(it) }
            )
        }

        val flowchartTitle = root.optString("flowchartTitle").ifBlank { "Step-by-Step Pathway" }
        val flowchartAscii = root.optString("flowchartAscii").ifBlank { "[$title]" }

        val stepsRawArr = root.optJSONArray("flowchartSteps") ?: JSONArray()
        val flowchartSteps = (0 until stepsRawArr.length()).mapIndexed { idx, _ ->
            val parts = stepsRawArr.getString(idx).split("|").map { it.trim() }
            FlowchartStep(
                stepNumber = idx + 1,
                title = parts.getOrElse(0) { "Step ${idx + 1}" },
                detail = parts.getOrElse(1) { "" },
                role = DiagramRole.fromRaw(parts.getOrElse(2) { "MECHANISM" })
            )
        }

        val compTitle = root.optString("comparisonTitle").trim()
        val compRowsArr = root.optJSONArray("comparisonRows") ?: JSONArray()
        val parsedLines = (0 until compRowsArr.length())
            .map { compRowsArr.getString(it).split("|").map { cell -> cell.trim() } }
            .filter { it.size >= 2 }

        val comparisonTable = if (compTitle.isNotBlank() && !compTitle.equals("NONE", ignoreCase = true) && parsedLines.size >= 2) {
            val colCount = parsedLines.first().size
            val headers = parsedLines.first()
            val bodyRows = parsedLines.drop(1).map { row ->
                if (row.size == colCount) row
                else if (row.size > colCount) row.take(colCount)
                else row + List(colCount - row.size) { "" }
            }
            ComparisonTable(
                title = compTitle,
                headers = headers,
                rows = bodyRows
            )
        } else {
            null
        }

        val diagramTitle = root.optString("diagramTitle").ifBlank { "Labeled Exam Diagram" }
        val layoutType = DiagramLayoutType.fromRaw(root.optString("diagramLayoutType"))
        val diagramSubtitle = root.optString("diagramSubtitle").ifBlank { title }
        val elementsArr = root.optJSONArray("diagramElements") ?: JSONArray()
        val diagramElements = (0 until elementsArr.length()).mapIndexed { idx, _ ->
            val parts = elementsArr.getString(idx).split("|").map { it.trim() }
            DiagramElement(
                number = idx + 1,
                label = parts.getOrElse(0) { "Part ${idx + 1}" },
                indication = parts.getOrElse(1) { "Key exam landmark" },
                role = DiagramRole.fromRaw(parts.getOrElse(2) { "SIGN" })
            )
        }

        val stepsArr = root.optJSONArray("diagramSteps") ?: JSONArray()
        val drawingSteps = (0 until stepsArr.length()).map { stepsArr.getString(it) }

        val visualDiagram = VisualDiagramSpec(
            title = diagramTitle,
            layoutType = layoutType,
            subtitle = diagramSubtitle,
            elements = diagramElements
        )

        val diagramGuide = DiagramGuide(
            title = diagramTitle,
            asciiSketch = flowchartAscii,
            drawingSteps = drawingSteps,
            mustLabelParts = diagramElements.map { "${it.number}. ${it.label}" }
        )

        return GeneratedExamNote(
            noteId = noteId,
            questionId = questionId,
            subject = subject,
            title = title,
            questionTypeLabel = typeLabel,
            isCustomQuestion = isCustom,
            isSamplePlaceholder = false,
            isInRevisionBook = false,
            simpleExplanation = simpleExplanation,
            examSections = examSections,
            flowchartTitle = flowchartTitle,
            flowchartAscii = flowchartAscii,
            flowchartSteps = flowchartSteps,
            comparisonTable = comparisonTable,
            diagramGuide = diagramGuide,
            visualDiagram = visualDiagram,
            updatedAtMillis = System.currentTimeMillis()
        )
    }
}
