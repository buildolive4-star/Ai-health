package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.UserProfile
import com.example.ui.components.AiGlowCard
import com.example.ui.components.CosmicBackground
import com.example.ui.components.PulsingOrbRing
import com.example.ui.theme.AiThemeColors
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricBlueBright
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.RoseAlert
import com.example.ui.theme.VioletPrimary

// SCREEN 01: SPLASH & WELCOME
@Composable
fun SplashScreen(
    statusText: String = "Initializing Personal AI Core..."
) {
    CosmicBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            PulsingOrbRing(size = 180.dp) {
                Image(
                    painter = painterResource(id = R.drawable.img_ai_orb_hero),
                    contentDescription = "AI Personal Intelligence Orb",
                    modifier = Modifier
                        .size(134.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                text = "AI PERSONAL",
                style = MaterialTheme.typography.labelLarge,
                color = AiThemeColors.accentCyan
            )
            Text(
                text = "INTELLIGENCE",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Your Life. Your Data. Your Personal AI.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(42.dp))
            CircularProgressIndicator(
                modifier = Modifier.size(34.dp),
                color = ElectricBlueBright,
                trackColor = AiThemeColors.cardBorder,
                strokeWidth = 3.dp
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = statusText,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// SCREEN 02: LOGIN / SIGNUP
@Composable
fun LoginSignupScreen(
    onBack: (() -> Unit)? = null,
    onAuthSuccess: (name: String, email: String) -> Unit
) {
    if (onBack != null) {
        BackHandler { onBack() }
    }
    var isSignUpMode by remember { mutableStateOf(false) }
    var emailOrMobile by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var showForgotDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }

    CosmicBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(12.dp))
                PulsingOrbRing(size = 96.dp) {
                    Image(
                        painter = painterResource(id = R.drawable.img_ai_coach_avatar),
                        contentDescription = "Personal AI emblem",
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = if (isSignUpMode) "Create AI Account" else "Welcome Back",
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Your Life. Your Data. Your Personal AI.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(22.dp))

                Button(
                    onClick = {
                        onAuthSuccess("Alex Rivera", "alex.rivera@personalai.app")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("google_sign_in_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ElectricBlue,
                        contentColor = Color.White
                    )
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Continue with Google",
                        style = MaterialTheme.typography.titleSmall
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = emailOrMobile,
                        onValueChange = {
                            emailOrMobile = it
                            emailError = null
                        },
                        label = { Text("Email / Mobile Number") },
                        leadingIcon = { Icon(Icons.Rounded.Email, contentDescription = null) },
                        isError = emailError != null,
                        supportingText = emailError?.let { err -> { Text(err) } },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("email_input")
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            passwordError = null
                        },
                        label = { Text("Password") },
                        leadingIcon = { Icon(Icons.Rounded.Lock, contentDescription = null) },
                        trailingIcon = {
                            IconButton(onClick = { showPassword = !showPassword }) {
                                Icon(
                                    imageVector = if (showPassword) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = "Toggle password visibility"
                                )
                            }
                        },
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        isError = passwordError != null,
                        supportingText = passwordError?.let { err -> { Text(err) } },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("password_input")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(
                            onClick = { showForgotDialog = true },
                            modifier = Modifier.testTag("forgot_password_button")
                        ) {
                            Text("Forgot Password?", color = ElectricBlueBright)
                        }
                    }

                    Button(
                        onClick = {
                            val trimmed = emailOrMobile.trim()
                            var valid = true
                            if (trimmed.isBlank() || (!trimmed.contains("@") && trimmed.length < 8)) {
                                emailError = "Enter a valid email address or mobile number."
                                valid = false
                            }
                            if (password.length < 6) {
                                passwordError = "Password must be at least 6 characters."
                                valid = false
                            }
                            if (valid) {
                                val derivedName = trimmed.substringBefore("@")
                                    .replace(".", " ")
                                    .replaceFirstChar { it.uppercase() }
                                    .ifBlank { "Alex Rivera" }
                                onAuthSuccess(derivedName, trimmed)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("login_submit_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VioletPrimary,
                            contentColor = Color.White
                        )
                    ) {
                        Text(if (isSignUpMode) "Create Account" else "Login")
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { isSignUpMode = !isSignUpMode },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("toggle_auth_mode_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, AiThemeColors.cardBorder)
                    ) {
                        Text(
                            text = if (isSignUpMode) "Already have an account? Login" else "Create Account",
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                TextButton(
                    onClick = { showPrivacyDialog = true },
                    modifier = Modifier.testTag("privacy_policy_button")
                ) {
                    Icon(
                        Icons.Rounded.PrivacyTip,
                        contentDescription = null,
                        tint = AiThemeColors.accentCyan,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Privacy Policy & Data Protection", color = AiThemeColors.accentCyan)
                }
            }
        }
    }

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            title = { Text("Account Recovery") },
            text = {
                Text(
                    "Enter your email or mobile number and a password (6+ characters), or tap 'Continue with Google' to enter the Personal AI workspace right away."
                )
            },
            confirmButton = {
                TextButton(onClick = { showForgotDialog = false }) { Text("Got it") }
            }
        )
    }

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = { Text("Privacy Policy") },
            text = {
                Text(
                    "Your personal profile, goals, mood reflections, and AI conversations stay private to your session. Wellness, personality, and future insights are supportive estimates and never replace professional medical or psychological care."
                )
            },
            confirmButton = {
                TextButton(onClick = { showPrivacyDialog = false }) { Text("Close") }
            }
        )
    }
}

// SCREEN 03: 5-STEP AI PERSONAL ONBOARDING
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    initialName: String,
    initialEmail: String,
    userId: String,
    onBack: (() -> Unit)? = null,
    onFinishOnboarding: (UserProfile) -> Unit
) {
    if (onBack != null) {
        BackHandler { onBack() }
    }
    var step by remember { mutableIntStateOf(1) }

    // Step 1
    var name by remember { mutableStateOf(initialName.ifBlank { "Alex Rivera" }) }
    var ageGroup by remember { mutableStateOf("25-34") }
    var language by remember { mutableStateOf("English") }

    // Step 2
    var dailyRoutine by remember { mutableStateOf("Structured Morning Focus") }
    var activityLevel by remember { mutableStateOf("Moderate (3-4x/wk)") }
    var sleepSchedule by remember { mutableStateOf("11:00 PM - 6:45 AM") }

    // Step 3
    val selectedGoals = remember { mutableStateListOf("Fitness", "Wellness", "Productivity") }

    // Step 4
    val selectedFoods = remember { mutableStateListOf("Mediterranean", "High Protein") }
    val selectedExercises = remember { mutableStateListOf("Walking", "Strength", "Mobility") }
    var learningStyle by remember { mutableStateOf("Visual & Interactive") }

    // Step 5
    var privacyConsent by remember { mutableStateOf(true) }
    var validationError by remember { mutableStateOf<String?>(null) }

    CosmicBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "AI Personal Setup",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Step $step of 5",
                    style = MaterialTheme.typography.labelMedium,
                    color = AiThemeColors.accentCyan
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            LinearProgressIndicator(
                progress = { step / 5f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape),
                color = ElectricBlueBright,
                trackColor = AiThemeColors.cardBorder.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(18.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                AnimatedContent(targetState = step, label = "onboardingStep") { currentStep ->
                    when (currentStep) {
                        1 -> {
                            Column {
                                Text(
                                    text = "Basic Profile",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Text(
                                    text = "Personalize how your AI Coach addresses and adapts to you.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(18.dp))
                                OutlinedTextField(
                                    value = name,
                                    onValueChange = {
                                        name = it
                                        validationError = null
                                    },
                                    label = { Text("Your Name") },
                                    leadingIcon = { Icon(Icons.Rounded.Person, contentDescription = null) },
                                    singleLine = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("onboarding_name_input")
                                )
                                Spacer(modifier = Modifier.height(18.dp))
                                Text("Age Group", style = MaterialTheme.typography.titleSmall, color = ElectricBlueBright)
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    listOf("18-24", "25-34", "35-44", "45-54", "55+").forEach { option ->
                                        SelectablePill(option, ageGroup == option) { ageGroup = option }
                                    }
                                }
                                Spacer(modifier = Modifier.height(18.dp))
                                Text("Preferred Language", style = MaterialTheme.typography.titleSmall, color = ElectricBlueBright)
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    listOf("English", "Hindi", "Spanish", "French", "German").forEach { option ->
                                        SelectablePill(option, language == option) { language = option }
                                    }
                                }
                            }
                        }
                        2 -> {
                            Column {
                                Text(
                                    text = "Lifestyle Rhythm",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Text(
                                    text = "Help your AI understand your daily energy and recovery windows.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(18.dp))
                                Text("Daily Routine", style = MaterialTheme.typography.titleSmall, color = ElectricBlueBright)
                                Spacer(modifier = Modifier.height(8.dp))
                                listOf(
                                    "Structured Morning Focus",
                                    "Balanced Hybrid Day",
                                    "Creative Night Owl",
                                    "Flexible Shift Schedule"
                                ).forEach { opt ->
                                    SelectionOptionCard(opt, dailyRoutine == opt) { dailyRoutine = opt }
                                    Spacer(modifier = Modifier.height(8.dp))
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text("Activity Level", style = MaterialTheme.typography.titleSmall, color = ElectricBlueBright)
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    listOf("Light (1-2x/wk)", "Moderate (3-4x/wk)", "Active (5+x/wk)").forEach { opt ->
                                        SelectablePill(opt, activityLevel == opt) { activityLevel = opt }
                                    }
                                }
                                Spacer(modifier = Modifier.height(16.dp))
                                Text("Sleep Schedule", style = MaterialTheme.typography.titleSmall, color = ElectricBlueBright)
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    listOf("10:00 PM - 6:00 AM", "11:00 PM - 6:45 AM", "12:00 AM - 7:30 AM").forEach { opt ->
                                        SelectablePill(opt, sleepSchedule == opt) { sleepSchedule = opt }
                                    }
                                }
                            }
                        }
                        3 -> {
                            Column {
                                Text(
                                    text = "Personal Goals",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Text(
                                    text = "Select all focus areas for your Personal AI Coach.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(18.dp))
                                listOf(
                                    "Fitness" to "Guided movement, strength, walking, and recovery",
                                    "Wellness" to "Holistic energy balance, hydration, and vitality",
                                    "Learning" to "Micro-learning sessions matched to your style",
                                    "Productivity" to "Deep-work blocks and smart break cadence",
                                    "Self Improvement" to "Habit consistency, mindset, and reflection"
                                ).forEach { (goal, desc) ->
                                    val active = selectedGoals.contains(goal)
                                    AiGlowCard(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(bottom = 10.dp),
                                        highlightBorder = active,
                                        onClick = {
                                            if (active && selectedGoals.size > 1) selectedGoals.remove(goal)
                                            else if (!active) selectedGoals.add(goal)
                                        }
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(goal, style = MaterialTheme.typography.titleMedium)
                                                Text(
                                                    desc,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            Icon(
                                                imageVector = Icons.Rounded.CheckCircle,
                                                contentDescription = null,
                                                tint = if (active) AiThemeColors.accentCyan else AiThemeColors.cardBorder
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        4 -> {
                            Column {
                                Text(
                                    text = "Preferences",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Text(
                                    text = "Customize meal, exercise, and learning recommendations.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(18.dp))
                                Text("Food Preferences", style = MaterialTheme.typography.titleSmall, color = ElectricBlueBright)
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("Mediterranean", "High Protein", "Plant-Forward", "Low Sugar", "Balanced Home").forEach { food ->
                                        val selected = selectedFoods.contains(food)
                                        SelectablePill(food, selected) {
                                            if (selected && selectedFoods.size > 1) selectedFoods.remove(food)
                                            else if (!selected) selectedFoods.add(food)
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(18.dp))
                                Text("Exercise Preferences", style = MaterialTheme.typography.titleSmall, color = ElectricBlueBright)
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("Walking", "Strength", "Mobility", "Flexibility", "Recovery").forEach { ex ->
                                        val selected = selectedExercises.contains(ex)
                                        SelectablePill(ex, selected) {
                                            if (selected && selectedExercises.size > 1) selectedExercises.remove(ex)
                                            else if (!selected) selectedExercises.add(ex)
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(18.dp))
                                Text("Learning Style", style = MaterialTheme.typography.titleSmall, color = ElectricBlueBright)
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("Visual & Interactive", "Audio & Concise", "Deep Reading", "Hands-On Practice").forEach { style ->
                                        SelectablePill(style, learningStyle == style) { learningStyle = style }
                                    }
                                }
                            }
                        }
                        else -> {
                            Column {
                                Text(
                                    text = "AI Personalization",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                                    Text(
                                        text = "How Personal AI Uses Your Information",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = AiThemeColors.accentCyan
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "• Tailors your daily routine, nutrition alternatives, movement breaks, and AI Coach conversations.\n" +
                                            "• Insights, personality profiles, and future trend curves are helpful lifestyle estimates — never clinical medical diagnoses.\n" +
                                            "• You stay in full control: edit, download, or delete your data anytime from Profile Settings.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Spacer(modifier = Modifier.height(16.dp))
                                AiGlowCard(
                                    modifier = Modifier.fillMaxWidth(),
                                    onClick = { privacyConsent = !privacyConsent }
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                            Checkbox(
                                                checked = privacyConsent,
                                                onCheckedChange = { privacyConsent = it },
                                                modifier = Modifier.testTag("consent_checkbox")
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "I consent to personalized AI coaching and private data sync.",
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        }
                                        Switch(
                                            checked = privacyConsent,
                                            onCheckedChange = { privacyConsent = it }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (validationError != null) {
                Text(
                    text = validationError.orEmpty(),
                    style = MaterialTheme.typography.bodySmall,
                    color = RoseAlert,
                    modifier = Modifier.padding(vertical = 6.dp)
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (step > 1) {
                    OutlinedButton(
                        onClick = { step -= 1 },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("onboarding_back_button"),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, AiThemeColors.cardBorder)
                    ) {
                        Text("Back")
                    }
                }
                Button(
                    onClick = {
                        if (step == 1 && name.isBlank()) {
                            validationError = "Please enter your name to continue."
                            return@Button
                        }
                        if (step < 5) {
                            step += 1
                        } else {
                            if (!privacyConsent) {
                                validationError = "Please accept AI personalization consent to finish setup."
                                return@Button
                            }
                            onFinishOnboarding(
                                UserProfile(
                                    userId = userId,
                                    displayName = name.trim(),
                                    email = initialEmail,
                                    ageGroup = ageGroup,
                                    preferredLanguage = language,
                                    dailyRoutine = dailyRoutine,
                                    activityLevel = activityLevel,
                                    sleepSchedule = sleepSchedule,
                                    goals = selectedGoals.toList(),
                                    foodPreferences = selectedFoods.toList(),
                                    exercisePreferences = selectedExercises.toList(),
                                    learningStyle = learningStyle,
                                    onboardingCompleted = true,
                                    aiPersonalizationConsent = true
                                )
                            )
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag(if (step < 5) "onboarding_next_button" else "onboarding_finish_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (step == 5) EmeraldSuccess else ElectricBlue,
                        contentColor = Color.White
                    )
                ) {
                    Text(if (step < 5) "Continue" else "Finish Setup")
                }
            }
        }
    }
}

@Composable
private fun SelectablePill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val aiColors = AiThemeColors
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = ElectricBlue.copy(alpha = 0.22f),
            selectedLabelColor = aiColors.accentBlue,
            containerColor = aiColors.cardTop,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = aiColors.cardBorder,
            selectedBorderColor = ElectricBlueBright
        )
    )
}

@Composable
private fun SelectionOptionCard(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val aiColors = AiThemeColors
    AiGlowCard(
        modifier = Modifier.fillMaxWidth(),
        highlightBorder = selected,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, style = MaterialTheme.typography.titleSmall)
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = if (selected) aiColors.accentCyan else aiColors.cardBorder
            )
        }
    }
}
