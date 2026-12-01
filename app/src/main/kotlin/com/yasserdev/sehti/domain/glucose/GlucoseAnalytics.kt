package com.yasserdev.sehti.domain.glucose

import com.yasserdev.sehti.domain.model.BloodGlucoseEntry

enum class GlucoseChartPeriod(val durationMillis: Long) {
    DAY(24L * 60L * 60L * 1_000L),
    WEEK(7L * 24L * 60L * 60L * 1_000L),
    MONTH(30L * 24L * 60L * 60L * 1_000L),
}

data class GlucoseTrendSummary(
    val entries: List<BloodGlucoseEntry>,
    val minimumMgDl: Double?,
    val averageMgDl: Double?,
    val maximumMgDl: Double?,
)

object GlucoseAnalytics {
    fun summarize(
        entries: List<BloodGlucoseEntry>,
        period: GlucoseChartPeriod,
        nowMillis: Long = System.currentTimeMillis(),
    ): GlucoseTrendSummary {
        val cutoff = nowMillis - period.durationMillis
        val selected = entries
            .asSequence()
            .filter { it.measuredAt in cutoff..nowMillis }
            .sortedBy { it.measuredAt }
            .toList()
        val values = selected.map { it.valueMgDl }
        return GlucoseTrendSummary(
            entries = selected,
            minimumMgDl = values.minOrNull(),
            averageMgDl = values.takeIf { it.isNotEmpty() }?.average(),
            maximumMgDl = values.maxOrNull(),
        )
    }
}
