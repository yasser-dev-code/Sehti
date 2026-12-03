package com.yasserdev.sehti.data.repository

import com.yasserdev.sehti.data.local.BloodGlucoseDao
import com.yasserdev.sehti.data.local.BloodGlucoseEntity
import com.yasserdev.sehti.data.local.GoutDao
import com.yasserdev.sehti.data.local.ReminderDao
import com.yasserdev.sehti.data.local.WaterDao
import com.yasserdev.sehti.data.local.ChecklistDao
import com.yasserdev.sehti.data.local.GoutFlareEntity
import com.yasserdev.sehti.data.local.UricAcidEntity
import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import com.yasserdev.sehti.domain.model.GoutFlareEntry
import com.yasserdev.sehti.domain.model.MeasurementContext
import com.yasserdev.sehti.domain.model.UricAcidEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HealthRepository(
    private val bloodGlucoseDao: BloodGlucoseDao,
    private val goutDao: GoutDao,
    private val reminderDao: ReminderDao? = null,
    private val waterDao: WaterDao? = null,
    private val checklistDao: ChecklistDao? = null,
) {
    val bloodGlucoseEntries: Flow<List<BloodGlucoseEntry>> = bloodGlucoseDao.observeAll()
        .map { entries -> entries.map(BloodGlucoseEntity::toDomain) }

    val goutFlares: Flow<List<GoutFlareEntry>> = goutDao.observeFlares()
        .map { entries -> entries.map(GoutFlareEntity::toDomain) }

    val uricAcidReadings: Flow<List<UricAcidEntry>> = goutDao.observeUricAcidReadings()
        .map { entries -> entries.map(UricAcidEntity::toDomain) }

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

    suspend fun addGoutFlare(entry: GoutFlareEntry) {
        goutDao.insertFlare(entry.toEntity())
    }

    suspend fun updateGoutFlare(entry: GoutFlareEntry) {
        require(entry.id > 0) { "An existing gout flare must have a database ID." }
        goutDao.updateFlare(entry.toEntity())
    }

    suspend fun deleteGoutFlare(entry: GoutFlareEntry) {
        goutDao.deleteFlare(entry.toEntity())
    }

    suspend fun addUricAcidEntry(entry: UricAcidEntry) {
        goutDao.insertUricAcid(entry.toEntity())
    }

    suspend fun updateUricAcidEntry(entry: UricAcidEntry) {
        require(entry.id > 0) { "An existing uric-acid entry must have a database ID." }
        goutDao.updateUricAcid(entry.toEntity())
    }

    suspend fun deleteUricAcidEntry(entry: UricAcidEntry) {
        goutDao.deleteUricAcid(entry.toEntity())
    }

    suspend fun deleteAllHealthData() {
        bloodGlucoseDao.deleteAll()
        goutDao.deleteAll()
        reminderDao?.deleteAll()
        waterDao?.deleteAll()
        checklistDao?.deleteAll()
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

private fun GoutFlareEntity.toDomain() = GoutFlareEntry(
    id = id,
    startedAt = startedAt,
    affectedJoint = affectedJoint,
    painSeverity = painSeverity,
    hasSwelling = hasSwelling,
    notes = notes,
)

private fun GoutFlareEntry.toEntity() = GoutFlareEntity(
    id = id,
    startedAt = startedAt,
    affectedJoint = affectedJoint,
    painSeverity = painSeverity,
    hasSwelling = hasSwelling,
    notes = notes,
)

private fun UricAcidEntity.toDomain() = UricAcidEntry(
    id = id,
    measuredAt = measuredAt,
    valueMgDl = valueMgDl,
    notes = notes,
)

private fun UricAcidEntry.toEntity() = UricAcidEntity(
    id = id,
    measuredAt = measuredAt,
    valueMgDl = valueMgDl,
    notes = notes,
)
