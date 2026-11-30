package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Login
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.UserProfile
import com.example.ui.components.AiGlowCard
import com.example.ui.components.CosmicBackground
import com.example.ui.theme.AiThemeColors
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricBlueBright
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.RoseAlert
import com.example.ui.theme.VioletBright
import com.example.ui.theme.VioletPrimary
import org.json.JSONObject

// SCREEN 05: MY AI PROFILE & SETTINGS
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileAndSettingsScreen(
    profile: UserProfile?,
    onSaveProfile: (UserProfile) -> Unit,
    onRegenerateSummary: () -> Unit,
    onToggleDarkMode: (Boolean) -> Unit,
    onToggleNotifications: (Boolean) -> Unit,
    onChangeLanguage: (String) -> Unit,
    onOpenLoginPreview: () -> Unit = {},
    onReplayOnboarding: () -> Unit = {},
    onDeleteAccount: () -> Unit,
    onLogout: () -> Unit
) {
    val context = LocalContext.current
    val current = profile ?: UserProfile()

    var showEditDialog by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showDevicesDialog by remember { mutableStateOf(false) }
    var showHelpDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    CosmicBackground {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("profile_screen_list"),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "My AI Profile",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Profile Header Card
            item {
                AiGlowCard(modifier = Modifier.fillMaxWidth(), highlightBorder = true) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(68.dp)
                                .clip(CircleShape)
                                .background(Brush.linearGradient(listOf(ElectricBlue, VioletPrimary))),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = current.displayName.take(1).uppercase(),
                                style = MaterialTheme.typography.displayMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                shape = RoundedCornerShape(99.dp),
                                color = EmeraldSuccess.copy(alpha = 0.14f),
                                border = BorderStroke(1.dp, EmeraldSuccess.copy(alpha = 0.35f))
                            ) {
                                Text(
                                    text = "DEFAULT MODE • ACTIVE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = EmeraldSuccess,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(current.displayName, style = MaterialTheme.typography.titleLarge)
                            Text(
                                text = current.email.ifBlank { "Personal AI Local Workspace" },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${current.ageGroup} • ${current.preferredLanguage}",
                                style = MaterialTheme.typography.labelSmall,
                                color = AiThemeColors.accentCyan
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { showEditDialog = true },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("edit_profile_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                        ) {
                            Icon(Icons.Rounded.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Edit Profile")
                        }
                        OutlinedButton(
                            onClick = { showEditDialog = true },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("update_info_button"),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, AiThemeColors.cardBorder)
                        ) {
                            Text("Update Info")
                        }
                    }
                }
            }

            // AI-Generated Profile Summary
            item {
                AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = AiThemeColors.accentCyan, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("AI-Generated Profile Summary", style = MaterialTheme.typography.titleMedium)
                        }
                        TextButton(onClick = onRegenerateSummary, modifier = Modifier.testTag("refresh_summary_button")) {
                            Text("Refresh AI", color = ElectricBlueBright)
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = current.aiProfileSummary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Personal Goals, Lifestyle, Interests & Preferences
            item {
                AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                    ProfileDetailGroup("Lifestyle Summary", "${current.dailyRoutine} • ${current.activityLevel} • Sleep ${current.sleepSchedule}")
                    Spacer(modifier = Modifier.height(12.dp))
                    ProfileChipGroup("Personal Goals", current.goals, ElectricBlueBright)
                    Spacer(modifier = Modifier.height(12.dp))
                    ProfileChipGroup("Activity Preferences", current.exercisePreferences, EmeraldSuccess)
                    Spacer(modifier = Modifier.height(12.dp))
                    ProfileChipGroup("Food Preferences", current.foodPreferences, VioletBright)
                    Spacer(modifier = Modifier.height(12.dp))
                    ProfileDetailGroup("Learning Preferences", current.learningStyle)
                    Spacer(modifier = Modifier.height(12.dp))
                    ProfileChipGroup("Interests", current.interests, AiThemeColors.accentCyan)
                }
            }

            // Profile Settings
            item {
                Text(
                    text = "Profile Settings",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                AiGlowCard(modifier = Modifier.fillMaxWidth()) {
                    SettingRow(Icons.Rounded.Edit, "Edit Profile", "Name, sleep & daily routine") { showEditDialog = true }
                    SettingRow(Icons.Rounded.Language, "Language Settings", current.preferredLanguage) { showLanguageDialog = true }
                    SettingToggleRow(
                        icon = Icons.Rounded.Notifications,
                        title = "Notification Settings",
                        subtitle = "Smart reminders & coach nudges",
                        checked = current.notificationsEnabled,
                        onCheckedChange = onToggleNotifications
                    )
                    SettingToggleRow(
                        icon = Icons.Rounded.DarkMode,
                        title = "Theme Settings",
                        subtitle = if (current.darkModeEnabled) "Deep Navy Dark Mode" else "Default 3D Light Mode",
                        checked = current.darkModeEnabled,
                        onCheckedChange = onToggleDarkMode
                    )
                    SettingRow(Icons.Rounded.RestartAlt, "Re-run 5-Step AI Onboarding", "Update goals, routine & preferences interactively", AiThemeColors.accentCyan) { onReplayOnboarding() }
                    SettingRow(Icons.Rounded.Login, "Switch Account / Login Screen", "Preview login & account creation flow", ElectricBlueBright) { onOpenLoginPreview() }
                    SettingRow(Icons.Rounded.Devices, "Connected Devices", "Health & wearable sync status") { showDevicesDialog = true }
                    SettingRow(Icons.Rounded.Security, "Privacy Settings", "AI consent & local workspace privacy") { showPrivacyDialog = true }
                    SettingRow(Icons.Rounded.Storage, "Data Management", "Local AI session active") { showPrivacyDialog = true }
                    SettingRow(Icons.Rounded.Download, "Download My Data", "Export personal intelligence JSON") {
                        val json = JSONObject().apply {
                            put("name", current.displayName)
                            put("ageGroup", current.ageGroup)
                            put("language", current.preferredLanguage)
                            put("routine", current.dailyRoutine)
                            put("sleepSchedule", current.sleepSchedule)
                            put("goals", current.goals.joinToString())
                            put("summary", current.aiProfileSummary)
                        }.toString(2)
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "Personal AI Data Export")
                            putExtra(Intent.EXTRA_TEXT, json)
                        }
                        context.startActivity(Intent.createChooser(shareIntent, "Export My Data"))
                    }
                    SettingRow(Icons.AutoMirrored.Rounded.HelpOutline, "Help & Support", "Guidance & non-medical disclaimers") { showHelpDialog = true }
                    SettingRow(
                        icon = Icons.Rounded.DeleteForever,
                        title = "Delete Account",
                        subtitle = "Permanently remove profile & history",
                        tint = RoseAlert,
                        onClick = { showDeleteConfirm = true }
                    )
                }
            }

            item {
                OutlinedButton(
                    onClick = onLogout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("logout_button"),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, RoseAlert.copy(alpha = 0.6f))
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Logout, contentDescription = null, tint = RoseAlert)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Logout", color = RoseAlert, style = MaterialTheme.typography.titleSmall)
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (showEditDialog) {
        var editName by remember { mutableStateOf(current.displayName) }
        var editRoutine by remember { mutableStateOf(current.dailyRoutine) }
        var editSleep by remember { mutableStateOf(current.sleepSchedule) }
        var editLearning by remember { mutableStateOf(current.learningStyle) }
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Personal Profile") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = editName, onValueChange = { editName = it }, label = { Text("Display Name") })
                    OutlinedTextField(value = editRoutine, onValueChange = { editRoutine = it }, label = { Text("Daily Routine") })
                    OutlinedTextField(value = editSleep, onValueChange = { editSleep = it }, label = { Text("Sleep Schedule") })
                    OutlinedTextField(value = editLearning, onValueChange = { editLearning = it }, label = { Text("Learning Style") })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    onSaveProfile(
                        current.copy(
                            displayName = editName.trim().ifBlank { current.displayName },
                            dailyRoutine = editRoutine.trim().ifBlank { current.dailyRoutine },
                            sleepSchedule = editSleep.trim().ifBlank { current.sleepSchedule },
                            learningStyle = editLearning.trim().ifBlank { current.learningStyle }
                        )
                    )
                    showEditDialog = false
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            title = { Text("Preferred Language") },
            text = {
                Column {
                    listOf("English", "Hindi", "Spanish", "French", "German").forEach { lang ->
                        TextButton(
                            onClick = {
                                onChangeLanguage(lang)
                                showLanguageDialog = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(lang, color = if (lang == current.preferredLanguage) AiThemeColors.accentCyan else MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showLanguageDialog = false }) { Text("Close") } }
        )
    }

    if (showDevicesDialog) {
        AlertDialog(
            onDismissRequest = { showDevicesDialog = false },
            title = { Text("Connected Devices") },
            text = {
                Text("Phone Motion & Screen Cadence: Active\nWearable Sync: Ready to pair via Health Connect when enabled in system settings.")
            },
            confirmButton = { TextButton(onClick = { showDevicesDialog = false }) { Text("Done") } }
        )
    }

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = { Text("Privacy & Data Management") },
            text = {
                Text("AI Personalization Consent: ${if (current.aiPersonalizationConsent) "Enabled" else "Paused"}\n\nYour profile, goals, and coaching history are stored privately in your local Personal AI workspace session.")
            },
            confirmButton = { TextButton(onClick = { showPrivacyDialog = false }) { Text("Close") } }
        )
    }

    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            title = { Text("Help & Support") },
            text = {
                Text("Personal AI provides lifestyle coaching, habit planning, and general wellness estimates. For medical or mental health diagnosis, always consult a licensed clinician.")
            },
            confirmButton = { TextButton(onClick = { showHelpDialog = false }) { Text("Close") } }
        )
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Delete Account Data?") },
            text = { Text("This will permanently delete your profile, tasks, mood logs, activity history, and AI chat messages, then sign you out.") },
            confirmButton = {
                TextButton(onClick = {
                    showDeleteConfirm = false
                    onDeleteAccount()
                }) { Text("Delete", color = RoseAlert) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun ProfileDetailGroup(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, color = AiThemeColors.accentCyan)
        Spacer(modifier = Modifier.height(4.dp))
        Text(value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProfileChipGroup(label: String, items: List<String>, accent: Color) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, color = accent)
        Spacer(modifier = Modifier.height(6.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items.forEach { item ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = accent.copy(alpha = 0.14f),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
                ) {
                    Text(
                        text = item,
                        style = MaterialTheme.typography.labelSmall,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    tint: Color = ElectricBlueBright,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = title, tint = tint, modifier = Modifier.size(22.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge, color = if (tint == RoseAlert) RoseAlert else MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun SettingToggleRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = title, tint = ElectricBlueBright, modifier = Modifier.size(22.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
