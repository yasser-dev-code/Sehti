package com.yasserdev.sehti.data.repository

import com.yasserdev.sehti.data.local.CareEventReminderEntity
import com.yasserdev.sehti.data.local.MedicationIntakeEntity
import com.yasserdev.sehti.data.local.MedicationReminderEntity
import com.yasserdev.sehti.data.local.ReminderDao
import com.yasserdev.sehti.domain.model.CareEventReminder
import com.yasserdev.sehti.domain.model.CareEventType
import com.yasserdev.sehti.domain.model.MedicationReminder
import com.yasserdev.sehti.domain.reminders.ReminderScheduler
import java.time.ZoneId
import java.time.ZonedDateTime
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ReminderRepositoryTest {
    private val zone = ZoneId.of("Africa/Casablanca")
    private val now = ZonedDateTime.of(2026, 12, 3, 8, 0, 0, 0, zone)

    @Test
    fun medicationReminderSchedulesNextLocalOccurrenceAndRecordsTakenSnapshot() = runTest {
        val dao = FakeReminderDao()
        val scheduler = FakeReminderScheduler()
        val repository = ReminderRepository(dao, scheduler, { now.toInstant().toEpochMilli() }, { zone })

        val id = repository.addMedicationReminder(
            MedicationReminder(
                medicationName = "Prescribed medicine",
                prescribedDose = "Dose written by clinician",
                minuteOfDay = 9 * 60,
            ),
        )
        repository.markMedicationTaken(id)

        assertEquals(id, scheduler.medicationId)
        assertEquals(
            ZonedDateTime.of(2026, 12, 3, 9, 0, 0, 0, zone).toInstant().toEpochMilli(),
            scheduler.medicationTrigger,
        )
        val history = repository.medicationHistory.first().single()
        assertEquals("Prescribed medicine", history.medicationName)
        assertEquals("Dose written by clinician", history.prescribedDose)
        assertEquals(now.toInstant().toEpochMilli(), history.takenAt)
    }

    @Test
    fun disablingMedicationAndDeletingCareEventCancelTheirWork() = runTest {
        val dao = FakeReminderDao()
        val scheduler = FakeReminderScheduler()
        val repository = ReminderRepository(dao, scheduler, { now.toInstant().toEpochMilli() }, { zone })
        val medicationId = repository.addMedicationReminder(
            MedicationReminder(
                medicationName = "Medicine",
                prescribedDose = "Prescribed dose",
                minuteOfDay = 12 * 60,
            ),
        )
        val eventId = repository.addCareEvent(
            CareEventReminder(
                eventType = CareEventType.LAB_TEST,
                title = "Laboratory test",
                scheduledAt = now.plusDays(1).toInstant().toEpochMilli(),
            ),
        )

        val medication = repository.medicationReminders.first().single().copy(isActive = false)
        repository.updateMedicationReminder(medication)
        repository.deleteCareEvent(repository.careEvents.first().single())

        assertEquals(medicationId, scheduler.cancelledMedicationId)
        assertEquals(eventId, scheduler.cancelledCareId)
        assertTrue(repository.careEvents.first().isEmpty())
    }
}

private class FakeReminderScheduler : ReminderScheduler {
    var medicationId: Long? = null
    var medicationTrigger: Long? = null
    var cancelledMedicationId: Long? = null
    var careId: Long? = null
    var careTrigger: Long? = null
    var cancelledCareId: Long? = null

    override fun scheduleMedication(reminderId: Long, triggerAt: Long, replaceExisting: Boolean) {
        medicationId = reminderId
        medicationTrigger = triggerAt
    }

    override fun cancelMedication(reminderId: Long) {
        cancelledMedicationId = reminderId
    }

    override fun scheduleCareEvent(eventId: Long, triggerAt: Long) {
        careId = eventId
        careTrigger = triggerAt
    }

    override fun cancelCareEvent(eventId: Long) {
        cancelledCareId = eventId
    }

    override fun scheduleWater(reminderId: Long, triggerAt: Long, replaceExisting: Boolean) = Unit
    override fun cancelWater(reminderId: Long) = Unit

    override fun cancelAll() = Unit
}

private class FakeReminderDao : ReminderDao {
    private val medications = MutableStateFlow<List<MedicationReminderEntity>>(emptyList())
    private val history = MutableStateFlow<List<MedicationIntakeEntity>>(emptyList())
    private val events = MutableStateFlow<List<CareEventReminderEntity>>(emptyList())

    override fun observeMedicationReminders(): Flow<List<MedicationReminderEntity>> = medications
    override fun observeMedicationHistory(): Flow<List<MedicationIntakeEntity>> = history
    override fun observeCareEvents(): Flow<List<CareEventReminderEntity>> = events
    override suspend fun medicationReminderById(id: Long) = medications.value.firstOrNull { it.id == id }
    override suspend fun careEventById(id: Long) = events.value.firstOrNull { it.id == id }

    override suspend fun insertMedicationReminder(entry: MedicationReminderEntity): Long {
        val id = entry.id.takeIf { it > 0 } ?: ((medications.value.maxOfOrNull { it.id } ?: 0) + 1)
        medications.value = medications.value + entry.copy(id = id)
        return id
    }

    override suspend fun updateMedicationReminder(entry: MedicationReminderEntity) {
        medications.value = medications.value.map { if (it.id == entry.id) entry else it }
    }

    override suspend fun deleteMedicationReminder(entry: MedicationReminderEntity) {
        medications.value = medications.value.filterNot { it.id == entry.id }
    }

    override suspend fun insertMedicationIntake(entry: MedicationIntakeEntity): Long {
        val id = entry.id.takeIf { it > 0 } ?: ((history.value.maxOfOrNull { it.id } ?: 0) + 1)
        history.value = history.value + entry.copy(id = id)
        return id
    }

    override suspend fun insertCareEvent(entry: CareEventReminderEntity): Long {
        val id = entry.id.takeIf { it > 0 } ?: ((events.value.maxOfOrNull { it.id } ?: 0) + 1)
        events.value = events.value + entry.copy(id = id)
        return id
    }

    override suspend fun updateCareEvent(entry: CareEventReminderEntity) {
        events.value = events.value.map { if (it.id == entry.id) entry else it }
    }

    override suspend fun deleteCareEvent(entry: CareEventReminderEntity) {
        events.value = events.value.filterNot { it.id == entry.id }
    }

    override suspend fun deleteAllMedicationReminders() { medications.value = emptyList() }
    override suspend fun deleteAllMedicationHistory() { history.value = emptyList() }
    override suspend fun deleteAllCareEvents() { events.value = emptyList() }
}
