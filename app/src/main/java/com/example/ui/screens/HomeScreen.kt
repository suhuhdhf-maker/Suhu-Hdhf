package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MissionEntity
import com.example.data.ScheduleItemEntity
import com.example.ui.UiState
import com.example.ui.theme.*

@Composable
fun HomeScreen(
    uiState: UiState,
    onCompleteMission: (MissionEntity) -> Unit,
    onToggleSchedule: (ScheduleItemEntity) -> Unit,
    onOpenPhotoVerification: (String) -> Unit,
    onOpenStudyTab: () -> Unit,
    onOpenGymTab: () -> Unit,
    onOpenEconomyTab: () -> Unit,
    modifier: Modifier = Modifier
) {
    val stats = uiState.userStats

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg),
        contentAlignment = Alignment.TopCenter
    ) {
        val maxContainerWidth = if (maxWidth > 600.dp) 720.dp else maxWidth

        LazyColumn(
            modifier = Modifier
                .widthIn(max = maxContainerWidth)
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 80.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Hero Discipline Score & Command Arc Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, GlassBorder, RoundedCornerShape(24.dp)),
                    colors = CardDefaults.cardColors(containerColor = SurfaceDark.copy(alpha = 0.85f))
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "SYSTEM STATUS",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextSecondaryDark,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = "Discipline Operating System",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(EmeraldGreen.copy(alpha = 0.2f))
                                    .border(1.dp, EmeraldGreen.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "ACTIVE OS v3.5",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = EmeraldGreen
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Arc Score Dial
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(110.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.radialGradient(
                                            listOf(ElectricViolet.copy(alpha = 0.6f), SurfaceVariantDark)
                                        )
                                    )
                                    .border(3.dp, NeonCyan, CircleShape)
                                    .testTag("discipline_score_display")
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "${stats?.disciplineScore ?: 88}%",
                                        fontSize = 28.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "DISCIPLINE",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = NeonCyan
                                    )
                                }
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.testTag("focus_fuel_balance")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Bolt,
                                        contentDescription = null,
                                        tint = CyberGold,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Column {
                                        Text("Focus Fuel Balance", fontSize = 10.sp, color = TextSecondaryDark)
                                        Text("${stats?.focusFuelCurrency ?: 420} \$FF", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = CyberGold)
                                    }
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.LocalFireDepartment,
                                        contentDescription = null,
                                        tint = EmeraldGreen,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Column {
                                        Text("Active Streak", fontSize = 10.sp, color = TextSecondaryDark)
                                        Text("${stats?.currentStreak ?: 14} Days Unbroken", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = EmeraldGreen)
                                    }
                                }
                            }
                        }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Study & Gym Hours Quick Progress Bars
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Study Widget
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .background(SurfaceVariantDark)
                                .clickable { onOpenStudyTab() }
                                .padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.MenuBook, contentDescription = null, tint = NeonCyan, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Study Hours", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimaryDark)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("${stats?.studyHoursToday ?: 3.5f} / 4.0h", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = NeonCyan)
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { ((stats?.studyHoursToday ?: 3.5f) / 4.0f).coerceIn(0f, 1f) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(CircleShape),
                                color = NeonCyan,
                                trackColor = ObsidianBg
                            )
                        }

                        // Gym Widget
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .background(SurfaceVariantDark)
                                .clickable { onOpenGymTab() }
                                .padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.FitnessCenter, contentDescription = null, tint = EmeraldGreen, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Gym Hours", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextPrimaryDark)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text("${stats?.gymHoursToday ?: 1.0f} / 1.2h", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = EmeraldGreen)
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { ((stats?.gymHoursToday ?: 1.0f) / 1.2f).coerceIn(0f, 1f) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(CircleShape),
                                color = EmeraldGreen,
                                trackColor = ObsidianBg
                            )
                        }
                    }
                }
            }
        }

        // 2. Remaining Entertainment Time & Dynamic Economy Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .border(1.dp, CyberGold.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                    .clickable { onOpenEconomyTab() },
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.HourglassTop, contentDescription = null, tint = CyberGold, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Entertainment Time Left", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${stats?.remainingEntertainmentMins ?: 30} Mins Unlocked",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Score 88% -> Dynamic Price Discount: -20% Off All Passes!",
                            fontSize = 10.sp,
                            color = EmeraldGreen,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Button(
                        onClick = onOpenEconomyTab,
                        colors = ButtonDefaults.buttonColors(containerColor = CyberGold),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("unlock_more_button")
                    ) {
                        Text("Unlock (\$FF)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    }
                }
            }
        }

        // 3. Today's Missions Header & List
        item {
            Column(modifier = Modifier.testTag("missions_preview_section")) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "TODAY'S MISSIONS",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextSecondaryDark,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "${uiState.missions.count { it.isCompleted }}/${uiState.missions.size} Done",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeonCyan
                    )
                }
            }
        }

        items(uiState.missions) { mission ->
            MissionCard(
                mission = mission,
                onComplete = { onCompleteMission(mission) },
                onVerifyPhoto = { onOpenPhotoVerification(mission.verificationType) }
            )
        }

        // 4. Today's Schedule Timeline
        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "TODAY'S SCHEDULE PROTOCOL",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = TextSecondaryDark,
                letterSpacing = 1.sp
            )
        }

        items(uiState.schedule) { scheduleItem ->
            ScheduleRow(
                item = scheduleItem,
                onToggle = { onToggleSchedule(scheduleItem) }
            )
        }

        // 5. Weather & Lecture Banner Widget
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(SurfaceDark)
                    .border(1.dp, GlassBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.WbSunny,
                        contentDescription = "Weather",
                        tint = CyberGold,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Clear Mind • 22°C Local Sky", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("Next Lecture: Operating Systems Hall 4B @ 07:30 AM", fontSize = 11.sp, color = TextSecondaryDark)
                    }
                }
            }
        }
    }
}
}

@Composable
fun MissionCard(
    mission: MissionEntity,
    onComplete: () -> Unit,
    onVerifyPhoto: () -> Unit
) {
    val isCompleted = mission.isCompleted

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .border(
                1.dp,
                if (isCompleted) EmeraldGreen.copy(alpha = 0.5f) else GlassBorder,
                RoundedCornerShape(16.dp)
            )
            .testTag("mission_item_card_${mission.id}"),
        colors = CardDefaults.cardColors(
            containerColor = if (isCompleted) SurfaceVariantDark.copy(alpha = 0.4f) else SurfaceDark.copy(alpha = 0.85f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        if (isCompleted) EmeraldGreen.copy(alpha = 0.2f) else ElectricViolet.copy(alpha = 0.3f)
                    )
            ) {
                Icon(
                    imageVector = when (mission.category) {
                        "Study" -> Icons.Default.MenuBook
                        "Gym" -> Icons.Default.FitnessCenter
                        "Boss Challenge" -> Icons.Default.MilitaryTech
                        else -> Icons.Default.TaskAlt
                    },
                    contentDescription = null,
                    tint = if (isCompleted) EmeraldGreen else NeonCyan,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = mission.title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isCompleted) TextMutedDark else Color.White
                )
                Text(
                    text = mission.subtitle,
                    fontSize = 11.sp,
                    color = TextSecondaryDark
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(CyberGold.copy(alpha = 0.15f))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "+${mission.focusFuelReward} \$FF",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyberGold
                        )
                    }
                    if (mission.verificationType != "None") {
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(NeonCyan.copy(alpha = 0.15f))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "📷 ${mission.verificationType}",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = NeonCyan
                            )
                        }
                    }
                }
            }

            if (!isCompleted) {
                if (mission.verificationType != "None") {
                    OutlinedButton(
                        onClick = onVerifyPhoto,
                        border = androidx.compose.foundation.BorderStroke(1.dp, NeonCyan),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("verify_button_${mission.id}")
                    ) {
                        Text("Verify", fontSize = 11.sp, color = NeonCyan)
                    }
                } else {
                    Button(
                        onClick = onComplete,
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreen),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("complete_button_${mission.id}")
                    ) {
                        Text("Done", fontSize = 11.sp, color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            } else {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Completed",
                    tint = EmeraldGreen,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
fun ScheduleRow(
    item: ScheduleItemEntity,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceDark)
            .border(1.dp, GlassBorder, RoundedCornerShape(12.dp))
            .clickable { onToggle() }
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Checkbox(
                checked = item.isCompleted,
                onCheckedChange = { onToggle() },
                colors = CheckboxDefaults.colors(
                    checkedColor = EmeraldGreen,
                    uncheckedColor = TextSecondaryDark
                )
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = item.title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (item.isCompleted) TextMutedDark else Color.White
                )
                Text(
                    text = "${item.timeSlot} • ${item.locationOrNote}",
                    fontSize = 10.sp,
                    color = TextSecondaryDark
                )
            }
        }

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(SurfaceVariantDark)
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = item.category,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = when (item.category) {
                    "Lecture" -> NeonCyan
                    "Workout" -> EmeraldGreen
                    "Deep Focus" -> CyberGold
                    else -> TextSecondaryDark
                }
            )
        }
    }
}
