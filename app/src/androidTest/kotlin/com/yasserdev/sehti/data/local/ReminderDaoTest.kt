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
class ReminderDaoTest {
    private lateinit var database: SehtiDatabase
    private lateinit var dao: ReminderDao

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, SehtiDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = database.reminderDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun storesMedicationHistoryAndCareEventsThenDeletesAll() = runTest {
        val reminderId = dao.insertMedicationReminder(
            MedicationReminderEntity(
                medicationName = "Medicine",
                prescribedDose = "Prescribed dose",
                minuteOfDay = 480,
                daysOfWeekMask = 127,
                isActive = true,
                createdAt = 1_000,
            ),
        )
        dao.insertMedicationIntake(
            MedicationIntakeEntity(
                reminderId = reminderId,
                medicationName = "Medicine",
                prescribedDose = "Prescribed dose",
                scheduledAt = 2_000,
                takenAt = 2_100,
            ),
        )
        dao.insertCareEvent(
            CareEventReminderEntity(
                eventType = "APPOINTMENT",
                title = "Doctor visit",
                scheduledAt = 3_000,
                notes = "Bring journal",
                isActive = true,
                createdAt = 1_000,
            ),
        )

        assertEquals(1, dao.observeMedicationReminders().first().size)
        assertEquals(1, dao.observeMedicationHistory().first().size)
        assertEquals(1, dao.observeCareEvents().first().size)

        dao.deleteAll()

        assertTrue(dao.observeMedicationReminders().first().isEmpty())
        assertTrue(dao.observeMedicationHistory().first().isEmpty())
        assertTrue(dao.observeCareEvents().first().isEmpty())
    }
}
