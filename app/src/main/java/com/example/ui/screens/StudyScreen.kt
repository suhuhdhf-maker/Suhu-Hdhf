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
import com.example.data.YoutubeCourseEntity
import com.example.ui.UiState
import com.example.ui.theme.*

@Composable
fun StudyScreen(
    uiState: UiState,
    onLogStudySession: (String, Int, String) -> Unit,
    onGenerateQuiz: (String) -> Unit,
    onAddCourse: (String, String, String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableStateOf(0) } // 0: Pomodoro, 1: Distraction-Free YouTube, 2: AI Quiz & Doubt Solver
    var pomodoroSubject by remember { mutableStateOf("Data Structures & Operating Systems") }
    var pomodoroMinutes by remember { mutableStateOf(25) }
    var isTimerRunning by remember { mutableStateOf(false) }

    var newChannelName by remember { mutableStateOf("") }
    var newVideoTitle by remember { mutableStateOf("") }
    var newVideoUrl by remember { mutableStateOf("") }
    var showAddCourseDialog by remember { mutableStateOf(false) }

    var liveChatInput by remember { mutableStateOf("") }
    val liveChatMessages = remember {
        mutableStateListOf(
            "Student_Alex: Can someone clarify thread deadlocks @ 12:15?",
            "AI_Aura: Great question Alex! Deadlock occurs when 2 processes hold resources needed by each other.",
            "Scholar_Rohan: Huberman's dopamine protocol is working wonders today!"
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Tab Selector Card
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
                        .padding(6.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    val tabs = listOf("⏱️ Deep Focus", "📺 Study YouTube", "🤖 AI Quiz & Notes")
                    tabs.forEachIndexed { index, label ->
                        val isSelected = activeTab == index
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isSelected) ElectricViolet else Color.Transparent)
                                .clickable { activeTab = index }
                                .padding(vertical = 10.dp)
                        ) {
                            Text(
                                text = label,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) Color.White else TextSecondaryDark
                            )
                        }
                    }
                }
            }
        }

        // TAB 0: POMODORO DEEP FOCUS TIMER
        if (activeTab == 0) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, NeonCyan.copy(alpha = 0.5f), RoundedCornerShape(24.dp)),
                    colors = CardDefaults.cardColors(containerColor = SurfaceDark)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("DEEP FOCUS POMODORO ENGINE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark, letterSpacing = 1.sp)
                        Spacer(modifier = Modifier.height(12.dp))

                        // Subject Input
                        OutlinedTextField(
                            value = pomodoroSubject,
                            onValueChange = { pomodoroSubject = it },
                            label = { Text("Focus Topic / Subject", fontSize = 11.sp) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("pomodoro_subject_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = NeonCyan,
                                unfocusedBorderColor = GlassBorder
                            )
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // Large Timer Dial
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(160.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        listOf(ElectricViolet.copy(alpha = 0.4f), SurfaceVariantDark)
                                    )
                                )
                                .border(4.dp, if (isTimerRunning) NeonCyan else GlassBorder, CircleShape)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = if (pomodoroMinutes < 10) "0$pomodoroMinutes:00" else "$pomodoroMinutes:00",
                                    fontSize = 36.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color.White
                                )
                                Text(
                                    text = if (isTimerRunning) "FOCUSING (+${pomodoroMinutes * 2} \$FF)" else "READY",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CyberGold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Timer Duration Selectors
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(25, 45, 60, 90).forEach { mins ->
                                FilterChip(
                                    selected = pomodoroMinutes == mins,
                                    onClick = {
                                        pomodoroMinutes = mins
                                        isTimerRunning = false
                                    },
                                    label = { Text("${mins}m", fontSize = 11.sp) }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Controls
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = { isTimerRunning = !isTimerRunning },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isTimerRunning) CrimsonAlarm else EmeraldGreen
                                ),
                                modifier = Modifier.testTag("toggle_timer_button")
                            ) {
                                Icon(
                                    imageVector = if (isTimerRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isTimerRunning) "Pause Session" else "Start Focus Session",
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                            }

                            Button(
                                onClick = {
                                    onLogStudySession(pomodoroSubject, pomodoroMinutes, "Pomodoro session completed with zero distractions.")
                                    isTimerRunning = false
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = CyberGold),
                                modifier = Modifier.testTag("finish_session_button")
                            ) {
                                Text("Complete (+${pomodoroMinutes * 2} \$FF)", fontWeight = FontWeight.Bold, color = Color.Black, fontSize = 11.sp)
                            }
                        }
                    }
                }
            }

            // Past Study Sessions Log
            item {
                Text("RECENT FOCUS SESSIONS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextSecondaryDark, letterSpacing = 1.sp)
            }

            items(uiState.studySessions) { session ->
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
                            Text(session.subject, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("${session.durationMinutes} mins • ${session.notesSummary}", fontSize = 11.sp, color = TextSecondaryDark)
                        }
                        Text("+${session.focusFuelEarned} \$FF", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = CyberGold)
                    }
                }
            }
        }

        // TAB 1: DISTRACTION-FREE YOUTUBE STUDY SYSTEM
        if (activeTab == 1) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("DISTRACTION-FREE STUDY PLAYER", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("No Shorts • No Feed • Pure Educational Content", fontSize = 11.sp, color = TextSecondaryDark)
                    }
                    Button(
                        onClick = { showAddCourseDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = NeonCyan),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.testTag("add_course_button")
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                        Text("Add Lecture", fontSize = 11.sp, color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            }

            items(uiState.youtubeCourses) { course ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .border(
                            1.dp,
                            if (course.isLiveNow) CrimsonAlarm else GlassBorder,
                            RoundedCornerShape(16.dp)
                        ),
                    colors = CardDefaults.cardColors(containerColor = SurfaceDark)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(if (course.isLiveNow) CrimsonAlarm else ElectricViolet)
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = if (course.isLiveNow) "🔴 LIVE LECTURE" else course.category,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(course.channelName, fontSize = 11.sp, color = TextSecondaryDark)
                            }
                            Text(course.durationText, fontSize = 11.sp, color = CyberGold, fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(course.title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Spacer(modifier = Modifier.height(8.dp))

                        // Video Player Placeholder Frame
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(ObsidianBg)
                                .border(1.dp, GlassBorder, RoundedCornerShape(12.dp))
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = Icons.Default.PlayCircle,
                                    contentDescription = "Play Lecture",
                                    tint = NeonCyan,
                                    modifier = Modifier.size(40.dp)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("Distraction-Free Video Stream", fontSize = 10.sp, color = TextSecondaryDark)
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { course.progressPercent },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp)
                                .clip(CircleShape),
                            color = NeonCyan,
                            trackColor = SurfaceVariantDark
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { onGenerateQuiz(course.title) },
                                colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Generate AI Quiz", fontSize = 10.sp, color = Color.White)
                            }

                            OutlinedButton(
                                onClick = { onLogStudySession(course.title, 30, "Watched lecture on ${course.channelName}") },
                                border = androidx.compose.foundation.BorderStroke(1.dp, EmeraldGreen),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Log (+60 \$FF)", fontSize = 10.sp, color = EmeraldGreen)
                            }
                        }
                    }
                }
            }

            // In-App AI Discussion Panel & Community Chat
            item {
                Spacer(modifier = Modifier.height(10.dp))
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, GlassBorder, RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = SurfaceDark)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("LIVE LECTURE COMMUNITY CHAT & AI PANEL", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CyberGold)
                        Spacer(modifier = Modifier.height(8.dp))
                        liveChatMessages.forEach { chat ->
                            Text(chat, fontSize = 11.sp, color = TextPrimaryDark, modifier = Modifier.padding(vertical = 2.dp))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            OutlinedTextField(
                                value = liveChatInput,
                                onValueChange = { liveChatInput = it },
                                placeholder = { Text("Ask doubt to community & AI...", fontSize = 11.sp) },
                                modifier = Modifier.weight(1f),
                                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 11.sp, color = Color.White)
                            )
                            IconButton(
                                onClick = {
                                    if (liveChatInput.isNotBlank()) {
                                        liveChatMessages.add("You: $liveChatInput")
                                        liveChatInput = ""
                                    }
                                }
                            ) {
                                Icon(Icons.Default.Send, contentDescription = null, tint = NeonCyan)
                            }
                        }
                    }
                }
            }
        }

        // TAB 2: AI QUIZ & NOTES GENERATOR
        if (activeTab == 2) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .border(1.dp, GlassBorder, RoundedCornerShape(20.dp)),
                    colors = CardDefaults.cardColors(containerColor = SurfaceDark)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("AI REVISION, QUIZ & DOUBT SOLVER", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = NeonCyan)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = uiState.aiQuizResult ?: "Select any lecture or type a topic to generate instant 3-question AI quizzes, flashcards, and summary notes!",
                            fontSize = 12.sp,
                            color = TextPrimaryDark,
                            lineHeight = 18.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { onGenerateQuiz("Operating Systems Process Scheduling & Deadlock Prevention") },
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricViolet),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Generate AI Quiz for OS Lecture", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }

    // Add Course Dialog
    if (showAddCourseDialog) {
        AlertDialog(
            onDismissRequest = { showAddCourseDialog = false },
            title = { Text("Add Educational YouTube Link", fontSize = 14.sp, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = newChannelName,
                        onValueChange = { newChannelName = it },
                        label = { Text("Channel / Teacher Name") }
                    )
                    OutlinedTextField(
                        value = newVideoTitle,
                        onValueChange = { newVideoTitle = it },
                        label = { Text("Lecture Title") }
                    )
                    OutlinedTextField(
                        value = newVideoUrl,
                        onValueChange = { newVideoUrl = it },
                        label = { Text("YouTube Link / Video ID") }
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newChannelName.isNotBlank() && newVideoTitle.isNotBlank()) {
                            onAddCourse(newChannelName, newVideoTitle, "Custom Course", newVideoUrl)
                            showAddCourseDialog = false
                            newChannelName = ""
                            newVideoTitle = ""
                            newVideoUrl = ""
                        }
                    }
                ) {
                    Text("Add Link")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddCourseDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
