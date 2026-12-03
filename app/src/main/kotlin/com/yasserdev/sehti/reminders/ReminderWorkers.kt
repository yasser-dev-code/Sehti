package com.yasserdev.sehti.reminders

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.yasserdev.sehti.SehtiApplication
import kotlinx.coroutines.flow.first

class MedicationReminderWorker(
    appContext: Context,
    params: WorkerParameters,
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        val id = inputData.getLong(WorkManagerReminderScheduler.KEY_ID, 0)
        if (id <= 0) return Result.failure()
        val app = applicationContext as SehtiApplication
        val reminder = app.reminderRepository.medicationReminderById(id)
            ?: return Result.success()
        if (!reminder.isActive) return Result.success()

        val language = app.preferencesRepository.settings.first().language
        val deliveredAt = System.currentTimeMillis()
        ReminderNotificationManager(applicationContext).showMedication(
            reminder = reminder,
            language = language,
            scheduledAt = deliveredAt,
        )
        app.reminderRepository.rescheduleMedicationAfterDelivery(id, deliveredAt)
        return Result.success()
    }
}

class CareEventReminderWorker(
    appContext: Context,
    params: WorkerParameters,
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        val id = inputData.getLong(WorkManagerReminderScheduler.KEY_ID, 0)
        if (id <= 0) return Result.failure()
        val app = applicationContext as SehtiApplication
        val event = app.reminderRepository.careEventById(id) ?: return Result.success()
        if (!event.isActive) return Result.success()

        val language = app.preferencesRepository.settings.first().language
        ReminderNotificationManager(applicationContext).showCareEvent(event, language)
        return Result.success()
    }
}

class WaterReminderWorker(
    appContext: Context,
    params: WorkerParameters,
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        val id = inputData.getLong(WorkManagerReminderScheduler.KEY_ID, 0)
        if (id <= 0) return Result.failure()
        val app = applicationContext as SehtiApplication
        val reminder = app.waterRepository.reminderById(id) ?: return Result.success()
        if (!reminder.isActive) return Result.success()

        val language = app.preferencesRepository.settings.first().language
        val deliveredAt = System.currentTimeMillis()
        ReminderNotificationManager(applicationContext).showWater(id, language)
        app.waterRepository.rescheduleAfterDelivery(id, deliveredAt)
        return Result.success()
    }
}
