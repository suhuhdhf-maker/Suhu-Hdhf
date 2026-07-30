package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.UiState
import com.example.ui.theme.*

@Composable
fun GymScreen(
    uiState: UiState,
    onLogWorkout: (String, Int, Int, Float) -> Unit,
    onIncrementHabit: (Int) -> Unit,
    onOpenPhotoVerification: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var exerciseName by remember { mutableStateOf("Bench Press") }
    var sets by remember { mutableStateOf("4") }
    var reps by remember { mutableStateOf("10") }
    var weightKg by remember { mutableStateOf("80.0") }

    var restTimeSeconds by remember { mutableStateOf(60) }
    var isRestTimerActive by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Gym Status & Form Check Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .border(1.dp, EmeraldGreen.copy(alpha = 0.4f), RoundedCornerShape(20.dp)),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("PHYSICAL DISCIPLINE SYSTEM", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark, letterSpacing = 1.sp)
                            Text("Workout & Body Tracker", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(EmeraldGreen.copy(alpha = 0.2f))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text("FORM DETECT ON", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = EmeraldGreen)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Log Exercise Controls
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = exerciseName,
                            onValueChange = { exerciseName = it },
                            label = { Text("Exercise Name", fontSize = 11.sp) },
                            modifier = Modifier.fillMaxWidth(),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 13.sp, color = Color.White)
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = sets,
                                onValueChange = { sets = it },
                                label = { Text("Sets", fontSize = 10.sp) },
                                modifier = Modifier.weight(1f),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 13.sp, color = Color.White)
                            )
                            OutlinedTextField(
                                value = reps,
                                onValueChange = { reps = it },
                                label = { Text("Reps", fontSize = 10.sp) },
                                modifier = Modifier.weight(1f),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 13.sp, color = Color.White)
                            )
                            OutlinedTextField(
                                value = weightKg,
                                onValueChange = { weightKg = it },
                                label = { Text("Weight (kg)", fontSize = 10.sp) },
                                modifier = Modifier.weight(1f),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 13.sp, color = Color.White)
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    val s = sets.toIntOrNull() ?: 4
                                    val r = reps.toIntOrNull() ?: 10
                                    val w = weightKg.toFloatOrNull() ?: 80f
                                    onLogWorkout(exerciseName, s, r, w)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreen),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("log_workout_button")
                            ) {
                                Text("Log Exercise (+80 \$FF)", fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 11.sp)
                            }

                            OutlinedButton(
                                onClick = { onOpenPhotoVerification("PhotoGym") },
                                border = androidx.compose.foundation.BorderStroke(1.dp, NeonCyan),
                                modifier = Modifier.testTag("camera_form_check_button")
                            ) {
                                Icon(Icons.Default.CameraAlt, contentDescription = null, tint = NeonCyan, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Camera Form Proof", fontSize = 11.sp, color = NeonCyan)
                            }
                        }
                    }
                }
            }
        }

        // Rest Timer Widget
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, GlassBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Timer, contentDescription = null, tint = CyberGold, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text("Rest Timer", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text(if (isRestTimerActive) "Resting... ${restTimeSeconds}s" else "60 Seconds Interval", fontSize = 11.sp, color = TextSecondaryDark)
                        }
                    }

                    Button(
                        onClick = { isRestTimerActive = !isRestTimerActive },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isRestTimerActive) CrimsonAlarm else CyberGold
                        )
                    ) {
                        Text(if (isRestTimerActive) "Pause" else "Start 60s Rest", fontSize = 11.sp, color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Daily Health & Habit Check-ins
        item {
            Text("AI HEALTH & HABIT TRACKER", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark, letterSpacing = 1.sp)
        }

        items(uiState.habits) { habit ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, GlassBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(NeonCyan.copy(alpha = 0.2f))
                        ) {
                            Icon(
                                imageVector = when (habit.iconName) {
                                    "Water" -> Icons.Default.WaterDrop
                                    "DirectionsWalk" -> Icons.Default.DirectionsWalk
                                    "Air" -> Icons.Default.Air
                                    else -> Icons.Default.Accessibility
                                },
                                contentDescription = null,
                                tint = NeonCyan,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(habit.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("${habit.currentCount} / ${habit.targetCount} ${habit.unit} • Streak ${habit.streakDays}d", fontSize = 11.sp, color = TextSecondaryDark)
                        }
                    }

                    IconButton(
                        onClick = { onIncrementHabit(habit.id) },
                        modifier = Modifier.testTag("increment_habit_${habit.id}")
                    ) {
                        Icon(Icons.Default.AddCircle, contentDescription = "Add progress", tint = EmeraldGreen, modifier = Modifier.size(28.dp))
                    }
                }
            }
        }

        // Workout History
        item {
            Text("WORKOUT HISTORY", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark, letterSpacing = 1.sp)
        }

        items(uiState.workoutLogs) { log ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, GlassBorder, RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(log.exerciseName, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("${log.sets} sets x ${log.reps} reps @ ${log.weightKg} kg • ${log.caloriesBurned} kcal", fontSize = 11.sp, color = TextSecondaryDark)
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(EmeraldGreen.copy(alpha = 0.15f))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text("📷 VERIFIED", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = EmeraldGreen)
                    }
                }
            }
        }
    }
}
