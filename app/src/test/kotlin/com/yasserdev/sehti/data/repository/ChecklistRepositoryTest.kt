package com.yasserdev.sehti.data.repository

import com.yasserdev.sehti.data.local.ChecklistCompletionEntity
import com.yasserdev.sehti.data.local.ChecklistDao
import com.yasserdev.sehti.data.local.ChecklistTaskEntity
import com.yasserdev.sehti.domain.model.ChecklistTask
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ChecklistRepositoryTest {
    @Test
    fun taskCompletionCanBeCheckedUncheckedAndDeletedWithHistory() = runTest {
        val dao = FakeChecklistDao()
        val repository = ChecklistRepository(dao) { 4_000 }
        val date = LocalDate.of(2026, 12, 3)

        val id = repository.addTask(ChecklistTask(title = "Fictional care-plan task", createdAt = 1_000))
        val task = repository.tasks.first().single()
        assertEquals(id, task.id)

        repository.setCompleted(task, date, true)
        assertEquals(date.toEpochDay(), repository.completions.first().single().completedDateEpochDay)

        repository.setCompleted(task, date, false)
        assertTrue(repository.completions.first().isEmpty())

        repository.setCompleted(task, date, true)
        repository.deleteTask(task)
        assertTrue(repository.tasks.first().isEmpty())
        assertTrue(repository.completions.first().isEmpty())
    }
}

private class FakeChecklistDao : ChecklistDao {
    private val tasks = MutableStateFlow<List<ChecklistTaskEntity>>(emptyList())
    private val completions = MutableStateFlow<List<ChecklistCompletionEntity>>(emptyList())
    override fun observeTasks(): Flow<List<ChecklistTaskEntity>> = tasks
    override fun observeCompletions(): Flow<List<ChecklistCompletionEntity>> = completions
    override suspend fun insertTask(task: ChecklistTaskEntity): Long {
        val id = (tasks.value.maxOfOrNull { it.id } ?: 0L) + 1
        tasks.value = tasks.value + task.copy(id = id)
        return id
    }
    override suspend fun updateTask(task: ChecklistTaskEntity) {
        tasks.value = tasks.value.map { if (it.id == task.id) task else it }
    }
    override suspend fun deleteTask(task: ChecklistTaskEntity) {
        tasks.value = tasks.value.filterNot { it.id == task.id }
    }
    override suspend fun insertCompletion(completion: ChecklistCompletionEntity): Long {
        val existing = completions.value.firstOrNull {
            it.taskId == completion.taskId &&
                it.completedDateEpochDay == completion.completedDateEpochDay
        }
        val id = existing?.id ?: ((completions.value.maxOfOrNull { it.id } ?: 0L) + 1)
        completions.value = completions.value.filterNot {
            it.taskId == completion.taskId &&
                it.completedDateEpochDay == completion.completedDateEpochDay
        } + completion.copy(id = id)
        return id
    }
    override suspend fun deleteCompletion(taskId: Long, epochDay: Long) {
        completions.value = completions.value.filterNot {
            it.taskId == taskId && it.completedDateEpochDay == epochDay
        }
    }
    override suspend fun deleteCompletionsForTask(taskId: Long) {
        completions.value = completions.value.filterNot { it.taskId == taskId }
    }
    override suspend fun deleteAllTasks() { tasks.value = emptyList() }
    override suspend fun deleteAllCompletions() { completions.value = emptyList() }
}
