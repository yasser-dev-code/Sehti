package com.yasserdev.sehti.data.repository

import com.yasserdev.sehti.data.local.WaterDao
import com.yasserdev.sehti.data.local.WaterGlassPresetEntity
import com.yasserdev.sehti.data.local.WaterIntakeEntity
import com.yasserdev.sehti.data.local.WaterReminderEntity
import com.yasserdev.sehti.domain.model.WaterGlassPreset
import com.yasserdev.sehti.domain.model.WaterIntakeEntry
import com.yasserdev.sehti.domain.model.WaterReminder
import com.yasserdev.sehti.domain.reminders.ReminderScheduleCalculator
import com.yasserdev.sehti.domain.reminders.ReminderScheduler
import java.time.Instant
import java.time.ZoneId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WaterRepository(
    private val dao: WaterDao,
    private val scheduler: ReminderScheduler,
    private val nowMillis: () -> Long = System::currentTimeMillis,
    private val zoneId: () -> ZoneId = ZoneId::systemDefault,
) {
    val intakes: Flow<List<WaterIntakeEntry>> = dao.observeIntakes()
        .map { entries -> entries.map(WaterIntakeEntity::toDomain) }

    val glassPresets: Flow<List<WaterGlassPreset>> = dao.observeGlassPresets()
        .map { entries -> entries.map(WaterGlassPresetEntity::toDomain) }

    val reminders: Flow<List<WaterReminder>> = dao.observeReminders()
        .map { entries -> entries.map(WaterReminderEntity::toDomain) }

    suspend fun addIntake(entry: WaterIntakeEntry): Long =
        dao.insertIntake(entry.copy(id = 0).toEntity())

    suspend fun updateIntake(entry: WaterIntakeEntry) {
        require(entry.id > 0)
        dao.updateIntake(entry.toEntity())
    }

    suspend fun deleteIntake(entry: WaterIntakeEntry) {
        dao.deleteIntake(entry.toEntity())
    }

    suspend fun addGlassPreset(preset: WaterGlassPreset): Long =
        dao.insertGlassPreset(preset.copy(id = 0).toEntity())

    suspend fun updateGlassPreset(preset: WaterGlassPreset) {
        require(preset.id > 0)
        dao.updateGlassPreset(preset.toEntity())
    }

    suspend fun deleteGlassPreset(preset: WaterGlassPreset) {
        dao.deleteGlassPreset(preset.toEntity())
    }

    suspend fun addReminder(reminder: WaterReminder): Long {
        val id = dao.insertReminder(reminder.copy(id = 0).toEntity())
        schedule(reminder.copy(id = id))
        return id
    }

    suspend fun updateReminder(reminder: WaterReminder) {
        require(reminder.id > 0)
        dao.updateReminder(reminder.toEntity())
        schedule(reminder)
    }

    suspend fun deleteReminder(reminder: WaterReminder) {
        dao.deleteReminder(reminder.toEntity())
        scheduler.cancelWater(reminder.id)
    }

    suspend fun reminderById(id: Long): WaterReminder? = dao.reminderById(id)?.toDomain()

    suspend fun rescheduleAfterDelivery(reminderId: Long, deliveredAt: Long) {
        val reminder = reminderById(reminderId) ?: return
        if (reminder.isActive) schedule(reminder, deliveredAt + 1_000, replaceExisting = false)
    }

    private fun schedule(
        reminder: WaterReminder,
        fromMillis: Long = nowMillis(),
        replaceExisting: Boolean = true,
    ) {
        if (!reminder.isActive) {
            scheduler.cancelWater(reminder.id)
            return
        }
        val now = Instant.ofEpochMilli(fromMillis).atZone(zoneId())
        val triggerAt = ReminderScheduleCalculator.nextDailyOccurrence(
            now = now,
            minuteOfDay = reminder.minuteOfDay,
        ).toInstant().toEpochMilli()
        scheduler.scheduleWater(reminder.id, triggerAt, replaceExisting)
    }
}

private fun WaterIntakeEntity.toDomain() = WaterIntakeEntry(id, amountMl, consumedAt, createdAt)
private fun WaterIntakeEntry.toEntity() = WaterIntakeEntity(id, amountMl, consumedAt, createdAt)
private fun WaterGlassPresetEntity.toDomain() = WaterGlassPreset(id, label, amountMl, createdAt)
private fun WaterGlassPreset.toEntity() = WaterGlassPresetEntity(id, label, amountMl, createdAt)
private fun WaterReminderEntity.toDomain() = WaterReminder(id, minuteOfDay, isActive, createdAt)
private fun WaterReminder.toEntity() = WaterReminderEntity(id, minuteOfDay, isActive, createdAt)
