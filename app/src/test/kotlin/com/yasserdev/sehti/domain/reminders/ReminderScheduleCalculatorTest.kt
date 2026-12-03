package com.yasserdev.sehti.domain.reminders

import com.yasserdev.sehti.domain.model.MedicationReminder
import java.time.DayOfWeek
import java.time.ZoneId
import java.time.ZonedDateTime
import org.junit.Assert.assertEquals
import org.junit.Test

class ReminderScheduleCalculatorTest {
    @Test
    fun dailyOccurrenceMovesToTomorrowAfterTodaysTime() {
        val now = ZonedDateTime.of(2026, 12, 3, 18, 30, 0, 0, zone)

        val next = ReminderScheduleCalculator.nextDailyOccurrence(now, 8 * 60)

        assertEquals(now.toLocalDate().plusDays(1), next.toLocalDate())
        assertEquals(8, next.hour)
    }

    private val zone = ZoneId.of("Africa/Casablanca")

    @Test
    fun dailyReminderUsesTodayWhenTimeIsStillAhead() {
        val now = ZonedDateTime.of(2026, 12, 3, 8, 15, 0, 0, zone)

        val result = ReminderScheduleCalculator.nextMedicationOccurrence(
            now = now,
            minuteOfDay = 9 * 60,
            daysOfWeekMask = MedicationReminder.EVERY_DAY_MASK,
        )

        assertEquals(ZonedDateTime.of(2026, 12, 3, 9, 0, 0, 0, zone), result)
    }

    @Test
    fun dailyReminderMovesToTomorrowAfterTodaysTime() {
        val now = ZonedDateTime.of(2026, 12, 3, 9, 0, 0, 0, zone)

        val result = ReminderScheduleCalculator.nextMedicationOccurrence(
            now = now,
            minuteOfDay = 9 * 60,
            daysOfWeekMask = MedicationReminder.EVERY_DAY_MASK,
        )

        assertEquals(ZonedDateTime.of(2026, 12, 4, 9, 0, 0, 0, zone), result)
    }

    @Test
    fun selectedWeekdaySkipsUnselectedDays() {
        val thursday = ZonedDateTime.of(2026, 12, 3, 10, 0, 0, 0, zone)
        val mondayMask = 1 shl (DayOfWeek.MONDAY.value - 1)

        val result = ReminderScheduleCalculator.nextMedicationOccurrence(
            now = thursday,
            minuteOfDay = 7 * 60 + 30,
            daysOfWeekMask = mondayMask,
        )

        assertEquals(ZonedDateTime.of(2026, 12, 7, 7, 30, 0, 0, zone), result)
    }
}
