package com.yasserdev.sehti.domain.reminders

interface ReminderScheduler {
    fun scheduleMedication(reminderId: Long, triggerAt: Long, replaceExisting: Boolean = true)
    fun cancelMedication(reminderId: Long)
    fun scheduleCareEvent(eventId: Long, triggerAt: Long)
    fun cancelCareEvent(eventId: Long)
    fun cancelAll()
}
