package com.yasserdev.sehti.domain.gout

import com.yasserdev.sehti.domain.model.GoutFlareEntry
import com.yasserdev.sehti.domain.model.UricAcidEntry
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

enum class GoutChartPeriod(val durationMillis: Long) {
    DAY(24L * 60L * 60L * 1_000L),
    WEEK(7L * 24L * 60L * 60L * 1_000L),
    MONTH(30L * 24L * 60L * 60L * 1_000L),
}

data class GoutTrendSummary(
    val flares: List<GoutFlareEntry>,
    val uricAcidReadings: List<UricAcidEntry>,
    val flareCount: Int,
    val averagePainSeverity: Double?,
    val minimumUricAcidMgDl: Double?,
    val averageUricAcidMgDl: Double?,
    val maximumUricAcidMgDl: Double?,
)

data class GoutCalendarDay(
    val date: LocalDate,
    val flareCount: Int,
    val uricAcidReadingCount: Int,
)

object GoutAnalytics {
    fun summarize(
        flares: List<GoutFlareEntry>,
        uricAcidReadings: List<UricAcidEntry>,
        period: GoutChartPeriod,
        nowMillis: Long = System.currentTimeMillis(),
    ): GoutTrendSummary {
        val cutoff = nowMillis - period.durationMillis
        val selectedFlares = flares
            .asSequence()
            .filter { it.startedAt in cutoff..nowMillis }
            .sortedBy { it.startedAt }
            .toList()
        val selectedReadings = uricAcidReadings
            .asSequence()
            .filter { it.measuredAt in cutoff..nowMillis }
            .sortedBy { it.measuredAt }
            .toList()
        val painValues = selectedFlares.map { it.painSeverity }
        val uricAcidValues = selectedReadings.map { it.valueMgDl }
        return GoutTrendSummary(
            flares = selectedFlares,
            uricAcidReadings = selectedReadings,
            flareCount = selectedFlares.size,
            averagePainSeverity = painValues.takeIf { it.isNotEmpty() }?.average(),
            minimumUricAcidMgDl = uricAcidValues.minOrNull(),
            averageUricAcidMgDl = uricAcidValues.takeIf { it.isNotEmpty() }?.average(),
            maximumUricAcidMgDl = uricAcidValues.maxOrNull(),
        )
    }

    fun recentCalendar(
        flares: List<GoutFlareEntry>,
        uricAcidReadings: List<UricAcidEntry>,
        dayCount: Int = 28,
        zoneId: ZoneId = ZoneId.systemDefault(),
        today: LocalDate = LocalDate.now(zoneId),
    ): List<GoutCalendarDay> {
        require(dayCount > 0) { "Calendar day count must be positive." }
        val firstDay = today.minusDays(dayCount.toLong() - 1)
        val flareCounts = flares
            .map { it.startedAt.toLocalDate(zoneId) }
            .filter { it in firstDay..today }
            .groupingBy { it }
            .eachCount()
        val readingCounts = uricAcidReadings
            .map { it.measuredAt.toLocalDate(zoneId) }
            .filter { it in firstDay..today }
            .groupingBy { it }
            .eachCount()

        return List(dayCount) { offset ->
            val date = firstDay.plusDays(offset.toLong())
            GoutCalendarDay(
                date = date,
                flareCount = flareCounts[date] ?: 0,
                uricAcidReadingCount = readingCounts[date] ?: 0,
            )
        }
    }
}

private fun Long.toLocalDate(zoneId: ZoneId): LocalDate =
    Instant.ofEpochMilli(this).atZone(zoneId).toLocalDate()
