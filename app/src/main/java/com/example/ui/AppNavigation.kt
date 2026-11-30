package com.example.ui

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.AiChatAssistantScreen
import com.example.ui.screens.AiPredictionsScreen
import com.example.ui.screens.DailyLifeCoachScreen
import com.example.ui.screens.FitnessCenterScreen
import com.example.ui.screens.HealthIntelligenceScreen
import com.example.ui.screens.InsightsHubScreen
import com.example.ui.screens.LoginSignupScreen
import com.example.ui.screens.MainDashboardScreen
import com.example.ui.screens.MentalWellnessScreen
import com.example.ui.screens.NutritionCenterScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.PersonalityAnalysisScreen
import com.example.ui.screens.ProfileAndSettingsScreen
import com.example.ui.screens.ProgressAndReportsScreen
import com.example.ui.screens.SleepIntelligenceScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.AiThemeColors
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.PersonalAiTheme
import com.example.ui.theme.VioletPrimary
import kotlinx.coroutines.delay

object AppRoutes {
    const val HOME = "home"
    const val INSIGHTS = "insights"
    const val AI_CHAT = "ai_chat"
    const val PROGRESS = "progress"
    const val PROFILE = "profile"

    const val PERSONALITY_ANALYSIS = "personality_analysis"
    const val HEALTH_INTELLIGENCE = "health_intelligence"
    const val FITNESS_CENTER = "fitness_center"
    const val NUTRITION_CENTER = "nutrition_center"
    const val SLEEP_INTELLIGENCE = "sleep_intelligence"
    const val MENTAL_WELLNESS = "mental_wellness"
    const val DAILY_COACH = "daily_coach"
    const val AI_PREDICTIONS = "ai_predictions"
}

private data class BottomNavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val bottomTabs = listOf(
    BottomNavTab(AppRoutes.HOME, "Home", Icons.Rounded.Home, Icons.Outlined.Home),
    BottomNavTab(AppRoutes.INSIGHTS, "Insights", Icons.Rounded.Insights, Icons.Outlined.Insights),
    BottomNavTab(AppRoutes.AI_CHAT, "AI Coach", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome),
    BottomNavTab(AppRoutes.PROGRESS, "Progress", Icons.Rounded.BarChart, Icons.Outlined.BarChart),
    BottomNavTab(AppRoutes.PROFILE, "Profile", Icons.Rounded.Person, Icons.Outlined.Person)
)

@Composable
fun PersonalAiApp(
    viewModel: PersonalAiViewModel = viewModel()
) {
    var showSplash by remember { mutableStateOf(true) }
    var showLoginOverlay by remember { mutableStateOf(false) }
    var showOnboardingOverlay by remember { mutableStateOf(false) }
    var canGoBackFromLogin by remember { mutableStateOf(false) }
    var signedInName by remember { mutableStateOf("Alex Rivera") }
    var signedInEmail by remember { mutableStateOf("alex.rivera@personalai.app") }

    LaunchedEffect(Unit) {
        delay(850L)
        showSplash = false
    }

    val profileState by viewModel.userProfileState.collectAsStateWithLifecycle()
    val tasksState by viewModel.tasksState.collectAsStateWithLifecycle()
    val moodLogsState by viewModel.moodLogsState.collectAsStateWithLifecycle()
    val activityLogsState by viewModel.activityLogsState.collectAsStateWithLifecycle()
    val chatMessagesState by viewModel.chatMessagesState.collectAsStateWithLifecycle()

    val streamingReply by viewModel.streamingReply.collectAsStateWithLifecycle()
    val isChatBusy by viewModel.isChatBusy.collectAsStateWithLifecycle()
    val isDayGenerating by viewModel.isDayGenerating.collectAsStateWithLifecycle()
    val actionMessage by viewModel.actionMessage.collectAsStateWithLifecycle()

    val mealAiState by viewModel.mealAiState.collectAsStateWithLifecycle()
    val sleepAiState by viewModel.sleepAiState.collectAsStateWithLifecycle()
    val wellnessAiState by viewModel.wellnessAiState.collectAsStateWithLifecycle()
    val predictionAiState by viewModel.predictionAiState.collectAsStateWithLifecycle()
    val reportAiState by viewModel.reportAiState.collectAsStateWithLifecycle()
    val reminders by viewModel.reminders.collectAsStateWithLifecycle()

    val profile = (profileState as? UiState.Success)?.data
    val darkTheme = profile?.darkModeEnabled ?: false

    PersonalAiTheme(darkTheme = darkTheme) {
        val aiColors = AiThemeColors

        if (showSplash) {
            SplashScreen()
            return@PersonalAiTheme
        }

        if (showLoginOverlay) {
            LoginSignupScreen(
                onBack = if (canGoBackFromLogin) {
                    { showLoginOverlay = false }
                } else null,
                onAuthSuccess = { name, email ->
                    signedInName = name
                    signedInEmail = email
                    profile?.let { current ->
                        viewModel.saveProfile(current.copy(displayName = name, email = email))
                    }
                    showLoginOverlay = false
                    canGoBackFromLogin = false
                }
            )
            return@PersonalAiTheme
        }

        if (showOnboardingOverlay) {
            OnboardingScreen(
                initialName = profile?.displayName ?: signedInName,
                initialEmail = profile?.email ?: signedInEmail,
                userId = "local_user",
                onBack = { showOnboardingOverlay = false },
                onFinishOnboarding = { completedProfile ->
                    viewModel.saveProfile(completedProfile.copy(darkModeEnabled = darkTheme))
                    showOnboardingOverlay = false
                }
            )
            return@PersonalAiTheme
        }

        val tasks = (tasksState as? UiState.Success)?.data.orEmpty()
        val moods = (moodLogsState as? UiState.Success)?.data.orEmpty()
        val activities = (activityLogsState as? UiState.Success)?.data.orEmpty()
        val chatMessages = (chatMessagesState as? UiState.Success)?.data.orEmpty()

        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        val snackbarHostState = remember { SnackbarHostState() }

        LaunchedEffect(actionMessage) {
            actionMessage?.let { msg ->
                snackbarHostState.showSnackbar(msg)
                viewModel.clearActionMessage()
            }
        }

        val topLevelRoutes = bottomTabs.map { it.route }.toSet()
        val showNavChrome = currentRoute in topLevelRoutes

        fun navigateTo(route: String) {
            if (route in topLevelRoutes) {
                navController.navigate(route) {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            } else {
                navController.navigate(route) {
                    launchSingleTop = true
                }
            }
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 840.dp
            Scaffold(
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (showNavChrome && !useNavRail) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(
                                    elevation = 16.dp,
                                    ambientColor = aiColors.shadowTint.copy(alpha = 0.2f),
                                    spotColor = aiColors.shadowTint.copy(alpha = 0.25f)
                                )
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.2.dp)
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(
                                                aiColors.accentBlue.copy(alpha = 0.22f),
                                                aiColors.accentCyan.copy(alpha = 0.55f),
                                                aiColors.accentViolet.copy(alpha = 0.22f)
                                            )
                                        )
                                    )
                            )
                            NavigationBar(
                                containerColor = aiColors.navDockColor,
                                contentColor = MaterialTheme.colorScheme.onSurface,
                                tonalElevation = 0.dp
                            ) {
                                bottomTabs.forEach { tab ->
                                    val selected = currentRoute == tab.route
                                    val isCoachTab = tab.route == AppRoutes.AI_CHAT
                                    val orbScale by animateFloatAsState(
                                        targetValue = if (selected) 1.12f else 1f,
                                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                                        label = "navOrbScale"
                                    )
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { navigateTo(tab.route) },
                                        icon = {
                                            if (isCoachTab) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(38.dp)
                                                        .graphicsLayer {
                                                            scaleX = orbScale
                                                            scaleY = orbScale
                                                        }
                                                        .shadow(
                                                            elevation = if (selected) 10.dp else 4.dp,
                                                            shape = CircleShape,
                                                            spotColor = ElectricBlue.copy(alpha = 0.45f)
                                                        )
                                                        .clip(CircleShape)
                                                        .background(
                                                            Brush.linearGradient(
                                                                listOf(
                                                                    ElectricBlue.copy(alpha = if (selected) 1f else 0.85f),
                                                                    VioletPrimary.copy(alpha = if (selected) 1f else 0.85f)
                                                                )
                                                            )
                                                        )
                                                        .border(
                                                            1.2.dp,
                                                            Color.White.copy(alpha = 0.7f),
                                                            CircleShape
                                                        ),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Rounded.AutoAwesome,
                                                        contentDescription = tab.label,
                                                        tint = Color.White,
                                                        modifier = Modifier.size(20.dp)
                                                    )
                                                }
                                            } else {
                                                Icon(
                                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                    contentDescription = tab.label
                                                )
                                            }
                                        },
                                        label = {
                                            Text(
                                                tab.label,
                                                style = MaterialTheme.typography.labelSmall
                                            )
                                        },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = aiColors.accentBlue,
                                            selectedTextColor = aiColors.accentBlue,
                                            indicatorColor = if (isCoachTab) Color.Transparent else aiColors.accentBlue.copy(alpha = 0.14f),
                                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                        ),
                                        modifier = Modifier.testTag("nav_${tab.route}")
                                    )
                                }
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
                    if (showNavChrome && useNavRail) {
                        NavigationRail(containerColor = aiColors.cardTop) {
                            bottomTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTo(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label) }
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = AppRoutes.HOME,
                        enterTransition = { fadeIn(animationSpec = tween(220)) },
                        exitTransition = { fadeOut(animationSpec = tween(180)) },
                        modifier = Modifier.weight(1f)
                    ) {
                        composable(AppRoutes.HOME) {
                            MainDashboardScreen(
                                profile = profile,
                                tasks = tasks,
                                moodLogs = moods,
                                reminders = reminders,
                                onToggleTask = viewModel::toggleTask,
                                onToggleReminder = viewModel::toggleReminder,
                                onQuickAskAi = viewModel::sendChatPrompt,
                                onNavigate = ::navigateTo
                            )
                        }
                        composable(AppRoutes.INSIGHTS) {
                            InsightsHubScreen(
                                profile = profile,
                                tasks = tasks,
                                moodLogs = moods,
                                onNavigate = ::navigateTo
                            )
                        }
                        composable(AppRoutes.AI_CHAT) {
                            AiChatAssistantScreen(
                                messages = chatMessages,
                                streamingReply = streamingReply,
                                isBusy = isChatBusy,
                                onSendMessage = viewModel::sendChatPrompt,
                                onOpenDailyCoach = { navigateTo(AppRoutes.DAILY_COACH) }
                            )
                        }
                        composable(AppRoutes.PROGRESS) {
                            ProgressAndReportsScreen(
                                profile = profile,
                                tasks = tasks,
                                activityLogs = activities,
                                moodLogs = moods,
                                reportAiState = reportAiState,
                                onRequestAiSummary = viewModel::requestReportSummary
                            )
                        }
                        composable(AppRoutes.PROFILE) {
                            ProfileAndSettingsScreen(
                                profile = profile,
                                onSaveProfile = { viewModel.saveProfile(it) },
                                onRegenerateSummary = viewModel::regenerateAiProfileSummary,
                                onToggleDarkMode = viewModel::updateDarkMode,
                                onToggleNotifications = viewModel::updateNotifications,
                                onChangeLanguage = viewModel::updateLanguage,
                                onOpenLoginPreview = {
                                    canGoBackFromLogin = true
                                    showLoginOverlay = true
                                },
                                onReplayOnboarding = {
                                    showOnboardingOverlay = true
                                },
                                onDeleteAccount = {
                                    viewModel.resetForLogout {
                                        canGoBackFromLogin = false
                                        showLoginOverlay = true
                                    }
                                },
                                onLogout = {
                                    viewModel.resetForLogout {
                                        canGoBackFromLogin = false
                                        showLoginOverlay = true
                                    }
                                }
                            )
                        }
                        composable(AppRoutes.PERSONALITY_ANALYSIS) {
                            PersonalityAnalysisScreen(
                                profile = profile,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable(AppRoutes.HEALTH_INTELLIGENCE) {
                            HealthIntelligenceScreen(
                                profile = profile,
                                activityLogs = activities,
                                wellnessAiState = wellnessAiState,
                                onRequestAiRecommendations = viewModel::requestWellnessRecommendations,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable(AppRoutes.FITNESS_CENTER) {
                            FitnessCenterScreen(
                                activityLogs = activities,
                                onLogActivity = viewModel::logFitnessActivity,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable(AppRoutes.NUTRITION_CENTER) {
                            NutritionCenterScreen(
                                profile = profile,
                                mealAiState = mealAiState,
                                onAdjustWater = viewModel::adjustWaterIntake,
                                onRequestAiMeals = viewModel::requestMealSuggestions,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable(AppRoutes.SLEEP_INTELLIGENCE) {
                            SleepIntelligenceScreen(
                                profile = profile,
                                sleepAiState = sleepAiState,
                                onRequestSleepSuggestions = viewModel::requestSleepSuggestions,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable(AppRoutes.MENTAL_WELLNESS) {
                            MentalWellnessScreen(
                                moodLogs = moods,
                                onSaveMoodLog = viewModel::logMoodCheckIn,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable(AppRoutes.DAILY_COACH) {
                            DailyLifeCoachScreen(
                                tasks = tasks,
                                isGeneratingDay = isDayGenerating,
                                onGenerateMyDay = viewModel::generateAiDayPlan,
                                onToggleTask = viewModel::toggleTask,
                                onAddTask = viewModel::addTask,
                                onDeleteTask = viewModel::deleteTask,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable(AppRoutes.AI_PREDICTIONS) {
                            AiPredictionsScreen(
                                profile = profile,
                                tasks = tasks,
                                predictionAiState = predictionAiState,
                                onRequestPredictions = viewModel::requestFuturePredictions,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
