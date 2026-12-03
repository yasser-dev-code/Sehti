package com.yasserdev.sehti.data.repository

import com.yasserdev.sehti.data.local.CareEventReminderEntity
import com.yasserdev.sehti.data.local.MedicationIntakeEntity
import com.yasserdev.sehti.data.local.MedicationReminderEntity
import com.yasserdev.sehti.data.local.ReminderDao
import com.yasserdev.sehti.domain.model.CareEventReminder
import com.yasserdev.sehti.domain.model.CareEventType
import com.yasserdev.sehti.domain.model.MedicationIntake
import com.yasserdev.sehti.domain.model.MedicationReminder
import com.yasserdev.sehti.domain.reminders.ReminderScheduleCalculator
import com.yasserdev.sehti.domain.reminders.ReminderScheduler
import java.time.Instant
import java.time.ZoneId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ReminderRepository(
    private val dao: ReminderDao,
    private val scheduler: ReminderScheduler,
    private val nowMillis: () -> Long = System::currentTimeMillis,
    private val zoneId: () -> ZoneId = ZoneId::systemDefault,
) {
    val medicationReminders: Flow<List<MedicationReminder>> =
        dao.observeMedicationReminders().map { entries -> entries.map { it.toDomain() } }

    val medicationHistory: Flow<List<MedicationIntake>> =
        dao.observeMedicationHistory().map { entries -> entries.map { it.toDomain() } }

    val careEvents: Flow<List<CareEventReminder>> =
        dao.observeCareEvents().map { entries -> entries.map { it.toDomain() } }

    suspend fun addMedicationReminder(reminder: MedicationReminder): Long {
        val id = dao.insertMedicationReminder(reminder.copy(id = 0).toEntity())
        scheduleMedication(reminder.copy(id = id))
        return id
    }

    suspend fun updateMedicationReminder(reminder: MedicationReminder) {
        require(reminder.id > 0)
        dao.updateMedicationReminder(reminder.toEntity())
        scheduleMedication(reminder)
    }

    suspend fun deleteMedicationReminder(reminder: MedicationReminder) {
        dao.deleteMedicationReminder(reminder.toEntity())
        scheduler.cancelMedication(reminder.id)
    }

    suspend fun markMedicationTaken(
        reminderId: Long,
        scheduledAt: Long = nowMillis(),
        takenAt: Long = nowMillis(),
    ) {
        val reminder = dao.medicationReminderById(reminderId) ?: return
        dao.insertMedicationIntake(
            MedicationIntakeEntity(
                reminderId = reminder.id,
                medicationName = reminder.medicationName,
                prescribedDose = reminder.prescribedDose,
                scheduledAt = scheduledAt,
                takenAt = takenAt,
            ),
        )
    }

    suspend fun addCareEvent(event: CareEventReminder): Long {
        val id = dao.insertCareEvent(event.copy(id = 0).toEntity())
        scheduleCareEvent(event.copy(id = id))
        return id
    }

    suspend fun updateCareEvent(event: CareEventReminder) {
        require(event.id > 0)
        dao.updateCareEvent(event.toEntity())
        scheduleCareEvent(event)
    }

    suspend fun deleteCareEvent(event: CareEventReminder) {
        dao.deleteCareEvent(event.toEntity())
        scheduler.cancelCareEvent(event.id)
    }

    suspend fun medicationReminderById(id: Long): MedicationReminder? =
        dao.medicationReminderById(id)?.toDomain()

    suspend fun careEventById(id: Long): CareEventReminder? =
        dao.careEventById(id)?.toDomain()

    suspend fun rescheduleMedicationAfterDelivery(reminderId: Long, deliveredAt: Long) {
        val reminder = medicationReminderById(reminderId) ?: return
        if (reminder.isActive) {
            scheduleMedication(reminder, deliveredAt + 1_000, replaceExisting = false)
        }
    }

    fun cancelAllScheduledReminders() {
        scheduler.cancelAll()
    }

    private fun scheduleMedication(
        reminder: MedicationReminder,
        fromMillis: Long = nowMillis(),
        replaceExisting: Boolean = true,
    ) {
        if (!reminder.isActive) {
            scheduler.cancelMedication(reminder.id)
            return
        }
        val now = Instant.ofEpochMilli(fromMillis).atZone(zoneId())
        val triggerAt = ReminderScheduleCalculator.nextMedicationOccurrence(
            now = now,
            minuteOfDay = reminder.minuteOfDay,
            daysOfWeekMask = reminder.daysOfWeekMask,
        ).toInstant().toEpochMilli()
        scheduler.scheduleMedication(reminder.id, triggerAt, replaceExisting)
    }

    private fun scheduleCareEvent(event: CareEventReminder) {
        if (event.isActive && event.scheduledAt > nowMillis()) {
            scheduler.scheduleCareEvent(event.id, event.scheduledAt)
        } else {
            scheduler.cancelCareEvent(event.id)
        }
    }
}

private fun MedicationReminderEntity.toDomain() = MedicationReminder(
    id = id,
    medicationName = medicationName,
    prescribedDose = prescribedDose,
    minuteOfDay = minuteOfDay,
    daysOfWeekMask = daysOfWeekMask,
    isActive = isActive,
    createdAt = createdAt,
)

private fun MedicationReminder.toEntity() = MedicationReminderEntity(
    id = id,
    medicationName = medicationName,
    prescribedDose = prescribedDose,
    minuteOfDay = minuteOfDay,
    daysOfWeekMask = daysOfWeekMask,
    isActive = isActive,
    createdAt = createdAt,
)

private fun MedicationIntakeEntity.toDomain() = MedicationIntake(
    id = id,
    reminderId = reminderId,
    medicationName = medicationName,
    prescribedDose = prescribedDose,
    scheduledAt = scheduledAt,
    takenAt = takenAt,
)

private fun CareEventReminderEntity.toDomain() = CareEventReminder(
    id = id,
    eventType = CareEventType.entries.firstOrNull { it.name == eventType }
        ?: CareEventType.APPOINTMENT,
    title = title,
    scheduledAt = scheduledAt,
    notes = notes,
    isActive = isActive,
    createdAt = createdAt,
)

private fun CareEventReminder.toEntity() = CareEventReminderEntity(
    id = id,
    eventType = eventType.name,
    title = title,
    scheduledAt = scheduledAt,
    notes = notes,
    isActive = isActive,
    createdAt = createdAt,
)
