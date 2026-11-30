package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ActivityLog
import com.example.data.ChatMessage
import com.example.data.DailyTask
import com.example.data.MoodLog
import com.example.data.PersonalAiCoachEngine
import com.example.data.PersonalAiRepository
import com.example.data.SampleCatalog
import com.example.data.SmartReminderItem
import com.example.data.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

sealed interface AiInsightState {
    data object Idle : AiInsightState
    data object Loading : AiInsightState
    data class Ready(val content: String) : AiInsightState
    data class Error(val message: String) : AiInsightState
}

class PersonalAiViewModel(
    private val repository: PersonalAiRepository = PersonalAiRepository(),
    private val coachEngine: PersonalAiCoachEngine = PersonalAiCoachEngine()
) : ViewModel() {

    val userProfileState: StateFlow<UiState<UserProfile?>> =
        repository.observeUserProfile().toUiStateFlow()

    val tasksState: StateFlow<UiState<List<DailyTask>>> =
        repository.observeTasks().toUiStateFlow()

    val moodLogsState: StateFlow<UiState<List<MoodLog>>> =
        repository.observeMoodLogs().toUiStateFlow()

    val activityLogsState: StateFlow<UiState<List<ActivityLog>>> =
        repository.observeActivityLogs().toUiStateFlow()

    val chatMessagesState: StateFlow<UiState<List<ChatMessage>>> =
        repository.observeChatMessages().toUiStateFlow()

    private val _streamingReply = MutableStateFlow<String?>(null)
    val streamingReply: StateFlow<String?> = _streamingReply.asStateFlow()

    private val _isChatBusy = MutableStateFlow(false)
    val isChatBusy: StateFlow<Boolean> = _isChatBusy.asStateFlow()

    private val _isDayGenerating = MutableStateFlow(false)
    val isDayGenerating: StateFlow<Boolean> = _isDayGenerating.asStateFlow()

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()

    private val _mealAiState = MutableStateFlow<AiInsightState>(AiInsightState.Idle)
    val mealAiState: StateFlow<AiInsightState> = _mealAiState.asStateFlow()

    private val _sleepAiState = MutableStateFlow<AiInsightState>(AiInsightState.Idle)
    val sleepAiState: StateFlow<AiInsightState> = _sleepAiState.asStateFlow()

    private val _wellnessAiState = MutableStateFlow<AiInsightState>(AiInsightState.Idle)
    val wellnessAiState: StateFlow<AiInsightState> = _wellnessAiState.asStateFlow()

    private val _predictionAiState = MutableStateFlow<AiInsightState>(AiInsightState.Idle)
    val predictionAiState: StateFlow<AiInsightState> = _predictionAiState.asStateFlow()

    private val _reportAiState = MutableStateFlow<AiInsightState>(AiInsightState.Idle)
    val reportAiState: StateFlow<AiInsightState> = _reportAiState.asStateFlow()

    private val _reminders = MutableStateFlow(SampleCatalog.defaultReminders)
    val reminders: StateFlow<List<SmartReminderItem>> = _reminders.asStateFlow()

    fun clearActionMessage() {
        _actionMessage.value = null
    }

    fun toggleReminder(reminderId: String) {
        _reminders.value = _reminders.value.map {
            if (it.id == reminderId) it.copy(enabled = !it.enabled) else it
        }
    }

    fun saveProfile(profile: UserProfile, onComplete: () -> Unit = {}) {
        repository.saveOnboardingOrProfile(profile)
        _actionMessage.value = "Personal AI profile saved."
        onComplete()
    }

    fun regenerateAiProfileSummary() {
        val profile = (userProfileState.value as? UiState.Success)?.data
        val tasks = (tasksState.value as? UiState.Success)?.data.orEmpty()
        viewModelScope.launch {
            val summary = coachEngine.generateQuickInsight("summary", profile, tasks)
            repository.updateSettings(aiProfileSummary = summary)
            _actionMessage.value = "AI profile summary refreshed."
        }
    }

    fun adjustWaterIntake(deltaMl: Long) {
        val current = (userProfileState.value as? UiState.Success)?.data?.waterIntakeMl ?: 1500L
        repository.updateWaterIntake((current + deltaMl).coerceIn(0L, 6000L))
    }

    fun updateDarkMode(enabled: Boolean) {
        repository.updateSettings(darkModeEnabled = enabled)
    }

    fun updateNotifications(enabled: Boolean) {
        repository.updateSettings(notificationsEnabled = enabled)
    }

    fun updateLanguage(language: String) {
        repository.updateSettings(preferredLanguage = language)
        _actionMessage.value = "Language set to $language."
    }

    fun addTask(title: String, timeSlot: String, period: String, category: String, durationMin: Long) {
        repository.addTask(title, timeSlot, period, category, durationMin)
        _actionMessage.value = "Added to Today's Plan."
    }

    fun toggleTask(task: DailyTask) {
        repository.toggleTaskCompleted(task.id, !task.completed)
    }

    fun deleteTask(taskId: String) {
        repository.deleteTask(taskId)
    }

    fun generateAiDayPlan() {
        if (_isDayGenerating.value) return
        val profile = (userProfileState.value as? UiState.Success)?.data
        viewModelScope.launch {
            _isDayGenerating.value = true
            val (summary, specs) = coachEngine.generateDailyPlan(profile)
            specs.forEach { spec ->
                repository.addTask(
                    title = spec.title,
                    timeSlot = spec.timeSlot,
                    period = spec.period,
                    category = spec.category,
                    durationMin = spec.durationMin
                )
            }
            _actionMessage.value = summary
            _isDayGenerating.value = false
        }
    }

    fun logMoodCheckIn(mood: String, stressLevel: Long, energyLevel: Long, note: String) {
        repository.addMoodLog(
            mood = mood,
            stressLevel = stressLevel,
            energyLevel = energyLevel,
            journalNote = note,
            dateLabel = "Today"
        )
        _actionMessage.value = "Mood check-in saved."
    }

    fun logFitnessActivity(title: String, category: String, durationMin: Long, difficulty: String) {
        repository.logActivity(title, category, durationMin, difficulty, completed = true)
        _actionMessage.value = "Logged $title ($durationMin min)."
    }

    fun sendChatPrompt(promptText: String) {
        val clean = promptText.trim()
        if (clean.isBlank() || _isChatBusy.value) return
        val profile = (userProfileState.value as? UiState.Success)?.data
        val tasks = (tasksState.value as? UiState.Success)?.data.orEmpty()
        val moods = (moodLogsState.value as? UiState.Success)?.data.orEmpty()

        viewModelScope.launch {
            _isChatBusy.value = true
            _streamingReply.value = ""
            repository.addChatMessage("user", clean)

            var finalReply = ""
            coachEngine.streamCoachResponse(clean, profile, tasks, moods).collect { partial ->
                finalReply = partial
                _streamingReply.value = partial
            }
            if (finalReply.isNotBlank()) {
                repository.addChatMessage("ai", finalReply)
            }
            _streamingReply.value = null
            _isChatBusy.value = false
        }
    }

    fun requestMealSuggestions() = fetchInsight("meals", _mealAiState)
    fun requestSleepSuggestions() = fetchInsight("sleep", _sleepAiState)
    fun requestWellnessRecommendations() = fetchInsight("wellness", _wellnessAiState)
    fun requestFuturePredictions() = fetchInsight("predictions", _predictionAiState)
    fun requestReportSummary(@Suppress("UNUSED_PARAMETER") timeframe: String) = fetchInsight("report", _reportAiState)

    fun resetForLogout(onDone: () -> Unit) {
        repository.resetToDefaultProfile()
        onDone()
    }

    private fun fetchInsight(kind: String, target: MutableStateFlow<AiInsightState>) {
        val profile = (userProfileState.value as? UiState.Success)?.data
        val tasks = (tasksState.value as? UiState.Success)?.data.orEmpty()
        viewModelScope.launch {
            target.value = AiInsightState.Loading
            val text = coachEngine.generateQuickInsight(kind, profile, tasks)
            target.value = AiInsightState.Ready(text)
        }
    }

    private fun <T> Flow<T>.toUiStateFlow(): StateFlow<UiState<T>> =
        this.map<T, UiState<T>> { UiState.Success(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = UiState.Loading
            )
}
