package com.yasserdev.sehti.reminders

import android.content.Context
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.yasserdev.sehti.domain.reminders.ReminderScheduler
import java.util.concurrent.TimeUnit
import kotlin.math.max

class WorkManagerReminderScheduler(context: Context) : ReminderScheduler {
    private val workManager = WorkManager.getInstance(context.applicationContext)

    override fun scheduleMedication(
        reminderId: Long,
        triggerAt: Long,
        replaceExisting: Boolean,
    ) {
        val request = OneTimeWorkRequestBuilder<MedicationReminderWorker>()
            .setInputData(Data.Builder().putLong(KEY_ID, reminderId).build())
            .setInitialDelay(delayUntil(triggerAt), TimeUnit.MILLISECONDS)
            .addTag(REMINDER_TAG)
            .build()
        workManager.enqueueUniqueWork(
            medicationWorkName(reminderId),
            if (replaceExisting) ExistingWorkPolicy.REPLACE
            else ExistingWorkPolicy.APPEND_OR_REPLACE,
            request,
        )
    }

    override fun cancelMedication(reminderId: Long) {
        workManager.cancelUniqueWork(medicationWorkName(reminderId))
    }

    override fun scheduleCareEvent(eventId: Long, triggerAt: Long) {
        val request = OneTimeWorkRequestBuilder<CareEventReminderWorker>()
            .setInputData(Data.Builder().putLong(KEY_ID, eventId).build())
            .setInitialDelay(delayUntil(triggerAt), TimeUnit.MILLISECONDS)
            .addTag(REMINDER_TAG)
            .build()
        workManager.enqueueUniqueWork(
            careWorkName(eventId),
            ExistingWorkPolicy.REPLACE,
            request,
        )
    }

    override fun cancelCareEvent(eventId: Long) {
        workManager.cancelUniqueWork(careWorkName(eventId))
    }

    override fun scheduleWater(
        reminderId: Long,
        triggerAt: Long,
        replaceExisting: Boolean,
    ) {
        val request = OneTimeWorkRequestBuilder<WaterReminderWorker>()
            .setInputData(Data.Builder().putLong(KEY_ID, reminderId).build())
            .setInitialDelay(delayUntil(triggerAt), TimeUnit.MILLISECONDS)
            .addTag(REMINDER_TAG)
            .build()
        workManager.enqueueUniqueWork(
            waterWorkName(reminderId),
            if (replaceExisting) ExistingWorkPolicy.REPLACE
            else ExistingWorkPolicy.APPEND_OR_REPLACE,
            request,
        )
    }

    override fun cancelWater(reminderId: Long) {
        workManager.cancelUniqueWork(waterWorkName(reminderId))
    }

    override fun cancelAll() {
        workManager.cancelAllWorkByTag(REMINDER_TAG)
    }

    private fun delayUntil(triggerAt: Long): Long =
        max(0L, triggerAt - System.currentTimeMillis())

    private fun medicationWorkName(id: Long) = "sehti_medication_$id"
    private fun careWorkName(id: Long) = "sehti_care_event_$id"
    private fun waterWorkName(id: Long) = "sehti_water_$id"

    companion object {
        const val KEY_ID = "reminder_id"
        private const val REMINDER_TAG = "sehti_local_reminders"
    }
}
