package com.yasserdev.sehti.domain.model

import java.time.LocalDate
import java.time.ZoneId
import java.time.ZonedDateTime
import org.junit.Assert.assertEquals
import org.junit.Test

class WaterAnalyticsTest {
    private val zone = ZoneId.of("Africa/Casablanca")

    @Test
    fun groupsEntriesByLocalDayAndSortsNewestFirst() {
        val entries = listOf(
            intake(1, 250, 2026, 12, 2, 20, 0),
            intake(2, 300, 2026, 12, 3, 8, 0),
            intake(3, 200, 2026, 12, 3, 12, 0),
        )

        val summaries = WaterAnalytics.dailySummaries(entries, zone)

        assertEquals(listOf(LocalDate.of(2026, 12, 3), LocalDate.of(2026, 12, 2)), summaries.map { it.date })
        assertEquals(500, summaries.first().totalMl)
        assertEquals(listOf(3L, 2L), summaries.first().entries.map { it.id })
    }

    @Test
    fun totalForDateExcludesOtherLocalDays() {
        val entries = listOf(
            intake(1, 150, 2026, 12, 3, 0, 5),
            intake(2, 350, 2026, 12, 3, 23, 55),
            intake(3, 900, 2026, 12, 4, 0, 1),
        )

        assertEquals(500, WaterAnalytics.totalForDate(entries, LocalDate.of(2026, 12, 3), zone))
    }

    private fun intake(
        id: Long,
        amount: Int,
        year: Int,
        month: Int,
        day: Int,
        hour: Int,
        minute: Int,
    ) = WaterIntakeEntry(
        id = id,
        amountMl = amount,
        consumedAt = ZonedDateTime.of(year, month, day, hour, minute, 0, 0, zone)
            .toInstant().toEpochMilli(),
    )
}
