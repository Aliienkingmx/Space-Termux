package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class GameEntity(
    @PrimaryKey val packageName: String,
    val title: String,
    val category: String,
    val isInstalledOnDevice: Boolean = false,
    val targetFps: Int = 120,
    val performanceMode: String = "TURBO", // TURBO, BALANCED, SAVER
    val touchSensitivity: Float = 2.0f,
    val resolutionScale: String = "Native", // Native, 1080p, 720p
    val isFavorite: Boolean = false,
    val totalPlaySeconds: Long = 0L,
    val lastPlayedTime: Long = System.currentTimeMillis()
)
