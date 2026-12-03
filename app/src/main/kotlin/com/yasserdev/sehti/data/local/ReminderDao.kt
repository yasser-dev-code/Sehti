package com.yasserdev.sehti.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {
    @Query("SELECT * FROM medication_reminders ORDER BY medicationName, minuteOfDay, id")
    fun observeMedicationReminders(): Flow<List<MedicationReminderEntity>>

    @Query("SELECT * FROM medication_intake_history ORDER BY takenAt DESC, id DESC")
    fun observeMedicationHistory(): Flow<List<MedicationIntakeEntity>>

    @Query("SELECT * FROM care_event_reminders ORDER BY scheduledAt, id")
    fun observeCareEvents(): Flow<List<CareEventReminderEntity>>

    @Query("SELECT * FROM medication_reminders WHERE id = :id LIMIT 1")
    suspend fun medicationReminderById(id: Long): MedicationReminderEntity?

    @Query("SELECT * FROM care_event_reminders WHERE id = :id LIMIT 1")
    suspend fun careEventById(id: Long): CareEventReminderEntity?

    @Insert
    suspend fun insertMedicationReminder(entry: MedicationReminderEntity): Long

    @Update
    suspend fun updateMedicationReminder(entry: MedicationReminderEntity)

    @Delete
    suspend fun deleteMedicationReminder(entry: MedicationReminderEntity)

    @Insert
    suspend fun insertMedicationIntake(entry: MedicationIntakeEntity): Long

    @Insert
    suspend fun insertCareEvent(entry: CareEventReminderEntity): Long

    @Update
    suspend fun updateCareEvent(entry: CareEventReminderEntity)

    @Delete
    suspend fun deleteCareEvent(entry: CareEventReminderEntity)

    @Query("DELETE FROM medication_reminders")
    suspend fun deleteAllMedicationReminders()

    @Query("DELETE FROM medication_intake_history")
    suspend fun deleteAllMedicationHistory()

    @Query("DELETE FROM care_event_reminders")
    suspend fun deleteAllCareEvents()

    @Transaction
    suspend fun deleteAll() {
        deleteAllMedicationReminders()
        deleteAllMedicationHistory()
        deleteAllCareEvents()
    }
}
