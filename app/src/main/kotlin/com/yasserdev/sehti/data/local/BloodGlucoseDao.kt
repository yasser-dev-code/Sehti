package com.yasserdev.sehti.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BloodGlucoseDao {
    @Query("SELECT * FROM blood_glucose_entries ORDER BY measuredAt DESC, id DESC")
    fun observeAll(): Flow<List<BloodGlucoseEntity>>

    @Insert
    suspend fun insert(entry: BloodGlucoseEntity): Long

    @Update
    suspend fun update(entry: BloodGlucoseEntity)

    @Delete
    suspend fun delete(entry: BloodGlucoseEntity)

    @Query("DELETE FROM blood_glucose_entries")
    suspend fun deleteAll()
}
