package com.yasserdev.sehti.domain.reminders

import com.yasserdev.sehti.domain.model.MedicationReminder
import java.time.ZonedDateTime

object ReminderScheduleCalculator {
    fun nextDailyOccurrence(now: ZonedDateTime, minuteOfDay: Int): ZonedDateTime =
        nextMedicationOccurrence(
            now = now,
            minuteOfDay = minuteOfDay,
            daysOfWeekMask = MedicationReminder.EVERY_DAY_MASK,
        )

    fun nextMedicationOccurrence(
        now: ZonedDateTime,
        minuteOfDay: Int,
        daysOfWeekMask: Int,
    ): ZonedDateTime {
        require(minuteOfDay in 0 until MedicationReminder.MINUTES_PER_DAY)
        require(daysOfWeekMask in 1..MedicationReminder.EVERY_DAY_MASK)

        val hour = minuteOfDay / 60
        val minute = minuteOfDay % 60
        for (daysAhead in 0..7) {
            val date = now.toLocalDate().plusDays(daysAhead.toLong())
            val dayBit = 1 shl (date.dayOfWeek.value - 1)
            if (daysOfWeekMask and dayBit == 0) continue

            val candidate = date.atTime(hour, minute).atZone(now.zone)
            if (candidate.isAfter(now)) return candidate
        }
        error("A selected reminder day must occur within one week.")
    }
}
