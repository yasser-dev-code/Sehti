package com.yasserdev.sehti.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gout_flare_entries")
data class GoutFlareEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val startedAt: Long,
    val affectedJoint: String,
    val painSeverity: Int,
    val hasSwelling: Boolean,
    val notes: String,
)

@Entity(tableName = "uric_acid_entries")
data class UricAcidEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val measuredAt: Long,
    val valueMgDl: Double,
    val notes: String,
)
