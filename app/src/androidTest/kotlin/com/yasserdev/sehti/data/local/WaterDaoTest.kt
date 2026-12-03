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
class WaterDaoTest {
    private lateinit var database: SehtiDatabase
    private lateinit var dao: WaterDao

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, SehtiDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = database.waterDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun storesUpdatesAndDeletesAllWaterData() = runTest {
        val intakeId = dao.insertIntake(WaterIntakeEntity(amountMl = 250, consumedAt = 2_000, createdAt = 1_000))
        val glassId = dao.insertGlassPreset(
            WaterGlassPresetEntity(label = "Kitchen glass", amountMl = 220, createdAt = 1_000),
        )
        val reminderId = dao.insertReminder(
            WaterReminderEntity(minuteOfDay = 600, isActive = true, createdAt = 1_000),
        )

        dao.updateIntake(dao.observeIntakes().first().single().copy(amountMl = 300))
        assertEquals(intakeId, dao.observeIntakes().first().single().id)
        assertEquals(300, dao.observeIntakes().first().single().amountMl)
        assertEquals(glassId, dao.observeGlassPresets().first().single().id)
        assertEquals(reminderId, dao.observeReminders().first().single().id)

        dao.deleteAll()
        assertTrue(dao.observeIntakes().first().isEmpty())
        assertTrue(dao.observeGlassPresets().first().isEmpty())
        assertTrue(dao.observeReminders().first().isEmpty())
    }
}
