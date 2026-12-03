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
        MedicationReminderEntity::class,
        MedicationIntakeEntity::class,
        CareEventReminderEntity::class,
        WaterIntakeEntity::class,
        WaterGlassPresetEntity::class,
        WaterReminderEntity::class,
        ChecklistTaskEntity::class,
        ChecklistCompletionEntity::class,
    ],
    version = 5,
    exportSchema = true,
)
abstract class SehtiDatabase : RoomDatabase() {
    abstract fun bloodGlucoseDao(): BloodGlucoseDao
    abstract fun goutDao(): GoutDao
    abstract fun reminderDao(): ReminderDao
    abstract fun waterDao(): WaterDao
    abstract fun checklistDao(): ChecklistDao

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

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `medication_reminders` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `medicationName` TEXT NOT NULL,
                        `prescribedDose` TEXT NOT NULL,
                        `minuteOfDay` INTEGER NOT NULL,
                        `daysOfWeekMask` INTEGER NOT NULL,
                        `isActive` INTEGER NOT NULL,
                        `createdAt` INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_medication_reminders_isActive` " +
                        "ON `medication_reminders` (`isActive`)",
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `medication_intake_history` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `reminderId` INTEGER NOT NULL,
                        `medicationName` TEXT NOT NULL,
                        `prescribedDose` TEXT NOT NULL,
                        `scheduledAt` INTEGER NOT NULL,
                        `takenAt` INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_medication_intake_history_reminderId` " +
                        "ON `medication_intake_history` (`reminderId`)",
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_medication_intake_history_takenAt` " +
                        "ON `medication_intake_history` (`takenAt`)",
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `care_event_reminders` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `eventType` TEXT NOT NULL,
                        `title` TEXT NOT NULL,
                        `scheduledAt` INTEGER NOT NULL,
                        `notes` TEXT NOT NULL,
                        `isActive` INTEGER NOT NULL,
                        `createdAt` INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_care_event_reminders_scheduledAt` " +
                        "ON `care_event_reminders` (`scheduledAt`)",
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_care_event_reminders_isActive` " +
                        "ON `care_event_reminders` (`isActive`)",
                )
            }
        }

        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `water_intake_entries` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `amountMl` INTEGER NOT NULL,
                        `consumedAt` INTEGER NOT NULL,
                        `createdAt` INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_water_intake_entries_consumedAt` " +
                        "ON `water_intake_entries` (`consumedAt`)",
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `water_glass_presets` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `label` TEXT NOT NULL,
                        `amountMl` INTEGER NOT NULL,
                        `createdAt` INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `water_reminders` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `minuteOfDay` INTEGER NOT NULL,
                        `isActive` INTEGER NOT NULL,
                        `createdAt` INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_water_reminders_isActive` " +
                        "ON `water_reminders` (`isActive`)",
                )
            }
        }

        val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `checklist_tasks` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `title` TEXT NOT NULL,
                        `createdAt` INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `checklist_completions` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `taskId` INTEGER NOT NULL,
                        `taskTitle` TEXT NOT NULL,
                        `completedDateEpochDay` INTEGER NOT NULL,
                        `completedAt` INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
                db.execSQL(
                    "CREATE UNIQUE INDEX IF NOT EXISTS " +
                        "`index_checklist_completions_taskId_completedDateEpochDay` " +
                        "ON `checklist_completions` (`taskId`, `completedDateEpochDay`)",
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_checklist_completions_completedDateEpochDay` " +
                        "ON `checklist_completions` (`completedDateEpochDay`)",
                )
            }
        }
    }
}
