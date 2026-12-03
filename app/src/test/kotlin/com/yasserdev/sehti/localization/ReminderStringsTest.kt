package com.yasserdev.sehti.localization

import com.yasserdev.sehti.domain.model.AppLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class ReminderStringsTest {
    @Test
    fun everyLanguageHasSafetySchedulingAndPermissionCopy() {
        AppLanguage.entries.forEach { language ->
            val strings = reminderStringsFor(language)
            assertFalse(strings.title.isBlank())
            assertFalse(strings.safetyNotice.isBlank())
            assertFalse(strings.schedulingLimit.isBlank())
            assertFalse(strings.notificationPermissionBody.isBlank())
            assertFalse(strings.notificationDose("prescribed").isBlank())
            assertEquals(7, strings.weekDaysShort.size)
        }
    }
}
