package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey val id: Int = 1,
    val disciplineScore: Int = 85, // 0 to 100
    val focusFuelCurrency: Int = 340, // $FF
    val currentStreak: Int = 12, // days
    val levelName: String = "Scholar", // Beginner, Student, Scholar, Warrior, Monk, Master, Legend
    val studyHoursToday: Float = 3.5f,
    val gymHoursToday: Float = 1.2f,
    val remainingEntertainmentMins: Int = 45,
    val aiPersonality: String = "Military Commander", // Friendly Coach, Strict Coach, Military Commander, Anime Sensei, Monk Mode
    val isEmergencyUnlocked: Boolean = false,
    val totalMissionsCompleted: Int = 48,
    val totalFocusMinutes: Int = 1250,
    val sleepQualityScore: Int = 90
)

@Entity(tableName = "missions")
data class MissionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val subtitle: String,
    val category: String, // Study, Gym, Mindfulness, Routine, Boss Challenge
    val focusFuelReward: Int,
    val scoreGain: Int,
    val isCompleted: Boolean = false,
    val verificationType: String = "None", // None, PhotoDesk, PhotoGym, PhotoBook, Quiz
    val dueTime: String = "20:00"
)

@Entity(tableName = "schedule")
data class ScheduleItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val timeSlot: String,
    val category: String, // Lecture, Workout, Deep Focus, Rest
    val isCompleted: Boolean = false,
    val locationOrNote: String = ""
)

@Entity(tableName = "study_sessions")
data class StudySessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subject: String,
    val durationMinutes: Int,
    val notesSummary: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val focusFuelEarned: Int = 50
)

@Entity(tableName = "workout_logs")
data class WorkoutLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val exerciseName: String,
    val sets: Int,
    val reps: Int,
    val weightKg: Float,
    val caloriesBurned: Int,
    val isVerifiedByCamera: Boolean = true,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "youtube_courses")
data class YoutubeCourseEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val channelName: String,
    val title: String,
    val category: String, // Math, CS, Physics, Fitness, Mindset
    val videoId: String,
    val durationText: String,
    val isLiveNow: Boolean = false,
    val progressPercent: Float = 0f
)

@Entity(tableName = "habits")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val targetCount: Int,
    val currentCount: Int = 0,
    val unit: String, // Glasses, Steps, Minutes, Breaths
    val streakDays: Int = 0,
    val iconName: String
)

@Entity(tableName = "entertainment_apps")
data class EntertainmentAppEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val appName: String,
    val packageName: String,
    val costPer15Mins: Int,
    val isLocked: Boolean = true,
    val dailyLimitMins: Int = 30,
    val usedMinsToday: Int = 0,
    val iconName: String
)

@Entity(tableName = "ai_messages")
data class AiMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val sender: String, // User or AI
    val content: String,
    val personality: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isEscalationWarning: Boolean = false
)

@Entity(tableName = "habit_logs")
data class HabitLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val habitId: Int,
    val habitTitle: String,
    val countCompleted: Int,
    val unit: String,
    val timestamp: Long = System.currentTimeMillis(),
    val notes: String = ""
)

@Entity(tableName = "learning_sources")
data class LearningSourceEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val sourceUrlOrId: String,
    val sourceType: String, // YouTube Channel, Playlist, Lecture Link, PDF Book, Course Link
    val teacherOrChannel: String,
    val categoryOrSubject: String, // Physics, Math, Computer Science, Gym/Fitness
    val totalLectures: Int = 10,
    val completedLectures: Int = 0,
    val isFavorite: Boolean = false,
    val lastAccessedTimestamp: Long = System.currentTimeMillis(),
    val tags: String = "core_curriculum"
)

@Entity(tableName = "ai_long_term_memory")
data class AiMemoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String, // Teacher, Schedule, Exam, WeakTopic, StrongTopic, Goal
    val memoryKey: String,
    val memoryValue: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isUserSpecified: Boolean = true
)

