package com.yasserdev.sehti.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "blood_glucose_entries")
data class BloodGlucoseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val measuredAt: Long,
    val valueMgDl: Double,
    val measurementContext: String,
    val notes: String,
)
