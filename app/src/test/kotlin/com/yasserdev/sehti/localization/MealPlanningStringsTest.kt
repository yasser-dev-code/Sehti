package com.yasserdev.sehti.localization

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.MealMoment
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MealPlanningStringsTest {
    @Test
    fun everyLanguageHasCompleteSafetyShoppingRecipeAndRamadanCopy() {
        AppLanguage.entries.forEach { language ->
            val strings = mealPlanningStringsFor(language)
            assertTrue(strings.title.isNotBlank())
            assertTrue(strings.homeSummary.isNotBlank())
            assertTrue(strings.safetyNotice.length >= 80)
            assertTrue(strings.sevenDayIntro.length >= 80)
            assertTrue(strings.ramadanBody.length >= 120)
            assertEquals(4, strings.shoppingTips.size)
            assertTrue(strings.shoppingTips.all { it.length >= 60 })
            assertEquals(4, strings.recipeTips.size)
            assertTrue(strings.recipeTips.all { it.title.isNotBlank() && it.body.length >= 80 })
            MealMoment.entries.forEach { assertTrue(strings.momentLabel(it).isNotBlank()) }
        }
    }
}
