package com.yasserdev.sehti.data.local

import androidx.room.testing.MigrationTestHelper
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SehtiDatabaseSchemaTest {
    @get:Rule
    val migrationHelper = MigrationTestHelper(
        InstrumentationRegistry.getInstrumentation(),
        SehtiDatabase::class.java,
    )

    @Test
    fun exportedVersionOneSchemaCreatesUsableDatabase() {
        migrationHelper.createDatabase(TEST_DATABASE, 1).use { database ->
            database.execSQL(
                """
                INSERT INTO blood_glucose_entries
                    (id, measuredAt, valueMgDl, measurementContext, notes)
                VALUES
                    (1, 1000, 110.0, 'FASTING', 'schema baseline')
                """.trimIndent(),
            )
            database.query("SELECT COUNT(*) FROM blood_glucose_entries").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getInt(0) == 1)
            }
        }
    }

    @Test
    fun migrationFromOneToTwoPreservesGlucoseAndCreatesGoutJournals() {
        migrationHelper.createDatabase(MIGRATION_DATABASE, 1).use { database ->
            database.execSQL(
                """
                INSERT INTO blood_glucose_entries
                    (id, measuredAt, valueMgDl, measurementContext, notes)
                VALUES
                    (7, 4000, 125.0, 'BEFORE_MEAL', 'preserve me')
                """.trimIndent(),
            )
        }

        migrationHelper.runMigrationsAndValidate(
            MIGRATION_DATABASE,
            2,
            true,
            SehtiDatabase.MIGRATION_1_2,
        ).use { database ->
            database.query(
                "SELECT valueMgDl, notes FROM blood_glucose_entries WHERE id = 7",
            ).use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getDouble(0) == 125.0)
                check(cursor.getString(1) == "preserve me")
            }

            database.execSQL(
                """
                INSERT INTO gout_flare_entries
                    (id, startedAt, affectedJoint, painSeverity, hasSwelling, notes)
                VALUES
                    (1, 5000, 'Big toe', 8, 1, 'new flare')
                """.trimIndent(),
            )
            database.execSQL(
                """
                INSERT INTO uric_acid_entries
                    (id, measuredAt, valueMgDl, notes)
                VALUES
                    (1, 6000, 6.4, 'new lab')
                """.trimIndent(),
            )
            database.query("SELECT COUNT(*) FROM gout_flare_entries").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getInt(0) == 1)
            }
            database.query("SELECT COUNT(*) FROM uric_acid_entries").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getInt(0) == 1)
            }
        }
    }

    @Test
    fun migrationFromTwoToThreePreservesJournalsAndCreatesReminderTables() {
        migrationHelper.createDatabase(MIGRATION_TWO_THREE_DATABASE, 2).use { database ->
            database.execSQL(
                """
                INSERT INTO gout_flare_entries
                    (id, startedAt, affectedJoint, painSeverity, hasSwelling, notes)
                VALUES
                    (9, 7000, 'Knee', 6, 0, 'preserve flare')
                """.trimIndent(),
            )
        }

        migrationHelper.runMigrationsAndValidate(
            MIGRATION_TWO_THREE_DATABASE,
            3,
            true,
            SehtiDatabase.MIGRATION_2_3,
        ).use { database ->
            database.query("SELECT notes FROM gout_flare_entries WHERE id = 9").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getString(0) == "preserve flare")
            }
            database.execSQL(
                """
                INSERT INTO medication_reminders
                    (id, medicationName, prescribedDose, minuteOfDay, daysOfWeekMask,
                     isActive, createdAt)
                VALUES
                    (1, 'Medicine', 'Prescribed dose', 480, 127, 1, 8000)
                """.trimIndent(),
            )
            database.execSQL(
                """
                INSERT INTO medication_intake_history
                    (id, reminderId, medicationName, prescribedDose, scheduledAt, takenAt)
                VALUES
                    (1, 1, 'Medicine', 'Prescribed dose', 9000, 9100)
                """.trimIndent(),
            )
            database.execSQL(
                """
                INSERT INTO care_event_reminders
                    (id, eventType, title, scheduledAt, notes, isActive, createdAt)
                VALUES
                    (1, 'LAB_TEST', 'Blood test', 10000, '', 1, 8000)
                """.trimIndent(),
            )
            database.query("SELECT COUNT(*) FROM medication_reminders").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getInt(0) == 1)
            }
            database.query("SELECT COUNT(*) FROM medication_intake_history").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getInt(0) == 1)
            }
            database.query("SELECT COUNT(*) FROM care_event_reminders").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getInt(0) == 1)
            }
        }
    }

    @Test
    fun migrationFromThreeToFourPreservesRemindersAndCreatesWaterTables() {
        migrationHelper.createDatabase(MIGRATION_THREE_FOUR_DATABASE, 3).use { database ->
            database.execSQL(
                """
                INSERT INTO medication_reminders
                    (id, medicationName, prescribedDose, minuteOfDay, daysOfWeekMask,
                     isActive, createdAt)
                VALUES
                    (8, 'Preserved medicine', 'Prescribed dose', 480, 127, 1, 11000)
                """.trimIndent(),
            )
        }

        migrationHelper.runMigrationsAndValidate(
            MIGRATION_THREE_FOUR_DATABASE,
            4,
            true,
            SehtiDatabase.MIGRATION_3_4,
        ).use { database ->
            database.query("SELECT medicationName FROM medication_reminders WHERE id = 8").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getString(0) == "Preserved medicine")
            }
            database.execSQL(
                """
                INSERT INTO water_intake_entries (id, amountMl, consumedAt, createdAt)
                VALUES (1, 250, 12000, 11000)
                """.trimIndent(),
            )
            database.execSQL(
                """
                INSERT INTO water_glass_presets (id, label, amountMl, createdAt)
                VALUES (1, 'Glass', 220, 11000)
                """.trimIndent(),
            )
            database.execSQL(
                """
                INSERT INTO water_reminders (id, minuteOfDay, isActive, createdAt)
                VALUES (1, 600, 1, 11000)
                """.trimIndent(),
            )
            listOf("water_intake_entries", "water_glass_presets", "water_reminders").forEach { table ->
                database.query("SELECT COUNT(*) FROM $table").use { cursor ->
                    check(cursor.moveToFirst())
                    check(cursor.getInt(0) == 1)
                }
            }
        }
    }

    @Test
    fun migrationFromFourToFivePreservesWaterAndCreatesChecklistTables() {
        migrationHelper.createDatabase(MIGRATION_FOUR_FIVE_DATABASE, 4).use { database ->
            database.execSQL(
                """
                INSERT INTO water_intake_entries (id, amountMl, consumedAt, createdAt)
                VALUES (5, 250, 12000, 11000)
                """.trimIndent(),
            )
        }

        migrationHelper.runMigrationsAndValidate(
            MIGRATION_FOUR_FIVE_DATABASE,
            5,
            true,
            SehtiDatabase.MIGRATION_4_5,
        ).use { database ->
            database.query("SELECT amountMl FROM water_intake_entries WHERE id = 5").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getInt(0) == 250)
            }
            database.execSQL(
                """
                INSERT INTO checklist_tasks (id, title, createdAt)
                VALUES (1, 'Fictional task', 13000)
                """.trimIndent(),
            )
            database.execSQL(
                """
                INSERT INTO checklist_completions
                    (id, taskId, taskTitle, completedDateEpochDay, completedAt)
                VALUES (1, 1, 'Fictional task', 20000, 14000)
                """.trimIndent(),
            )
            database.query("SELECT COUNT(*) FROM checklist_tasks").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getInt(0) == 1)
            }
            database.query("SELECT COUNT(*) FROM checklist_completions").use { cursor ->
                check(cursor.moveToFirst())
                check(cursor.getInt(0) == 1)
            }
        }
    }

    private companion object {
        const val TEST_DATABASE = "sehti-schema-test"
        const val MIGRATION_DATABASE = "sehti-migration-1-2-test"
        const val MIGRATION_TWO_THREE_DATABASE = "sehti-migration-2-3-test"
        const val MIGRATION_THREE_FOUR_DATABASE = "sehti-migration-3-4-test"
        const val MIGRATION_FOUR_FIVE_DATABASE = "sehti-migration-4-5-test"
    }
}
