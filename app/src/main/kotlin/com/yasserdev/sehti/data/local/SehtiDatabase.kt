package com.yasserdev.sehti.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [BloodGlucoseEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class SehtiDatabase : RoomDatabase() {
    abstract fun bloodGlucoseDao(): BloodGlucoseDao
}
