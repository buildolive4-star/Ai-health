package com.example.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

data class GeneratedTaskSpec(
    val title: String,
    val timeSlot: String,
    val period: String,
    val category: String,
    val durationMin: Long
)

class PersonalAiCoachEngine {

    fun streamCoachResponse(
        userPrompt: String,
        profile: UserProfile?,
        tasks: List<DailyTask>,
        moods: List<MoodLog>
    ): Flow<String> = flow {
        val fullReply = buildContextualReply(userPrompt, profile, tasks, moods)
        val words = fullReply.split(" ")
        val sb = StringBuilder()
        for (i in words.indices) {
            if (i > 0) sb.append(" ")
            sb.append(words[i])
            if (i % 4 == 0 || i == words.lastIndex) {
                emit(sb.toString())
                delay(35L)
            }
        }
    }

    suspend fun generateQuickInsight(kind: String, profile: UserProfile?, tasks: List<DailyTask>): String {
        delay(450L)
        val name = profile?.displayName?.substringBefore(" ") ?: "Alex"
        val goals = (profile?.goals ?: listOf("Fitness", "Wellness", "Productivity")).joinToString(", ")
        val sleep = profile?.sleepSchedule ?: "11:00 PM - 6:45 AM"
        val foods = (profile?.foodPreferences ?: listOf("Mediterranean", "High Protein")).joinToString(", ")
        val done = tasks.count { it.completed }
        val total = tasks.size.coerceAtLeast(1)

        return when (kind) {
            "meals" -> "Personalized ideas for $name ($foods):\n" +
                "• Breakfast: Chia-hemp Greek yogurt parfait with blueberries & walnuts.\n" +
                "• Lunch: Grilled salmon (or spiced chickpeas) over quinoa with lemon-tahini greens.\n" +
                "• Dinner: Light herb-roasted vegetables with lean protein to support overnight recovery."
            "sleep" -> "Sleep Coaching Estimate for $sleep:\n" +
                "• Anchor your wake time within +/- 20 minutes daily to strengthen circadian consistency.\n" +
                "• Dim screens 45 minutes prior and pair with a 5-minute breathing unwind.\n" +
                "• Keep caffeine earlier than 2:00 PM for deeper restorative rest."
            "wellness" -> "Lifestyle Wellness Guidance for $name:\n" +
                "• Hydration: Aim to reach ${profile?.waterTargetMl ?: 2500} ml steadily before evening.\n" +
                "• Movement: Add one 10-minute afternoon posture/mobility reset between work blocks.\n" +
                "• Note: These are general lifestyle estimates, not medical diagnoses."
            "predictions" -> "30-Day Trend Estimate (78% confidence estimate):\n" +
                "• Completing $done/$total daily anchors puts you on pace for +18% habit consistency over 4 weeks.\n" +
                "• Highest leverage improvement: Protecting your afternoon break and bedtime buffer.\n" +
                "• Note: Estimates reflect current patterns, not guaranteed outcomes."
            "summary" -> "Concise Personal AI Profile Summary for $name:\n" +
                "Focused on $goals with a ${profile?.dailyRoutine ?: "Structured Morning"} cadence. Learns best through ${profile?.learningStyle ?: "Visual & Interactive"} sessions and thrives with consistent movement and restorative sleep."
            else -> "Progress Summary for $name:\n" +
                "• Routine Momentum: $done of $total planned tasks completed.\n" +
                "• Top Alignment: Morning movement and hydration habits are anchoring steady energy.\n" +
                "• Next Focus: Keep evening reflection consistent to sustain weekly progress."
        }
    }

    suspend fun generateDailyPlan(profile: UserProfile?): Pair<String, List<GeneratedTaskSpec>> {
        delay(500L)
        val name = profile?.displayName?.substringBefore(" ") ?: "Alex"
        val specs = listOf(
            GeneratedTaskSpec("Hydrate 500ml & Sunlight Mobility", "07:15 AM", "Morning", "Wellness", 15L),
            GeneratedTaskSpec("Deep Focus Sprint (${profile?.learningStyle ?: "Visual"})", "09:30 AM", "Morning", "Productivity", 45L),
            GeneratedTaskSpec("Zone 2 Brisk Walk & Posture Reset", "01:45 PM", "Afternoon", "Movement", 25L),
            GeneratedTaskSpec("Digital Sunset & Evening Reflection", "09:30 PM", "Evening", "Mindfulness", 15L)
        )
        return "Generated a balanced 4-step routine tailored for $name." to specs
    }

    private fun buildContextualReply(
        prompt: String,
        profile: UserProfile?,
        tasks: List<DailyTask>,
        moods: List<MoodLog>
    ): String {
        val q = prompt.lowercase()
        val name = profile?.displayName?.substringBefore(" ") ?: "Alex"
        val goals = (profile?.goals ?: listOf("Fitness", "Wellness", "Productivity")).joinToString(", ")
        val done = tasks.count { it.completed }
        val total = tasks.size.coerceAtLeast(1)
        val latestMood = moods.firstOrNull()?.mood ?: "Focused"

        return when {
            "lifestyle" in q -> "Here is your Lifestyle Snapshot, $name:\n" +
                "• Routine Rhythm: ${profile?.dailyRoutine ?: "Structured Morning Focus"} (${done}/$total tasks completed today).\n" +
                "• Hydration: ${profile?.waterIntakeMl ?: 1500}/${profile?.waterTargetMl ?: 2500} ml.\n" +
                "• Sleep Target: ${profile?.sleepSchedule ?: "11:00 PM - 6:45 AM"}.\n" +
                "Recommendation: Protect a 15-minute afternoon mobility reset to keep energy steady."
            "routine" in q || "day" in q -> "Suggested Daily Flow for $name:\n" +
                "1. Morning (07:30 AM): 20m sunlight walk + 500ml water.\n" +
                "2. Focus Block (09:30 AM): 45m deep work aligned with $goals.\n" +
                "3. Afternoon (02:30 PM): 15m thoracic mobility & healthy snack.\n" +
                "4. Evening (09:15 PM): Screen wind-down & 5-minute journal check-in."
            "activit" in q || "exercise" in q || "fitness" in q -> "Top Activity Picks for your preferences (${(profile?.exercisePreferences ?: listOf("Walking", "Strength")).joinToString()}):\n" +
                "• Zone 2 Sunlight Brisk Walk (25 min) for steady daytime clarity.\n" +
                "• Thoracic & Hip Mobility Flow (15 min) to counter desk posture.\n" +
                "Tap Fitness on the Dashboard to start a live session timer!"
            "personality" in q -> "Personality Pattern Estimate for $name:\n" +
                "Your profile reflects strong Analytical (84%) and Resilient (81%) traits, paired with a ${profile?.learningStyle ?: "Visual & Interactive"} learning preference. " +
                "Remember, these insights are supportive lifestyle estimates rather than definitive psychological assessments."
            "progress" in q || "weekly" in q -> "Weekly Progress Snapshot:\n" +
                "You have completed $done of $total active daily anchors and logged ${moods.size} mood reflections (latest: $latestMood). " +
                "Your consistency trajectory is trending upward — open Progress & Reports to export your summary."
            "improve" in q -> "Highest-Leverage Improvement Areas for $name:\n" +
                "1. Midday recovery: Add a 10-minute movement break around 2:30 PM.\n" +
                "2. Hydration pacing: Drink 250ml before lunch and mid-afternoon.\n" +
                "3. Sleep buffer: Start dimming lights 45 minutes before ${profile?.sleepSchedule?.substringBefore("-") ?: "11:00 PM"}."
            else -> "Great question, $name! Based on your goals ($goals) and recent mood ($latestMood), focusing on one small 15-minute win right now—such as a hydration refill, a short walk, or checking off your next routine anchor—will build immediate momentum. Would you like me to generate an updated daily schedule or meal suggestion?"
        }
    }
}
