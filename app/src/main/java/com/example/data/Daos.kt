package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM user_stats WHERE id = 1")
    fun getUserStats(): Flow<UserStatsEntity?>

    @Query("SELECT * FROM user_stats WHERE id = 1")
    suspend fun getUserStatsOnce(): UserStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateStats(stats: UserStatsEntity)

    @Query("UPDATE user_stats SET focusFuelCurrency = focusFuelCurrency + :delta, disciplineScore = MIN(100, MAX(0, disciplineScore + :scoreDelta)) WHERE id = 1")
    suspend fun addFuelAndScore(delta: Int, scoreDelta: Int)

    @Query("UPDATE user_stats SET remainingEntertainmentMins = remainingEntertainmentMins + :mins, focusFuelCurrency = focusFuelCurrency - :cost WHERE id = 1")
    suspend fun spendFuelForEntertainment(cost: Int, mins: Int)

    @Query("UPDATE user_stats SET aiPersonality = :personality WHERE id = 1")
    suspend fun setPersonality(personality: String)
}

@Dao
interface MissionDao {
    @Query("SELECT * FROM missions ORDER BY isCompleted ASC, id DESC")
    fun getAllMissions(): Flow<List<MissionEntity>>

    @Query("SELECT * FROM missions WHERE id = :id")
    suspend fun getMissionById(id: Int): MissionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMission(mission: MissionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(missions: List<MissionEntity>)

    @Query("UPDATE missions SET isCompleted = 1 WHERE id = :missionId")
    suspend fun completeMission(missionId: Int)

    @Query("DELETE FROM missions WHERE id = :id")
    suspend fun deleteMissionById(id: Int)
}

@Dao
interface ScheduleDao {
    @Query("SELECT * FROM schedule ORDER BY id ASC")
    fun getSchedule(): Flow<List<ScheduleItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScheduleItem(item: ScheduleItemEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<ScheduleItemEntity>)

    @Query("UPDATE schedule SET isCompleted = :completed WHERE id = :id")
    suspend fun toggleScheduleItem(id: Int, completed: Boolean)
}

@Dao
interface StudyDao {
    @Query("SELECT * FROM study_sessions ORDER BY timestamp DESC")
    fun getAllSessions(): Flow<List<StudySessionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: StudySessionEntity)
}

@Dao
interface WorkoutDao {
    @Query("SELECT * FROM workout_logs ORDER BY timestamp DESC")
    fun getAllWorkouts(): Flow<List<WorkoutLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkout(log: WorkoutLogEntity)
}

@Dao
interface YoutubeDao {
    @Query("SELECT * FROM youtube_courses ORDER BY isLiveNow DESC, id ASC")
    fun getCourses(): Flow<List<YoutubeCourseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourse(course: YoutubeCourseEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(courses: List<YoutubeCourseEntity>)

    @Query("UPDATE youtube_courses SET progressPercent = :progress WHERE id = :id")
    suspend fun updateProgress(id: Int, progress: Float)
}

@Dao
interface HabitDao {
    @Query("SELECT * FROM habits ORDER BY id ASC")
    fun getHabits(): Flow<List<HabitEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabit(habit: HabitEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(habits: List<HabitEntity>)

    @Query("UPDATE habits SET currentCount = MIN(targetCount, currentCount + 1) WHERE id = :id")
    suspend fun incrementHabit(id: Int)
}

@Dao
interface EntertainmentDao {
    @Query("SELECT * FROM entertainment_apps ORDER BY id ASC")
    fun getApps(): Flow<List<EntertainmentAppEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(apps: List<EntertainmentAppEntity>)

    @Query("UPDATE entertainment_apps SET isLocked = :isLocked WHERE id = :id")
    suspend fun toggleLock(id: Int, isLocked: Boolean)
}

@Dao
interface MessageDao {
    @Query("SELECT * FROM ai_messages ORDER BY timestamp ASC")
    fun getMessages(): Flow<List<AiMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: AiMessageEntity)

    @Query("DELETE FROM ai_messages")
    suspend fun clearHistory()
}

@Dao
interface HabitLogDao {
    @Query("SELECT * FROM habit_logs ORDER BY timestamp DESC")
    fun getAllLogs(): Flow<List<HabitLogEntity>>

    @Query("SELECT * FROM habit_logs WHERE habitId = :habitId ORDER BY timestamp DESC")
    fun getLogsForHabit(habitId: Int): Flow<List<HabitLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabitLog(log: HabitLogEntity)

    @Query("DELETE FROM habit_logs WHERE id = :id")
    suspend fun deleteHabitLog(id: Int)
}

@Dao
interface LearningSourceDao {
    @Query("SELECT * FROM learning_sources ORDER BY isFavorite DESC, lastAccessedTimestamp DESC")
    fun getAllLearningSources(): Flow<List<LearningSourceEntity>>

    @Query("SELECT * FROM learning_sources WHERE categoryOrSubject = :category ORDER BY lastAccessedTimestamp DESC")
    fun getLearningSourcesByCategory(category: String): Flow<List<LearningSourceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLearningSource(source: LearningSourceEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(sources: List<LearningSourceEntity>)

    @Query("UPDATE learning_sources SET completedLectures = :completed WHERE id = :id")
    suspend fun updateProgress(id: Int, completed: Int)

    @Query("DELETE FROM learning_sources WHERE id = :id")
    suspend fun deleteLearningSource(id: Int)
}

@Dao
interface AiMemoryDao {
    @Query("SELECT * FROM ai_long_term_memory ORDER BY timestamp DESC")
    fun getAllMemories(): Flow<List<AiMemoryEntity>>

    @Query("SELECT * FROM ai_long_term_memory WHERE category = :category ORDER BY timestamp DESC")
    fun getMemoriesByCategory(category: String): Flow<List<AiMemoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMemory(memory: AiMemoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllMemories(memories: List<AiMemoryEntity>)

    @Query("DELETE FROM ai_long_term_memory WHERE id = :id")
    suspend fun deleteMemory(id: Int)
}

