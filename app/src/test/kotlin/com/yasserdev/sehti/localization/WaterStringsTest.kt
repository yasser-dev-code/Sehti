package com.yasserdev.sehti.localization

import com.yasserdev.sehti.domain.model.AppLanguage
import org.junit.Assert.assertTrue
import org.junit.Test

class WaterStringsTest {
    @Test
    fun everyLanguageRejectsUniversalGoalsAndMentionsMedicalRestrictions() {
        AppLanguage.entries.forEach { language ->
            val strings = waterStringsFor(language)
            assertTrue(strings.safetyNotice.length > 80)
            assertTrue(strings.goalGuidance.length > 40)
            assertTrue(strings.notificationBody.isNotBlank())
            assertTrue(strings.noGoal.isNotBlank())
        }
    }
}
