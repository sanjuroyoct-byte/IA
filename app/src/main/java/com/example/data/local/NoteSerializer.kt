package com.example.data.local

import com.example.domain.model.ComparisonTable
import com.example.domain.model.DiagramElement
import com.example.domain.model.DiagramGuide
import com.example.domain.model.DiagramLayoutType
import com.example.domain.model.DiagramRole
import com.example.domain.model.ExamSection
import com.example.domain.model.FlowchartStep
import com.example.domain.model.GeneratedExamNote
import com.example.domain.model.Subject
import com.example.domain.model.VisualDiagramSpec
import org.json.JSONArray
import org.json.JSONObject

object NoteSerializer {

    fun toEntity(note: GeneratedExamNote): SavedNoteEntity = SavedNoteEntity(
        noteId = note.noteId,
        questionId = note.questionId,
        subjectCode = note.subject.code,
        title = note.title,
        questionTypeLabel = note.questionTypeLabel,
        isCustomQuestion = note.isCustomQuestion,
        isSamplePlaceholder = note.isSamplePlaceholder,
        isInRevisionBook = note.isInRevisionBook,
        simpleExplanation = note.simpleExplanation,
        sectionsJson = encodeSections(note.examSections),
        flowchartTitle = note.flowchartTitle,
        flowchartAscii = note.flowchartAscii,
        flowchartStepsJson = encodeFlowchartSteps(note.flowchartSteps),
        comparisonTableJson = note.comparisonTable?.let(::encodeTable),
        diagramGuideJson = encodeDiagram(note.diagramGuide),
        visualDiagramJson = note.visualDiagram?.let(::encodeVisualDiagram),
        updatedAtMillis = note.updatedAtMillis
    )

    fun fromEntity(entity: SavedNoteEntity): GeneratedExamNote = GeneratedExamNote(
        noteId = entity.noteId,
        questionId = entity.questionId,
        subject = Subject.fromCode(entity.subjectCode),
        title = entity.title,
        questionTypeLabel = entity.questionTypeLabel,
        isCustomQuestion = entity.isCustomQuestion,
        isSamplePlaceholder = entity.isSamplePlaceholder,
        isInRevisionBook = entity.isInRevisionBook,
        simpleExplanation = entity.simpleExplanation,
        examSections = decodeSections(entity.sectionsJson),
        flowchartTitle = entity.flowchartTitle,
        flowchartAscii = entity.flowchartAscii,
        flowchartSteps = decodeFlowchartSteps(entity.flowchartStepsJson),
        comparisonTable = entity.comparisonTableJson?.let(::decodeTable),
        diagramGuide = decodeDiagram(entity.diagramGuideJson),
        visualDiagram = entity.visualDiagramJson?.let(::decodeVisualDiagram),
        updatedAtMillis = entity.updatedAtMillis
    )

    private fun encodeSections(sections: List<ExamSection>): String {
        val arr = JSONArray()
        sections.forEach { sec ->
            val obj = JSONObject().apply {
                put("heading", sec.heading)
                put("bullets", JSONArray(sec.bullets))
                put("keywords", JSONArray(sec.keywordsToUnderline))
            }
            arr.put(obj)
        }
        return arr.toString()
    }

    private fun decodeSections(raw: String): List<ExamSection> {
        val arr = JSONArray(raw)
        return (0 until arr.length()).map { idx ->
            val obj = arr.getJSONObject(idx)
            val bulletsArr = obj.optJSONArray("bullets") ?: JSONArray()
            val keywordsArr = obj.optJSONArray("keywords") ?: JSONArray()
            ExamSection(
                heading = obj.optString("heading"),
                bullets = (0 until bulletsArr.length()).map { bulletsArr.getString(it) },
                keywordsToUnderline = (0 until keywordsArr.length()).map { keywordsArr.getString(it) }
            )
        }
    }

    private fun encodeFlowchartSteps(steps: List<FlowchartStep>): String {
        val arr = JSONArray()
        steps.forEach { step ->
            arr.put(
                JSONObject().apply {
                    put("num", step.stepNumber)
                    put("title", step.title)
                    put("detail", step.detail)
                    put("role", step.role.name)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeFlowchartSteps(raw: String): List<FlowchartStep> {
        if (raw.isBlank()) return emptyList()
        val arr = JSONArray(raw)
        return (0 until arr.length()).map { idx ->
            val obj = arr.getJSONObject(idx)
            FlowchartStep(
                stepNumber = obj.optInt("num", idx + 1),
                title = obj.optString("title"),
                detail = obj.optString("detail"),
                role = DiagramRole.fromRaw(obj.optString("role"))
            )
        }
    }

    private fun encodeVisualDiagram(spec: VisualDiagramSpec): String {
        val elArr = JSONArray()
        spec.elements.forEach { el ->
            elArr.put(
                JSONObject().apply {
                    put("num", el.number)
                    put("label", el.label)
                    put("indication", el.indication)
                    put("role", el.role.name)
                }
            )
        }
        return JSONObject().apply {
            put("title", spec.title)
            put("layout", spec.layoutType.name)
            put("subtitle", spec.subtitle)
            put("elements", elArr)
        }.toString()
    }

    private fun decodeVisualDiagram(raw: String): VisualDiagramSpec? {
        if (raw.isBlank()) return null
        val obj = JSONObject(raw)
        val elArr = obj.optJSONArray("elements") ?: JSONArray()
        val elements = (0 until elArr.length()).map { idx ->
            val el = elArr.getJSONObject(idx)
            DiagramElement(
                number = el.optInt("num", idx + 1),
                label = el.optString("label"),
                indication = el.optString("indication"),
                role = DiagramRole.fromRaw(el.optString("role"))
            )
        }
        return VisualDiagramSpec(
            title = obj.optString("title"),
            layoutType = DiagramLayoutType.fromRaw(obj.optString("layout")),
            subtitle = obj.optString("subtitle"),
            elements = elements
        )
    }

    private fun encodeTable(table: ComparisonTable): String {
        val rowsArr = JSONArray()
        table.rows.forEach { row -> rowsArr.put(JSONArray(row)) }
        return JSONObject().apply {
            put("title", table.title)
            put("headers", JSONArray(table.headers))
            put("rows", rowsArr)
        }.toString()
    }

    private fun decodeTable(raw: String): ComparisonTable? {
        if (raw.isBlank()) return null
        val obj = JSONObject(raw)
        val headersArr = obj.optJSONArray("headers") ?: JSONArray()
        val rowsArr = obj.optJSONArray("rows") ?: JSONArray()
        return ComparisonTable(
            title = obj.optString("title"),
            headers = (0 until headersArr.length()).map { headersArr.getString(it) },
            rows = (0 until rowsArr.length()).map { r ->
                val rowArr = rowsArr.getJSONArray(r)
                (0 until rowArr.length()).map { c -> rowArr.getString(c) }
            }
        )
    }

    private fun encodeDiagram(guide: DiagramGuide): String = JSONObject().apply {
        put("title", guide.title)
        put("ascii", guide.asciiSketch)
        put("steps", JSONArray(guide.drawingSteps))
        put("labels", JSONArray(guide.mustLabelParts))
    }.toString()

    private fun decodeDiagram(raw: String): DiagramGuide {
        val obj = JSONObject(raw)
        val stepsArr = obj.optJSONArray("steps") ?: JSONArray()
        val labelsArr = obj.optJSONArray("labels") ?: JSONArray()
        return DiagramGuide(
            title = obj.optString("title"),
            asciiSketch = obj.optString("ascii"),
            drawingSteps = (0 until stepsArr.length()).map { stepsArr.getString(it) },
            mustLabelParts = (0 until labelsArr.length()).map { labelsArr.getString(it) }
        )
    }
}
