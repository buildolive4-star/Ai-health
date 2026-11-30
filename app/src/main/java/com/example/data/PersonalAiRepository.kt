package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

class PersonalAiRepository {

    private val _profile = MutableStateFlow<UserProfile?>(defaultUserProfile())
    private val _tasks = MutableStateFlow(defaultStarterTasks())
    private val _moodLogs = MutableStateFlow(defaultStarterMoods())
    private val _activityLogs = MutableStateFlow(defaultStarterActivities())
    private val _chatMessages = MutableStateFlow(defaultStarterMessages())

    fun observeUserProfile(): Flow<UserProfile?> = _profile.asStateFlow()
    fun observeTasks(): Flow<List<DailyTask>> = _tasks.asStateFlow()
    fun observeMoodLogs(): Flow<List<MoodLog>> = _moodLogs.asStateFlow()
    fun observeActivityLogs(): Flow<List<ActivityLog>> = _activityLogs.asStateFlow()
    fun observeChatMessages(): Flow<List<ChatMessage>> = _chatMessages.asStateFlow()

    fun saveOnboardingOrProfile(profile: UserProfile): Result<Unit> {
        _profile.value = profile.copy(
            onboardingCompleted = true,
            updatedAt = System.currentTimeMillis()
        )
        return Result.success(Unit)
    }

    fun updateWaterIntake(newIntakeMl: Long): Result<Unit> {
        _profile.update { current ->
            (current ?: defaultUserProfile()).copy(
                waterIntakeMl = newIntakeMl.coerceIn(0L, 10000L),
                updatedAt = System.currentTimeMillis()
            )
        }
        return Result.success(Unit)
    }

    fun updateSettings(
        darkModeEnabled: Boolean? = null,
        notificationsEnabled: Boolean? = null,
        preferredLanguage: String? = null,
        aiProfileSummary: String? = null
    ): Result<Unit> {
        _profile.update { current ->
            val base = current ?: defaultUserProfile()
            base.copy(
                darkModeEnabled = darkModeEnabled ?: base.darkModeEnabled,
                notificationsEnabled = notificationsEnabled ?: base.notificationsEnabled,
                preferredLanguage = preferredLanguage ?: base.preferredLanguage,
                aiProfileSummary = aiProfileSummary ?: base.aiProfileSummary,
                updatedAt = System.currentTimeMillis()
            )
        }
        return Result.success(Unit)
    }

    fun addTask(
        title: String,
        timeSlot: String,
        period: String,
        category: String,
        durationMin: Long
    ): Result<Unit> {
        val validPeriod = if (period in listOf("Morning", "Afternoon", "Evening")) period else "Morning"
        val newTask = DailyTask(
            id = UUID.randomUUID().toString(),
            title = title.trim().ifBlank { "Focus Session" },
            timeSlot = timeSlot.trim().ifBlank { "09:00 AM" },
            period = validPeriod,
            category = category.trim().ifBlank { "Productivity" },
            completed = false,
            durationMin = durationMin.coerceIn(1L, 300L)
        )
        _tasks.update { it + newTask }
        return Result.success(Unit)
    }

    fun toggleTaskCompleted(taskId: String, completed: Boolean): Result<Unit> {
        _tasks.update { list ->
            list.map { if (it.id == taskId) it.copy(completed = completed) else it }
        }
        return Result.success(Unit)
    }

    fun deleteTask(taskId: String): Result<Unit> {
        _tasks.update { list -> list.filterNot { it.id == taskId } }
        return Result.success(Unit)
    }

    fun addMoodLog(
        mood: String,
        stressLevel: Long,
        energyLevel: Long,
        journalNote: String,
        dateLabel: String
    ): Result<Unit> {
        val newLog = MoodLog(
            id = UUID.randomUUID().toString(),
            mood = mood,
            stressLevel = stressLevel.coerceIn(1L, 10L),
            energyLevel = energyLevel.coerceIn(1L, 10L),
            journalNote = journalNote.trim(),
            dateLabel = dateLabel
        )
        _moodLogs.update { listOf(newLog) + it }
        return Result.success(Unit)
    }

    fun logActivity(
        title: String,
        category: String,
        durationMin: Long,
        difficulty: String,
        completed: Boolean = true
    ): Result<Unit> {
        val log = ActivityLog(
            id = UUID.randomUUID().toString(),
            title = title,
            category = category,
            durationMin = durationMin,
            difficulty = difficulty,
            completed = completed
        )
        _activityLogs.update { listOf(log) + it }
        return Result.success(Unit)
    }

    fun addChatMessage(sender: String, text: String): Result<Unit> {
        val clean = text.trim()
        if (clean.isBlank()) return Result.failure(IllegalArgumentException("Blank message"))
        val msg = ChatMessage(
            id = UUID.randomUUID().toString(),
            sender = if (sender == "user") "user" else "ai",
            text = clean
        )
        _chatMessages.update { it + msg }
        return Result.success(Unit)
    }

    fun resetToDefaultProfile() {
        _profile.value = defaultUserProfile()
        _tasks.value = defaultStarterTasks()
        _moodLogs.value = defaultStarterMoods()
        _activityLogs.value = defaultStarterActivities()
        _chatMessages.value = defaultStarterMessages()
    }

    private fun defaultUserProfile() = UserProfile(
        displayName = "Alex Rivera",
        email = "alex.rivera@personalai.app",
        ageGroup = "25-34",
        preferredLanguage = "English",
        dailyRoutine = "Structured Morning Focus",
        activityLevel = "Moderate (3-4x/wk)",
        sleepSchedule = "11:00 PM - 6:45 AM",
        goals = listOf("Fitness", "Wellness", "Productivity", "Learning"),
        foodPreferences = listOf("Mediterranean", "High Protein"),
        exercisePreferences = listOf("Walking", "Strength", "Mobility"),
        learningStyle = "Visual & Interactive",
        interests = listOf("Longevity", "Mindfulness", "Deep Work"),
        aiProfileSummary = "Structured morning achiever balancing cognitive focus blocks with restorative movement, steady hydration, and consistent sleep.",
        aiPersonalizationConsent = true,
        onboardingCompleted = true,
        darkModeEnabled = false,
        notificationsEnabled = true,
        waterTargetMl = 2500L,
        waterIntakeMl = 1750L
    )

    private fun defaultStarterTasks() = listOf(
        DailyTask("t1", title = "Morning Activity: 20m Sunlight Walk", timeSlot = "07:30 AM", period = "Morning", category = "Movement", completed = true, durationMin = 20L),
        DailyTask("t2", title = "Learning Session: Deep Focus Block", timeSlot = "10:00 AM", period = "Morning", category = "Learning", completed = true, durationMin = 30L),
        DailyTask("t3", title = "Movement Break: Thoracic Mobility", timeSlot = "02:30 PM", period = "Afternoon", category = "Wellness", completed = false, durationMin = 15L),
        DailyTask("t4", title = "Evening Reflection & Wind-Down", timeSlot = "09:15 PM", period = "Evening", category = "Mindfulness", completed = false, durationMin = 15L)
    )

    private fun defaultStarterMoods() = listOf(
        MoodLog("m1", mood = "Focused", stressLevel = 3L, energyLevel = 8L, journalNote = "Steady morning energy after consistent sleep.", dateLabel = "Today"),
        MoodLog("m2", mood = "Calm", stressLevel = 4L, energyLevel = 7L, journalNote = "Evening walk helped clear mental clutter.", dateLabel = "Yesterday")
    )

    private fun defaultStarterActivities() = listOf(
        ActivityLog("a1", title = "Zone 2 Sunlight Brisk Walk", category = "Walking", durationMin = 25L, difficulty = "Beginner", completed = true),
        ActivityLog("a2", title = "Thoracic & Hip Mobility Flow", category = "Mobility", durationMin = 15L, difficulty = "Beginner", completed = true)
    )

    private fun defaultStarterMessages() = listOf(
        ChatMessage(
            id = "c1",
            sender = "ai",
            text = "Welcome back, Alex! I am your Personal AI Coach. Ask me to analyze your lifestyle, generate your daily routine, explain your personality trends, or optimize sleep and nutrition."
        )
    )
}
