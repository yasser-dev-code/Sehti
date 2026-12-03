package com.yasserdev.sehti

import android.app.Application
import androidx.room.Room
import com.yasserdev.sehti.data.local.SehtiDatabase
import com.yasserdev.sehti.data.repository.HealthRepository
import com.yasserdev.sehti.data.preferences.PreferencesRepository

class SehtiApplication : Application() {
    val preferencesRepository by lazy { PreferencesRepository(applicationContext) }
    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            SehtiDatabase::class.java,
            "sehti.db",
        )
            .addMigrations(SehtiDatabase.MIGRATION_1_2)
            .build()
    }
    val healthRepository by lazy {
        HealthRepository(
            bloodGlucoseDao = database.bloodGlucoseDao(),
            goutDao = database.goutDao(),
        )
    }
}
