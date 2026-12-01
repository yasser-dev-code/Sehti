package com.yasserdev.sehti.data.repository

import com.yasserdev.sehti.data.local.BloodGlucoseDao
import com.yasserdev.sehti.data.local.BloodGlucoseEntity
import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import com.yasserdev.sehti.domain.model.MeasurementContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HealthRepositoryTest {
    @Test
    fun deleteAllHealthDataClearsEveryGlucoseRecord() = runTest {
        val dao = FakeBloodGlucoseDao(
            initial = listOf(
                BloodGlucoseEntity(
                    id = 1,
                    measuredAt = 1_000,
                    valueMgDl = 120.0,
                    measurementContext = MeasurementContext.FASTING.name,
                    notes = "private note",
                ),
            ),
        )
        val repository = HealthRepository(dao)

        repository.deleteAllHealthData()

        assertTrue(repository.bloodGlucoseEntries.first().isEmpty())
        assertEquals(1, dao.deleteAllCalls)
    }
}

private class FakeBloodGlucoseDao(initial: List<BloodGlucoseEntity>) : BloodGlucoseDao {
    private val entries = MutableStateFlow(initial)
    var deleteAllCalls: Int = 0
        private set

    override fun observeAll(): Flow<List<BloodGlucoseEntity>> = entries

    override suspend fun insert(entry: BloodGlucoseEntity): Long {
        val id = entry.id.takeIf { it > 0 } ?: ((entries.value.maxOfOrNull { it.id } ?: 0) + 1)
        entries.value = entries.value + entry.copy(id = id)
        return id
    }

    override suspend fun update(entry: BloodGlucoseEntity) {
        entries.value = entries.value.map { existing ->
            if (existing.id == entry.id) entry else existing
        }
    }

    override suspend fun delete(entry: BloodGlucoseEntity) {
        entries.value = entries.value.filterNot { it.id == entry.id }
    }

    override suspend fun deleteAll() {
        deleteAllCalls += 1
        entries.value = emptyList()
    }
}
