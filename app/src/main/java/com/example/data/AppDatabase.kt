package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        UserStatsEntity::class,
        MissionEntity::class,
        ScheduleItemEntity::class,
        StudySessionEntity::class,
        WorkoutLogEntity::class,
        YoutubeCourseEntity::class,
        HabitEntity::class,
        EntertainmentAppEntity::class,
        AiMessageEntity::class,
        HabitLogEntity::class,
        LearningSourceEntity::class,
        AiMemoryEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun missionDao(): MissionDao
    abstract fun scheduleDao(): ScheduleDao
    abstract fun studyDao(): StudyDao
    abstract fun workoutDao(): WorkoutDao
    abstract fun youtubeDao(): YoutubeDao
    abstract fun habitDao(): HabitDao
    abstract fun entertainmentDao(): EntertainmentDao
    abstract fun messageDao(): MessageDao
    abstract fun habitLogDao(): HabitLogDao
    abstract fun learningSourceDao(): LearningSourceDao
    abstract fun aiMemoryDao(): AiMemoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "discipline_os_database"
                )
                    .addCallback(DatabaseCallback(context.applicationContext))
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback(private val context: Context) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                CoroutineScope(Dispatchers.IO).launch {
                    val database = getDatabase(context)
                    seedData(database)
                }
            }

            private suspend fun seedData(db: AppDatabase) {
                // Seed User Stats
                db.userDao().insertOrUpdateStats(
                    UserStatsEntity(
                        disciplineScore = 88,
                        focusFuelCurrency = 420,
                        currentStreak = 14,
                        levelName = "Scholar",
                        studyHoursToday = 3.5f,
                        gymHoursToday = 1.0f,
                        remainingEntertainmentMins = 30,
                        aiPersonality = "Military Commander"
                    )
                )

                // Seed Missions
                db.missionDao().insertAll(
                    listOf(
                        MissionEntity(
                            title = "Complete 2h Deep Focus Study Session",
                            subtitle = "Algorithms & Data Structures revision",
                            category = "Study",
                            focusFuelReward = 120,
                            scoreGain = 5,
                            verificationType = "PhotoDesk",
                            dueTime = "14:00"
                        ),
                        MissionEntity(
                            title = "Chest & Triceps Hypertrophy Workout",
                            subtitle = "Log 4 exercises with form check photo",
                            category = "Gym",
                            focusFuelReward = 100,
                            scoreGain = 4,
                            verificationType = "PhotoGym",
                            dueTime = "17:30"
                        ),
                        MissionEntity(
                            title = "Solve 3 AI Dynamic Doubt Quizzes",
                            subtitle = "Test retention on Operating Systems lecture",
                            category = "Mindfulness",
                            focusFuelReward = 60,
                            scoreGain = 3,
                            verificationType = "Quiz",
                            dueTime = "20:00"
                        ),
                        MissionEntity(
                            title = "BOSS CHALLENGE: 0 Social Media Day",
                            subtitle = "Keep Instagram and TikTok completely locked",
                            category = "Boss Challenge",
                            focusFuelReward = 300,
                            scoreGain = 10,
                            verificationType = "None",
                            dueTime = "23:59"
                        )
                    )
                )

                // Seed Schedule Items
                db.scheduleDao().insertAll(
                    listOf(
                        ScheduleItemEntity(title = "6:00 AM - Cold Shower & Meditation", timeSlot = "06:00 AM - 06:30 AM", category = "Mindfulness", isCompleted = true, locationOrNote = "Mindset Reset"),
                        ScheduleItemEntity(title = "7:30 AM - Operating Systems Lecture", timeSlot = "07:30 AM - 09:30 AM", category = "Lecture", isCompleted = true, locationOrNote = "Hall 4B"),
                        ScheduleItemEntity(title = "10:00 AM - Deep Focus Math Pomodoro", timeSlot = "10:00 AM - 12:00 PM", category = "Deep Focus", isCompleted = false, locationOrNote = "Library Desk 12"),
                        ScheduleItemEntity(title = "5:00 PM - Heavy Push Gym Session", timeSlot = "05:00 PM - 06:15 PM", category = "Workout", isCompleted = false, locationOrNote = "Power Gym"),
                        ScheduleItemEntity(title = "9:00 PM - Nightly AI Reflection & Sleep Prep", timeSlot = "09:00 PM - 09:30 PM", category = "Rest", isCompleted = false, locationOrNote = "Monk Mode Protocol")
                    )
                )

                // Seed Youtube Educational Courses (Distraction-Free)
                db.youtubeDao().insertAll(
                    listOf(
                        YoutubeCourseEntity(channelName = "MIT OpenCourseWare", title = "Lecture 1: Introduction to Algorithms", category = "Computer Science", videoId = "0IAPZzGSbME", durationText = "48:15", isLiveNow = false, progressPercent = 0.65f),
                        YoutubeCourseEntity(channelName = "3Blue1Brown", title = "Essence of Linear Algebra - Chapter 1", category = "Math", videoId = "fNk_zzaMoEg", durationText = "12:04", isLiveNow = false, progressPercent = 0.90f),
                        YoutubeCourseEntity(channelName = "Huberman Lab", title = "LIVE NOW: Science of Focus, Dopamine & High Performance", category = "Mindset", videoId = "gXVUOI6x37M", durationText = "LIVE", isLiveNow = true, progressPercent = 0.15f),
                        YoutubeCourseEntity(channelName = "Jeff Nippard", title = "The Ultimate Push Workout (Science Explained)", category = "Fitness", videoId = "6S4jS1tXbE4", durationText = "18:30", isLiveNow = false, progressPercent = 0.30f)
                    )
                )

                // Seed Habits
                db.habitDao().insertAll(
                    listOf(
                        HabitEntity(title = "Hydration Goal", targetCount = 8, currentCount = 5, unit = "Glasses", streakDays = 14, iconName = "Water"),
                        HabitEntity(title = "10k Daily Steps", targetCount = 10000, currentCount = 6800, unit = "Steps", streakDays = 9, iconName = "DirectionsWalk"),
                        HabitEntity(title = "Box Breathing", targetCount = 3, currentCount = 2, unit = "Sessions", streakDays = 12, iconName = "Air"),
                        HabitEntity(title = "Postural Check", targetCount = 5, currentCount = 3, unit = "Checks", streakDays = 5, iconName = "Accessibility")
                    )
                )

                // Seed Entertainment Apps (Blocked by default, unlocked with Focus Fuel)
                db.entertainmentDao().insertAll(
                    listOf(
                        EntertainmentAppEntity(appName = "Instagram", packageName = "com.instagram.android", costPer15Mins = 60, isLocked = true, dailyLimitMins = 30, usedMinsToday = 10, iconName = "Camera"),
                        EntertainmentAppEntity(appName = "YouTube Shorts / Fun", packageName = "com.google.android.youtube", costPer15Mins = 50, isLocked = true, dailyLimitMins = 45, usedMinsToday = 15, iconName = "PlayArrow"),
                        EntertainmentAppEntity(appName = "TikTok", packageName = "com.zhiliaoapp.musically", costPer15Mins = 80, isLocked = true, dailyLimitMins = 20, usedMinsToday = 0, iconName = "VideoLibrary"),
                        EntertainmentAppEntity(appName = "Mobile Games", packageName = "com.supercell.clashroyale", costPer15Mins = 70, isLocked = true, dailyLimitMins = 30, usedMinsToday = 5, iconName = "SportsEsports")
                    )
                )

                // Seed initial AI Messages
                db.messageDao().insertMessage(
                    AiMessageEntity(
                        sender = "AI Assistant",
                        content = "ATTENTION RECRUIT! Discipline OS initialized. Your current Discipline Score is 88%. Today's focus requirement: 2 hours of Data Structures & Push Workout. No entertainment unlock until 120 \$FF earned. Execute!",
                        personality = "Military Commander"
                    )
                )

                // Seed Learning Sources
                db.learningSourceDao().insertAll(
                    listOf(
                        LearningSourceEntity(
                            title = "Algorithms & Data Structures",
                            sourceUrlOrId = "https://youtube.com/playlist?list=algorithms_mit",
                            sourceType = "YouTube Playlist",
                            teacherOrChannel = "MIT OpenCourseWare",
                            categoryOrSubject = "Computer Science",
                            totalLectures = 24,
                            completedLectures = 12,
                            isFavorite = true,
                            tags = "Core CS, Algorithms"
                        ),
                        LearningSourceEntity(
                            title = "Physics: Electricity & Magnetism",
                            sourceUrlOrId = "https://youtube.com/c/PhysicsWallah",
                            sourceType = "YouTube Channel",
                            teacherOrChannel = "Physics Wallah",
                            categoryOrSubject = "Physics",
                            totalLectures = 30,
                            completedLectures = 18,
                            isFavorite = true,
                            tags = "Physics, Entrance Prep"
                        ),
                        LearningSourceEntity(
                            title = "Linear Algebra Visualized",
                            sourceUrlOrId = "https://youtube.com/playlist?list=3blue1brown_algebra",
                            sourceType = "Course Link",
                            teacherOrChannel = "3Blue1Brown",
                            categoryOrSubject = "Math",
                            totalLectures = 15,
                            completedLectures = 10,
                            isFavorite = false,
                            tags = "Math, Geometry"
                        )
                    )
                )

                // Seed AI Long-Term Memory Engine
                db.aiMemoryDao().insertAllMemories(
                    listOf(
                        AiMemoryEntity(category = "Teacher", memoryKey = "Physics Teacher", memoryValue = "Physics Wallah"),
                        AiMemoryEntity(category = "Teacher", memoryKey = "DSA Teacher", memoryValue = "Love Babbar"),
                        AiMemoryEntity(category = "Schedule", memoryKey = "Gym Time", memoryValue = "6:00 PM"),
                        AiMemoryEntity(category = "Schedule", memoryKey = "Wake-up Time", memoryValue = "7:00 AM"),
                        AiMemoryEntity(category = "Schedule", memoryKey = "Sleep Time", memoryValue = "11:00 PM"),
                        AiMemoryEntity(category = "Exam", memoryKey = "Semester Final Exam", memoryValue = "15 December"),
                        AiMemoryEntity(category = "WeakTopic", memoryKey = "Weak Subject", memoryValue = "Physics Rotational Motion"),
                        AiMemoryEntity(category = "StrongTopic", memoryKey = "Strong Subject", memoryValue = "Mathematics & Logic"),
                        AiMemoryEntity(category = "Goal", memoryKey = "Target Grade", memoryValue = "First Division (Distinction)")
                    )
                )

            }
        }
    }
}
