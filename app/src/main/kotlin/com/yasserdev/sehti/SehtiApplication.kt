package com.yasserdev.sehti

import android.app.Application
import androidx.room.Room
import com.yasserdev.sehti.data.local.SehtiDatabase
import com.yasserdev.sehti.data.repository.HealthRepository
import com.yasserdev.sehti.data.preferences.PreferencesRepository
import com.yasserdev.sehti.data.repository.ReminderRepository
import com.yasserdev.sehti.data.repository.WaterRepository
import com.yasserdev.sehti.data.repository.ChecklistRepository
import com.yasserdev.sehti.reminders.WorkManagerReminderScheduler

class SehtiApplication : Application() {
    val preferencesRepository by lazy { PreferencesRepository(applicationContext) }
    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            SehtiDatabase::class.java,
            "sehti.db",
        )
            .addMigrations(
                SehtiDatabase.MIGRATION_1_2,
                SehtiDatabase.MIGRATION_2_3,
                SehtiDatabase.MIGRATION_3_4,
                SehtiDatabase.MIGRATION_4_5,
            )
            .build()
    }
    private val reminderScheduler by lazy { WorkManagerReminderScheduler(applicationContext) }
    val reminderRepository by lazy {
        ReminderRepository(
            dao = database.reminderDao(),
            scheduler = reminderScheduler,
        )
    }
    val waterRepository by lazy {
        WaterRepository(
            dao = database.waterDao(),
            scheduler = reminderScheduler,
        )
    }
    val checklistRepository by lazy {
        ChecklistRepository(database.checklistDao())
    }
    val healthRepository by lazy {
        HealthRepository(
            bloodGlucoseDao = database.bloodGlucoseDao(),
            goutDao = database.goutDao(),
            reminderDao = database.reminderDao(),
            waterDao = database.waterDao(),
            checklistDao = database.checklistDao(),
        )
    }
}
