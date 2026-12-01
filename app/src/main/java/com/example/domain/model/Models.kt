package com.example.domain.model

enum class ThemeMode(val label: String) {
    SYSTEM("Auto"),
    LIGHT("Light"),
    DARK("Dark")
}

enum class Batch(val letter: String) {
    A("A"), B("B"), C("C"), D("D"), E("E"), F("F"), G("G")
}

enum class Subject(
    val code: String,
    val fullName: String,
    val shortName: String,
    val examDate: StudyDate,
    val examTime: String,
    val syllabusNote: String? = null
) {
    CM(
        code = "CM",
        fullName = "Community Medicine",
        shortName = "CM (SPM)",
        examDate = StudyDate(2026, 12, 28),
        examTime = "10 AM – 1 PM"
    ),
    FMT(
        code = "FMT",
        fullName = "Forensic Medicine",
        shortName = "FMT",
        examDate = StudyDate(2026, 12, 29),
        examTime = "10 AM – 1 PM",
        syllabusNote = "Syllabus covered till 2026-12-18"
    ),
    OPHTHA(
        code = "OPHTHA",
        fullName = "Ophthalmology",
        shortName = "Ophtha",
        examDate = StudyDate(2026, 12, 30),
        examTime = "10 AM – 1 PM"
    ),
    ENT(
        code = "ENT",
        fullName = "ENT (Ear Full)",
        shortName = "ENT",
        examDate = StudyDate(2026, 12, 31),
        examTime = "10 AM – 1 PM"
    );

    companion object {
        fun fromCode(code: String): Subject =
            entries.firstOrNull { it.code == code } ?: CM
    }
}

enum class QuestionType(val badge: String) {
    LAQ("LAQ"),
    SAQ("SAQ"),
    PRAC("PRAC")
}

data class PracticalSlot(
    val date: StudyDate,
    val subject: Subject
)

data class QuestionItem(
    val id: String,
    val subject: Subject,
    val chapter: String,
    val type: QuestionType,
    val title: String,
    val estimatedMinutes: Int = when (type) {
        QuestionType.LAQ -> 40
        QuestionType.SAQ -> 20
        QuestionType.PRAC -> 25
    },
    val isHighYield: Boolean = false
)

enum class DiagramRole(val label: String) {
    CAUSE("Cause / Trigger"),
    MECHANISM("Mechanism / Layer"),
    SIGN("Sign / Landmark"),
    TEST("Test / Diagnosis"),
    TREATMENT("Action / Treatment"),
    OUTCOME("Outcome / Note");

    companion object {
        fun fromRaw(raw: String): DiagramRole =
            entries.firstOrNull { it.name.equals(raw.trim(), ignoreCase = true) } ?: MECHANISM
    }
}

enum class DiagramLayoutType {
    ANATOMY_LAYERS,
    ANATOMY_ORGAN,
    OPTICS_RAYS,
    CYCLE_OR_TRIAD,
    GRAPH_CURVE,
    PATHWAY_TREE,
    SCHEMATIC_ZONES;

    companion object {
        fun fromRaw(raw: String): DiagramLayoutType =
            entries.firstOrNull { it.name.equals(raw.trim(), ignoreCase = true) } ?: ANATOMY_ORGAN
    }
}

data class FlowchartStep(
    val stepNumber: Int,
    val title: String,
    val detail: String,
    val role: DiagramRole
)

data class DiagramElement(
    val number: Int,
    val label: String,
    val indication: String,
    val role: DiagramRole
)

data class VisualDiagramSpec(
    val title: String,
    val layoutType: DiagramLayoutType,
    val subtitle: String,
    val elements: List<DiagramElement>
)

data class ExamSection(
    val heading: String,
    val bullets: List<String>,
    val keywordsToUnderline: List<String>
)

data class ComparisonTable(
    val title: String,
    val headers: List<String>,
    val rows: List<List<String>>
)

data class DiagramGuide(
    val title: String,
    val asciiSketch: String,
    val drawingSteps: List<String>,
    val mustLabelParts: List<String>
)

data class GeneratedExamNote(
    val noteId: String,
    val questionId: String,
    val subject: Subject,
    val title: String,
    val questionTypeLabel: String,
    val isCustomQuestion: Boolean,
    val isSamplePlaceholder: Boolean,
    val isInRevisionBook: Boolean,
    val simpleExplanation: String,
    val examSections: List<ExamSection>,
    val flowchartTitle: String,
    val flowchartAscii: String,
    val flowchartSteps: List<FlowchartStep> = emptyList(),
    val comparisonTable: ComparisonTable?,
    val diagramGuide: DiagramGuide,
    val visualDiagram: VisualDiagramSpec? = null,
    val updatedAtMillis: Long
)

data class FlashcardItem(
    val id: String,
    val subject: Subject,
    val chapter: String,
    val frontTitle: String,
    val frontCue: String,
    val backPoints: List<String>,
    val keyWords: List<String>,
    val diagramCue: String,
    val estimatedMinutes: Int
)

data class PlannedTaskItem(
    val question: QuestionItem,
    val isCompleted: Boolean
)

data class PlannedDay(
    val date: StudyDate,
    val targetMinutes: Int,
    val tasks: List<PlannedTaskItem>,
    val theoryExam: Subject?,
    val practicalExam: PracticalSlot?
) {
    val totalPlannedMinutes: Int
        get() = tasks.sumOf { it.question.estimatedMinutes }

    val completedCount: Int
        get() = tasks.count { it.isCompleted }
}
