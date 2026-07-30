package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "crosshair")
data class CrosshairEntity(
    @PrimaryKey val id: Int = 1,
    val shape: String = "CROSS", // CROSS, DOT, CIRCLE, SNIPER, T_SHAPE
    val colorHex: String = "#00F2FE",
    val sizeDp: Int = 24,
    val thicknessDp: Int = 3,
    val opacity: Float = 0.9f,
    val dotSizeDp: Int = 4,
    val isEnabled: Boolean = true
)
