package com.yasserdev.sehti.data.repository

import com.yasserdev.sehti.data.local.BloodGlucoseDao
import com.yasserdev.sehti.data.local.BloodGlucoseEntity
import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import com.yasserdev.sehti.domain.model.MeasurementContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HealthRepository(private val bloodGlucoseDao: BloodGlucoseDao) {
    val bloodGlucoseEntries: Flow<List<BloodGlucoseEntry>> = bloodGlucoseDao.observeAll()
        .map { entries -> entries.map(BloodGlucoseEntity::toDomain) }

    suspend fun addBloodGlucoseEntry(entry: BloodGlucoseEntry) {
        bloodGlucoseDao.insert(entry.toEntity())
    }

    suspend fun updateBloodGlucoseEntry(entry: BloodGlucoseEntry) {
        require(entry.id > 0) { "An existing glucose entry must have a database ID." }
        bloodGlucoseDao.update(entry.toEntity())
    }

    suspend fun deleteBloodGlucoseEntry(entry: BloodGlucoseEntry) {
        bloodGlucoseDao.delete(entry.toEntity())
    }

    suspend fun deleteAllHealthData() {
        bloodGlucoseDao.deleteAll()
    }
}

private fun BloodGlucoseEntity.toDomain() = BloodGlucoseEntry(
    id = id,
    measuredAt = measuredAt,
    valueMgDl = valueMgDl,
    context = MeasurementContext.entries.firstOrNull { it.name == measurementContext }
        ?: MeasurementContext.OTHER,
    notes = notes,
)

private fun BloodGlucoseEntry.toEntity() = BloodGlucoseEntity(
    id = id,
    measuredAt = measuredAt,
    valueMgDl = valueMgDl,
    measurementContext = context.name,
    notes = notes,
)
