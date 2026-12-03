package com.yasserdev.sehti.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ChecklistDao {
    @Query("SELECT * FROM checklist_tasks ORDER BY createdAt, id")
    fun observeTasks(): Flow<List<ChecklistTaskEntity>>

    @Query(
        "SELECT * FROM checklist_completions " +
            "ORDER BY completedDateEpochDay DESC, completedAt DESC, id DESC",
    )
    fun observeCompletions(): Flow<List<ChecklistCompletionEntity>>

    @Insert
    suspend fun insertTask(task: ChecklistTaskEntity): Long

    @Update
    suspend fun updateTask(task: ChecklistTaskEntity)

    @Delete
    suspend fun deleteTask(task: ChecklistTaskEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompletion(completion: ChecklistCompletionEntity): Long

    @Query(
        "DELETE FROM checklist_completions " +
            "WHERE taskId = :taskId AND completedDateEpochDay = :epochDay",
    )
    suspend fun deleteCompletion(taskId: Long, epochDay: Long)

    @Query("DELETE FROM checklist_completions WHERE taskId = :taskId")
    suspend fun deleteCompletionsForTask(taskId: Long)

    @Query("DELETE FROM checklist_tasks")
    suspend fun deleteAllTasks()

    @Query("DELETE FROM checklist_completions")
    suspend fun deleteAllCompletions()

    @Transaction
    suspend fun deleteTaskAndHistory(task: ChecklistTaskEntity) {
        deleteCompletionsForTask(task.id)
        deleteTask(task)
    }

    @Transaction
    suspend fun deleteAll() {
        deleteAllCompletions()
        deleteAllTasks()
    }
}
