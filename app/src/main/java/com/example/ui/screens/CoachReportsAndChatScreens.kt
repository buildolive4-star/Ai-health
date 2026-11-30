package com.example.ui.screens

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ActivityLog
import com.example.data.ChatMessage
import com.example.data.DailyTask
import com.example.data.MoodLog
import com.example.data.SampleCatalog
import com.example.data.UserProfile
import com.example.ui.AiInsightState
import com.example.ui.components.AiGlowCard
import com.example.ui.components.AiInsightOutputCard
import com.example.ui.components.CosmicBackground
import com.example.ui.components.MetricPill
import com.example.ui.components.NeuralVoiceWave
import com.example.ui.components.StatusDot
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.WeeklyBarChart
import com.example.ui.theme.AiThemeColors
import com.example.ui.theme.CyanGlow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricBlueBright
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.VioletBright
import com.example.ui.theme.VioletPrimary

// SCREEN 12: DAILY LIFE COACH
@Composable
fun DailyLifeCoachScreen(
    tasks: List<DailyTask>,
    isGeneratingDay: Boolean,
    onGenerateMyDay: () -> Unit,
    onToggleTask: (DailyTask) -> Unit,
    onAddTask: (String, String, String, String, Long) -> Unit,
    onDeleteTask: (String) -> Unit,
    onBack: () -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }

    CosmicBackground {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize()) {
                SubScreenTopBar(
                    title = "Daily Life Coach",
                    subtitle = "AI Schedule & Productivity Coach",
                    onBack = onBack
                )
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                            val aiColors = AiThemeColors
                            val doneCount = tasks.count { it.completed }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Intelligent Daily Planner", style = MaterialTheme.typography.titleMedium, color = aiColors.accentCyan)
                                Surface(
                                    shape = RoundedCornerShape(99.dp),
                                    color = EmeraldSuccess.copy(alpha = 0.16f),
                                    border = BorderStroke(1.dp, EmeraldSuccess.copy(alpha = 0.4f))
                                ) {
                                    Text(
                                        text = "$doneCount/${tasks.size.coerceAtLeast(1)} Done",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = EmeraldSuccess,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                "Let Personal AI generate an energy-matched Morning, Afternoon, and Evening schedule.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = onGenerateMyDay,
                                enabled = !isGeneratingDay,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("ai_generate_my_day_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary, contentColor = Color.White)
                            ) {
                                if (isGeneratingDay) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp), color = Color.White, strokeWidth = 2.dp)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Generating Schedule...")
                                } else {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("AI Generate My Day")
                                }
                            }
                        }
                    }

                    listOf("Morning", "Afternoon", "Evening").forEach { period ->
                        val periodTasks = tasks.filter { it.period == period }
                        item {
                            Text("$period Routine", style = MaterialTheme.typography.titleMedium, color = ElectricBlueBright)
                            Spacer(modifier = Modifier.height(6.dp))
                            if (periodTasks.isEmpty()) {
                                AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        "No $period items yet — tap + or 'AI Generate My Day'.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            } else {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    periodTasks.forEach { task ->
                                        AiGlowCard(
                                            modifier = Modifier.fillMaxWidth(),
                                            onClick = { onToggleTask(task) }
                                        ) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = if (task.completed) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                                    contentDescription = "Toggle task",
                                                    tint = if (task.completed) EmeraldSuccess else ElectricBlueBright
                                                )
                                                Spacer(modifier = Modifier.width(12.dp))
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(task.title, style = MaterialTheme.typography.titleSmall)
                                                    Text(
                                                        "${task.timeSlot} • ${task.category} • ${task.durationMin}m",
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                                IconButton(onClick = { onDeleteTask(task.id) }) {
                                                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                            Text("Productivity Suggestions & Break Reminders", style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                "• Batch deep focus work in 45-minute sprints followed by a 5-minute eye/posture break.\n" +
                                    "• Protect the last 45 minutes before bed from bright notifications.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(64.dp))
                    }
                }
            }

            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = ElectricBlue,
                contentColor = Color.White,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(20.dp)
                    .testTag("add_task_fab")
            ) {
                Icon(Icons.Rounded.Add, contentDescription = "Add task")
            }
        }
    }

    if (showAddDialog) {
        var title by remember { mutableStateOf("") }
        var timeSlot by remember { mutableStateOf("11:30 AM") }
        var period by remember { mutableStateOf("Morning") }
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Add Daily Goal / Task") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Task Title") })
                    OutlinedTextField(value = timeSlot, onValueChange = { timeSlot = it }, label = { Text("Time Slot") })
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Morning", "Afternoon", "Evening").forEach { p ->
                            FilterChip(
                                selected = period == p,
                                onClick = { period = p },
                                label = { Text(p) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (title.isNotBlank()) {
                        onAddTask(title, timeSlot, period, "Productivity", 25L)
                        showAddDialog = false
                    }
                }) { Text("Add") }
            },
            dismissButton = { TextButton(onClick = { showAddDialog = false }) { Text("Cancel") } }
        )
    }
}

// SCREEN 14: PROGRESS & REPORTS
@Composable
fun ProgressAndReportsScreen(
    profile: UserProfile?,
    tasks: List<DailyTask>,
    activityLogs: List<ActivityLog>,
    moodLogs: List<MoodLog>,
    reportAiState: AiInsightState,
    onRequestAiSummary: (String) -> Unit
) {
    val context = LocalContext.current
    var timeframe by remember { mutableStateOf("Weekly") }
    val completed = tasks.count { it.completed }
    val habitPct = if (tasks.isEmpty()) 0.78f else (completed.toFloat() / tasks.size.toFloat()).coerceIn(0.1f, 1f)

    CosmicBackground {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("progress_reports_list"),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "Progress & Reports",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                val aiColors = AiThemeColors
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf("Weekly", "Monthly").forEach { tf ->
                        FilterChip(
                            selected = timeframe == tf,
                            onClick = { timeframe = tf },
                            label = { Text("$tf Report") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ElectricBlue.copy(alpha = 0.22f),
                                selectedLabelColor = aiColors.accentBlue,
                                containerColor = aiColors.cardTop
                            )
                        )
                    }
                }
            }

            item {
                AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                    Text("$timeframe Intelligence Metrics", style = MaterialTheme.typography.titleMedium, color = CyanGlow)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        MetricPill("Habit Completion", "${(habitPct * 100).toInt()}%", EmeraldSuccess, Modifier.weight(1f))
                        MetricPill("Fitness Sessions", "${activityLogs.size + 4}", ElectricBlueBright, Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        MetricPill("Sleep Trend", "7h 42m", VioletBright, Modifier.weight(1f))
                        MetricPill("Reflections", "${moodLogs.size}", CyanGlow, Modifier.weight(1f))
                    }
                }
            }

            item {
                AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Fitness & Learning Activity", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    WeeklyBarChart(
                        bars = if (timeframe == "Weekly") SampleCatalog.weeklyActivityMinutes
                        else listOf("W1" to 180f, "W2" to 210f, "W3" to 195f, "W4" to 240f),
                        maxVal = if (timeframe == "Weekly") 65f else 260f
                    )
                }
            }

            item {
                AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Compare Progress & Personal Goals", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Habit Consistency vs Previous Period (+11%)", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { habitPct },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = EmeraldSuccess,
                        trackColor = AiThemeColors.cardBorder.copy(alpha = 0.5f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Active Goals: ${(profile?.goals ?: listOf("Fitness", "Wellness", "Productivity")).joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { onRequestAiSummary(timeframe) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("report_ai_summary_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("AI Summary")
                    }
                    OutlinedButton(
                        onClick = {
                            val reportText = buildString {
                                appendLine("AI PERSONAL INTELLIGENCE — $timeframe REPORT")
                                appendLine("Name: ${profile?.displayName ?: "Alex"}")
                                appendLine("Habit Completion: ${(habitPct * 100).toInt()}%")
                                appendLine("Fitness Sessions Logged: ${activityLogs.size + 4}")
                                appendLine("Mood Reflections: ${moodLogs.size}")
                                if (reportAiState is AiInsightState.Ready) {
                                    appendLine("\nAI Summary:\n${reportAiState.content}")
                                }
                            }
                            val share = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, "Personal AI $timeframe Report")
                                putExtra(Intent.EXTRA_TEXT, reportText)
                            }
                            context.startActivity(Intent.createChooser(share, "Export Report"))
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("export_report_btn"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, AiThemeColors.accentCyan.copy(alpha = 0.5f))
                    ) {
                        Icon(Icons.Rounded.PictureAsPdf, contentDescription = null, tint = AiThemeColors.accentCyan, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Export PDF", color = AiThemeColors.accentCyan)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                AiInsightOutputCard(
                    title = "AI $timeframe Summary",
                    state = reportAiState,
                    onRetry = { onRequestAiSummary(timeframe) }
                )
            }
        }
    }
}

// SCREEN 15: AI CHAT ASSISTANT
@Composable
fun AiChatAssistantScreen(
    messages: List<ChatMessage>,
    streamingReply: String?,
    isBusy: Boolean,
    onSendMessage: (String) -> Unit,
    onOpenDailyCoach: () -> Unit
) {
    var inputText by remember { mutableStateOf("") }
    var voiceNotice by remember { mutableStateOf<String?>(null) }
    val listState = rememberLazyListState()

    val voiceLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val spoken = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()
            if (!spoken.isNullOrBlank()) {
                inputText = spoken
            }
        }
    }

    val suggestedQuestions = listOf(
        "Analyze my lifestyle.",
        "Create my daily routine.",
        "Suggest activities for me.",
        "Explain my personality report.",
        "Review my weekly progress.",
        "What should I improve?"
    )

    LaunchedEffect(messages.size, streamingReply) {
        val total = messages.size + (if (streamingReply != null) 1 else 0)
        if (total > 0) {
            listState.animateScrollToItem(total - 1)
        }
    }

    CosmicBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
        ) {
            val aiColors = AiThemeColors
            // Header: Your Personal AI
            Surface(
                color = aiColors.cardTop.copy(alpha = 0.95f),
                border = BorderStroke(1.dp, aiColors.cardBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.img_ai_coach_avatar),
                            contentDescription = "AI Coach Avatar",
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .border(1.5.dp, CyanGlow, CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Your Personal AI", style = MaterialTheme.typography.titleMedium)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                StatusDot(online = true, label = if (isBusy) "Thinking..." else "Online • Ready")
                                if (isBusy) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    NeuralVoiceWave(modifier = Modifier.width(42.dp))
                                }
                            }
                        }
                    }
                    OutlinedButton(
                        onClick = onOpenDailyCoach,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, ElectricBlueBright.copy(alpha = 0.5f))
                    ) {
                        Text("Day Coach", style = MaterialTheme.typography.labelSmall, color = ElectricBlueBright)
                    }
                }
            }

            // Conversation History
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages, key = { it.id.ifBlank { it.text.hashCode() } }) { msg ->
                    ChatBubble(isUser = msg.sender == "user", text = msg.text)
                }
                if (streamingReply != null) {
                    item(key = "streaming_bubble") {
                        ChatBubble(
                            isUser = false,
                            text = streamingReply.ifBlank { "Thinking..." }
                        )
                    }
                }
            }

            // Suggested Questions
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(suggestedQuestions) { q ->
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = aiColors.chipSurface,
                        border = BorderStroke(1.dp, VioletPrimary.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable(enabled = !isBusy) { onSendMessage(q) }
                    ) {
                        Text(
                            text = q,
                            style = MaterialTheme.typography.labelSmall,
                            color = aiColors.accentBlue,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            if (voiceNotice != null) {
                Text(
                    text = voiceNotice.orEmpty(),
                    style = MaterialTheme.typography.bodySmall,
                    color = ElectricBlueBright,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp)
                )
            }

            // Input Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        try {
                            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                putExtra(
                                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                                )
                                putExtra(RecognizerIntent.EXTRA_PROMPT, "Ask Your Personal AI...")
                            }
                            voiceLauncher.launch(intent)
                        } catch (_: Exception) {
                            voiceNotice = "Voice recognition is unavailable on this device — type your question below."
                        }
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(aiColors.chipSurface)
                        .border(1.dp, aiColors.cardBorder, CircleShape)
                        .testTag("voice_input_button")
                ) {
                    Icon(Icons.Rounded.Mic, contentDescription = "Voice input", tint = aiColors.accentCyan)
                }
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("Ask your Personal AI anything...") },
                    singleLine = false,
                    maxLines = 3,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("chat_message_input")
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        val toSend = inputText.trim()
                        if (toSend.isNotEmpty() && !isBusy) {
                            inputText = ""
                            onSendMessage(toSend)
                        }
                    },
                    enabled = inputText.isNotBlank() && !isBusy,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(listOf(ElectricBlue, VioletPrimary))
                        )
                        .testTag("chat_send_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send", tint = Color.White)
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(isUser: Boolean, text: String) {
    val aiColors = AiThemeColors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (isUser) 18.dp else 4.dp,
                bottomEnd = if (isUser) 4.dp else 18.dp
            ),
            color = if (isUser) ElectricBlue.copy(alpha = if (aiColors.isDark) 0.25f else 0.14f) else aiColors.cardTop,
            border = BorderStroke(
                1.dp,
                if (isUser) ElectricBlueBright.copy(alpha = 0.45f) else aiColors.cardBorder
            ),
            modifier = Modifier.fillMaxWidth(0.88f)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(14.dp)
            )
        }
    }
}
