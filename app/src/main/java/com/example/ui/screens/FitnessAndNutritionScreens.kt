package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ActivityLog
import com.example.data.ExerciseTemplate
import com.example.data.MealItem
import com.example.data.SampleCatalog
import com.example.data.UserProfile
import com.example.ui.AiInsightState
import com.example.ui.components.AiGlowCard
import com.example.ui.components.AiInsightOutputCard
import com.example.ui.components.CosmicBackground
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.WeeklyBarChart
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

// SCREEN 08: FITNESS CENTER
@Composable
fun FitnessCenterScreen(
    activityLogs: List<ActivityLog>,
    onLogActivity: (String, String, Long, String) -> Unit,
    onBack: () -> Unit
) {
    val categories = listOf("All", "Walking", "Strength", "Mobility", "Flexibility", "Recovery")
    var selectedCategory by remember { mutableStateOf("All") }
    var activeExercise by remember { mutableStateOf<ExerciseTemplate?>(null) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }
    var expandedId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(activeExercise) {
        if (activeExercise != null) {
            elapsedSeconds = 0
            while (true) {
                delay(1000L)
                elapsedSeconds += 1
            }
        }
    }

    val filteredExercises = remember(selectedCategory) {
        if (selectedCategory == "All") SampleCatalog.exerciseLibrary
        else SampleCatalog.exerciseLibrary.filter { it.category == selectedCategory }
    }

    CosmicBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            SubScreenTopBar(
                title = "Fitness Center",
                subtitle = "Personalized Activity Planner",
                onBack = onBack
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .clip(RoundedCornerShape(22.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_fitness_hero),
                            contentDescription = "Fitness studio hero",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.Transparent, Color(0xD9060B19))
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(99.dp),
                                color = ElectricBlue.copy(alpha = 0.28f),
                                border = BorderStroke(1.dp, CyanGlow.copy(alpha = 0.45f))
                            ) {
                                Text(
                                    text = "ADAPTIVE MOVEMENT STUDIO",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyanGlow,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "5x Weekly Target • Zone 2 & Mobility",
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White
                            )
                        }
                    }
                }

                // Active Timer Banner if running
                if (activeExercise != null) {
                    val ex = activeExercise!!
                    item {
                        AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("ACTIVE SESSION", style = MaterialTheme.typography.labelSmall, color = EmeraldSuccess)
                                    Text(ex.name, style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        text = String.format("%02d:%02d elapsed • Target %d min", elapsedSeconds / 60, elapsedSeconds % 60, ex.durationMin),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = CyanGlow
                                    )
                                }
                                Button(
                                    onClick = {
                                        onLogActivity(ex.name, ex.category, ex.durationMin.toLong(), ex.difficulty)
                                        activeExercise = null
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Rounded.Stop, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Finish & Log")
                                }
                            }
                        }
                    }
                }

                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                        Text("Today's Activity Plan & Weekly Minutes", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Weekly Goal: 5 movement sessions • ${activityLogs.size} custom logs saved",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        WeeklyBarChart(bars = SampleCatalog.weeklyActivityMinutes, maxVal = 65f)
                    }
                }

                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(categories) { cat ->
                            FilterChip(
                                selected = selectedCategory == cat,
                                onClick = { selectedCategory = cat },
                                label = { Text(cat) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = ElectricBlue.copy(alpha = 0.22f),
                                    selectedLabelColor = AiThemeColors.accentBlue,
                                    containerColor = AiThemeColors.cardTop
                                )
                            )
                        }
                    }
                }

                items(filteredExercises, key = { it.id }) { ex ->
                    val isExpanded = expandedId == ex.id
                    AiGlowCard(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { expandedId = if (isExpanded) null else ex.id }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "${ex.category.uppercase()} • ${ex.durationMin} MIN • ${ex.difficulty}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyanGlow
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(ex.name, style = MaterialTheme.typography.titleMedium)
                            }
                            Button(
                                onClick = { activeExercise = ex },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                                modifier = Modifier.testTag("start_exercise_${ex.id}")
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Start")
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            ex.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        AnimatedVisibility(visible = isExpanded) {
                            Column(modifier = Modifier.padding(top = 10.dp)) {
                                Text("Instructions:", style = MaterialTheme.typography.labelMedium, color = ElectricBlueBright)
                                Spacer(modifier = Modifier.height(4.dp))
                                ex.instructions.forEachIndexed { idx, step ->
                                    Text("${idx + 1}. $step", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }

                if (activityLogs.isNotEmpty()) {
                    item {
                        Text("Recent Activity History", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(6.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            activityLogs.take(5).forEach { log ->
                                AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(log.title, style = MaterialTheme.typography.titleSmall)
                                            Text(
                                                "${log.category} • ${log.durationMin} min • ${log.difficulty}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Icon(Icons.Rounded.CheckCircle, contentDescription = "Completed", tint = EmeraldSuccess)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// SCREEN 09: NUTRITION CENTER
@Composable
fun NutritionCenterScreen(
    profile: UserProfile?,
    mealAiState: AiInsightState,
    onAdjustWater: (Long) -> Unit,
    onRequestAiMeals: () -> Unit,
    onBack: () -> Unit
) {
    val mealTypes = listOf("All", "Breakfast", "Lunch", "Dinner", "Snacks")
    var selectedMealType by remember { mutableStateOf("All") }
    var showWeeklyPlanner by remember { mutableStateOf(false) }
    var expandedMealId by remember { mutableStateOf<String?>(null) }

    val waterMl = profile?.waterIntakeMl ?: 1500L
    val waterTarget = profile?.waterTargetMl ?: 2500L
    val waterRatio = (waterMl.toFloat() / waterTarget.toFloat()).coerceIn(0f, 1f)

    val filteredMeals = remember(selectedMealType) {
        if (selectedMealType == "All") SampleCatalog.defaultMeals
        else SampleCatalog.defaultMeals.filter { it.mealType == selectedMealType }
    }

    CosmicBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            SubScreenTopBar(
                title = "Nutrition Center",
                subtitle = "Meals, Hydration & AI Swaps",
                onBack = onBack
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(172.dp)
                            .clip(RoundedCornerShape(22.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_nutrition_bowl),
                            contentDescription = "Balanced salmon quinoa bowl",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.Transparent, Color(0xD9060B19))
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(99.dp),
                                color = AmberWarning.copy(alpha = 0.25f),
                                border = BorderStroke(1.dp, AmberWarning.copy(alpha = 0.5f))
                            ) {
                                Text(
                                    text = "BALANCED FUEL ENGINE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = AmberWarning,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${profile?.foodPreferences?.joinToString(" • ") ?: "Mediterranean • High Protein"}",
                                style = MaterialTheme.typography.titleSmall,
                                color = Color.White
                            )
                        }
                    }
                }

                // Hydration Tracking Card
                item {
                    AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.WaterDrop, contentDescription = null, tint = CyanGlow)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Hydration Tracking", style = MaterialTheme.typography.titleMedium)
                            }
                            Text("$waterMl / $waterTarget ml", style = MaterialTheme.typography.labelMedium, color = CyanGlow)
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { waterRatio },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = AiThemeColors.accentCyan,
                            trackColor = AiThemeColors.cardBorder.copy(alpha = 0.5f)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onAdjustWater(-250L) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .testTag("water_minus_btn"),
                                border = BorderStroke(1.dp, AiThemeColors.cardBorder),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Rounded.Remove, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("250 ml")
                            }
                            Button(
                                onClick = { onAdjustWater(250L) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .testTag("water_plus_btn"),
                                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("250 ml")
                            }
                        }
                    }
                }

                // Filter Tabs & Weekly Planner toggle
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Today's Meal Suggestions", style = MaterialTheme.typography.titleMedium)
                        OutlinedButton(
                            onClick = { showWeeklyPlanner = !showWeeklyPlanner },
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, VioletBright.copy(alpha = 0.5f))
                        ) {
                            Text(if (showWeeklyPlanner) "Today's Meals" else "Weekly Planner", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(mealTypes) { type ->
                            FilterChip(
                                selected = selectedMealType == type,
                                onClick = { selectedMealType = type },
                                label = { Text(type) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = AmberWarning.copy(alpha = 0.22f),
                                    selectedLabelColor = AmberWarning,
                                    containerColor = AiThemeColors.cardTop
                                )
                            )
                        }
                    }
                }

                if (showWeeklyPlanner) {
                    item {
                        AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                            Text("Weekly Meal Planner", style = MaterialTheme.typography.titleMedium, color = VioletBright)
                            Spacer(modifier = Modifier.height(8.dp))
                            listOf(
                                "Mon–Tue" to "High-protein Greek bowls + Salmon Quinoa + Herb Chicken",
                                "Wed–Thu" to "Oat chia pudding + Mediterranean chickpea wrap + Baked cod",
                                "Fri–Sun" to "Avocado eggs + Harvest grain bowl + Light vegetable stir-fry"
                            ).forEach { (days, plan) ->
                                Text(days, style = MaterialTheme.typography.labelMedium, color = CyanGlow)
                                Text(plan, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(modifier = Modifier.height(6.dp))
                            }
                        }
                    }
                }

                items(filteredMeals, key = { it.id }) { meal ->
                    MealDetailCard(
                        meal = meal,
                        expanded = expandedMealId == meal.id,
                        onToggleExpand = { expandedMealId = if (expandedMealId == meal.id) null else meal.id }
                    )
                }

                item {
                    Button(
                        onClick = onRequestAiMeals,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("ai_meal_suggestions_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VioletPrimary, contentColor = Color.White)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Generate AI Meal Suggestions")
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    AiInsightOutputCard(
                        title = "AI Personalized Meal Ideas",
                        state = mealAiState,
                        onRetry = onRequestAiMeals
                    )
                }
            }
        }
    }
}

@Composable
private fun MealDetailCard(
    meal: MealItem,
    expanded: Boolean,
    onToggleExpand: () -> Unit
) {
    AiGlowCard(modifier = Modifier.fillMaxWidth(), onClick = onToggleExpand) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(meal.mealType.uppercase(), style = MaterialTheme.typography.labelSmall, color = AmberWarning)
                Text(meal.name, style = MaterialTheme.typography.titleMedium)
            }
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = ElectricBlue.copy(alpha = 0.2f)
            ) {
                Text(
                    "${meal.calories} kcal",
                    style = MaterialTheme.typography.labelMedium,
                    color = ElectricBlueBright,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(meal.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MacroPill("P ${meal.proteinG}g", AiThemeColors.accentCyan)
            MacroPill("C ${meal.carbsG}g", AiThemeColors.accentBlue)
            MacroPill("F ${meal.fatG}g", AiThemeColors.accentViolet)
        }
        AnimatedVisibility(visible = expanded) {
            Column(modifier = Modifier.padding(top = 10.dp)) {
                Text("Ingredients:", style = MaterialTheme.typography.labelMedium, color = ElectricBlueBright)
                Text(
                    meal.ingredients.joinToString(" • "),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text("Healthy Alternative:", style = MaterialTheme.typography.labelMedium, color = EmeraldSuccess)
                Text(
                    meal.healthyAlternative,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun MacroPill(text: String, accent: Color) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = accent.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = accent,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}
