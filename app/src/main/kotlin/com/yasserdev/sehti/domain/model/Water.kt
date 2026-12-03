package com.yasserdev.sehti.domain.model

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

data class WaterIntakeEntry(
    val id: Long = 0,
    val amountMl: Int,
    val consumedAt: Long,
    val createdAt: Long = System.currentTimeMillis(),
) {
    init {
        require(amountMl in 1..MAX_WATER_AMOUNT_ML)
    }
}

data class WaterGlassPreset(
    val id: Long = 0,
    val label: String,
    val amountMl: Int,
    val createdAt: Long = System.currentTimeMillis(),
) {
    init {
        require(label.isNotBlank())
        require(amountMl in 1..MAX_WATER_AMOUNT_ML)
    }
}

data class WaterReminder(
    val id: Long = 0,
    val minuteOfDay: Int,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
) {
    init {
        require(minuteOfDay in 0 until MINUTES_PER_DAY)
    }
}

data class WaterDaySummary(
    val date: LocalDate,
    val totalMl: Int,
    val entries: List<WaterIntakeEntry>,
)

object WaterAnalytics {
    fun dailySummaries(
        entries: List<WaterIntakeEntry>,
        zoneId: ZoneId = ZoneId.systemDefault(),
    ): List<WaterDaySummary> = entries
        .groupBy { entry -> Instant.ofEpochMilli(entry.consumedAt).atZone(zoneId).toLocalDate() }
        .map { (date, dayEntries) ->
            WaterDaySummary(
                date = date,
                totalMl = dayEntries.sumOf(WaterIntakeEntry::amountMl),
                entries = dayEntries.sortedByDescending(WaterIntakeEntry::consumedAt),
            )
        }
        .sortedByDescending(WaterDaySummary::date)

    fun totalForDate(
        entries: List<WaterIntakeEntry>,
        date: LocalDate,
        zoneId: ZoneId = ZoneId.systemDefault(),
    ): Int = entries.asSequence()
        .filter { entry ->
            Instant.ofEpochMilli(entry.consumedAt).atZone(zoneId).toLocalDate() == date
        }
        .sumOf(WaterIntakeEntry::amountMl)
}

const val MAX_WATER_AMOUNT_ML = 10_000
private const val MINUTES_PER_DAY = 24 * 60
