package com.example.talenttrail.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.talenttrail.model.Athlete

@Dao
interface AthleteDao {

    @Insert
    suspend fun insertAthlete(athlete: Athlete)

    @Query("SELECT * FROM athletes")
    suspend fun getAllAthletes(): List<Athlete>

    // ================= DUPLICATE CHECK =================

    @Query("""
        SELECT * FROM athletes
        WHERE LOWER(name) = LOWER(:name)
        AND age = :age
        AND LOWER(sport) = LOWER(:sport)
        LIMIT 1
    """)
    suspend fun findDuplicateAthlete(
        name: String,
        age: Int,
        sport: String
    ): Athlete?
}