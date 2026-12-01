package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Print
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.TableChart
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.TimesMedicoCurriculum
import com.example.domain.model.ComparisonTable
import com.example.domain.model.GeneratedExamNote
import com.example.ui.NoteDetailUiState
import com.example.ui.components.ColorfulFlowchartCard
import com.example.ui.components.ColorfulMedicalDiagramCard
import com.example.ui.components.EstimatedTimeBadge
import com.example.ui.components.FirebaseSampleNoticeBanner
import com.example.ui.components.HighYieldBadge
import com.example.ui.components.QuestionTypeBadge
import com.example.ui.components.SubjectBadge
import com.example.ui.theme.LocalSubjectColors
import com.example.util.PdfPrintHelper

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun NoteDetailScreen(
    uiState: NoteDetailUiState,
    completedIds: Set<String>,
    onBack: () -> Unit,
    onToggleCompleted: (String) -> Unit,
    onToggleRevisionBook: (GeneratedExamNote) -> Unit,
    onRegenerate: (GeneratedExamNote?) -> Unit = {}
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val isDark = LocalSubjectColors.current.isDark

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (uiState) {
                            is NoteDetailUiState.Success -> uiState.note.subject.shortName + " Notes"
                            is NoteDetailUiState.Loading -> "Preparing Notes..."
                            else -> "Exam Notes"
                        },
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("note_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    if (uiState is NoteDetailUiState.Success) {
                        IconButton(
                            onClick = { onRegenerate(uiState.note) },
                            modifier = Modifier.testTag("regenerate_note_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Refresh,
                                contentDescription = "Regenerate answer note"
                            )
                        }
                        IconButton(
                            onClick = { PdfPrintHelper.printSingleNote(context, uiState.note) },
                            modifier = Modifier.testTag("print_note_pdf_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Print,
                                contentDescription = stringResource(R.string.btn_print_pdf)
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        when (uiState) {
            is NoteDetailUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator()
                        Text(
                            text = uiState.title,
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = "Building simple exam notes, colorful flowchart & labeled diagram...",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            is NoteDetailUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = uiState.message,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            FilledTonalButton(onClick = onBack) { Text("Go Back") }
                            Button(onClick = { onRegenerate(null) }) { Text("Try Again") }
                        }
                    }
                }
            }

            is NoteDetailUiState.Success -> {
                val note = uiState.note
                val isCompleted = note.questionId in completedIds
                val curriculumItem = remember(note.questionId) {
                    TimesMedicoCurriculum.findById(note.questionId)
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    if (note.isSamplePlaceholder) {
                        item {
                            FirebaseSampleNoticeBanner()
                        }
                    }

                    // Title + Badges + Estimated Study Time + Save/Done/Print Actions
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                SubjectBadge(subject = note.subject)
                                QuestionTypeBadge(typeLabel = note.questionTypeLabel)
                                curriculumItem?.let { item ->
                                    EstimatedTimeBadge(minutes = item.estimatedMinutes)
                                    if (item.isHighYield) {
                                        HighYieldBadge()
                                    }
                                }
                            }
                            Text(
                                text = note.title,
                                style = MaterialTheme.typography.headlineSmall
                            )

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { onToggleRevisionBook(note) },
                                    modifier = Modifier.testTag("save_revision_button")
                                ) {
                                    Icon(
                                        imageVector = if (note.isInRevisionBook) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        if (note.isInRevisionBook) stringResource(R.string.btn_saved_revision)
                                        else stringResource(R.string.btn_save_revision)
                                    )
                                }

                                if (!note.isCustomQuestion) {
                                    FilledTonalButton(
                                        onClick = { onToggleCompleted(note.questionId) },
                                        modifier = Modifier.testTag("note_mark_done_button")
                                    ) {
                                        Icon(
                                            imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircleOutline,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Text(if (isCompleted) "Completed" else "Mark Done")
                                    }
                                }

                                FilledTonalButton(
                                    onClick = { PdfPrintHelper.printSingleNote(context, note) }
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Print,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(stringResource(R.string.btn_print_pdf))
                                }
                            }
                        }
                    }

                    // 1. Simple Explanation First
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Outlined.Lightbulb,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = "Simple Explanation",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                                Text(
                                    text = note.simpleExplanation,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }

                    // 2. Colorful Visual Labeled Diagram & Indications Key
                    item {
                        ColorfulMedicalDiagramCard(
                            spec = note.visualDiagram,
                            fallbackGuide = note.diagramGuide,
                            isDark = isDark
                        )
                    }

                    // 3. Colorful Step-by-Step Flowchart
                    item {
                        ColorfulFlowchartCard(
                            title = note.flowchartTitle,
                            steps = note.flowchartSteps,
                            fallbackAscii = note.flowchartAscii,
                            isDark = isDark
                        )
                    }

                    // 4. Ready-to-Write Exam Headings & Bullets + Key Words to Underline
                    item {
                        ElevatedCard(
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Text(
                                    text = "Ready-to-Write Exam Headings",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )

                                note.examSections.forEachIndexed { idx, section ->
                                    if (idx > 0) {
                                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                    }
                                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text(
                                            text = section.heading,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold
                                        )
                                        section.bullets.forEach { bullet ->
                                            Row(modifier = Modifier.fillMaxWidth()) {
                                                Text(
                                                    text = "• ",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                                Text(
                                                    text = bullet,
                                                    style = MaterialTheme.typography.bodyMedium
                                                )
                                            }
                                        }
                                        if (section.keywordsToUnderline.isNotEmpty()) {
                                            Spacer(Modifier.height(2.dp))
                                            Text(
                                                text = "Key words to underline:",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.tertiary
                                            )
                                            FlowRow(
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                verticalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                section.keywordsToUnderline.forEach { kw ->
                                                    Surface(
                                                        shape = RoundedCornerShape(8.dp),
                                                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f)
                                                    ) {
                                                        Text(
                                                            text = kw,
                                                            style = MaterialTheme.typography.labelMedium,
                                                            textDecoration = TextDecoration.Underline,
                                                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // 5. Comparison Table (if available)
                    note.comparisonTable?.let { table ->
                        item {
                            ComparisonTableCard(table = table)
                        }
                    }

                    item { Spacer(Modifier.height(24.dp)) }
                }
            }

            NoteDetailUiState.Idle -> Unit
        }
    }
}

@Composable
private fun ComparisonTableCard(table: ComparisonTable) {
    OutlinedCard(
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.TableChart,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = table.title,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.outlineVariant,
                        RoundedCornerShape(10.dp)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
                        .padding(8.dp)
                ) {
                    table.headers.forEach { header ->
                        Text(
                            text = header,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 4.dp)
                        )
                    }
                }
                table.rows.forEach { row ->
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {
                        row.forEach { cell ->
                            Text(
                                text = cell,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(horizontal = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
