package com.example.talenttrail.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.talenttrail.model.Performance

@Dao
interface PerformanceDao {

    @Insert
    suspend fun insertPerformance(performance: Performance)

    // ✅ JOIN QUERY (USED IN PERFORMANCE HISTORY SCREEN)
    @Query("""
        SELECT 
            athletes.name AS athleteName,
            performance.event AS event,
            performance.value AS value
        FROM performance
        INNER JOIN athletes 
        ON performance.athleteId = athletes.id
        ORDER BY performance.id DESC
    """)
    suspend fun getAllPerformances(): List<AthletePerformance>


    // ✅ RAW DATA (USED IN LEADERBOARD + GRAPH)
    @Query("SELECT * FROM performance")
    suspend fun getAllPerformancesRaw(): List<Performance>
}


