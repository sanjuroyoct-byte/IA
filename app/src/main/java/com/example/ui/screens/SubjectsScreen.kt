package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.TimesMedicoCurriculum
import com.example.domain.model.QuestionItem
import com.example.domain.model.QuestionType
import com.example.domain.model.Subject
import com.example.ui.MainDashboardState
import com.example.ui.components.EstimatedTimeBadge
import com.example.ui.components.HighYieldBadge
import com.example.ui.components.QuestionTypeBadge
import com.example.ui.theme.LocalSubjectColors

private enum class QuestionFilter(val label: String) {
    ALL("All"),
    LAQ("LAQ"),
    SAQ("SAQ"),
    PRAC("Practicals"),
    PENDING("To Study"),
    DONE("Done")
}

@Composable
fun SubjectsScreen(
    state: MainDashboardState,
    onToggleQuestionCompleted: (String) -> Unit,
    onOpenQuestion: (QuestionItem) -> Unit,
    onOpenExtraQuestion: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSubject by remember { mutableStateOf(Subject.CM) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(QuestionFilter.ALL) }
    val expandedChapters = remember { mutableStateMapOf<String, Boolean>() }

    val subjectQuestions = remember(selectedSubject) {
        TimesMedicoCurriculum.questionsFor(selectedSubject)
    }

    val filteredQuestions = remember(subjectQuestions, searchQuery, selectedFilter, state.completedIds) {
        subjectQuestions.filter { q ->
            val matchesQuery = searchQuery.isBlank() ||
                q.title.contains(searchQuery, ignoreCase = true) ||
                q.chapter.contains(searchQuery, ignoreCase = true)
            val isDone = q.id in state.completedIds
            val matchesFilter = when (selectedFilter) {
                QuestionFilter.ALL -> true
                QuestionFilter.LAQ -> q.type == QuestionType.LAQ
                QuestionFilter.SAQ -> q.type == QuestionType.SAQ
                QuestionFilter.PRAC -> q.type == QuestionType.PRAC
                QuestionFilter.PENDING -> !isDone
                QuestionFilter.DONE -> isDone
            }
            matchesQuery && matchesFilter
        }
    }

    val chapters = remember(filteredQuestions) {
        filteredQuestions.groupBy { it.chapter }
    }

    val subjectStats = state.subjectProgress.firstOrNull { it.subject == selectedSubject }
    val subjectColor = LocalSubjectColors.current.forSubject(selectedSubject)
    val remainingMins = remember(subjectQuestions, state.completedIds) {
        subjectQuestions.filter { it.id !in state.completedIds }.sumOf { it.estimatedMinutes }
    }

    Column(modifier = modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = Subject.entries.indexOf(selectedSubject)) {
            Subject.entries.forEach { subject ->
                Tab(
                    selected = selectedSubject == subject,
                    onClick = { selectedSubject = subject },
                    text = {
                        Text(
                            text = subject.shortName,
                            maxLines = 1,
                            style = MaterialTheme.typography.labelLarge
                        )
                    },
                    modifier = Modifier.testTag("subject_tab_${subject.code}")
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Subject Header & Calm Progress
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = subjectColor.copy(alpha = 0.10f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = selectedSubject.fullName,
                                style = MaterialTheme.typography.titleMedium,
                                color = subjectColor
                            )
                            Text(
                                text = "Exam: ${selectedSubject.examDate.formatShort()}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        selectedSubject.syllabusNote?.let { note ->
                            Text(
                                text = note,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        val done = subjectStats?.completedCount ?: 0
                        val total = subjectStats?.totalCount ?: subjectQuestions.size
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "$done of $total questions completed",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "~${remainingMins / 60}h ${remainingMins % 60}m left",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        LinearProgressIndicator(
                            progress = { if (total == 0) 0f else done.toFloat() / total.toFloat() },
                            color = subjectColor,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                        )
                    }
                }
            }

            // Paste Any Extra Question Quick Shortcut
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onOpenExtraQuestion)
                        .testTag("subjects_open_extra_question")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.EditNote,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Paste Any Extra Question",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "Get instant exam notes, colorful diagram & flowchart",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open Extra Question",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Search box
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search ${selectedSubject.shortName} topics...") },
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = "Search") },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Outlined.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("question_search_input")
                )
            }

            // Filter Chips
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(QuestionFilter.entries) { filter ->
                        if (filter != QuestionFilter.PRAC || selectedSubject == Subject.FMT) {
                            FilterChip(
                                selected = selectedFilter == filter,
                                onClick = { selectedFilter = filter },
                                label = { Text(filter.label) }
                            )
                        }
                    }
                }
            }

            if (chapters.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "No matching questions in ${selectedSubject.shortName}.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                chapters.forEach { (chapterName, itemsInChapter) ->
                    val chapterKey = "${selectedSubject.code}_$chapterName"
                    val isExpanded = expandedChapters[chapterKey] ?: true
                    val doneInChapter = itemsInChapter.count { it.id in state.completedIds }

                    item(key = chapterKey) {
                        ElevatedCard(
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { expandedChapters[chapterKey] = !isExpanded }
                                        .padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = chapterName,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Text(
                                            text = "$doneInChapter / ${itemsInChapter.size} completed",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Icon(
                                        imageVector = if (isExpanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                                        contentDescription = if (isExpanded) "Collapse chapter" else "Expand chapter"
                                    )
                                }

                                AnimatedVisibility(visible = isExpanded) {
                                    Column(
                                        modifier = Modifier.padding(top = 8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        itemsInChapter.forEach { question ->
                                            val isDone = question.id in state.completedIds
                                            val inRevisionBook = question.id in state.revisionQuestionIds
                                            QuestionRowCard(
                                                question = question,
                                                isDone = isDone,
                                                inRevisionBook = inRevisionBook,
                                                onToggleDone = { onToggleQuestionCompleted(question.id) },
                                                onClick = { onOpenQuestion(question) }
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
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun QuestionRowCard(
    question: QuestionItem,
    isDone: Boolean,
    inRevisionBook: Boolean,
    onToggleDone: () -> Unit,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if (isDone) 0.25f else 0.5f),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("question_card_${question.id}")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onToggleDone,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("question_check_${question.id}")
            ) {
                Icon(
                    imageVector = if (isDone) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircleOutline,
                    contentDescription = if (isDone) "Completed" else "Mark completed",
                    tint = if (isDone) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    QuestionTypeBadge(typeLabel = question.type.badge)
                    EstimatedTimeBadge(minutes = question.estimatedMinutes)
                    if (question.isHighYield) {
                        HighYieldBadge()
                    }
                    if (inRevisionBook) {
                        Icon(
                            imageVector = Icons.Filled.Bookmark,
                            contentDescription = "Saved in Revision Book",
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text = question.title,
                    style = MaterialTheme.typography.bodyMedium,
                    textDecoration = if (isDone) TextDecoration.LineThrough else TextDecoration.None,
                    color = if (isDone) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
