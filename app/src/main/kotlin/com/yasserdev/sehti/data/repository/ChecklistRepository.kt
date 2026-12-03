package com.yasserdev.sehti.data.repository

import com.yasserdev.sehti.data.local.ChecklistCompletionEntity
import com.yasserdev.sehti.data.local.ChecklistDao
import com.yasserdev.sehti.data.local.ChecklistTaskEntity
import com.yasserdev.sehti.domain.model.ChecklistCompletion
import com.yasserdev.sehti.domain.model.ChecklistTask
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ChecklistRepository(
    private val dao: ChecklistDao,
    private val nowMillis: () -> Long = System::currentTimeMillis,
) {
    val tasks: Flow<List<ChecklistTask>> = dao.observeTasks()
        .map { entries -> entries.map(ChecklistTaskEntity::toDomain) }

    val completions: Flow<List<ChecklistCompletion>> = dao.observeCompletions()
        .map { entries -> entries.map(ChecklistCompletionEntity::toDomain) }

    suspend fun addTask(task: ChecklistTask): Long =
        dao.insertTask(task.copy(id = 0).toEntity())

    suspend fun updateTask(task: ChecklistTask) {
        require(task.id > 0)
        dao.updateTask(task.toEntity())
    }

    suspend fun deleteTask(task: ChecklistTask) {
        dao.deleteTaskAndHistory(task.toEntity())
    }

    suspend fun setCompleted(task: ChecklistTask, date: LocalDate, completed: Boolean) {
        require(task.id > 0)
        if (completed) {
            dao.insertCompletion(
                ChecklistCompletionEntity(
                    taskId = task.id,
                    taskTitle = task.title,
                    completedDateEpochDay = date.toEpochDay(),
                    completedAt = nowMillis(),
                ),
            )
        } else {
            dao.deleteCompletion(task.id, date.toEpochDay())
        }
    }
}

private fun ChecklistTaskEntity.toDomain() = ChecklistTask(id, title, createdAt)
private fun ChecklistTask.toEntity() = ChecklistTaskEntity(id, title, createdAt)
private fun ChecklistCompletionEntity.toDomain() = ChecklistCompletion(
    id = id,
    taskId = taskId,
    taskTitle = taskTitle,
    completedDateEpochDay = completedDateEpochDay,
    completedAt = completedAt,
)
