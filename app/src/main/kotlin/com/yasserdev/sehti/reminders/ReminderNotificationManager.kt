package com.yasserdev.sehti.reminders

import android.Manifest
import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.yasserdev.sehti.MainActivity
import com.yasserdev.sehti.R
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.CareEventReminder
import com.yasserdev.sehti.domain.model.CareEventType
import com.yasserdev.sehti.domain.model.MedicationReminder
import com.yasserdev.sehti.localization.reminderStringsFor
import com.yasserdev.sehti.localization.waterStringsFor

class ReminderNotificationManager(private val context: Context) {
    fun showMedication(
        reminder: MedicationReminder,
        language: AppLanguage,
        scheduledAt: Long,
    ) {
        if (!canNotify()) return
        val strings = reminderStringsFor(language)
        val takenIntent = Intent(context, MedicationTakenReceiver::class.java).apply {
            putExtra(MedicationTakenReceiver.EXTRA_REMINDER_ID, reminder.id)
            putExtra(MedicationTakenReceiver.EXTRA_SCHEDULED_AT, scheduledAt)
        }
        val takenPendingIntent = PendingIntent.getBroadcast(
            context,
            medicationNotificationId(reminder.id),
            takenIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val notification = baseBuilder(language)
            .setContentTitle(reminder.medicationName)
            .setContentText(strings.notificationDose(reminder.prescribedDose))
            .addAction(0, strings.markTaken, takenPendingIntent)
            .build()
        notify(medicationNotificationId(reminder.id), notification)
    }

    fun showCareEvent(event: CareEventReminder, language: AppLanguage) {
        if (!canNotify()) return
        val strings = reminderStringsFor(language)
        val type = if (event.eventType == CareEventType.APPOINTMENT) {
            strings.appointment
        } else {
            strings.labTest
        }
        val notification = baseBuilder(language)
            .setContentTitle(type)
            .setContentText(event.title)
            .build()
        notify(careNotificationId(event.id), notification)
    }

    fun showWater(reminderId: Long, language: AppLanguage) {
        if (!canNotify()) return
        val strings = waterStringsFor(language)
        val notification = baseBuilder(language)
            .setContentTitle(strings.notificationTitle)
            .setContentText(strings.notificationBody)
            .build()
        notify(waterNotificationId(reminderId), notification)
    }

    private fun baseBuilder(language: AppLanguage): NotificationCompat.Builder {
        createChannel()
        val strings = reminderStringsFor(language)
        val contentIntent = PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val publicVersion = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(context.getString(R.string.app_name))
            .setContentText(strings.privateNotificationText)
            .build()
        return NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setVisibility(NotificationCompat.VISIBILITY_PRIVATE)
            .setPublicVersion(publicVersion)
            .setContentIntent(contentIntent)
    }

    @SuppressLint("MissingPermission")
    private fun notify(id: Int, notification: Notification) {
        if (!canNotify()) return
        NotificationManagerCompat.from(context).notify(id, notification)
    }

    private fun canNotify(): Boolean = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
        PackageManager.PERMISSION_GRANTED

    private fun createChannel() {
        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(
            NotificationChannel(
                CHANNEL_ID,
                "Sehti reminders",
                NotificationManager.IMPORTANCE_HIGH,
            ).apply {
                description = "Local medication, appointment, laboratory, and water reminders"
                lockscreenVisibility = Notification.VISIBILITY_PRIVATE
            },
        )
    }

    companion object {
        private const val CHANNEL_ID = "sehti_reminders"
        fun medicationNotificationId(id: Long): Int = stableId(id, 100_000)
        fun careNotificationId(id: Long): Int = stableId(id, 200_000)
        fun waterNotificationId(id: Long): Int = stableId(id, 300_000)
        private fun stableId(id: Long, offset: Int): Int =
            offset + ((id xor (id ushr 32)).toInt() and 0x0FFFFFFF)
    }
}
