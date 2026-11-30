package com.example.data

object SampleCatalog {

    val exerciseLibrary = listOf(
        ExerciseTemplate(
            id = "ex_walk_zone2",
            name = "Zone 2 Sunlight Brisk Walk",
            category = "Walking",
            durationMin = 25,
            difficulty = "Beginner",
            description = "Steady aerobic pace outdoors to anchor circadian rhythm and elevate daytime clarity.",
            instructions = listOf(
                "Start with 3 minutes of relaxed nasal breathing.",
                "Maintain a conversational brisk pace for 19 minutes.",
                "Cool down for 3 minutes and log your energy level."
            )
        ),
        ExerciseTemplate(
            id = "ex_strength_core",
            name = "Full-Body Functional Strength",
            category = "Strength",
            durationMin = 30,
            difficulty = "Moderate",
            description = "Controlled bodyweight and resistance circuit targeting posture, glutes, and upper back.",
            instructions = listOf(
                "Warm up shoulders and hips for 4 minutes.",
                "Complete 3 rounds: 12 goblet squats, 10 push-ups, 12 rows.",
                "Rest 60 seconds between rounds with deep exhales."
            )
        ),
        ExerciseTemplate(
            id = "ex_mobility_flow",
            name = "Thoracic & Hip Mobility Flow",
            category = "Mobility",
            durationMin = 15,
            difficulty = "Beginner",
            description = "Gentle joint decompression sequence ideal between deep-work desk blocks.",
            instructions = listOf(
                "Perform 6 slow cat-cow spinal waves.",
                "Hold 90/90 hip switches for 45 seconds per side.",
                "Finish with 8 thoracic open-book rotations."
            )
        ),
        ExerciseTemplate(
            id = "ex_flexibility_stretch",
            name = "Evening Unwind Flexibility",
            category = "Flexibility",
            durationMin = 15,
            difficulty = "Beginner",
            description = "Slow myofascial lengthening to lower evening tension before bedtime.",
            instructions = listOf(
                "Seated forward fold with soft knees for 60 seconds.",
                "Supine figure-four stretch for 45 seconds each side.",
                "End with 2 minutes of legs-up-the-wall relaxation."
            )
        ),
        ExerciseTemplate(
            id = "ex_recovery_breath",
            name = "Active Parasympathetic Recovery",
            category = "Recovery",
            durationMin = 12,
            difficulty = "Beginner",
            description = "Restorative breathing and light rhythmic pacing to support nervous system balance.",
            instructions = listOf(
                "Lie flat or sit comfortably with shoulders relaxed.",
                "Inhale for 4 seconds, hold 4 seconds, exhale slowly for 6 seconds.",
                "Repeat for 10 cycles while releasing jaw tension."
            )
        )
    )

    val defaultMeals = listOf(
        MealItem(
            id = "meal_breakfast",
            mealType = "Breakfast",
            name = "Berry Chia Greek Yogurt Bowl",
            description = "High-protein probiotic breakfast balanced with slow-release fiber and antioxidants.",
            calories = 410,
            proteinG = 32,
            carbsG = 38,
            fatG = 14,
            ingredients = listOf("200g Greek yogurt", "1 tbsp chia seeds", "80g blueberries", "20g toasted walnuts", "1 tsp raw honey"),
            healthyAlternative = "Swap Greek yogurt for unsweetened coconut skyr + hemp hearts for a dairy-free option."
        ),
        MealItem(
            id = "meal_lunch",
            mealType = "Lunch",
            name = "Mediterranean Salmon Quinoa Bowl",
            description = "Omega-3 rich grilled salmon paired with tri-color quinoa, avocado, cucumber, and lemon tahini.",
            calories = 580,
            proteinG = 42,
            carbsG = 44,
            fatG = 24,
            ingredients = listOf("150g grilled wild salmon", "120g cooked quinoa", "1/2 avocado", "Cherry tomatoes", "Cucumber & olives", "Lemon tahini drizzle"),
            healthyAlternative = "Replace salmon with herb-marinated grilled tofu or roasted chickpeas for a plant-forward lunch."
        ),
        MealItem(
            id = "meal_dinner",
            mealType = "Dinner",
            name = "Herb Roasted Chicken & Greens",
            description = "Light evening plate designed for steady overnight recovery and comfortable digestion.",
            calories = 490,
            proteinG = 44,
            carbsG = 30,
            fatG = 19,
            ingredients = listOf("160g herb chicken breast", "Roasted broccolini", "Sweet potato cubes", "Extra virgin olive oil", "Garlic & rosemary"),
            healthyAlternative = "Swap chicken breast for baked cod or lentil tempeh skewers."
        ),
        MealItem(
            id = "meal_snacks",
            mealType = "Snacks",
            name = "Matcha Almond & Apple Crunch",
            description = "Clean afternoon focus snack combining crisp apple slices, almond butter, and green tea.",
            calories = 220,
            proteinG = 7,
            carbsG = 22,
            fatG = 12,
            ingredients = listOf("1 crisp honeycrisp apple", "1.5 tbsp raw almond butter", "Cinnamon dusting", "1 cup iced matcha"),
            healthyAlternative = "Try roasted edamame with sea salt or celery with hummus for a savory afternoon lift."
        )
    )

    val personalityTraits = listOf(
        PersonalityTrait("Analytical", 0.84f, "Strong preference for structured patterns, data-backed decisions, and root-cause clarity."),
        PersonalityTrait("Disciplined", 0.79f, "High consistency with morning routines and clear milestone tracking."),
        PersonalityTrait("Creative", 0.72f, "Connects ideas across wellness, technology, and personal growth."),
        PersonalityTrait("Empathetic", 0.76f, "Attentive to emotional energy and collaborative communication."),
        PersonalityTrait("Resilient", 0.81f, "Adapts constructively to schedule shifts using reflective resets.")
    )

    val defaultReminders = listOf(
        SmartReminderItem("rem_1", "Morning Sunlight & Hydration (500ml)", "07:15 AM", "Wellness", true),
        SmartReminderItem("rem_2", "Midday Posture & Mobility Reset", "01:30 PM", "Fitness", true),
        SmartReminderItem("rem_3", "Evening Screen Dimming & Wind-Down", "10:15 PM", "Sleep", true),
        SmartReminderItem("rem_4", "Daily Mood & Gratitude Check-In", "08:45 PM", "Mindfulness", false)
    )

    val weeklySleepHours = listOf(
        "Mon" to 7.2f,
        "Tue" to 7.6f,
        "Wed" to 6.8f,
        "Thu" to 7.9f,
        "Fri" to 7.4f,
        "Sat" to 8.3f,
        "Sun" to 7.8f
    )

    val weeklyEnergyLevels = listOf(
        "Mon" to 7.0f,
        "Tue" to 7.8f,
        "Wed" to 6.9f,
        "Thu" to 8.4f,
        "Fri" to 8.1f,
        "Sat" to 8.7f,
        "Sun" to 8.2f
    )

    val weeklyActivityMinutes = listOf(
        "Mon" to 25f,
        "Tue" to 40f,
        "Wed" to 20f,
        "Thu" to 45f,
        "Fri" to 30f,
        "Sat" to 55f,
        "Sun" to 35f
    )
}
