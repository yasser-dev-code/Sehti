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
class GoutDaoTest {
    private lateinit var database: SehtiDatabase
    private lateinit var dao: GoutDao

    @Before
    fun createDatabase() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, SehtiDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = database.goutDao()
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun flareAndUricAcidCrudAndDeleteAllUseSeparateHistories() = runTest {
        val olderFlareId = dao.insertFlare(
            GoutFlareEntity(
                startedAt = 1_000,
                affectedJoint = "Big toe",
                painSeverity = 7,
                hasSwelling = true,
                notes = "older",
            ),
        )
        dao.insertFlare(
            GoutFlareEntity(
                startedAt = 2_000,
                affectedJoint = "Ankle",
                painSeverity = 4,
                hasSwelling = false,
                notes = "newer",
            ),
        )
        val uricAcidId = dao.insertUricAcid(
            UricAcidEntity(
                measuredAt = 3_000,
                valueMgDl = 6.2,
                notes = "lab",
            ),
        )

        assertEquals(listOf("Ankle", "Big toe"), dao.observeFlares().first().map { it.affectedJoint })
        assertEquals(6.2, dao.observeUricAcidReadings().first().single().valueMgDl, 0.0)

        dao.updateFlare(
            GoutFlareEntity(
                id = olderFlareId,
                startedAt = 1_000,
                affectedJoint = "Knee",
                painSeverity = 5,
                hasSwelling = false,
                notes = "updated",
            ),
        )
        dao.updateUricAcid(
            UricAcidEntity(
                id = uricAcidId,
                measuredAt = 3_000,
                valueMgDl = 5.8,
                notes = "updated lab",
            ),
        )
        assertEquals("Knee", dao.observeFlares().first().last().affectedJoint)
        assertEquals(5.8, dao.observeUricAcidReadings().first().single().valueMgDl, 0.0)

        dao.deleteAll()
        assertTrue(dao.observeFlares().first().isEmpty())
        assertTrue(dao.observeUricAcidReadings().first().isEmpty())
    }
}
