package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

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
abstract class DisciplineDatabase : RoomDatabase() {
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
        private var INSTANCE: DisciplineDatabase? = null

        fun getDatabase(context: Context): DisciplineDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DisciplineDatabase::class.java,
                    "discipline_os_database"
                )
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
