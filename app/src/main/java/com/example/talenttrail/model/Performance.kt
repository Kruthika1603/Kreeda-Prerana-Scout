package com.example.talenttrail.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "performance")
data class Performance(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val athleteId: Int,
    val event: String,   // sprint / jump
    val value: Double,   // time or distance
    val date: Long = System.currentTimeMillis()
)