package com.yasserdev.sehti.localization

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.FoodCategory
import com.yasserdev.sehti.domain.model.FoodGuidanceLevel
import org.junit.Assert.assertTrue
import org.junit.Test

class FoodStringsTest {
    @Test
    fun everyLanguageHasCompleteCategoryLevelAndSafetyLabels() {
        AppLanguage.entries.forEach { language ->
            val strings = foodStringsFor(language)
            assertTrue(strings.libraryTitle.isNotBlank())
            assertTrue(strings.librarySummary.isNotBlank())
            assertTrue(strings.foodSafety.isNotBlank())
            FoodCategory.entries.forEach { assertTrue(strings.categoryLabel(it).isNotBlank()) }
            FoodGuidanceLevel.entries.forEach {
                assertTrue(strings.levelLabel(it).isNotBlank())
                assertTrue(strings.levelExplanation(it).length >= 30)
            }
        }
    }
}
