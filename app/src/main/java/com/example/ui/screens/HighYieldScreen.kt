package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.domain.model.Subject
import com.example.ui.MainDashboardState
import com.example.ui.components.EstimatedTimeBadge
import com.example.ui.components.HighYieldBadge
import com.example.ui.components.QuestionTypeBadge
import com.example.ui.components.SubjectBadge

private enum class HighYieldStatusFilter(val label: String) {
    ALL("All Must-Know"),
    TO_STUDY("To Study"),
    DONE("Done")
}

@Composable
fun HighYieldScreen(
    state: MainDashboardState,
    onToggleQuestionCompleted: (String) -> Unit,
    onOpenQuestion: (QuestionItem) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSubject by remember { mutableStateOf<Subject?>(null) }
    var statusFilter by remember { mutableStateOf(HighYieldStatusFilter.ALL) }

    val allHighYield = remember {
        TimesMedicoCurriculum.allQuestions.filter { it.isHighYield }
    }

    val filtered = remember(allHighYield, selectedSubject, statusFilter, state.completedIds) {
        allHighYield.filter { q ->
            val subjectMatch = selectedSubject == null || q.subject == selectedSubject
            val isDone = q.id in state.completedIds
            val statusMatch = when (statusFilter) {
                HighYieldStatusFilter.ALL -> true
                HighYieldStatusFilter.TO_STUDY -> !isDone
                HighYieldStatusFilter.DONE -> isDone
            }
            subjectMatch && statusMatch
        }
    }

    val doneCount = allHighYield.count { it.id in state.completedIds }
    val remainingMinutes = allHighYield
        .filter { it.id !in state.completedIds }
        .sumOf { it.estimatedMinutes }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header Summary Card
        item {
            ElevatedCard(
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = "High-yield questions",
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Most Important High-Yield List",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = "Top Times Medico 5-star must-know questions for rapid exam focus. Check them off as you study, or tap any item for notes & diagrams.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "$doneCount / ${allHighYield.size} mastered",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "~${remainingMinutes / 60}h ${remainingMinutes % 60}m left",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    LinearProgressIndicator(
                        progress = {
                            if (allHighYield.isEmpty()) 0f
                            else doneCount.toFloat() / allHighYield.size.toFloat()
                        },
                        color = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )
                }
            }
        }

        // Subject Filter Row
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedSubject == null,
                        onClick = { selectedSubject = null },
                        label = { Text("All (${allHighYield.size})") },
                        modifier = Modifier.testTag("hy_filter_all")
                    )
                }
                items(Subject.entries) { subj ->
                    val count = allHighYield.count { it.subject == subj }
                    FilterChip(
                        selected = selectedSubject == subj,
                        onClick = { selectedSubject = subj },
                        label = { Text("${subj.shortName} ($count)") },
                        modifier = Modifier.testTag("hy_filter_${subj.code}")
                    )
                }
            }
        }

        // Status Filter Row
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(HighYieldStatusFilter.entries) { filter ->
                    FilterChip(
                        selected = statusFilter == filter,
                        onClick = { statusFilter = filter },
                        label = { Text(filter.label) },
                        modifier = Modifier.testTag("hy_status_${filter.name.lowercase()}")
                    )
                }
            }
        }

        if (filtered.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "No high-yield questions match this filter.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        } else {
            items(filtered, key = { it.id }) { question ->
                val isDone = question.id in state.completedIds
                val inRevision = question.id in state.revisionQuestionIds
                HighYieldQuestionCard(
                    question = question,
                    isDone = isDone,
                    inRevisionBook = inRevision,
                    onToggleDone = { onToggleQuestionCompleted(question.id) },
                    onClick = { onOpenQuestion(question) }
                )
            }
        }
    }
}

@Composable
private fun HighYieldQuestionCard(
    question: QuestionItem,
    isDone: Boolean,
    inRevisionBook: Boolean,
    onToggleDone: () -> Unit,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if (isDone) 0.25f else 0.55f),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("hy_card_${question.id}")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onToggleDone,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("hy_check_${question.id}")
            ) {
                Icon(
                    imageVector = if (isDone) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircleOutline,
                    contentDescription = if (isDone) "Completed" else "Mark completed",
                    tint = if (isDone) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SubjectBadge(subject = question.subject)
                    QuestionTypeBadge(typeLabel = question.type.badge)
                    EstimatedTimeBadge(minutes = question.estimatedMinutes)
                    HighYieldBadge()
                    if (inRevisionBook) {
                        Icon(
                            imageVector = Icons.Filled.Bookmark,
                            contentDescription = "Saved in Revision Book",
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
                Spacer(Modifier.height(5.dp))
                Text(
                    text = question.title,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    textDecoration = if (isDone) TextDecoration.LineThrough else TextDecoration.None,
                    color = if (isDone) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = question.chapter,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
