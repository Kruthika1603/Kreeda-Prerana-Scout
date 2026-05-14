package com.example.talenttrail.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.talenttrail.model.Athlete
import com.example.talenttrail.model.Performance

@Database(
    entities = [Athlete::class, Performance::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun athleteDao(): AthleteDao
    abstract fun performanceDao(): PerformanceDao
}