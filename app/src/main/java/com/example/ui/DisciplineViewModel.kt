package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.data.ai.GeminiDisciplineService
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class UiState(
    val userStats: UserStatsEntity? = null,
    val missions: List<MissionEntity> = emptyList(),
    val schedule: List<ScheduleItemEntity> = emptyList(),
    val studySessions: List<StudySessionEntity> = emptyList(),
    val workoutLogs: List<WorkoutLogEntity> = emptyList(),
    val youtubeCourses: List<YoutubeCourseEntity> = emptyList(),
    val habits: List<HabitEntity> = emptyList(),
    val entertainmentApps: List<EntertainmentAppEntity> = emptyList(),
    val aiMessages: List<AiMessageEntity> = emptyList(),
    val isAiThinking: Boolean = false,
    val activeAlarmMission: MissionEntity? = null,
    val photoVerificationResult: String? = null,
    val currentAiPersonality: String = "Military Commander",
    val pomodoroMinutes: Int = 25,
    val pomodoroSeconds: Int = 0,
    val isPomodoroRunning: Boolean = false,
    val aiQuizResult: String? = null,
    val showPhotoVerificationDialog: Boolean = false,
    val verificationTypeToProcess: String = "PhotoDesk",
    val snackbarMessage: String? = null
)

class DisciplineViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val repository = DisciplineRepository(db)
    private val aiService = GeminiDisciplineService()

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.userStats.collect { stats ->
                _uiState.update { it.copy(userStats = stats, currentAiPersonality = stats?.aiPersonality ?: "Military Commander") }
            }
        }
        viewModelScope.launch {
            repository.allMissions.collect { list ->
                _uiState.update { it.copy(missions = list) }
            }
        }
        viewModelScope.launch {
            repository.schedule.collect { list ->
                _uiState.update { it.copy(schedule = list) }
            }
        }
        viewModelScope.launch {
            repository.studySessions.collect { list ->
                _uiState.update { it.copy(studySessions = list) }
            }
        }
        viewModelScope.launch {
            repository.workoutLogs.collect { list ->
                _uiState.update { it.copy(workoutLogs = list) }
            }
        }
        viewModelScope.launch {
            repository.youtubeCourses.collect { list ->
                _uiState.update { it.copy(youtubeCourses = list) }
            }
        }
        viewModelScope.launch {
            repository.habits.collect { list ->
                _uiState.update { it.copy(habits = list) }
            }
        }
        viewModelScope.launch {
            repository.entertainmentApps.collect { list ->
                _uiState.update { it.copy(entertainmentApps = list) }
            }
        }
        viewModelScope.launch {
            repository.aiMessages.collect { list ->
                _uiState.update { it.copy(aiMessages = list) }
            }
        }
    }

    fun completeMission(mission: MissionEntity) {
        viewModelScope.launch {
            repository.completeMission(mission.id, mission.focusFuelReward, mission.scoreGain)
            showSnackbar("Mission completed! Earned +${mission.focusFuelReward} \$FF")
        }
    }

    fun toggleSchedule(item: ScheduleItemEntity) {
        viewModelScope.launch {
            repository.toggleScheduleItem(item.id, !item.isCompleted)
        }
    }

    fun logStudySession(subject: String, mins: Int, notes: String) {
        viewModelScope.launch {
            val fuel = repository.logStudySession(subject, mins, notes)
            showSnackbar("Study session logged! +$fuel \$FF earned.")
        }
    }

    fun logWorkout(exercise: String, sets: Int, reps: Int, weightKg: Float) {
        viewModelScope.launch {
            val fuel = repository.logWorkout(exercise, sets, reps, weightKg)
            showSnackbar("Workout logged! +$fuel \$FF earned.")
        }
    }

    fun incrementHabit(habitId: Int) {
        viewModelScope.launch {
            repository.incrementHabit(habitId)
            showSnackbar("Habit progress updated! +15 \$FF")
        }
    }

    fun buyEntertainmentPass(app: EntertainmentAppEntity) {
        val stats = uiState.value.userStats ?: return
        viewModelScope.launch {
            val success = repository.buyEntertainmentPass(app.id, app.costPer15Mins, 15, stats.disciplineScore)
            if (success) {
                showSnackbar("15-Minute Pass unlocked for ${app.appName}!")
            } else {
                showSnackbar("Insufficient Focus Fuel (\$FF)! Complete study or workout missions first.")
            }
        }
    }

    fun setPersonality(personality: String) {
        viewModelScope.launch {
            repository.setPersonality(personality)
            _uiState.update { it.copy(currentAiPersonality = personality) }
            showSnackbar("AI Personality switched to $personality")
        }
    }

    fun sendMessageToAi(userPrompt: String) {
        if (userPrompt.isBlank()) return
        val currentPersonality = uiState.value.currentAiPersonality
        val stats = uiState.value.userStats
        val contextSummary = "Score: ${stats?.disciplineScore}%, \$FF: ${stats?.focusFuelCurrency}, Streak: ${stats?.currentStreak}d"

        viewModelScope.launch {
            repository.addAiMessage("User", userPrompt, currentPersonality)
            _uiState.update { it.copy(isAiThinking = true) }

            val reply = aiService.generateAiResponse(userPrompt, currentPersonality, contextSummary)

            repository.addAiMessage("AI Assistant", reply, currentPersonality)
            _uiState.update { it.copy(isAiThinking = false) }
        }
    }

    fun generateQuizForTopic(topic: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isAiThinking = true) }
            val quiz = aiService.generateStudyQuizAndSummary(topic)
            _uiState.update { it.copy(aiQuizResult = quiz, isAiThinking = false) }
        }
    }

    fun openPhotoVerification(verificationType: String) {
        _uiState.update {
            it.copy(
                showPhotoVerificationDialog = true,
                verificationTypeToProcess = verificationType,
                photoVerificationResult = null
            )
        }
    }

    fun dismissPhotoVerification() {
        _uiState.update { it.copy(showPhotoVerificationDialog = false) }
    }

    fun verifyPhotoSubmission(description: String) {
        val type = uiState.value.verificationTypeToProcess
        viewModelScope.launch {
            _uiState.update { it.copy(isAiThinking = true) }
            val result = aiService.verifyPhotoProof(type, description)
            repository.addAiMessage("AI Assistant", "VERIFICATION RESULT ($type): $result", uiState.value.currentAiPersonality)
            _uiState.update {
                it.copy(
                    photoVerificationResult = result,
                    isAiThinking = false,
                    showPhotoVerificationDialog = false
                )
            }
            showSnackbar("Verification result: $result")
        }
    }

    fun addCustomYoutubeCourse(channel: String, title: String, category: String, videoIdOrUrl: String) {
        viewModelScope.launch {
            repository.addCustomCourse(channel, title, category, videoIdOrUrl)
            showSnackbar("Course added to Distraction-Free Study Player!")
        }
    }

    fun addCustomMission(title: String, subtitle: String, category: String, reward: Int) {
        viewModelScope.launch {
            repository.addCustomMission(title, subtitle, category, reward)
            showSnackbar("New Mission created!")
        }
    }

    fun showSnackbar(msg: String) {
        _uiState.update { it.copy(snackbarMessage = msg) }
    }

    fun clearSnackbar() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }
}
