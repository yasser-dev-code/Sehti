package com.yasserdev.sehti.data.local

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ChecklistDaoTest {
    private lateinit var database: SehtiDatabase
    private lateinit var dao: ChecklistDao

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, SehtiDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = database.checklistDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun completionIsUniquePerTaskDayAndTaskDeletionRemovesItsHistory() = runTest {
        val taskId = dao.insertTask(
            ChecklistTaskEntity(title = "Fictional task", createdAt = 1_000),
        )
        dao.insertCompletion(
            ChecklistCompletionEntity(
                taskId = taskId,
                taskTitle = "Fictional task",
                completedDateEpochDay = 20_000,
                completedAt = 2_000,
            ),
        )
        dao.insertCompletion(
            ChecklistCompletionEntity(
                taskId = taskId,
                taskTitle = "Fictional task renamed",
                completedDateEpochDay = 20_000,
                completedAt = 3_000,
            ),
        )

        assertEquals(1, dao.observeCompletions().first().size)
        assertEquals("Fictional task renamed", dao.observeCompletions().first().single().taskTitle)

        dao.deleteTaskAndHistory(dao.observeTasks().first().single())
        assertTrue(dao.observeTasks().first().isEmpty())
        assertTrue(dao.observeCompletions().first().isEmpty())
    }
}
