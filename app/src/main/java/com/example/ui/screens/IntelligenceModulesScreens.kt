package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.ActivityLog
import com.example.data.DailyTask
import com.example.data.SampleCatalog
import com.example.data.UserProfile
import com.example.ui.AiInsightState
import com.example.ui.components.AiGlowCard
import com.example.ui.components.AiInsightOutputCard
import com.example.ui.components.CosmicBackground
import com.example.ui.components.DisclaimerBanner
import com.example.ui.components.ExpandableAiCard
import com.example.ui.components.MetricPill
import com.example.ui.components.PersonalityRadarChart
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.TrendLineChart
import com.example.ui.theme.AiThemeColors
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricBlueBright
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.VioletBright
import com.example.ui.theme.VioletPrimary
import kotlin.math.roundToInt

// SCREEN 06: PERSONALITY ANALYSIS
@Composable
fun PersonalityAnalysisScreen(
    profile: UserProfile?,
    onBack: () -> Unit
) {
    val traits = SampleCatalog.personalityTraits
    CosmicBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            SubScreenTopBar(
                title = "Personality Analysis",
                subtitle = "Personal Intelligence Estimates",
                onBack = onBack
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    DisclaimerBanner(
                        text = "Estimate Notice: These personality patterns are AI-generated estimates derived from your onboarding preferences and habits — not definitive psychological judgments."
                    )
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                        Text("Trait Radar Overview", style = MaterialTheme.typography.titleMedium, color = AiThemeColors.accentCyan)
                        Spacer(modifier = Modifier.height(6.dp))
                        PersonalityRadarChart(traits = traits)
                    }
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                        Text("Personality Overview", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "You show a balanced Strategic-Reflective pattern: preferring clear daily structure (${profile?.dailyRoutine ?: "Structured Morning"}) while staying adaptable and curiosity-driven.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                item {
                    ExpandableAiCard(
                        title = "Communication & Decision-Making Style",
                        badge = "Estimated Pattern",
                        summary = "Direct, structured communicator who weighs evidence alongside personal values.",
                        details = "You tend to prefer concise action steps over vague brainstorms, and make strongest decisions in calm morning windows.",
                        testTag = "personality_comm_card"
                    )
                }

                item {
                    ExpandableAiCard(
                        title = "Learning & Motivation Style",
                        badge = profile?.learningStyle ?: "Visual & Interactive",
                        summary = "Intrinsic momentum fueled by visible streaks and tangible skill mastery.",
                        details = "Short 25-minute visual or hands-on sprints maintain engagement much better than passive long-form lectures.",
                        testTag = "personality_learning_card"
                    )
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                        Text("Personal Strengths & Growth", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(10.dp))
                        traits.forEach { trait ->
                            Column(modifier = Modifier.padding(vertical = 6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(trait.label, style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        "${(trait.score * 100).toInt()}% est.",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = AiThemeColors.accentCyan
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                LinearProgressIndicator(
                                    progress = { trait.score },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(4.dp)),
                                    color = ElectricBlueBright,
                                    trackColor = AiThemeColors.cardBorder.copy(alpha = 0.5f)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    trait.summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                item {
                    ExpandableAiCard(
                        title = "Development Opportunities",
                        badge = "Coach Recommendation",
                        summary = "Protect afternoon transition buffers to prevent over-scheduling.",
                        details = "Scheduling a 10-minute breath or mobility pause around 2:30 PM keeps analytical precision steady without evening fatigue.",
                        testTag = "personality_growth_card"
                    )
                }
            }
        }
    }
}

// SCREEN 07: HEALTH INTELLIGENCE
@Composable
fun HealthIntelligenceScreen(
    profile: UserProfile?,
    activityLogs: List<ActivityLog>,
    wellnessAiState: AiInsightState,
    onRequestAiRecommendations: () -> Unit,
    onBack: () -> Unit
) {
    var todayEnergy by remember { mutableFloatStateOf(7.8f) }

    CosmicBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            SubScreenTopBar(
                title = "Health Intelligence",
                subtitle = "Body Wellness & Lifestyle Trends",
                onBack = onBack
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    DisclaimerBanner(
                        text = "Wellness Guidance Only: Values shown are personal lifestyle tracking summaries — not medical diagnoses or clinical risk scores. Consult a healthcare professional for medical advice."
                    )
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                        Text("Wellness Overview", style = MaterialTheme.typography.titleMedium, color = EmeraldSuccess)
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            MetricPill(
                                label = "Hydration",
                                value = "${profile?.waterIntakeMl ?: 1500} ml",
                                accent = AiThemeColors.accentCyan,
                                modifier = Modifier.weight(1f)
                            )
                            MetricPill(
                                label = "Active Sessions",
                                value = "${activityLogs.size + 4} / wk",
                                accent = AiThemeColors.accentEmerald,
                                modifier = Modifier.weight(1f)
                            )
                            MetricPill(
                                label = "Sleep Avg",
                                value = "7.6 hrs",
                                accent = AiThemeColors.accentViolet,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Daily Energy Tracking", style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = "${((todayEnergy * 10).roundToInt() / 10.0)} / 10",
                                style = MaterialTheme.typography.labelMedium,
                                color = AmberWarning
                            )
                        }
                        Slider(
                            value = todayEnergy,
                            onValueChange = { todayEnergy = it },
                            valueRange = 1f..10f,
                            colors = SliderDefaults.colors(
                                thumbColor = AiThemeColors.accentCyan,
                                activeTrackColor = ElectricBlueBright
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        TrendLineChart(
                            points = SampleCatalog.weeklyEnergyLevels.dropLast(1) + ("Sun" to todayEnergy),
                            maxVal = 10f,
                            lineColor = AiThemeColors.accentEmerald,
                            fillColor = AiThemeColors.accentCyan
                        )
                    }
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                        Text("Weekly Trends & Historical Comparison", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "• Activity Consistency: +12% more active minutes compared to last week.\n" +
                                "• Sleep Pattern: Midweek dip (6.8h Wed) recovered with 8.3h Saturday rest.\n" +
                                "• Body Wellness: Hydration and mobility breaks correlate with higher afternoon energy.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                item {
                    ExpandableAiCard(
                        title = "General Health Education & Consultation",
                        badge = "Educational Guide",
                        summary = "Foundational pillars: regular movement, balanced hydration, steady sleep, and stress recovery.",
                        details = "General wellness habits support daily vitality. If you experience persistent fatigue, pain, or sleep disruption, schedule an evaluation with a licensed physician or qualified clinician.",
                        testTag = "health_education_card"
                    )
                }

                item {
                    Button(
                        onClick = onRequestAiRecommendations,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("ai_wellness_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue, contentColor = Color.White)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Get AI Wellness Recommendations")
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    AiInsightOutputCard(
                        title = "AI Wellness Recommendations",
                        state = wellnessAiState,
                        onRetry = onRequestAiRecommendations
                    )
                }
            }
        }
    }
}

// SCREEN 13: AI FUTURE PREDICTIONS
@Composable
fun AiPredictionsScreen(
    profile: UserProfile?,
    tasks: List<DailyTask>,
    predictionAiState: AiInsightState,
    onRequestPredictions: () -> Unit,
    onBack: () -> Unit
) {
    val completed = tasks.count { it.completed }
    val completionPct = if (tasks.isEmpty()) 72 else ((completed.toFloat() / tasks.size) * 100).toInt()
    val trajectoryPoints = listOf(
        "Now" to completionPct.toFloat().coerceAtLeast(55f),
        "Wk 1" to (completionPct + 6).coerceAtMost(92).toFloat(),
        "Wk 2" to (completionPct + 11).coerceAtMost(94).toFloat(),
        "Wk 3" to (completionPct + 15).coerceAtMost(96).toFloat(),
        "Day 30" to (completionPct + 18).coerceAtMost(98).toFloat()
    )

    CosmicBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            SubScreenTopBar(
                title = "AI Future Predictions",
                subtitle = "30-Day Trend Projections",
                onBack = onBack
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    DisclaimerBanner(
                        text = "Estimate Notice: Predictions are statistical and AI estimates based on your available check-in and routine data — not guaranteed future outcomes."
                    )
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Lifestyle Trend Projection", style = MaterialTheme.typography.titleMedium, color = AiThemeColors.accentCyan)
                            Text("Confidence: 78% est.", style = MaterialTheme.typography.labelMedium, color = AiThemeColors.accentViolet)
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        TrendLineChart(
                            points = trajectoryPoints,
                            maxVal = 100f,
                            lineColor = AiThemeColors.accentCyan,
                            fillColor = VioletPrimary
                        )
                    }
                }

                item {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        MetricPill(
                            label = "Habit Consistency",
                            value = "+18% est.",
                            accent = EmeraldSuccess,
                            modifier = Modifier.weight(1f)
                        )
                        MetricPill(
                            label = "Goal Pace",
                            value = "${(profile?.goals?.size ?: 3)} Active",
                            accent = ElectricBlueBright,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                item {
                    ExpandableAiCard(
                        title = "Historical Data Used & AI Explanation",
                        badge = "Transparency",
                        summary = "Uses your routine task completions (${completed}/${tasks.size.coerceAtLeast(1)}), sleep target (${profile?.sleepSchedule ?: "11 PM - 6:45 AM"}), and activity level.",
                        details = "As you log more daily check-ins, workouts, and sleep ratings over 14+ days, projection confidence tightens around your real cadence.",
                        testTag = "prediction_explanation_card"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    ExpandableAiCard(
                        title = "Potential Improvement Areas",
                        badge = "Opportunity Window",
                        summary = "Midweek afternoon focus and consistent bedtime wind-down offer the highest leverage.",
                        details = "Protecting a 15-minute afternoon reset and keeping bedtime within a 30-minute window can elevate next-day energy stability.",
                        testTag = "prediction_improvement_card"
                    )
                }

                item {
                    Button(
                        onClick = onRequestPredictions,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("ai_generate_prediction_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary, contentColor = Color.White)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Run Fresh AI Projection")
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    AiInsightOutputCard(
                        title = "AI 30-Day Estimate",
                        state = predictionAiState,
                        onRetry = onRequestPredictions
                    )
                }
            }
        }
    }
}
