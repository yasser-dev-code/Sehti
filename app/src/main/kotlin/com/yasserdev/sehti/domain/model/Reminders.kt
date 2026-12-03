package com.yasserdev.sehti.domain.model

data class MedicationReminder(
    val id: Long = 0,
    val medicationName: String,
    val prescribedDose: String,
    val minuteOfDay: Int,
    val daysOfWeekMask: Int = EVERY_DAY_MASK,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
) {
    init {
        require(medicationName.isNotBlank())
        require(prescribedDose.isNotBlank())
        require(minuteOfDay in 0 until MINUTES_PER_DAY)
        require(daysOfWeekMask in 1..EVERY_DAY_MASK)
    }

    companion object {
        const val MINUTES_PER_DAY = 24 * 60
        const val EVERY_DAY_MASK = 0b1111111
    }
}

data class MedicationIntake(
    val id: Long = 0,
    val reminderId: Long,
    val medicationName: String,
    val prescribedDose: String,
    val scheduledAt: Long,
    val takenAt: Long,
)

enum class CareEventType {
    APPOINTMENT,
    LAB_TEST,
}

data class CareEventReminder(
    val id: Long = 0,
    val eventType: CareEventType,
    val title: String,
    val scheduledAt: Long,
    val notes: String = "",
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
) {
    init {
        require(title.isNotBlank())
        require(scheduledAt > 0)
    }
}
