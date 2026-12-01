package com.yasserdev.sehti.domain.glucose

import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import com.yasserdev.sehti.domain.model.GlucoseTargetRange
import com.yasserdev.sehti.domain.model.MeasurementContext
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GlucoseAnalyticsTest {
    @Test
    fun summarizeFiltersFutureAndExpiredEntriesThenSortsChronologically() {
        val now = 10L * DAY_MILLIS
        val entries = listOf(
            entry(now - 2_000, 140.0),
            entry(now - 1_000, 100.0),
            entry(now - GlucoseChartPeriod.DAY.durationMillis - 1, 50.0),
            entry(now + 1, 300.0),
        )

        val summary = GlucoseAnalytics.summarize(entries, GlucoseChartPeriod.DAY, now)

        assertEquals(listOf(140.0, 100.0), summary.entries.map { it.valueMgDl })
        assertEquals(100.0, summary.minimumMgDl ?: error("missing minimum"), 0.0)
        assertEquals(120.0, summary.averageMgDl ?: error("missing average"), 0.0)
        assertEquals(140.0, summary.maximumMgDl ?: error("missing maximum"), 0.0)
    }

    @Test
    fun emptyPeriodHasNoInventedStatistics() {
        val summary = GlucoseAnalytics.summarize(emptyList(), GlucoseChartPeriod.MONTH, 0)

        assertTrue(summary.entries.isEmpty())
        assertNull(summary.minimumMgDl)
        assertNull(summary.averageMgDl)
        assertNull(summary.maximumMgDl)
    }

    @Test
    fun targetRangeRequiresPositiveOrderedValuesAndUsesInclusiveBounds() {
        assertNull(GlucoseTargetRange.fromOrNull(null, 180.0))
        assertNull(GlucoseTargetRange.fromOrNull(180.0, 70.0))
        assertNull(GlucoseTargetRange.fromOrNull(0.0, 180.0))

        val target = GlucoseTargetRange.fromOrNull(70.0, 180.0) ?: error("valid target rejected")
        assertTrue(target.contains(70.0))
        assertTrue(target.contains(180.0))
        assertFalse(target.contains(69.9))
    }

    private fun entry(measuredAt: Long, valueMgDl: Double) = BloodGlucoseEntry(
        measuredAt = measuredAt,
        valueMgDl = valueMgDl,
        context = MeasurementContext.OTHER,
        notes = "",
    )

    private companion object {
        const val DAY_MILLIS = 24L * 60L * 60L * 1_000L
    }
}
