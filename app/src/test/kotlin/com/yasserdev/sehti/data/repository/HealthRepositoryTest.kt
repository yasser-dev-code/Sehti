package com.yasserdev.sehti.data.repository

import com.yasserdev.sehti.data.local.BloodGlucoseDao
import com.yasserdev.sehti.data.local.BloodGlucoseEntity
import com.yasserdev.sehti.data.local.GoutDao
import com.yasserdev.sehti.data.local.GoutFlareEntity
import com.yasserdev.sehti.data.local.UricAcidEntity
import com.yasserdev.sehti.data.local.CareEventReminderEntity
import com.yasserdev.sehti.data.local.MedicationIntakeEntity
import com.yasserdev.sehti.data.local.MedicationReminderEntity
import com.yasserdev.sehti.data.local.ReminderDao
import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import com.yasserdev.sehti.domain.model.MeasurementContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HealthRepositoryTest {
    @Test
    fun deleteAllHealthDataClearsEverySupportedHealthRecord() = runTest {
        val dao = FakeBloodGlucoseDao(
            initial = listOf(
                BloodGlucoseEntity(
                    id = 1,
                    measuredAt = 1_000,
                    valueMgDl = 120.0,
                    measurementContext = MeasurementContext.FASTING.name,
                    notes = "private note",
                ),
            ),
        )
        val goutDao = FakeGoutDao(
            initialFlares = listOf(
                GoutFlareEntity(
                    id = 1,
                    startedAt = 2_000,
                    affectedJoint = "Big toe",
                    painSeverity = 7,
                    hasSwelling = true,
                    notes = "private flare note",
                ),
            ),
            initialUricAcidReadings = listOf(
                UricAcidEntity(
                    id = 1,
                    measuredAt = 3_000,
                    valueMgDl = 6.4,
                    notes = "private lab note",
                ),
            ),
        )
        val reminderDao = FakeClearOnlyReminderDao()
        val repository = HealthRepository(dao, goutDao, reminderDao)

        repository.deleteAllHealthData()

        assertTrue(repository.bloodGlucoseEntries.first().isEmpty())
        assertTrue(repository.goutFlares.first().isEmpty())
        assertTrue(repository.uricAcidReadings.first().isEmpty())
        assertEquals(1, dao.deleteAllCalls)
        assertEquals(1, goutDao.deleteAllFlaresCalls)
        assertEquals(1, goutDao.deleteAllUricAcidCalls)
        assertEquals(1, reminderDao.deleteAllMedicationCalls)
        assertEquals(1, reminderDao.deleteAllHistoryCalls)
        assertEquals(1, reminderDao.deleteAllCareCalls)
    }
}

private class FakeClearOnlyReminderDao : ReminderDao {
    var deleteAllMedicationCalls = 0
    var deleteAllHistoryCalls = 0
    var deleteAllCareCalls = 0

    override fun observeMedicationReminders(): Flow<List<MedicationReminderEntity>> = flowOf(emptyList())
    override fun observeMedicationHistory(): Flow<List<MedicationIntakeEntity>> = flowOf(emptyList())
    override fun observeCareEvents(): Flow<List<CareEventReminderEntity>> = flowOf(emptyList())
    override suspend fun medicationReminderById(id: Long): MedicationReminderEntity? = null
    override suspend fun careEventById(id: Long): CareEventReminderEntity? = null
    override suspend fun insertMedicationReminder(entry: MedicationReminderEntity): Long = error("unused")
    override suspend fun updateMedicationReminder(entry: MedicationReminderEntity) = error("unused")
    override suspend fun deleteMedicationReminder(entry: MedicationReminderEntity) = error("unused")
    override suspend fun insertMedicationIntake(entry: MedicationIntakeEntity): Long = error("unused")
    override suspend fun insertCareEvent(entry: CareEventReminderEntity): Long = error("unused")
    override suspend fun updateCareEvent(entry: CareEventReminderEntity) = error("unused")
    override suspend fun deleteCareEvent(entry: CareEventReminderEntity) = error("unused")
    override suspend fun deleteAllMedicationReminders() { deleteAllMedicationCalls += 1 }
    override suspend fun deleteAllMedicationHistory() { deleteAllHistoryCalls += 1 }
    override suspend fun deleteAllCareEvents() { deleteAllCareCalls += 1 }
}

private class FakeGoutDao(
    initialFlares: List<GoutFlareEntity>,
    initialUricAcidReadings: List<UricAcidEntity>,
) : GoutDao {
    private val flares = MutableStateFlow(initialFlares)
    private val uricAcidReadings = MutableStateFlow(initialUricAcidReadings)
    var deleteAllFlaresCalls: Int = 0
        private set
    var deleteAllUricAcidCalls: Int = 0
        private set

    override fun observeFlares(): Flow<List<GoutFlareEntity>> = flares

    override fun observeUricAcidReadings(): Flow<List<UricAcidEntity>> = uricAcidReadings

    override suspend fun insertFlare(entry: GoutFlareEntity): Long {
        val id = entry.id.takeIf { it > 0 } ?: ((flares.value.maxOfOrNull { it.id } ?: 0) + 1)
        flares.value = flares.value + entry.copy(id = id)
        return id
    }

    override suspend fun updateFlare(entry: GoutFlareEntity) {
        flares.value = flares.value.map { if (it.id == entry.id) entry else it }
    }

    override suspend fun deleteFlare(entry: GoutFlareEntity) {
        flares.value = flares.value.filterNot { it.id == entry.id }
    }

    override suspend fun insertUricAcid(entry: UricAcidEntity): Long {
        val id = entry.id.takeIf { it > 0 } ?: ((uricAcidReadings.value.maxOfOrNull { it.id } ?: 0) + 1)
        uricAcidReadings.value = uricAcidReadings.value + entry.copy(id = id)
        return id
    }

    override suspend fun updateUricAcid(entry: UricAcidEntity) {
        uricAcidReadings.value = uricAcidReadings.value.map { if (it.id == entry.id) entry else it }
    }

    override suspend fun deleteUricAcid(entry: UricAcidEntity) {
        uricAcidReadings.value = uricAcidReadings.value.filterNot { it.id == entry.id }
    }

    override suspend fun deleteAllFlares() {
        deleteAllFlaresCalls += 1
        flares.value = emptyList()
    }

    override suspend fun deleteAllUricAcidReadings() {
        deleteAllUricAcidCalls += 1
        uricAcidReadings.value = emptyList()
    }
}

private class FakeBloodGlucoseDao(initial: List<BloodGlucoseEntity>) : BloodGlucoseDao {
    private val entries = MutableStateFlow(initial)
    var deleteAllCalls: Int = 0
        private set

    override fun observeAll(): Flow<List<BloodGlucoseEntity>> = entries

    override suspend fun insert(entry: BloodGlucoseEntity): Long {
        val id = entry.id.takeIf { it > 0 } ?: ((entries.value.maxOfOrNull { it.id } ?: 0) + 1)
        entries.value = entries.value + entry.copy(id = id)
        return id
    }

    override suspend fun update(entry: BloodGlucoseEntity) {
        entries.value = entries.value.map { existing ->
            if (existing.id == entry.id) entry else existing
        }
    }

    override suspend fun delete(entry: BloodGlucoseEntity) {
        entries.value = entries.value.filterNot { it.id == entry.id }
    }

    override suspend fun deleteAll() {
        deleteAllCalls += 1
        entries.value = emptyList()
    }
}
