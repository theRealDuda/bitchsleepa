package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.data.model.LifeStage
import com.example.myapplication.ui.theme.*
import com.example.myapplication.ui.viewmodel.OnboardingViewModel
import java.time.LocalDate

@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel = viewModel(),
    onComplete: () -> Unit = {}
) {
    var currentStep by remember { mutableStateOf(0) }
    var name by remember { mutableStateOf("") }
    var trackingCycle by remember { mutableStateOf(true) }
    var lifeStage by remember { mutableStateOf(LifeStage.REPRODUCTIVE) }
    var lastPeriodDate by remember { mutableStateOf<LocalDate?>(null) }
    var cycleLength by remember { mutableStateOf(28) }
    var periodLength by remember { mutableStateOf(5) }
    var goalSleepHours by remember { mutableStateOf(8f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Progress indicator
        LinearProgressIndicator(
            progress = (currentStep + 1) / 5f,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            color = DeepPurple
        )

        when (currentStep) {
            0 -> WelcomeStep(name = name, onNameChange = { name = it })
            1 -> CycleTrackingStep(
                trackingCycle = trackingCycle,
                onTrackingChange = { trackingCycle = it },
                lifeStage = lifeStage,
                onLifeStageChange = { lifeStage = it }
            )
            2 -> CycleDetailsStep(
                lastPeriodDate = lastPeriodDate,
                onDateChange = { lastPeriodDate = it },
                cycleLength = cycleLength,
                onCycleLengthChange = { cycleLength = it },
                periodLength = periodLength,
                onPeriodLengthChange = { periodLength = it },
                enabled = trackingCycle
            )
            3 -> SleepGoalsStep(
                goalSleepHours = goalSleepHours,
                onGoalChange = { goalSleepHours = it }
            )
            4 -> PrivacyStep()
        }

        Spacer(modifier = Modifier.weight(1f))

        // Navigation buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (currentStep > 0) {
                OutlinedButton(
                    onClick = { currentStep-- },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Back")
                }
            }

            Button(
                onClick = {
                    if (currentStep < 4) {
                        currentStep++
                    } else {
                        // Complete onboarding
                        viewModel.completeOnboarding(
                            name = name.ifBlank { null },
                            trackingCycle = trackingCycle,
                            lifeStage = lifeStage,
                            lastPeriodDate = lastPeriodDate,
                            cycleLength = cycleLength,
                            periodLength = periodLength,
                            goalSleepHours = goalSleepHours
                        )
                        onComplete()
                    }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DeepPurple
                )
            ) {
                Text(if (currentStep < 4) "Next" else "Get Started")
            }
        }
    }
}

@Composable
fun WelcomeStep(name: String, onNameChange: (String) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "🌙",
            style = MaterialTheme.typography.displayLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Welcome to Luna Sleep",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "The first sleep tracker designed for your unique physiology",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            label = { Text("What should we call you?") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            singleLine = true
        )
    }
}

@Composable
fun CycleTrackingStep(
    trackingCycle: Boolean,
    onTrackingChange: (Boolean) -> Unit,
    lifeStage: LifeStage,
    onLifeStageChange: (LifeStage) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Cycle Tracking",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Track your menstrual cycle to get personalized sleep insights",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Enable cycle tracking",
                    style = MaterialTheme.typography.bodyLarge
                )
                Switch(
                    checked = trackingCycle,
                    onCheckedChange = onTrackingChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = MaterialTheme.colorScheme.primary,
                        checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                    )
                )
            }
        }

        if (trackingCycle) {
            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Your life stage",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            LifeStage.values().filter { it != LifeStage.NOT_TRACKING }.forEach { stage ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (lifeStage == stage)
                            DeepPurple.copy(alpha = 0.15f)
                        else MaterialTheme.colorScheme.surface
                    ),
                    onClick = { onLifeStageChange(stage) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stage.displayName,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = if (lifeStage == stage) FontWeight.SemiBold else FontWeight.Normal
                        )

                        if (lifeStage == stage) {
                            RadioButton(
                                selected = true,
                                onClick = null
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CycleDetailsStep(
    lastPeriodDate: LocalDate?,
    onDateChange: (LocalDate?) -> Unit,
    cycleLength: Int,
    onCycleLengthChange: (Int) -> Unit,
    periodLength: Int,
    onPeriodLengthChange: (Int) -> Unit,
    enabled: Boolean
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Cycle Details",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (enabled) {
            Text(
                text = "Help us understand your cycle patterns",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Average cycle length",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "$cycleLength days",
                            style = MaterialTheme.typography.headlineSmall,
                            color = DeepPurple
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilledTonalButton(onClick = { if (cycleLength > 21) onCycleLengthChange(cycleLength - 1) }) {
                                Text("-")
                            }
                            FilledTonalButton(onClick = { if (cycleLength < 45) onCycleLengthChange(cycleLength + 1) }) {
                                Text("+")
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Average period length",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "$periodLength days",
                            style = MaterialTheme.typography.headlineSmall,
                            color = DeepPurple
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilledTonalButton(onClick = { if (periodLength > 2) onPeriodLengthChange(periodLength - 1) }) {
                                Text("-")
                            }
                            FilledTonalButton(onClick = { if (periodLength < 10) onPeriodLengthChange(periodLength + 1) }) {
                                Text("+")
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "💡 You can update these anytime in Settings",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
        } else {
            Text(
                text = "Cycle tracking is disabled. You can enable it later in Settings.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun SleepGoalsStep(goalSleepHours: Float, onGoalChange: (Float) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Sleep Goals",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "What's your ideal sleep duration?",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${goalSleepHours.toInt()}h ${((goalSleepHours % 1) * 60).toInt()}m",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepPurple
                )

                Spacer(modifier = Modifier.height(24.dp))

                Slider(
                    value = goalSleepHours,
                    onValueChange = onGoalChange,
                    valueRange = 5f..10f,
                    steps = 19, // 0.25 hour increments
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "5h",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    Text(
                        text = "10h",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Most adults need 7-9 hours of sleep per night",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun PrivacyStep() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🔒",
            style = MaterialTheme.typography.displayLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Your Privacy Matters",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Your health data is sensitive. Here's how we protect it:",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        PrivacyFeatureCard(
            emoji = "📱",
            title = "Local Storage",
            description = "All your data stays on your device by default"
        )

        Spacer(modifier = Modifier.height(12.dp))

        PrivacyFeatureCard(
            emoji = "🔐",
            title = "Encrypted",
            description = "Your sensitive information is protected"
        )

        Spacer(modifier = Modifier.height(12.dp))

        PrivacyFeatureCard(
            emoji = "👤",
            title = "Your Control",
            description = "Delete your data anytime, no questions asked"
        )
    }
}

@Composable
fun PrivacyFeatureCard(emoji: String, title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = LightPurple.copy(alpha = 0.2f)
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = emoji,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(end = 12.dp)
            )

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}
