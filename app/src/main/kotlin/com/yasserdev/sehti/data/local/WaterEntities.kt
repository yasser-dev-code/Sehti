package com.yasserdev.sehti.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "water_intake_entries",
    indices = [Index(value = ["consumedAt"])],
)
data class WaterIntakeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val amountMl: Int,
    val consumedAt: Long,
    val createdAt: Long,
)

@Entity(tableName = "water_glass_presets")
data class WaterGlassPresetEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val label: String,
    val amountMl: Int,
    val createdAt: Long,
)

@Entity(
    tableName = "water_reminders",
    indices = [Index(value = ["isActive"])],
)
data class WaterReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val minuteOfDay: Int,
    val isActive: Boolean,
    val createdAt: Long,
)
