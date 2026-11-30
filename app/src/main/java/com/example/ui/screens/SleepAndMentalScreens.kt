package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.NightsStay
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.MoodLog
import com.example.data.SampleCatalog
import com.example.data.UserProfile
import com.example.ui.AiInsightState
import com.example.ui.components.AiGlowCard
import com.example.ui.components.AiInsightOutputCard
import com.example.ui.components.CosmicBackground
import com.example.ui.components.MetricPill
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.TrendLineChart
import com.example.ui.theme.AiThemeColors
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.CyanGlow
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricBlueBright
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.RoseAlert
import com.example.ui.theme.VioletBright
import com.example.ui.theme.VioletPrimary
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

// SCREEN 10: SLEEP INTELLIGENCE
@Composable
fun SleepIntelligenceScreen(
    profile: UserProfile?,
    sleepAiState: AiInsightState,
    onRequestSleepSuggestions: () -> Unit,
    onBack: () -> Unit
) {
    var bedtimeReminder by remember { mutableStateOf(true) }
    val wakeRoutineChecked = remember { mutableStateListOf(true, false, false) }
    val wakeSteps = listOf(
        "Morning natural light exposure (5-10 min)",
        "Hydrate with 400ml water before caffeine",
        "2-minute posture & calm breath intention"
    )

    CosmicBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            SubScreenTopBar(
                title = "Sleep Intelligence",
                subtitle = "Nighttime Rhythm & Consistency",
                onBack = onBack
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.NightsStay, contentDescription = null, tint = VioletBright, modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text("Sleep Schedule", style = MaterialTheme.typography.titleMedium)
                                Text(
                                    profile?.sleepSchedule ?: "11:00 PM - 6:45 AM",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = AiThemeColors.accentCyan
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            MetricPill("Sleep Consistency", "88%", AiThemeColors.accentViolet, Modifier.weight(1f))
                            MetricPill("Weekly Avg", "7h 42m", AiThemeColors.accentBlue, Modifier.weight(1f))
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Text("Estimated Sleep Architecture", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(99.dp))
                        ) {
                            Box(modifier = Modifier.weight(0.24f).fillMaxSize().background(VioletPrimary))
                            Box(modifier = Modifier.weight(0.22f).fillMaxSize().background(AiThemeColors.accentCyan))
                            Box(modifier = Modifier.weight(0.54f).fillMaxSize().background(ElectricBlue))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Deep 24%", style = MaterialTheme.typography.labelSmall, color = AiThemeColors.accentViolet)
                            Text("REM 22%", style = MaterialTheme.typography.labelSmall, color = AiThemeColors.accentCyan)
                            Text("Light 54%", style = MaterialTheme.typography.labelSmall, color = AiThemeColors.accentBlue)
                        }
                    }
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                        Text("Sleep Quality & Hours Trend", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        TrendLineChart(
                            points = SampleCatalog.weeklySleepHours,
                            maxVal = 10f,
                            lineColor = VioletBright,
                            fillColor = ElectricBlue
                        )
                    }
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                Icon(Icons.Rounded.Bedtime, contentDescription = null, tint = ElectricBlueBright)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text("Bedtime Reminder", style = MaterialTheme.typography.titleSmall)
                                    Text("Notify 45 min before target sleep", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            Switch(checked = bedtimeReminder, onCheckedChange = { bedtimeReminder = it })
                        }
                    }
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.WbSunny, contentDescription = null, tint = AmberWarning)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Wake-Up Routine", style = MaterialTheme.typography.titleMedium)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        wakeSteps.forEachIndexed { idx, step ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { wakeRoutineChecked[idx] = !wakeRoutineChecked[idx] }
                                    .padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (wakeRoutineChecked[idx]) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                    contentDescription = null,
                                    tint = if (wakeRoutineChecked[idx]) EmeraldSuccess else ElectricBlueBright
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(step, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }

                item {
                    Button(
                        onClick = onRequestSleepSuggestions,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("ai_sleep_suggestions_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary, contentColor = Color.White)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Get AI Sleep Suggestions")
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    AiInsightOutputCard(
                        title = "AI Sleep Suggestions",
                        state = sleepAiState,
                        onRetry = onRequestSleepSuggestions
                    )
                }
            }
        }
    }
}

// SCREEN 11: MENTAL WELLNESS
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MentalWellnessScreen(
    moodLogs: List<MoodLog>,
    onSaveMoodLog: (String, Long, Long, String) -> Unit,
    onBack: () -> Unit
) {
    val moods = listOf("Calm", "Focused", "Energized", "Tired", "Stressed")
    var selectedMood by remember { mutableStateOf("Focused") }
    var stressSlider by remember { mutableFloatStateOf(3f) }
    var energySlider by remember { mutableFloatStateOf(8f) }
    var journalText by remember { mutableStateOf("") }

    var breathingActive by remember { mutableStateOf(false) }
    var breathPhase by remember { mutableStateOf("Inhale 4s") }
    var breathCycle by remember { mutableIntStateOf(0) }

    LaunchedEffect(breathingActive) {
        if (breathingActive) {
            breathCycle = 1
            while (breathingActive) {
                breathPhase = "Inhale deeply (4s)"
                delay(4000L)
                breathPhase = "Hold gently (4s)"
                delay(4000L)
                breathPhase = "Exhale slowly (6s)"
                delay(6000L)
                breathCycle += 1
            }
        }
    }

    CosmicBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            SubScreenTopBar(
                title = "Mental Wellness",
                subtitle = "Mood, Stress & Mindfulness",
                onBack = onBack
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Daily Mood Check-in + Journaling
                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                        Text("Daily Mood Check-In", style = MaterialTheme.typography.titleMedium, color = AiThemeColors.accentCyan)
                        Spacer(modifier = Modifier.height(10.dp))
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            moods.forEach { mood ->
                                FilterChip(
                                    selected = selectedMood == mood,
                                    onClick = { selectedMood = mood },
                                    label = { Text(mood) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = VioletPrimary.copy(alpha = 0.22f),
                                        selectedLabelColor = AiThemeColors.accentViolet,
                                        containerColor = AiThemeColors.cardTop
                                    )
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Stress Level", style = MaterialTheme.typography.bodySmall)
                            Text("${stressSlider.roundToInt()} / 10", style = MaterialTheme.typography.labelMedium, color = RoseAlert)
                        }
                        Slider(
                            value = stressSlider,
                            onValueChange = { stressSlider = it },
                            valueRange = 1f..10f,
                            colors = SliderDefaults.colors(thumbColor = RoseAlert, activeTrackColor = RoseAlert)
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Mental Energy", style = MaterialTheme.typography.bodySmall)
                            Text("${energySlider.roundToInt()} / 10", style = MaterialTheme.typography.labelMedium, color = EmeraldSuccess)
                        }
                        Slider(
                            value = energySlider,
                            onValueChange = { energySlider = it },
                            valueRange = 1f..10f,
                            colors = SliderDefaults.colors(thumbColor = EmeraldSuccess, activeTrackColor = EmeraldSuccess)
                        )
                        OutlinedTextField(
                            value = journalText,
                            onValueChange = { journalText = it },
                            label = { Text("Quick reflection or journal note") },
                            minLines = 2,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("mood_journal_input")
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = {
                                onSaveMoodLog(
                                    selectedMood,
                                    stressSlider.roundToInt().toLong(),
                                    energySlider.roundToInt().toLong(),
                                    journalText
                                )
                                journalText = ""
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("save_mood_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                        ) {
                            Text("Save Mood Check-In")
                        }
                    }
                }

                // Mood Calendar (7-day visual dots)
                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                        Text("Weekly Mood Calendar", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            val days = listOf("Mon" to EmeraldSuccess, "Tue" to CyanGlow, "Wed" to AmberWarning, "Thu" to EmeraldSuccess, "Fri" to ElectricBlueBright, "Sat" to VioletBright, "Sun" to CyanGlow)
                            days.forEach { (day, dotColor) ->
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(dotColor.copy(alpha = 0.25f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(10.dp)
                                                .clip(CircleShape)
                                                .background(dotColor)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(day, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }

                // Relaxation Activities (Interactive Guided Breathing)
                item {
                    val targetScale = when {
                        !breathingActive -> 0.85f
                        breathPhase.startsWith("Inhale") -> 1.12f
                        breathPhase.startsWith("Hold") -> 1.12f
                        else -> 0.78f
                    }
                    val breathScale by animateFloatAsState(
                        targetValue = targetScale,
                        animationSpec = tween(durationMillis = 3600, easing = FastOutSlowInEasing),
                        label = "breathHaloScale"
                    )
                    AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = breathingActive) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.SelfImprovement, contentDescription = null, tint = CyanGlow)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Relaxation & Mindfulness", style = MaterialTheme.typography.titleMedium)
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(104.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(84.dp)
                                    .scale(breathScale)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.radialGradient(
                                            listOf(
                                                CyanGlow.copy(alpha = if (breathingActive) 0.45f else 0.22f),
                                                VioletPrimary.copy(alpha = if (breathingActive) 0.28f else 0.12f),
                                                Color.Transparent
                                            )
                                        )
                                    )
                                    .border(1.5.dp, CyanGlow.copy(alpha = 0.65f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (breathingActive) "C$breathCycle" else "4-4-6",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (breathingActive) "Cycle $breathCycle • $breathPhase" else "Guided 4-4-6 Calming Breath Reset",
                            style = MaterialTheme.typography.titleSmall,
                            color = if (breathingActive) AiThemeColors.accentCyan else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedButton(
                            onClick = { breathingActive = !breathingActive },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("breathing_toggle_btn"),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, AiThemeColors.accentCyan.copy(alpha = 0.6f))
                        ) {
                            Text(if (breathingActive) "Stop Breathing Session" else "Start Guided Breathing")
                        }
                    }
                }

                if (moodLogs.isNotEmpty()) {
                    item {
                        Text("Recent Reflections", style = MaterialTheme.typography.titleMedium)
                    }
                    items(moodLogs.take(5), key = { it.id }) { log ->
                        AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(log.mood, style = MaterialTheme.typography.titleSmall, color = AiThemeColors.accentCyan)
                                Text(
                                    "Stress ${log.stressLevel}/10 • Energy ${log.energyLevel}/10",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (log.journalNote.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(log.journalNote, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }
    }
}
