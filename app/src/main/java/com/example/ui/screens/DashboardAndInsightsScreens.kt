package com.example.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DirectionsRun
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Mood
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.DailyTask
import com.example.data.MoodLog
import com.example.data.SampleCatalog
import com.example.data.SmartReminderItem
import com.example.data.UserProfile
import com.example.ui.components.AiGlowCard
import com.example.ui.components.Animated3dEntrance
import com.example.ui.components.CosmicBackground
import com.example.ui.components.ExpandableAiCard
import com.example.ui.components.MiniSparkline
import com.example.ui.components.NeuralVoiceWave
import com.example.ui.components.PulsingOrbRing
import com.example.ui.components.ShimmerGradientButton
import com.example.ui.components.StatusDot
import com.example.ui.components.WellnessArcGauge
import com.example.ui.theme.AiThemeColors
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.VioletPrimary
import java.util.Calendar
import java.util.Locale

// SCREEN 04: MAIN AI DASHBOARD
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainDashboardScreen(
    profile: UserProfile?,
    tasks: List<DailyTask>,
    moodLogs: List<MoodLog>,
    reminders: List<SmartReminderItem>,
    onToggleTask: (DailyTask) -> Unit,
    onToggleReminder: (String) -> Unit,
    onQuickAskAi: (String) -> Unit = {},
    onNavigate: (String) -> Unit
) {
    val aiColors = AiThemeColors
    val firstName = profile?.displayName?.substringBefore(" ")?.ifBlank { "Alex" } ?: "Alex"
    val greeting = remember {
        when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
            in 5..11 -> "Good Morning"
            in 12..16 -> "Good Afternoon"
            else -> "Good Evening"
        }
    }
    var showNotificationsSheet by remember { mutableStateOf(false) }

    val completedTasks = tasks.count { it.completed }
    val totalTasks = tasks.size.coerceAtLeast(1)
    val wellnessIndex = (78 + (completedTasks * 5)).coerceAtMost(96)
    val latestMood = moodLogs.firstOrNull()
    val activeRemindersCount = reminders.count { it.enabled }
    val waterMl = profile?.waterIntakeMl ?: 1750L
    val waterTargetMl = profile?.waterTargetMl ?: 2500L

    CosmicBackground {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("main_dashboard_list"),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. TOP HEADER: 3D Avatar + Neural Core Pill + Notification Badge
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onNavigate("profile") }
                            .padding(vertical = 4.dp)
                    ) {
                        Box(contentAlignment = Alignment.BottomEnd) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .shadow(8.dp, CircleShape, spotColor = ElectricBlue.copy(alpha = 0.35f))
                                    .clip(CircleShape)
                                    .background(Brush.linearGradient(listOf(aiColors.accentCyan, ElectricBlue, VioletPrimary)))
                                    .padding(2.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape)
                                        .background(Brush.linearGradient(listOf(ElectricBlue, VioletPrimary))),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = firstName.take(1).uppercase(),
                                        style = MaterialTheme.typography.titleLarge,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .size(14.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.background)
                                    .padding(2.dp)
                                    .clip(CircleShape)
                                    .background(aiColors.accentEmerald)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "$greeting, $firstName",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Surface(
                                shape = RoundedCornerShape(99.dp),
                                color = aiColors.accentCyan.copy(alpha = 0.12f),
                                border = BorderStroke(1.dp, aiColors.accentCyan.copy(alpha = 0.35f))
                            ) {
                                Text(
                                    text = "NEURAL CORE ACTIVE • ${profile?.preferredLanguage?.uppercase() ?: "ENGLISH"}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = aiColors.accentCyan,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }

                    Box(contentAlignment = Alignment.TopEnd) {
                        IconButton(
                            onClick = { showNotificationsSheet = true },
                            modifier = Modifier
                                .size(48.dp)
                                .shadow(6.dp, CircleShape, ambientColor = aiColors.shadowTint.copy(alpha = 0.2f))
                                .clip(CircleShape)
                                .background(aiColors.cardTop)
                                .border(1.dp, aiColors.cardBorder, CircleShape)
                                .testTag("notifications_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Notifications,
                                contentDescription = "Smart Reminders & Notifications",
                                tint = aiColors.accentBlue
                            )
                        }
                        if (activeRemindersCount > 0) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 8.dp, end = 9.dp)
                                    .size(9.dp)
                                    .clip(CircleShape)
                                    .background(aiColors.accentCyan)
                            )
                        }
                    }
                }
            }

            // 2. HERO AI PERSONAL COACH 3D COCKPIT CARD (WITH 3D GYROSCOPIC ORBITAL AVATAR)
            item {
                Animated3dEntrance(delayMillis = 40) {
                    AiGlowCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("main_ai_coach_card"),
                        highlightBorder = true
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            PulsingOrbRing(size = 88.dp) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_ai_coach_avatar),
                                    contentDescription = "Your Personal AI Coach",
                                    modifier = Modifier
                                        .size(62.dp)
                                        .shadow(8.dp, CircleShape, spotColor = VioletPrimary.copy(alpha = 0.45f))
                                        .clip(CircleShape)
                                        .border(1.5.dp, Color.White.copy(alpha = 0.85f), CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    StatusDot(online = true, label = "AI Status: Ready")
                                    NeuralVoiceWave(modifier = Modifier.width(56.dp))
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Your Personal AI Coach",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Synced with your habits, sleep rhythm, and daily goals.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        val quickPrompts = listOf(
                            "Plan my day" to "Create my daily routine.",
                            "Energy boost" to "Analyze my lifestyle.",
                            "Sleep check" to "What should I improve?"
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(quickPrompts) { (chipLabel, prompt) ->
                                Surface(
                                    shape = RoundedCornerShape(99.dp),
                                    color = aiColors.chipSurface,
                                    border = BorderStroke(1.dp, aiColors.accentViolet.copy(alpha = 0.32f)),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(99.dp))
                                        .clickable {
                                            onQuickAskAi(prompt)
                                            onNavigate("ai_chat")
                                        }
                                ) {
                                    Text(
                                        text = chipLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = aiColors.accentBlue,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        ShimmerGradientButton(
                            text = "Ask Anything",
                            icon = Icons.Rounded.AutoAwesome,
                            onClick = { onNavigate("ai_chat") },
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "ask_anything_button"
                        )
                    }
                }
            }

            // 3. PERSONAL INTELLIGENCE 3D BENTO OVERVIEW
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Personal Intelligence Overview",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Live 3D Sync",
                        style = MaterialTheme.typography.labelSmall,
                        color = aiColors.accentEmerald,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))

                AiGlowCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onNavigate("health_intelligence") }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        WellnessArcGauge(
                            scorePercent = wellnessIndex,
                            label = "Wellness",
                            size = 108.dp
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Overall Wellness Index",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Estimated vitality score from sleep, hydration & task momentum.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                MiniStatusBadge("Mood: ${latestMood?.mood ?: "Focused"}", aiColors.accentCyan)
                                MiniStatusBadge(String.format(Locale.US, "%.2fL Water", waterMl / 1000f), aiColors.accentEmerald)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OverviewSparkCard(
                        title = "Activity Insights",
                        value = "$completedTasks/$totalTasks",
                        subtitle = "Daily anchors",
                        sparkValues = SampleCatalog.weeklyActivityMinutes.map { it.second },
                        accent = aiColors.accentBlue,
                        icon = Icons.Rounded.DirectionsRun,
                        onClick = { onNavigate("fitness_center") },
                        modifier = Modifier.weight(1f)
                    )
                    OverviewSparkCard(
                        title = "Sleep Insights",
                        value = "7h 45m",
                        subtitle = "88% consistent",
                        sparkValues = SampleCatalog.weeklySleepHours.map { it.second },
                        accent = aiColors.accentViolet,
                        icon = Icons.Rounded.Bedtime,
                        onClick = { onNavigate("sleep_intelligence") },
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                AiGlowCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onNavigate("personality_analysis") }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(aiColors.accentCyan.copy(alpha = 0.14f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Rounded.Psychology, contentDescription = null, tint = aiColors.accentCyan)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Personality Estimate: Strategic-Reflective",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Tap to explore 5-trait radar & learning style",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Open Personality Analysis",
                            tint = aiColors.accentCyan,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // 4. TODAY'S PLAN (TIMELINE VIEW)
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Today's Plan",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "$completedTasks of $totalTasks anchors completed",
                            style = MaterialTheme.typography.labelSmall,
                            color = aiColors.accentCyan
                        )
                    }
                    TextButton(onClick = { onNavigate("daily_coach") }) {
                        Text("Open Coach", color = aiColors.accentBlue)
                    }
                }
                AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                    val planItems = if (tasks.isNotEmpty()) tasks.take(4) else listOf(
                        DailyTask(id = "p1", title = "Morning Activity: Sunlight Walk", timeSlot = "07:30 AM", category = "Movement"),
                        DailyTask(id = "p2", title = "Learning Session: Deep Focus", timeSlot = "10:00 AM", category = "Learning"),
                        DailyTask(id = "p3", title = "Movement Break: Mobility Flow", timeSlot = "02:30 PM", category = "Wellness"),
                        DailyTask(id = "p4", title = "Evening Reflection & Wind-Down", timeSlot = "09:15 PM", category = "Mindfulness")
                    )
                    planItems.forEachIndexed { idx, task ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { if (tasks.isNotEmpty()) onToggleTask(task) else onNavigate("daily_coach") }
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.width(24.dp)
                            ) {
                                Icon(
                                    imageVector = if (task.completed) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                    contentDescription = "Toggle task",
                                    tint = if (task.completed) aiColors.accentEmerald else aiColors.accentBlue,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = task.title,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (task.completed) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                                    textDecoration = if (task.completed) TextDecoration.LineThrough else TextDecoration.None
                                )
                                Text(
                                    text = "${task.category} • ${task.durationMin} min",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (task.completed) aiColors.accentEmerald.copy(alpha = 0.14f) else aiColors.accentBlue.copy(alpha = 0.12f)
                            ) {
                                Text(
                                    text = task.timeSlot,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (task.completed) aiColors.accentEmerald else aiColors.accentBlue,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                        if (idx < planItems.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 34.dp)
                                    .height(1.dp)
                                    .background(aiColors.cardBorder.copy(alpha = 0.7f))
                            )
                        }
                    }
                }
            }

            // 5. AI INSIGHTS CARDS
            item {
                Text(
                    text = "AI Insights",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ExpandableAiCard(
                        title = "Your Lifestyle Trends",
                        badge = "Lifestyle Analyzer",
                        summary = "Morning consistency is lifting daytime focus by an estimated 14%.",
                        details = "Pairing early hydration (${waterMl}ml today) with a 20-minute sunlight walk keeps afternoon energy steadier.",
                        testTag = "insight_card_lifestyle"
                    )
                    ExpandableAiCard(
                        title = "Your Habit Progress",
                        badge = "Habit Analyzer",
                        summary = "$completedTasks of $totalTasks routine anchors completed today.",
                        details = "Keep short 15-minute mobility and reflection rituals anchored to existing meals to sustain a 5-day streak.",
                        testTag = "insight_card_habits"
                    )
                    ExpandableAiCard(
                        title = "Your Weekly Goals",
                        badge = "Self-Improvement Coach",
                        summary = "Primary focus: ${(profile?.goals ?: listOf("Fitness", "Wellness", "Productivity")).joinToString(", ")}.",
                        details = "Open Progress & Reports to compare this week against last week or ask your AI Coach for an adjusted routine.",
                        testTag = "insight_card_goals"
                    )
                }
            }

            // 6. QUICK ACCESS AI MODULES GRID (3D FLOATING TILES)
            item {
                Text(
                    text = "Quick Access AI Modules",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                val modules = listOf(
                    ModuleTileSpec("Health", "Energy 8.2/10", Icons.Rounded.Favorite, "health_intelligence", aiColors.accentEmerald),
                    ModuleTileSpec("Fitness", "25m Zone 2", Icons.Rounded.DirectionsRun, "fitness_center", aiColors.accentBlue),
                    ModuleTileSpec("Nutrition", "${waterMl}/${waterTargetMl}ml", Icons.Rounded.Restaurant, "nutrition_center", aiColors.accentAmber),
                    ModuleTileSpec("Sleep", "88% Sync", Icons.Rounded.Bedtime, "sleep_intelligence", aiColors.accentViolet),
                    ModuleTileSpec("Personality", "Trait Radar", Icons.Rounded.Psychology, "personality_analysis", aiColors.accentCyan),
                    ModuleTileSpec("Mood", latestMood?.mood ?: "Focused", Icons.Rounded.Mood, "mental_wellness", aiColors.accentRose),
                    ModuleTileSpec("Productivity", "$completedTasks/$totalTasks Done", Icons.Rounded.Bolt, "daily_coach", ElectricBlue),
                    ModuleTileSpec("Predictions", "30d Forecast", Icons.Rounded.Timeline, "ai_predictions", VioletPrimary)
                )
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    modules.chunked(2).forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowItems.forEach { mod ->
                                QuickModuleTile(
                                    title = mod.title,
                                    subtitle = mod.subtitle,
                                    icon = mod.icon,
                                    accent = mod.accent,
                                    onClick = { onNavigate(mod.route) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("quick_module_${mod.title.lowercase()}")
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }

    if (showNotificationsSheet) {
        ModalBottomSheet(
            onDismissRequest = { showNotificationsSheet = false },
            containerColor = aiColors.cardTop
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "Smart Reminders & Alerts",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "AI-timed nudges aligned to your daily schedule.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(14.dp))
                reminders.forEach { rem ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(rem.title, style = MaterialTheme.typography.bodyMedium)
                            Text(
                                "${rem.time} • ${rem.category}",
                                style = MaterialTheme.typography.bodySmall,
                                color = aiColors.accentCyan
                            )
                        }
                        Switch(
                            checked = rem.enabled,
                            onCheckedChange = { onToggleReminder(rem.id) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
            }
        }
    }
}

private data class ModuleTileSpec(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val route: String,
    val accent: Color
)

@Composable
private fun MiniStatusBadge(text: String, accent: Color) {
    Surface(
        shape = RoundedCornerShape(99.dp),
        color = accent.copy(alpha = 0.12f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.32f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = accent,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
private fun OverviewSparkCard(
    title: String,
    value: String,
    subtitle: String,
    sparkValues: List<Float>,
    accent: Color,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    AiGlowCard(modifier = modifier, onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.size(18.dp))
            }
            MiniSparkline(
                values = sparkValues,
                color = accent,
                modifier = Modifier
                    .width(56.dp)
                    .height(22.dp)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(value, style = MaterialTheme.typography.headlineMedium, color = accent, fontWeight = FontWeight.Bold)
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun QuickModuleTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val aiColors = AiThemeColors
    val shape = RoundedCornerShape(18.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val tileScale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "moduleTileScale"
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = tileScale
                scaleY = tileScale
                rotationX = if (pressed) 3f else 0f
                translationY = if (pressed) 2f else 0f
                cameraDistance = 12f * density
            }
            .shadow(
                elevation = if (pressed) 3.dp else 8.dp,
                shape = shape,
                ambientColor = accent.copy(alpha = 0.20f),
                spotColor = accent.copy(alpha = 0.25f)
            )
            .background(aiColors.cardBevelBottom.copy(alpha = if (aiColors.isDark) 0.85f else 0.72f), shape)
            .padding(bottom = if (pressed) 1.dp else 3.dp)
            .clip(shape)
            .background(Brush.verticalGradient(listOf(aiColors.cardTop, aiColors.cardBottom)), shape)
            .border(1.dp, accent.copy(alpha = 0.32f), shape)
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = onClick
            )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.linearGradient(listOf(accent.copy(alpha = 0.22f), accent.copy(alpha = 0.08f)))
                    )
                    .border(1.dp, accent.copy(alpha = 0.35f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.size(21.dp))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = accent,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

// BOTTOM NAV TAB 2: INSIGHTS HUB (Routes to Personality, Health, Predictions + 7 Additional Modules)
@Composable
fun InsightsHubScreen(
    profile: UserProfile?,
    tasks: List<DailyTask>,
    moodLogs: List<MoodLog>,
    onNavigate: (String) -> Unit
) {
    val aiColors = AiThemeColors
    CosmicBackground {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("insights_hub_list"),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(99.dp),
                    color = aiColors.accentViolet.copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, aiColors.accentViolet.copy(alpha = 0.35f))
                ) {
                    Text(
                        text = "LIVE INTELLIGENCE MATRIX",
                        style = MaterialTheme.typography.labelSmall,
                        color = aiColors.accentViolet,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Intelligence Hub",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Deep AI estimates across personality, wellness, habits, learning, and future trends.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                InsightNavCard(
                    title = "Personality Analysis",
                    subtitle = "Radar traits, communication style, strengths & growth areas (estimates)",
                    icon = Icons.Rounded.Psychology,
                    accent = aiColors.accentCyan,
                    onClick = { onNavigate("personality_analysis") },
                    testTag = "hub_personality_card"
                )
            }
            item {
                InsightNavCard(
                    title = "Health & Body Wellness Intelligence",
                    subtitle = "Energy trends, sleep patterns, wellness history & non-medical tips",
                    icon = Icons.Rounded.Favorite,
                    accent = aiColors.accentEmerald,
                    onClick = { onNavigate("health_intelligence") },
                    testTag = "hub_health_card"
                )
            }
            item {
                InsightNavCard(
                    title = "AI Future Predictions",
                    subtitle = "30-day lifestyle trajectory, habit consistency & goal estimates",
                    icon = Icons.Rounded.Timeline,
                    accent = aiColors.accentViolet,
                    onClick = { onNavigate("ai_predictions") },
                    testTag = "hub_predictions_card"
                )
            }
            item {
                InsightNavCard(
                    title = "Sleep Intelligence",
                    subtitle = "Sleep schedule, consistency score & AI wind-down coaching",
                    icon = Icons.Rounded.Bedtime,
                    accent = aiColors.accentBlue,
                    onClick = { onNavigate("sleep_intelligence") },
                    testTag = "hub_sleep_card"
                )
            }
            item {
                InsightNavCard(
                    title = "Mental Wellness & Mindfulness",
                    subtitle = "Mood calendar, stress tracking, journaling & guided calming breath",
                    icon = Icons.Rounded.SelfImprovement,
                    accent = aiColors.accentRose,
                    onClick = { onNavigate("mental_wellness") },
                    testTag = "hub_mental_card"
                )
            }
            item {
                Text(
                    text = "Integrated AI Intelligence Modules",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                val completed = tasks.count { it.completed }
                ExpandableAiCard(
                    title = "Habit Analyzer & Lifestyle Analyzer",
                    badge = "Module 1 & 4",
                    summary = "${completed}/${tasks.size.coerceAtLeast(1)} daily anchors completed • ${profile?.dailyRoutine ?: "Structured Morning"}",
                    details = "Your highest completion rate occurs during Morning Focus blocks. Keep micro-habits under 20 minutes for maximum consistency.",
                    testTag = "module_habit_analyzer"
                )
                Spacer(modifier = Modifier.height(10.dp))
                ExpandableAiCard(
                    title = "Learning Intelligence",
                    badge = "Module 3 • ${profile?.learningStyle ?: "Visual & Interactive"}",
                    summary = "Best retention window estimated between 9:30 AM – 11:30 AM.",
                    details = "Recommended cadence: 25-minute active recall sprints paired with brief visual summaries in your AI Coach chat.",
                    testTag = "module_learning_intel"
                )
                Spacer(modifier = Modifier.height(10.dp))
                ExpandableAiCard(
                    title = "Self-Improvement & Productivity Coach",
                    badge = "Module 2 & 7 • ${moodLogs.size} reflections logged",
                    summary = "Combine daily mood awareness with structured Afternoon resets.",
                    details = "Open the Daily Life Coach to generate a custom AI schedule or review weekly growth in Progress & Reports.",
                    testTag = "module_self_improvement"
                )
            }
        }
    }
}

@Composable
private fun InsightNavCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    testTag: String
) {
    AiGlowCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(accent.copy(alpha = 0.14f))
                    .border(1.dp, accent.copy(alpha = 0.35f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Open $title",
                tint = accent
            )
        }
    }
}
