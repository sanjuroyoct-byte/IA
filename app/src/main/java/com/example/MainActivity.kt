package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.ai.configureAppCheck
import com.example.ui.MainViewModel
import com.example.ui.NoteDetailUiState
import com.example.ui.components.ThemeToggleChipButton
import com.example.ui.screens.ExtraQuestionScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.HighYieldScreen
import com.example.ui.screens.NoteDetailScreen
import com.example.ui.screens.PlanScreen
import com.example.ui.screens.RevisionBookScreen
import com.example.ui.screens.StudentProfileDialog
import com.example.ui.screens.SubjectsScreen
import com.example.ui.theme.MedPrepTheme

private const val ROUTE_EXTRA_QUESTION = "extra"

private enum class AppDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    PLAN("plan", R.string.nav_plan, Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth),
    SUBJECTS("subjects", R.string.nav_subjects, Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    HIGH_YIELD("high_yield", R.string.nav_high_yield, Icons.Filled.Star, Icons.Outlined.StarOutline),
    FLASHCARDS("flashcards", R.string.nav_flashcards, Icons.Filled.Style, Icons.Outlined.Style),
    REVISION("revision", R.string.nav_revision, Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel()
            val dashboardState by viewModel.dashboardState.collectAsStateWithLifecycle()
            val noteDetailState by viewModel.noteDetailState.collectAsStateWithLifecycle()

            MedPrepTheme(themeMode = dashboardState.prefs.themeMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    if (noteDetailState !is NoteDetailUiState.Idle) {
                        NoteDetailScreen(
                            uiState = noteDetailState,
                            completedIds = dashboardState.completedIds,
                            onBack = viewModel::closeNoteDetail,
                            onToggleCompleted = viewModel::toggleQuestionCompleted,
                            onToggleRevisionBook = viewModel::toggleRevisionBookForNote,
                            onRegenerate = { note -> viewModel.regenerateCurrentOrRetry(note) }
                        )
                    } else {
                        MainAppShell(
                            viewModel = viewModel,
                            dashboardState = dashboardState
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainAppShell(
    viewModel: MainViewModel,
    dashboardState: com.example.ui.MainDashboardState
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: AppDestination.PLAN.route
    var showProfileDialog by remember { mutableStateOf(false) }

    val navigateToTab: (AppDestination) -> Unit = { dest ->
        navController.navigate(dest.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val openExtraQuestion: () -> Unit = {
        navController.navigate(ROUTE_EXTRA_QUESTION) {
            launchSingleTop = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp
        val isExtraRoute = currentRoute == ROUTE_EXTRA_QUESTION

        Scaffold(
            topBar = {
                TopAppBar(
                    navigationIcon = {
                        if (isExtraRoute) {
                            IconButton(
                                onClick = { navController.popBackStack() },
                                modifier = Modifier.testTag("extra_back_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back"
                                )
                            }
                        }
                    },
                    title = {
                        Text(
                            text = if (isExtraRoute) "Extra Question" else stringResource(R.string.app_name),
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    actions = {
                        if (!isExtraRoute) {
                            IconButton(
                                onClick = openExtraQuestion,
                                modifier = Modifier.testTag("topbar_extra_question_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.EditNote,
                                    contentDescription = "Paste Any Extra Question"
                                )
                            }
                        }
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.padding(end = 2.dp)
                        ) {
                            Text(
                                text = "Batch ${dashboardState.prefs.selectedBatch.letter}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        IconButton(
                            onClick = { showProfileDialog = true },
                            modifier = Modifier.testTag("topbar_profile_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Person,
                                contentDescription = "Student Profile Details"
                            )
                        }
                        ThemeToggleChipButton(
                            themeMode = dashboardState.prefs.themeMode,
                            onCycleTheme = viewModel::cycleThemeMode
                        )
                    }
                )
            },
            bottomBar = {
                if (!useNavRail && !isExtraRoute) {
                    NavigationBar(windowInsets = WindowInsets.navigationBars) {
                        AppDestination.entries.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(dest) },
                                icon = {
                                    NavItemIcon(
                                        dest = dest,
                                        selected = selected,
                                        revisionCount = dashboardState.revisionBookNotes.size
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                modifier = Modifier.testTag("nav_${dest.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail && !isExtraRoute) {
                    NavigationRail {
                        AppDestination.entries.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(dest) },
                                icon = {
                                    NavItemIcon(
                                        dest = dest,
                                        selected = selected,
                                        revisionCount = dashboardState.revisionBookNotes.size
                                    )
                                },
                                label = { Text(stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag("nav_${dest.route}")
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = AppDestination.PLAN.route,
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 760.dp)
                    ) {
                        composable(AppDestination.PLAN.route) {
                            PlanScreen(
                                state = dashboardState,
                                onSelectBatch = viewModel::selectBatch,
                                onSetDailyHours = viewModel::setDailyHours,
                                onMakeMyPlan = viewModel::makeMyPlan,
                                onMissedToday = viewModel::missedToday,
                                onAdjustTodayHours = viewModel::adjustTodayStudyHours,
                                onToggleQuestionCompleted = viewModel::toggleQuestionCompleted,
                                onOpenQuestion = viewModel::openQuestionNote,
                                onOpenProfile = { showProfileDialog = true },
                                onOpenExtraQuestion = openExtraQuestion
                            )
                        }
                        composable(AppDestination.SUBJECTS.route) {
                            SubjectsScreen(
                                state = dashboardState,
                                onToggleQuestionCompleted = viewModel::toggleQuestionCompleted,
                                onOpenQuestion = viewModel::openQuestionNote,
                                onOpenExtraQuestion = openExtraQuestion
                            )
                        }
                        composable(AppDestination.HIGH_YIELD.route) {
                            HighYieldScreen(
                                state = dashboardState,
                                onToggleQuestionCompleted = viewModel::toggleQuestionCompleted,
                                onOpenQuestion = viewModel::openQuestionNote
                            )
                        }
                        composable(AppDestination.FLASHCARDS.route) {
                            FlashcardsScreen()
                        }
                        composable(AppDestination.REVISION.route) {
                            RevisionBookScreen(
                                notes = dashboardState.revisionBookNotes,
                                batch = dashboardState.prefs.selectedBatch,
                                onOpenNote = viewModel::openSavedNote,
                                onToggleRevisionBook = viewModel::toggleRevisionBookForNote
                            )
                        }
                        composable(ROUTE_EXTRA_QUESTION) {
                            ExtraQuestionScreen(
                                customNotes = dashboardState.customNotes,
                                onGenerateCustomNote = viewModel::generateExtraQuestionNote,
                                onOpenNote = viewModel::openSavedNote
                            )
                        }
                    }
                }
            }
        }
    }

    if (showProfileDialog) {
        StudentProfileDialog(
            prefs = dashboardState.prefs,
            onDismiss = { showProfileDialog = false },
            onSaveProfile = viewModel::saveStudentProfile,
            onResetProgress = viewModel::resetProgress
        )
    }
}

@Composable
private fun NavItemIcon(
    dest: AppDestination,
    selected: Boolean,
    revisionCount: Int
) {
    val icon = if (selected) dest.selectedIcon else dest.unselectedIcon
    val label = stringResource(dest.labelRes)
    if (dest == AppDestination.REVISION && revisionCount > 0) {
        BadgedBox(
            badge = {
                Badge { Text(revisionCount.toString()) }
            }
        ) {
            Icon(imageVector = icon, contentDescription = label)
        }
    } else {
        Icon(imageVector = icon, contentDescription = label)
    }
}
