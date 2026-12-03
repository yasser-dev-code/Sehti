package com.yasserdev.sehti.data.repository

import com.yasserdev.sehti.data.local.WaterDao
import com.yasserdev.sehti.data.local.WaterGlassPresetEntity
import com.yasserdev.sehti.data.local.WaterIntakeEntity
import com.yasserdev.sehti.data.local.WaterReminderEntity
import com.yasserdev.sehti.domain.model.WaterGlassPreset
import com.yasserdev.sehti.domain.model.WaterIntakeEntry
import com.yasserdev.sehti.domain.model.WaterReminder
import com.yasserdev.sehti.domain.reminders.ReminderScheduler
import java.time.ZoneId
import java.time.ZonedDateTime
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WaterRepositoryTest {
    private val zone = ZoneId.of("Africa/Casablanca")
    private val now = ZonedDateTime.of(2026, 12, 3, 9, 0, 0, 0, zone).toInstant().toEpochMilli()

    @Test
    fun persistsEditsAndDeletesIntakesAndGlassPresets() = runTest {
        val dao = FakeWaterDao()
        val repository = WaterRepository(dao, FakeWaterScheduler(), { now }, { zone })

        val intakeId = repository.addIntake(WaterIntakeEntry(amountMl = 250, consumedAt = now))
        repository.updateIntake(repository.intakes.first().single().copy(amountMl = 300))
        val glassId = repository.addGlassPreset(WaterGlassPreset(label = "Kitchen glass", amountMl = 220))

        assertEquals(intakeId, repository.intakes.first().single().id)
        assertEquals(300, repository.intakes.first().single().amountMl)
        assertEquals(glassId, repository.glassPresets.first().single().id)

        repository.deleteIntake(repository.intakes.first().single())
        repository.deleteGlassPreset(repository.glassPresets.first().single())
        assertTrue(repository.intakes.first().isEmpty())
        assertTrue(repository.glassPresets.first().isEmpty())
    }

    @Test
    fun schedulesDailyReminderAndCancelsWhenDisabledOrDeleted() = runTest {
        val dao = FakeWaterDao()
        val scheduler = FakeWaterScheduler()
        val repository = WaterRepository(dao, scheduler, { now }, { zone })

        val id = repository.addReminder(WaterReminder(minuteOfDay = 10 * 60))
        assertEquals(id, scheduler.scheduledId)
        assertNotNull(scheduler.triggerAt)

        val disabled = repository.reminders.first().single().copy(isActive = false)
        repository.updateReminder(disabled)
        assertEquals(id, scheduler.cancelledId)

        repository.deleteReminder(disabled)
        assertEquals(id, scheduler.cancelledId)
        assertTrue(repository.reminders.first().isEmpty())
    }
}

private class FakeWaterScheduler : ReminderScheduler {
    var scheduledId: Long? = null
    var triggerAt: Long? = null
    var cancelledId: Long? = null

    override fun scheduleMedication(reminderId: Long, triggerAt: Long, replaceExisting: Boolean) = Unit
    override fun cancelMedication(reminderId: Long) = Unit
    override fun scheduleCareEvent(eventId: Long, triggerAt: Long) = Unit
    override fun cancelCareEvent(eventId: Long) = Unit
    override fun scheduleWater(reminderId: Long, triggerAt: Long, replaceExisting: Boolean) {
        scheduledId = reminderId
        this.triggerAt = triggerAt
    }
    override fun cancelWater(reminderId: Long) { cancelledId = reminderId }
    override fun cancelAll() = Unit
}

private class FakeWaterDao : WaterDao {
    private val intakes = MutableStateFlow<List<WaterIntakeEntity>>(emptyList())
    private val glasses = MutableStateFlow<List<WaterGlassPresetEntity>>(emptyList())
    private val reminders = MutableStateFlow<List<WaterReminderEntity>>(emptyList())

    override fun observeIntakes(): Flow<List<WaterIntakeEntity>> = intakes
    override fun observeGlassPresets(): Flow<List<WaterGlassPresetEntity>> = glasses
    override fun observeReminders(): Flow<List<WaterReminderEntity>> = reminders
    override suspend fun reminderById(id: Long) = reminders.value.firstOrNull { it.id == id }
    override suspend fun insertIntake(entry: WaterIntakeEntity): Long {
        val id = nextId(intakes.value.map { it.id })
        intakes.value = intakes.value + entry.copy(id = id)
        return id
    }
    override suspend fun updateIntake(entry: WaterIntakeEntity) {
        intakes.value = intakes.value.map { if (it.id == entry.id) entry else it }
    }
    override suspend fun deleteIntake(entry: WaterIntakeEntity) {
        intakes.value = intakes.value.filterNot { it.id == entry.id }
    }
    override suspend fun insertGlassPreset(entry: WaterGlassPresetEntity): Long {
        val id = nextId(glasses.value.map { it.id })
        glasses.value = glasses.value + entry.copy(id = id)
        return id
    }
    override suspend fun updateGlassPreset(entry: WaterGlassPresetEntity) {
        glasses.value = glasses.value.map { if (it.id == entry.id) entry else it }
    }
    override suspend fun deleteGlassPreset(entry: WaterGlassPresetEntity) {
        glasses.value = glasses.value.filterNot { it.id == entry.id }
    }
    override suspend fun insertReminder(entry: WaterReminderEntity): Long {
        val id = nextId(reminders.value.map { it.id })
        reminders.value = reminders.value + entry.copy(id = id)
        return id
    }
    override suspend fun updateReminder(entry: WaterReminderEntity) {
        reminders.value = reminders.value.map { if (it.id == entry.id) entry else it }
    }
    override suspend fun deleteReminder(entry: WaterReminderEntity) {
        reminders.value = reminders.value.filterNot { it.id == entry.id }
    }
    override suspend fun deleteAllIntakes() { intakes.value = emptyList() }
    override suspend fun deleteAllGlassPresets() { glasses.value = emptyList() }
    override suspend fun deleteAllReminders() { reminders.value = emptyList() }

    private fun nextId(ids: List<Long>) = (ids.maxOrNull() ?: 0L) + 1
}
