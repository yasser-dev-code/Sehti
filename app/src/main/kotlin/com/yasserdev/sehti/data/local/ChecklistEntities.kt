package com.yasserdev.sehti.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "checklist_tasks")
data class ChecklistTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val createdAt: Long,
)

@Entity(
    tableName = "checklist_completions",
    indices = [
        Index(value = ["taskId", "completedDateEpochDay"], unique = true),
        Index(value = ["completedDateEpochDay"]),
    ],
)
data class ChecklistCompletionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val taskId: Long,
    val taskTitle: String,
    val completedDateEpochDay: Long,
    val completedAt: Long,
)
