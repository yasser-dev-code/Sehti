package com.yasserdev.sehti.reminders

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.yasserdev.sehti.SehtiApplication
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class MedicationTakenReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val reminderId = intent.getLongExtra(EXTRA_REMINDER_ID, 0)
        if (reminderId <= 0) return
        val scheduledAt = intent.getLongExtra(EXTRA_SCHEDULED_AT, System.currentTimeMillis())
        val pendingResult = goAsync()
        val app = context.applicationContext as SehtiApplication
        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            try {
                app.reminderRepository.markMedicationTaken(reminderId, scheduledAt)
                context.getSystemService(NotificationManager::class.java)
                    .cancel(ReminderNotificationManager.medicationNotificationId(reminderId))
            } finally {
                pendingResult.finish()
            }
        }
    }

    companion object {
        const val EXTRA_REMINDER_ID = "medication_reminder_id"
        const val EXTRA_SCHEDULED_AT = "medication_scheduled_at"
    }
}
