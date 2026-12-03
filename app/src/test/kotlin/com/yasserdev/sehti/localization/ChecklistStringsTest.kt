package com.yasserdev.sehti.localization

import com.yasserdev.sehti.domain.model.AppLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ChecklistStringsTest {
    @Test
    fun everyLanguageHasNeutralSafetyCopyAndAllOptionalExamples() {
        AppLanguage.entries.forEach { language ->
            val strings = checklistStringsFor(language)
            assertTrue(strings.safetyNotice.length > 120)
            assertTrue(strings.progressEncouragement.isNotBlank())
            assertEquals(8, strings.suggestionsList.size)
            assertTrue(strings.suggestionsList.all(String::isNotBlank))
        }
    }
}
