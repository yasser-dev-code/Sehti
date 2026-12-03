package com.yasserdev.sehti.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterDao {
    @Query("SELECT * FROM water_intake_entries ORDER BY consumedAt DESC, id DESC")
    fun observeIntakes(): Flow<List<WaterIntakeEntity>>

    @Query("SELECT * FROM water_glass_presets ORDER BY createdAt, id")
    fun observeGlassPresets(): Flow<List<WaterGlassPresetEntity>>

    @Query("SELECT * FROM water_reminders ORDER BY minuteOfDay, id")
    fun observeReminders(): Flow<List<WaterReminderEntity>>

    @Query("SELECT * FROM water_reminders WHERE id = :id LIMIT 1")
    suspend fun reminderById(id: Long): WaterReminderEntity?

    @Insert
    suspend fun insertIntake(entry: WaterIntakeEntity): Long

    @Update
    suspend fun updateIntake(entry: WaterIntakeEntity)

    @Delete
    suspend fun deleteIntake(entry: WaterIntakeEntity)

    @Insert
    suspend fun insertGlassPreset(entry: WaterGlassPresetEntity): Long

    @Update
    suspend fun updateGlassPreset(entry: WaterGlassPresetEntity)

    @Delete
    suspend fun deleteGlassPreset(entry: WaterGlassPresetEntity)

    @Insert
    suspend fun insertReminder(entry: WaterReminderEntity): Long

    @Update
    suspend fun updateReminder(entry: WaterReminderEntity)

    @Delete
    suspend fun deleteReminder(entry: WaterReminderEntity)

    @Query("DELETE FROM water_intake_entries")
    suspend fun deleteAllIntakes()

    @Query("DELETE FROM water_glass_presets")
    suspend fun deleteAllGlassPresets()

    @Query("DELETE FROM water_reminders")
    suspend fun deleteAllReminders()

    @Transaction
    suspend fun deleteAll() {
        deleteAllIntakes()
        deleteAllGlassPresets()
        deleteAllReminders()
    }
}
