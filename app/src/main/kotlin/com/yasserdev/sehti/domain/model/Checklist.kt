package com.yasserdev.sehti.domain.model

import java.time.LocalDate

data class ChecklistTask(
    val id: Long = 0,
    val title: String,
    val createdAt: Long = System.currentTimeMillis(),
) {
    init {
        require(title.isNotBlank())
    }
}

data class ChecklistCompletion(
    val id: Long = 0,
    val taskId: Long,
    val taskTitle: String,
    val completedDateEpochDay: Long,
    val completedAt: Long,
) {
    val date: LocalDate get() = LocalDate.ofEpochDay(completedDateEpochDay)
}

data class ChecklistDayHistory(
    val date: LocalDate,
    val completions: List<ChecklistCompletion>,
)

object ChecklistAnalytics {
    fun completedTaskIdsForDate(
        completions: List<ChecklistCompletion>,
        date: LocalDate,
    ): Set<Long> = completions.asSequence()
        .filter { it.completedDateEpochDay == date.toEpochDay() }
        .map(ChecklistCompletion::taskId)
        .toSet()

    fun history(completions: List<ChecklistCompletion>): List<ChecklistDayHistory> =
        completions.groupBy(ChecklistCompletion::date)
            .map { (date, entries) ->
                ChecklistDayHistory(date, entries.sortedByDescending(ChecklistCompletion::completedAt))
            }
            .sortedByDescending(ChecklistDayHistory::date)
}
