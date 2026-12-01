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

    private companion object {
        const val TEST_DATABASE = "sehti-schema-test"
    }
}
