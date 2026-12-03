package com.yasserdev.sehti.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface GoutDao {
    @Query("SELECT * FROM gout_flare_entries ORDER BY startedAt DESC, id DESC")
    fun observeFlares(): Flow<List<GoutFlareEntity>>

    @Query("SELECT * FROM uric_acid_entries ORDER BY measuredAt DESC, id DESC")
    fun observeUricAcidReadings(): Flow<List<UricAcidEntity>>

    @Insert
    suspend fun insertFlare(entry: GoutFlareEntity): Long

    @Update
    suspend fun updateFlare(entry: GoutFlareEntity)

    @Delete
    suspend fun deleteFlare(entry: GoutFlareEntity)

    @Insert
    suspend fun insertUricAcid(entry: UricAcidEntity): Long

    @Update
    suspend fun updateUricAcid(entry: UricAcidEntity)

    @Delete
    suspend fun deleteUricAcid(entry: UricAcidEntity)

    @Query("DELETE FROM gout_flare_entries")
    suspend fun deleteAllFlares()

    @Query("DELETE FROM uric_acid_entries")
    suspend fun deleteAllUricAcidReadings()

    @Transaction
    suspend fun deleteAll() {
        deleteAllFlares()
        deleteAllUricAcidReadings()
    }
}
