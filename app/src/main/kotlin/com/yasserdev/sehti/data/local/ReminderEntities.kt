package com.yasserdev.sehti.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "medication_reminders",
    indices = [Index(value = ["isActive"])],
)
data class MedicationReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val medicationName: String,
    val prescribedDose: String,
    val minuteOfDay: Int,
    val daysOfWeekMask: Int,
    val isActive: Boolean,
    val createdAt: Long,
)

@Entity(
    tableName = "medication_intake_history",
    indices = [Index(value = ["reminderId"]), Index(value = ["takenAt"])],
)
data class MedicationIntakeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val reminderId: Long,
    val medicationName: String,
    val prescribedDose: String,
    val scheduledAt: Long,
    val takenAt: Long,
)

@Entity(
    tableName = "care_event_reminders",
    indices = [Index(value = ["scheduledAt"]), Index(value = ["isActive"])],
)
data class CareEventReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val eventType: String,
    val title: String,
    val scheduledAt: Long,
    val notes: String,
    val isActive: Boolean,
    val createdAt: Long,
)
