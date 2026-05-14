package com.example.talenttrail.utils

import com.example.talenttrail.model.Badge

fun getBadge(event: String, value: Double): Badge {

    return when (event) {

        "100m" -> when {
            value < 11 -> Badge("National", "🏆", 0xFFFFD700)
            value < 13 -> Badge("State", "🥈", 0xFFC0C0C0)
            else -> Badge("District", "🥉", 0xFFCD7F32)
        }

        "200m" -> when {
            value < 22 -> Badge("National", "🏆", 0xFFFFD700)
            value < 26 -> Badge("State", "🥈", 0xFFC0C0C0)
            else -> Badge("District", "🥉", 0xFFCD7F32)
        }

        "Long Jump" -> when {
            value > 7 -> Badge("National", "🏆", 0xFFFFD700)
            value > 6 -> Badge("State", "🥈", 0xFFC0C0C0)
            else -> Badge("District", "🥉", 0xFFCD7F32)
        }

        else -> Badge("Participant", "🎯", 0xFF64B5F6)
    }
}