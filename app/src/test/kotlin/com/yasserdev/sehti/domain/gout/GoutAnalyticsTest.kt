package com.yasserdev.sehti.domain.gout

import com.yasserdev.sehti.domain.model.GoutFlareEntry
import com.yasserdev.sehti.domain.model.UricAcidEntry
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GoutAnalyticsTest {
    @Test
    fun summaryFiltersFutureAndExpiredDataThenCalculatesIndependentStatistics() {
        val now = 40L * DAY_MILLIS
        val summary = GoutAnalytics.summarize(
            flares = listOf(
                flare(now - 2_000, 8),
                flare(now - 1_000, 4),
                flare(now - GoutChartPeriod.WEEK.durationMillis - 1, 10),
                flare(now + 1, 9),
            ),
            uricAcidReadings = listOf(
                reading(now - 2_000, 7.0),
                reading(now - 1_000, 5.0),
                reading(now - GoutChartPeriod.WEEK.durationMillis - 1, 20.0),
            ),
            period = GoutChartPeriod.WEEK,
            nowMillis = now,
        )

        assertEquals(2, summary.flareCount)
        assertEquals(6.0, summary.averagePainSeverity ?: error("missing pain average"), 0.0)
        assertEquals(5.0, summary.minimumUricAcidMgDl ?: error("missing minimum"), 0.0)
        assertEquals(6.0, summary.averageUricAcidMgDl ?: error("missing average"), 0.0)
        assertEquals(7.0, summary.maximumUricAcidMgDl ?: error("missing maximum"), 0.0)
        assertEquals(listOf(7.0, 5.0), summary.uricAcidReadings.map { it.valueMgDl })
    }

    @Test
    fun emptySummaryDoesNotInventPainOrLaboratoryValues() {
        val summary = GoutAnalytics.summarize(
            flares = emptyList(),
            uricAcidReadings = emptyList(),
            period = GoutChartPeriod.MONTH,
            nowMillis = 0,
        )

        assertEquals(0, summary.flareCount)
        assertNull(summary.averagePainSeverity)
        assertNull(summary.minimumUricAcidMgDl)
        assertNull(summary.averageUricAcidMgDl)
        assertNull(summary.maximumUricAcidMgDl)
    }

    @Test
    fun recentCalendarUsesLocalDatesAndSeparatesRecordTypes() {
        val zone = ZoneId.of("UTC")
        val today = LocalDate.of(2026, 12, 2)
        val eventTime = Instant.parse("2026-12-01T12:00:00Z").toEpochMilli()

        val days = GoutAnalytics.recentCalendar(
            flares = listOf(flare(eventTime, 6), flare(eventTime + 1_000, 7)),
            uricAcidReadings = listOf(reading(eventTime, 6.2)),
            dayCount = 3,
            today = today,
            zoneId = zone,
        )

        assertEquals(listOf("2026-11-30", "2026-12-01", "2026-12-02"), days.map { it.date.toString() })
        assertEquals(2, days[1].flareCount)
        assertEquals(1, days[1].uricAcidReadingCount)
        assertTrue(days[0].flareCount == 0 && days[0].uricAcidReadingCount == 0)
    }

    private fun flare(startedAt: Long, pain: Int) = GoutFlareEntry(
        startedAt = startedAt,
        affectedJoint = "Joint",
        painSeverity = pain,
        hasSwelling = false,
        notes = "",
    )

    private fun reading(measuredAt: Long, value: Double) = UricAcidEntry(
        measuredAt = measuredAt,
        valueMgDl = value,
        notes = "",
    )

    private companion object {
        const val DAY_MILLIS = 24L * 60L * 60L * 1_000L
    }
}
