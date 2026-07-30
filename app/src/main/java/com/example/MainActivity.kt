package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.DisciplineViewModel
import com.example.ui.components.BottomOsNav
import com.example.ui.components.PhotoVerificationDialog
import com.example.ui.components.TopOsHeader
import com.example.ui.screens.*
import com.example.ui.theme.DisciplineOSTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DisciplineOSTheme {
                val viewModel: DisciplineViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                var selectedTab by remember { mutableIntStateOf(0) }
                val snackbarHostState = remember { SnackbarHostState() }
                val coroutineScope = rememberCoroutineScope()

                LaunchedEffect(uiState.snackbarMessage) {
                    uiState.snackbarMessage?.let { msg ->
                        snackbarHostState.showSnackbar(msg)
                        viewModel.clearSnackbar()
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopOsHeader(
                            stats = uiState.userStats,
                            onOpenEconomy = { selectedTab = 4 },
                            onOpenAiChat = { selectedTab = 1 }
                        )
                    },
                    bottomBar = {
                        BottomOsNav(
                            selectedTab = selectedTab,
                            onTabSelected = { selectedTab = it }
                        )
                    },
                    snackbarHost = {
                        SnackbarHost(hostState = snackbarHostState)
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        AnimatedContent(
                            targetState = selectedTab,
                            label = "TabTransition"
                        ) { tab ->
                            when (tab) {
                                0 -> HomeScreen(
                                    uiState = uiState,
                                    onCompleteMission = { viewModel.completeMission(it) },
                                    onToggleSchedule = { viewModel.toggleSchedule(it) },
                                    onOpenPhotoVerification = { viewModel.openPhotoVerification(it) },
                                    onOpenStudyTab = { selectedTab = 2 },
                                    onOpenGymTab = { selectedTab = 3 },
                                    onOpenEconomyTab = { selectedTab = 4 }
                                )
                                1 -> AiAssistantScreen(
                                    uiState = uiState,
                                    onSendMessage = { viewModel.sendMessageToAi(it) },
                                    onSetPersonality = { viewModel.setPersonality(it) },
                                    onOpenPhotoVerification = { viewModel.openPhotoVerification(it) }
                                )
                                2 -> StudyScreen(
                                    uiState = uiState,
                                    onLogStudySession = { subject, mins, notes -> viewModel.logStudySession(subject, mins, notes) },
                                    onGenerateQuiz = { topic -> viewModel.generateQuizForTopic(topic) },
                                    onAddCourse = { channel, title, cat, url -> viewModel.addCustomYoutubeCourse(channel, title, cat, url) }
                                )
                                3 -> GymScreen(
                                    uiState = uiState,
                                    onLogWorkout = { ex, sets, reps, weight -> viewModel.logWorkout(ex, sets, reps, weight) },
                                    onIncrementHabit = { viewModel.incrementHabit(it) },
                                    onOpenPhotoVerification = { viewModel.openPhotoVerification(it) }
                                )
                                4 -> EconomyLockScreen(
                                    uiState = uiState,
                                    onBuyPass = { viewModel.buyEntertainmentPass(it) }
                                )
                                5 -> AnalyticsWebScreen(
                                    uiState = uiState,
                                    onShowSnackbar = { viewModel.showSnackbar(it) }
                                )
                            }
                        }

                        if (uiState.showPhotoVerificationDialog) {
                            PhotoVerificationDialog(
                                verificationType = uiState.verificationTypeToProcess,
                                onDismiss = { viewModel.dismissPhotoVerification() },
                                onSubmitVerification = { desc -> viewModel.verifyPhotoSubmission(desc) }
                            )
                        }
                    }
                }
            }
        }
    }
}
