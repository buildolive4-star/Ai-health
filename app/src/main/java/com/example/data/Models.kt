package com.example.data

data class UserProfile(
    val id: String = "local_user",
    val userId: String = "local_user",
    val displayName: String = "Alex Rivera",
    val email: String = "alex.rivera@personalai.app",
    val ageGroup: String = "25-34",
    val preferredLanguage: String = "English",
    val dailyRoutine: String = "Structured Morning Focus",
    val activityLevel: String = "Moderate (3-4x/wk)",
    val sleepSchedule: String = "11:00 PM - 6:45 AM",
    val goals: List<String> = listOf("Fitness", "Wellness", "Productivity"),
    val foodPreferences: List<String> = listOf("Mediterranean", "High Protein"),
    val exercisePreferences: List<String> = listOf("Walking", "Strength", "Mobility"),
    val learningStyle: String = "Visual & Interactive",
    val interests: List<String> = listOf("Longevity", "Mindfulness", "Deep Work"),
    val aiProfileSummary: String = "Structured morning achiever balancing cognitive focus blocks with restorative movement and consistent sleep.",
    val aiPersonalizationConsent: Boolean = true,
    val onboardingCompleted: Boolean = false,
    val darkModeEnabled: Boolean = false,
    val notificationsEnabled: Boolean = true,
    val waterTargetMl: Long = 2500L,
    val waterIntakeMl: Long = 1500L,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

data class DailyTask(
    val id: String = "",
    val userId: String = "local_user",
    val title: String = "",
    val timeSlot: String = "08:00 AM",
    val period: String = "Morning",
    val category: String = "Productivity",
    val completed: Boolean = false,
    val durationMin: Long = 20L,
    val createdAt: Long = System.currentTimeMillis()
)

data class MoodLog(
    val id: String = "",
    val userId: String = "local_user",
    val mood: String = "Focused",
    val stressLevel: Long = 3L,
    val energyLevel: Long = 8L,
    val journalNote: String = "",
    val dateLabel: String = "Today",
    val createdAt: Long = System.currentTimeMillis()
)

data class ActivityLog(
    val id: String = "",
    val userId: String = "local_user",
    val title: String = "",
    val category: String = "Walking",
    val durationMin: Long = 20L,
    val difficulty: String = "Moderate",
    val completed: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

data class ChatMessage(
    val id: String = "",
    val userId: String = "local_user",
    val sender: String = "ai",
    val text: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

data class ExerciseTemplate(
    val id: String,
    val name: String,
    val category: String,
    val durationMin: Int,
    val difficulty: String,
    val description: String,
    val instructions: List<String>
)

data class MealItem(
    val id: String,
    val mealType: String,
    val name: String,
    val description: String,
    val calories: Int,
    val proteinG: Int,
    val carbsG: Int,
    val fatG: Int,
    val ingredients: List<String>,
    val healthyAlternative: String
)

data class PersonalityTrait(
    val label: String,
    val score: Float,
    val summary: String
)

data class SmartReminderItem(
    val id: String,
    val title: String,
    val time: String,
    val category: String,
    val enabled: Boolean
)
