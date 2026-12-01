package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.EventBusy
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Slider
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.curriculum.ScheduleData
import com.example.domain.model.Batch
import com.example.domain.model.PlannedDay
import com.example.domain.model.QuestionItem
import com.example.ui.MainDashboardState
import com.example.ui.components.EstimatedTimeBadge
import com.example.ui.components.HighYieldBadge
import com.example.ui.components.QuestionTypeBadge
import com.example.ui.components.SubjectBadge
import com.example.ui.theme.LocalSubjectColors
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlanScreen(
    state: MainDashboardState,
    onSelectBatch: (Batch) -> Unit,
    onSetDailyHours: (Int) -> Unit,
    onMakeMyPlan: () -> Unit,
    onMissedToday: () -> Unit,
    onAdjustTodayHours: (Float) -> Unit,
    onToggleQuestionCompleted: (String) -> Unit,
    onOpenQuestion: (QuestionItem) -> Unit,
    onOpenProfile: () -> Unit,
    onOpenExtraQuestion: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalQuestions = state.subjectProgress.sumOf { it.totalCount }
    val totalCompleted = state.subjectProgress.sumOf { it.completedCount }
    var showAllDays by remember { mutableStateOf(false) }

    val todayPlan = state.plannedDays.firstOrNull { it.date == state.today }
    val upcomingDays = state.plannedDays.filter { it.date > state.today }
    val visibleUpcoming = if (showAllDays) upcomingDays else upcomingDays.take(5)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Welcoming Student Banner + Overall Progress
        item {
            ElevatedCard(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(126.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_study_banner),
                            contentDescription = "Calm medical study desk illustration",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        ) {
                            val greetingTitle = if (state.prefs.studentName.isNotBlank()) {
                                "Hi, ${state.prefs.studentName}"
                            } else {
                                "1st Internal Assessment Prep"
                            }
                            Text(
                                text = greetingTitle,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Today: ${state.today.dayOfWeekShort()}, ${state.today.formatShort()} • Theory starts 28 Dec",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "$totalCompleted of $totalQuestions topics finished",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "${formatHours(state.totalStudyHoursLogged)}h studied",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        LinearProgressIndicator(
                            progress = {
                                if (totalQuestions == 0) 0f
                                else totalCompleted.toFloat() / totalQuestions.toFloat()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                        )
                    }
                }
            }
        }

        // 2. Public Student Profile Summary + Extra Question Quick Action
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedCard(
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1.35f)
                        .clickable(onClick = onOpenProfile)
                        .testTag("plan_profile_card")
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Person,
                                contentDescription = "Student profile",
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = state.prefs.studentName.ifBlank { "Set Student Profile" },
                                style = MaterialTheme.typography.labelLarge,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            val subline = buildString {
                                append(state.prefs.mbbsYear)
                                if (state.prefs.collegeName.isNotBlank()) {
                                    append(" • ")
                                    append(state.prefs.collegeName)
                                }
                                if (state.prefs.rollNumber.isNotBlank()) {
                                    append(" • #")
                                    append(state.prefs.rollNumber)
                                }
                            }
                            Text(
                                text = subline,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = "Edit profile",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                OutlinedCard(
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(0.95f)
                        .clickable(onClick = onOpenExtraQuestion)
                        .testTag("plan_extra_question_card")
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.EditNote,
                            contentDescription = "Paste Extra Question",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Extra Q",
                                style = MaterialTheme.typography.labelLarge
                            )
                            Text(
                                text = "Paste & solve",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // 3. Theory Exam Dates + Practical Batch Selector
        item {
            OutlinedCard(
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.CalendarMonth,
                            contentDescription = "Exam schedule",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Theory & Practical Schedule",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    // Theory dates grid
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        ScheduleData.theoryExams.forEach { subject ->
                            val color = LocalSubjectColors.current.forSubject(subject)
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = subject.fullName,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = color
                                        )
                                        subject.syllabusNote?.let { note ->
                                            Text(
                                                text = note,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(
                                            text = subject.examDate.formatShort(),
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                        Text(
                                            text = subject.examTime,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    // Practical Batch Picker
                    Text(
                        text = "Select Your Practical Batch",
                        style = MaterialTheme.typography.titleSmall
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Batch.entries.forEach { batch ->
                            FilterChip(
                                selected = state.prefs.selectedBatch == batch,
                                onClick = { onSelectBatch(batch) },
                                label = { Text("Batch ${batch.letter}") },
                                modifier = Modifier.testTag("batch_chip_${batch.letter}")
                            )
                        }
                    }

                    // Exact practical dates for chosen batch
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        state.practicalSlots.forEach { slot ->
                            val color = LocalSubjectColors.current.forSubject(slot.subject)
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = color.copy(alpha = 0.12f)
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                ) {
                                    Text(
                                        text = slot.subject.shortName,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = color,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${slot.date.formatShort()} (${slot.date.formatDdMm()})",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 4. Study Hours Input + Make My Plan + I Missed Today
        item {
            ElevatedCard(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.Schedule,
                                contentDescription = "Daily study hours",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Daily Study Hours",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = "${state.prefs.dailyStudyHours} hrs/day",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        IconButton(
                            onClick = { onSetDailyHours((state.prefs.dailyStudyHours - 1).coerceAtLeast(2)) },
                            enabled = state.prefs.dailyStudyHours > 2,
                            modifier = Modifier.testTag("decrease_hours_button")
                        ) {
                            Icon(Icons.Filled.Remove, contentDescription = "Decrease daily study hours")
                        }
                        Slider(
                            value = state.prefs.dailyStudyHours.toFloat(),
                            onValueChange = { onSetDailyHours(it.roundToInt().coerceIn(2, 12)) },
                            valueRange = 2f..12f,
                            steps = 9,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("hours_slider")
                        )
                        IconButton(
                            onClick = { onSetDailyHours((state.prefs.dailyStudyHours + 1).coerceAtMost(12)) },
                            enabled = state.prefs.dailyStudyHours < 12,
                            modifier = Modifier.testTag("increase_hours_button")
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = "Increase daily study hours")
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onMakeMyPlan,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("make_my_plan_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.EventAvailable,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("Make My Plan")
                        }
                        FilledTonalButton(
                            onClick = onMissedToday,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("missed_today_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.EventBusy,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("I Missed Today")
                        }
                    }

                    if (state.prefs.lastPlanNotice.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = state.prefs.lastPlanNotice,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }

        // 5. Today's Study Log & Topics
        item {
            TodayStudySection(
                todayPlan = todayPlan,
                hoursLoggedToday = state.todayStudyHoursLogged,
                targetHours = state.prefs.dailyStudyHours,
                onAdjustHours = onAdjustTodayHours,
                onToggleQuestionCompleted = onToggleQuestionCompleted,
                onOpenQuestion = onOpenQuestion
            )
        }

        // 6. Upcoming Days Timeline
        if (upcomingDays.isNotEmpty()) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Upcoming Study Days",
                        style = MaterialTheme.typography.titleMedium
                    )
                    if (upcomingDays.size > 5) {
                        FilledTonalButton(
                            onClick = { showAllDays = !showAllDays },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(if (showAllDays) "Show Less" else "All ${upcomingDays.size} Days")
                        }
                    }
                }
            }

            items(visibleUpcoming, key = { it.date.toIso() }) { day ->
                UpcomingDayCard(
                    day = day,
                    onToggleQuestionCompleted = onToggleQuestionCompleted,
                    onOpenQuestion = onOpenQuestion
                )
            }
        }
    }
}

@Composable
private fun TodayStudySection(
    todayPlan: PlannedDay?,
    hoursLoggedToday: Float,
    targetHours: Int,
    onAdjustHours: (Float) -> Unit,
    onToggleQuestionCompleted: (String) -> Unit,
    onOpenQuestion: (QuestionItem) -> Unit
) {
    ElevatedCard(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Today's Study",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "${formatHours(hoursLoggedToday)}h logged of ${targetHours}h goal",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    FilledTonalButton(
                        onClick = { onAdjustHours(-0.5f) },
                        enabled = hoursLoggedToday > 0f,
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("log_hours_minus_button")
                    ) {
                        Text("-0.5h")
                    }
                    Spacer(Modifier.width(6.dp))
                    Button(
                        onClick = { onAdjustHours(0.5f) },
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("log_hours_plus_button")
                    ) {
                        Text("+0.5h")
                    }
                }
            }

            val tasks = todayPlan?.tasks.orEmpty()
            if (tasks.isEmpty()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = "Tap 'Make My Plan' above to fill today's study list, or open any topic from Questions.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                Text(
                    text = "${todayPlan?.completedCount ?: 0}/${tasks.size} topics done • ~${(todayPlan?.totalPlannedMinutes ?: 0) / 60}h ${(todayPlan?.totalPlannedMinutes ?: 0) % 60}m planned",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    tasks.forEach { task ->
                        PlannedTaskRow(
                            question = task.question,
                            isCompleted = task.isCompleted,
                            onToggle = { onToggleQuestionCompleted(task.question.id) },
                            onOpen = { onOpenQuestion(task.question) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun UpcomingDayCard(
    day: PlannedDay,
    onToggleQuestionCompleted: (String) -> Unit,
    onOpenQuestion: (QuestionItem) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    OutlinedCard(
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { if (day.tasks.isNotEmpty()) expanded = !expanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${day.date.dayOfWeekShort()}, ${day.date.formatShort()}",
                            style = MaterialTheme.typography.titleSmall
                        )
                        day.theoryExam?.let { exam ->
                            SubjectBadge(subject = exam)
                            Text(
                                text = "Theory Exam",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        day.practicalExam?.let { prac ->
                            SubjectBadge(subject = prac.subject)
                            Text(
                                text = "Practical",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    if (day.tasks.isNotEmpty()) {
                        Text(
                            text = "${day.completedCount}/${day.tasks.size} topics • ~${day.totalPlannedMinutes / 60}h ${day.totalPlannedMinutes % 60}m",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                if (day.tasks.isNotEmpty()) {
                    Icon(
                        imageVector = if (expanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                        contentDescription = if (expanded) "Collapse day" else "Expand day",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            AnimatedVisibility(visible = expanded && day.tasks.isNotEmpty()) {
                Column(
                    modifier = Modifier.padding(top = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    day.tasks.forEach { task ->
                        PlannedTaskRow(
                            question = task.question,
                            isCompleted = task.isCompleted,
                            onToggle = { onToggleQuestionCompleted(task.question.id) },
                            onOpen = { onOpenQuestion(task.question) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PlannedTaskRow(
    question: QuestionItem,
    isCompleted: Boolean,
    onToggle: () -> Unit,
    onOpen: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if (isCompleted) 0.25f else 0.48f),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpen)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onToggle,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircleOutline,
                    contentDescription = if (isCompleted) "Mark incomplete" else "Mark done",
                    tint = if (isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    SubjectBadge(subject = question.subject)
                    QuestionTypeBadge(typeLabel = question.type.badge)
                    EstimatedTimeBadge(minutes = question.estimatedMinutes)
                    if (question.isHighYield) {
                        HighYieldBadge()
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text = question.title,
                    style = MaterialTheme.typography.bodyMedium,
                    textDecoration = if (isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                    color = if (isCompleted) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

private fun formatHours(hours: Float): String {
    val rounded = (hours * 10f).roundToInt() / 10f
    return if (rounded % 1f == 0f) rounded.toInt().toString() else rounded.toString()
}
