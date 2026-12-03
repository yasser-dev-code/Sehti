package com.yasserdev.sehti.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        BloodGlucoseEntity::class,
        GoutFlareEntity::class,
        UricAcidEntity::class,
    ],
    version = 2,
    exportSchema = true,
)
abstract class SehtiDatabase : RoomDatabase() {
    abstract fun bloodGlucoseDao(): BloodGlucoseDao
    abstract fun goutDao(): GoutDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `gout_flare_entries` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `startedAt` INTEGER NOT NULL,
                        `affectedJoint` TEXT NOT NULL,
                        `painSeverity` INTEGER NOT NULL,
                        `hasSwelling` INTEGER NOT NULL,
                        `notes` TEXT NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `uric_acid_entries` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `measuredAt` INTEGER NOT NULL,
                        `valueMgDl` REAL NOT NULL,
                        `notes` TEXT NOT NULL
                    )
                    """.trimIndent(),
                )
            }
        }
    }
}
