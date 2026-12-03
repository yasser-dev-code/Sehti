package com.yasserdev.sehti.localization

import com.yasserdev.sehti.domain.model.AppLanguage
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppStringsTest {
    @Test
    fun everyLanguageHasRequiredSafetyCopy() {
        AppLanguage.entries.forEach { language ->
            val strings = stringsFor(language)
            assertFalse(strings.disclaimerBody.isBlank())
            assertFalse(strings.privacyPromise.isBlank())
            assertFalse(strings.emergencySummary.isBlank())
            assertFalse(strings.deleteAllHealthData.isBlank())
            assertFalse(strings.deleteAllConfirmBody.isBlank())
            assertFalse(strings.deleteAllComplete.isBlank())
            assertFalse(strings.glucoseTrends.isBlank())
            assertFalse(strings.targetSafetyNotice.isBlank())
            assertFalse(strings.goutJournal.isBlank())
            assertFalse(strings.addFlare.isBlank())
            assertFalse(strings.addUricAcid.isBlank())
            assertFalse(strings.goutSafetyNotice.isBlank())
            assertFalse(strings.goutTrends.isBlank())
            assertFalse(strings.recentCalendar.isBlank())
            assertFalse(strings.goutExportWarningBody.isBlank())
            assertFalse(strings.invalidTargetRange.isBlank())
            assertTrue(strings.disclaimerBody.length > 80)
        }
    }

    @Test
    fun arabicIsTheDefinedDefaultLanguage() {
        assertTrue(com.yasserdev.sehti.domain.model.UserSettings().language == AppLanguage.ARABIC)
    }
}
