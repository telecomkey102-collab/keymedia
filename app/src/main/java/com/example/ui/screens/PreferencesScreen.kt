package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.BuildConfig
import com.example.ui.viewmodel.NewsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PreferencesScreen(
    viewModel: NewsViewModel,
    modifier: Modifier = Modifier
) {
    val fontScale by viewModel.fontScale.collectAsState()
    val highContrastEnabled by viewModel.highContrastEnabled.collectAsState()
    val themeMode by viewModel.themeMode.collectAsState()
    val userInterests by viewModel.userInterests.collectAsState()
    val is2faEnabled by viewModel.is2faEnabled.collectAsState()
    val otpVerified by viewModel.otpVerified.collectAsState()
    val isNotificationsEnabled by viewModel.isNotificationsEnabled.collectAsState()
    val aiBriefing by viewModel.aiBriefing.collectAsState()
    val isGeneratingBriefing by viewModel.isGeneratingBriefing.collectAsState()

    var otpInput by remember { mutableStateOf("") }
    var otpError by remember { mutableStateOf(false) }

    val categories = listOf("Movies", "Gaming", "Music", "Streaming", "Anime")

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // AI Personalized Morning News Briefing Section
        Text(
            text = "AI Personalized Hub",
            fontSize = 20.sp * fontScale,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Aggregate summaries instantly with Gemini AI integration",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.15f)),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = "AI Briefing Icon",
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "AI Morning Briefing",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp * fontScale,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }

                    Button(
                        onClick = { viewModel.generateAiBriefing(BuildConfig.GEMINI_API_KEY) },
                        enabled = !isGeneratingBriefing,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("generate_briefing_btn")
                    ) {
                        if (isGeneratingBriefing) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        } else {
                            Text("Generate", fontSize = 12.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (aiBriefing.isNotEmpty()) {
                    Text(
                        text = aiBriefing,
                        fontSize = 13.sp * fontScale,
                        color = MaterialTheme.colorScheme.onBackground,
                        lineHeight = 20.sp,
                        modifier = Modifier.testTag("briefing_text_content")
                    )
                } else {
                    Text(
                        text = "Click Generate to synthesize a secure custom summary matching your preferences.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
        Spacer(modifier = Modifier.height(16.dp))

        // Custom Feed Interests Selection
        Text(
            text = "Feed Customization",
            fontSize = 18.sp * fontScale,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Articles in your feed dynamically align with these categories",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                categories.forEach { category ->
                    val isChecked = userInterests.contains(category)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.toggleInterest(category) }
                            .padding(vertical = 8.dp, horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            val icon = when (category) {
                                "Movies" -> Icons.Default.Movie
                                "Gaming" -> Icons.Default.Games
                                "Music" -> Icons.Default.MusicNote
                                "Streaming" -> Icons.Default.Tv
                                "Anime" -> Icons.Default.AutoAwesome
                                else -> Icons.Default.Category
                            }
                            Icon(
                                icon,
                                contentDescription = category,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = category,
                                fontSize = 14.sp * fontScale,
                                fontWeight = FontWeight.Medium
                            )
                        }
                        Checkbox(
                            checked = isChecked,
                            onCheckedChange = { viewModel.toggleInterest(category) },
                            modifier = Modifier.testTag("checkbox_$category")
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
        Spacer(modifier = Modifier.height(16.dp))

        // Push Notifications Settings Section
        Text(
            text = "Push Updates Configuration",
            fontSize = 18.sp * fontScale,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Breaking Alerts",
                        fontSize = 14.sp * fontScale,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Receive notifications for sudden global breakthroughs",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = isNotificationsEnabled,
                    onCheckedChange = { viewModel.toggleNotifications(it) },
                    modifier = Modifier.testTag("notifications_switch")
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
        Spacer(modifier = Modifier.height(16.dp))

        // Robust 2FA Account Security Section
        Text(
            text = "Account Security (2FA)",
            fontSize = 18.sp * fontScale,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Protect aggregated preferences with two-factor verification",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Outlined.Lock,
                                contentDescription = "2FA Lock Icon",
                                tint = if (is2faEnabled && otpVerified) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Two-Factor Authentication",
                                fontSize = 14.sp * fontScale,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Switch(
                        checked = is2faEnabled,
                        onCheckedChange = { viewModel.toggle2fa(it) },
                        modifier = Modifier.testTag("2fa_switch")
                    )
                }

                AnimatedVisibility(
                    visible = is2faEnabled && !otpVerified,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    Column(modifier = Modifier.padding(top = 16.dp)) {
                        Text(
                            text = "Please enter the verification code sent to your authenticator (Use code '2026' for testing):",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedTextField(
                                value = otpInput,
                                onValueChange = {
                                    otpInput = it
                                    otpError = false
                                },
                                label = { Text("Enter OTP Code") },
                                isError = otpError,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(56.dp)
                                    .testTag("otp_code_field"),
                                shape = RoundedCornerShape(12.dp)
                            )
                            Button(
                                onClick = {
                                    val success = viewModel.verifyOtp(otpInput)
                                    if (success) {
                                        otpInput = ""
                                        otpError = false
                                    } else {
                                        otpError = true
                                    }
                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.testTag("verify_otp_btn")
                            ) {
                                Text("Verify")
                            }
                        }
                        if (otpError) {
                            Text(
                                text = "Invalid code. Please try again or use the test code '2026'.",
                                color = MaterialTheme.colorScheme.error,
                                fontSize = 11.sp,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }

                AnimatedVisibility(
                    visible = is2faEnabled && otpVerified,
                    enter = expandVertically() + fadeIn()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                            .background(
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                RoundedCornerShape(8.dp)
                            )
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.VerifiedUser,
                            contentDescription = "Verified 2FA Status",
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "Two-Factor Protection is Active!",
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontSize = 13.sp * fontScale,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
        Spacer(modifier = Modifier.height(16.dp))

        // Theme Toggle Section
        Text(
            text = "Theme Preferences",
            fontSize = 18.sp * fontScale,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Choose light, dark, or system theme preference",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Application Theme Mode",
                    fontSize = 14.sp * fontScale,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val themeOptions = listOf(
                        "System" to Icons.Default.Settings,
                        "Light" to Icons.Default.LightMode,
                        "Dark" to Icons.Default.DarkMode
                    )

                    themeOptions.forEach { (option, icon) ->
                        val isSelected = themeMode == option
                        val containerColor = if (isSelected) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                        }
                        val contentColor = if (isSelected) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                        val borderColor = if (isSelected) {
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                        } else {
                            Color.Transparent
                        }

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp)
                                .clickable { viewModel.setThemeMode(option) }
                                .testTag("theme_option_${option.lowercase()}"),
                            shape = RoundedCornerShape(12.dp),
                            color = containerColor,
                            contentColor = contentColor,
                            border = if (isSelected) androidx.compose.foundation.BorderStroke(1.dp, borderColor) else null
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = "$option Theme",
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = option,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
        Spacer(modifier = Modifier.height(16.dp))

        // Dynamic Accessibility Compliance Controls Section
        Text(
            text = "Accessibility Preferences",
            fontSize = 18.sp * fontScale,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Full keyboard, screen reader, and contrast compatibility",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Font size scale adjuster
                Text(
                    text = "Text Scale Multiplier",
                    fontSize = 14.sp * fontScale,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Compact", fontSize = 11.sp)
                    Slider(
                        value = fontScale,
                        onValueChange = { viewModel.setFontScale(it) },
                        valueRange = 0.8f..1.5f,
                        steps = 2,
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 16.dp)
                            .testTag("font_scale_slider")
                    )
                    Text("Extra Large", fontSize = 11.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(16.dp))

                // High Contrast Colors Toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "High Contrast Visual Theme",
                            fontSize = 14.sp * fontScale,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Maximizes contrast ratios for text accessibility",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = highContrastEnabled,
                        onCheckedChange = { viewModel.toggleHighContrast() },
                        modifier = Modifier.testTag("high_contrast_switch")
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}
