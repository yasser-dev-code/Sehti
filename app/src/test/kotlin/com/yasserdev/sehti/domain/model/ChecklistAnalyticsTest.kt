package com.yasserdev.sehti.domain.model

import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Test

class ChecklistAnalyticsTest {
    @Test
    fun completedIdsAndHistoryUseLocalDateKeysWithoutStreakScoring() {
        val today = LocalDate.of(2026, 12, 3)
        val yesterday = today.minusDays(1)
        val completions = listOf(
            completion(1, 10, "Task A", today, 3_000),
            completion(2, 11, "Task B", today, 2_000),
            completion(3, 10, "Task A", yesterday, 1_000),
        )

        assertEquals(setOf(10L, 11L), ChecklistAnalytics.completedTaskIdsForDate(completions, today))
        val history = ChecklistAnalytics.history(completions)
        assertEquals(listOf(today, yesterday), history.map { it.date })
        assertEquals(listOf(1L, 2L), history.first().completions.map { it.id })
    }

    private fun completion(
        id: Long,
        taskId: Long,
        title: String,
        date: LocalDate,
        completedAt: Long,
    ) = ChecklistCompletion(id, taskId, title, date.toEpochDay(), completedAt)
}
