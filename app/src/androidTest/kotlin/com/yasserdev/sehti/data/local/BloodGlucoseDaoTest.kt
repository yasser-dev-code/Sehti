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
class BloodGlucoseDaoTest {
    private lateinit var database: SehtiDatabase
    private lateinit var dao: BloodGlucoseDao

    @Before
    fun createDatabase() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, SehtiDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = database.bloodGlucoseDao()
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun insertUpdateAndDeleteAllPreserveExpectedOrdering() = runTest {
        val olderId = dao.insert(
            BloodGlucoseEntity(
                measuredAt = 1_000,
                valueMgDl = 100.0,
                measurementContext = "FASTING",
                notes = "older",
            ),
        )
        dao.insert(
            BloodGlucoseEntity(
                measuredAt = 2_000,
                valueMgDl = 140.0,
                measurementContext = "AFTER_MEAL",
                notes = "newer",
            ),
        )

        assertEquals(listOf("newer", "older"), dao.observeAll().first().map { it.notes })

        dao.update(
            BloodGlucoseEntity(
                id = olderId,
                measuredAt = 1_000,
                valueMgDl = 105.0,
                measurementContext = "FASTING",
                notes = "updated",
            ),
        )
        assertEquals(105.0, dao.observeAll().first().last().valueMgDl, 0.0)

        dao.deleteAll()
        assertTrue(dao.observeAll().first().isEmpty())
    }
}
