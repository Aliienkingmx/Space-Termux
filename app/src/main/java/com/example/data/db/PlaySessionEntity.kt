package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "play_sessions")
data class PlaySessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val packageName: String,
    val gameTitle: String,
    val durationSeconds: Long,
    val avgFps: Int,
    val maxTempCelsius: Int,
    val timestamp: Long = System.currentTimeMillis()
)
