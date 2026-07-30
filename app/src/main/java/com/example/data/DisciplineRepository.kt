package com.example.data

import kotlinx.coroutines.flow.Flow

class DisciplineRepository(private val db: AppDatabase) {

    val userStats: Flow<UserStatsEntity?> = db.userDao().getUserStats()
    val allMissions: Flow<List<MissionEntity>> = db.missionDao().getAllMissions()
    val schedule: Flow<List<ScheduleItemEntity>> = db.scheduleDao().getSchedule()
    val studySessions: Flow<List<StudySessionEntity>> = db.studyDao().getAllSessions()
    val workoutLogs: Flow<List<WorkoutLogEntity>> = db.workoutDao().getAllWorkouts()
    val youtubeCourses: Flow<List<YoutubeCourseEntity>> = db.youtubeDao().getCourses()
    val habits: Flow<List<HabitEntity>> = db.habitDao().getHabits()
    val habitLogs: Flow<List<HabitLogEntity>> = db.habitLogDao().getAllLogs()
    val learningSources: Flow<List<LearningSourceEntity>> = db.learningSourceDao().getAllLearningSources()
    val aiMemories: Flow<List<AiMemoryEntity>> = db.aiMemoryDao().getAllMemories()
    val entertainmentApps: Flow<List<EntertainmentAppEntity>> = db.entertainmentDao().getApps()
    val aiMessages: Flow<List<AiMessageEntity>> = db.messageDao().getMessages()

    suspend fun getUserStatsOnce(): UserStatsEntity? = db.userDao().getUserStatsOnce()

    suspend fun completeMission(missionId: Int, reward: Int, scoreGain: Int) {
        db.missionDao().completeMission(missionId)
        db.userDao().addFuelAndScore(reward, scoreGain)
    }

    suspend fun toggleScheduleItem(id: Int, isCompleted: Boolean) {
        db.scheduleDao().toggleScheduleItem(id, isCompleted)
    }

    suspend fun logStudySession(subject: String, durationMins: Int, notesSummary: String): Int {
        val fuelEarned = durationMins * 2 // 1 min study = 2 $FF
        val session = StudySessionEntity(
            subject = subject,
            durationMinutes = durationMins,
            notesSummary = notesSummary,
            focusFuelEarned = fuelEarned
        )
        db.studyDao().insertSession(session)
        db.userDao().addFuelAndScore(fuelEarned, scoreDelta = (durationMins / 15))
        return fuelEarned
    }

    suspend fun logWorkout(exercise: String, sets: Int, reps: Int, weightKg: Float): Int {
        val fuelEarned = 80
        val log = WorkoutLogEntity(
            exerciseName = exercise,
            sets = sets,
            reps = reps,
            weightKg = weightKg,
            caloriesBurned = sets * reps * 8,
            isVerifiedByCamera = true
        )
        db.workoutDao().insertWorkout(log)
        db.userDao().addFuelAndScore(fuelEarned, scoreDelta = 3)
        return fuelEarned
    }

    suspend fun incrementHabit(habitId: Int) {
        db.habitDao().incrementHabit(habitId)
        db.userDao().addFuelAndScore(15, scoreDelta = 1)
    }

    suspend fun buyEntertainmentPass(appId: Int, baseCost: Int, mins: Int, currentScore: Int): Boolean {
        // Dynamic Economy Calculation based on Discipline Score
        // Score < 50 => 1.5x cost (Inflation penalty)
        // Score >= 80 => 0.8x cost (Discount reward)
        val multiplier = when {
            currentScore < 50 -> 1.5f
            currentScore >= 80 -> 0.8f
            else -> 1.0f
        }
        val finalCost = (baseCost * multiplier).toInt()

        val stats = db.userDao().getUserStatsOnce()
        if (stats != null && stats.focusFuelCurrency >= finalCost) {
            db.userDao().spendFuelForEntertainment(finalCost, mins)
            db.entertainmentDao().toggleLock(appId, false)
            return true
        }
        return false
    }

    suspend fun setPersonality(personality: String) {
        db.userDao().setPersonality(personality)
    }

    suspend fun addAiMessage(sender: String, content: String, personality: String, isEscalation: Boolean = false) {
        db.messageDao().insertMessage(
            AiMessageEntity(
                sender = sender,
                content = content,
                personality = personality,
                isEscalationWarning = isEscalation
            )
        )
    }

    suspend fun addCustomCourse(channelName: String, title: String, category: String, urlOrId: String) {
        val course = YoutubeCourseEntity(
            channelName = channelName,
            title = title,
            category = category,
            videoId = urlOrId.takeLast(11),
            durationText = "20:00",
            isLiveNow = false,
            progressPercent = 0f
        )
        db.youtubeDao().insertCourse(course)
    }

    suspend fun addCustomMission(title: String, subtitle: String, category: String, reward: Int) {
        db.missionDao().insertMission(
            MissionEntity(
                title = title,
                subtitle = subtitle,
                category = category,
                focusFuelReward = reward,
                scoreGain = 3
            )
        )
    }

    suspend fun logHabitExecution(habitId: Int, habitTitle: String, count: Int, unit: String, notes: String = "") {
        db.habitDao().incrementHabit(habitId)
        db.habitLogDao().insertHabitLog(
            HabitLogEntity(
                habitId = habitId,
                habitTitle = habitTitle,
                countCompleted = count,
                unit = unit,
                notes = notes
            )
        )
        db.userDao().addFuelAndScore(15, scoreDelta = 1)
    }

    suspend fun addLearningSource(
        title: String,
        urlOrId: String,
        sourceType: String,
        teacherOrChannel: String,
        category: String
    ) {
        db.learningSourceDao().insertLearningSource(
            LearningSourceEntity(
                title = title,
                sourceUrlOrId = urlOrId,
                sourceType = sourceType,
                teacherOrChannel = teacherOrChannel,
                categoryOrSubject = category
            )
        )
    }

    suspend fun addAiMemory(category: String, key: String, value: String) {
        db.aiMemoryDao().insertMemory(
            AiMemoryEntity(
                category = category,
                memoryKey = key,
                memoryValue = value
            )
        )
    }

    suspend fun deleteAiMemory(id: Int) {
        db.aiMemoryDao().deleteMemory(id)
    }

}
