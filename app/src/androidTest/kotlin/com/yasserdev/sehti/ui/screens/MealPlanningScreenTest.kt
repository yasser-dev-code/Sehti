package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import com.yasserdev.sehti.data.content.MealPlanningCatalog
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.mealPlanningStringsFor
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class MealPlanningScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun screenShowsSafetyAndLinksMealToOfflineFoodDetail() {
        val language = AppLanguage.FRENCH
        val strings = mealPlanningStringsFor(language)
        var openedFoodId: String? = null
        setContent(language) {
            MealPlanningScreen(
                language = language,
                onOpenFoodGuide = {},
                onOpenFood = { openedFoodId = it },
                onOpenArticle = {},
                onBack = {},
            )
        }

        composeRule.onNodeWithText(strings.safetyNotice).assertIsDisplayed()
        composeRule.onNodeWithTag(MEAL_PLANNING_LIST_TEST_TAG)
            .performScrollToNode(hasText(strings.openFoodDetails))
        composeRule.onAllNodesWithText(strings.openFoodDetails)[0].performClick()
        assertEquals(MealPlanningCatalog.ideas.first().foodIds.first(), openedFoodId)
    }

    @Test
    fun screenContainsSevenDayRamadanAndPackagedSourceSections() {
        val language = AppLanguage.FRENCH
        val strings = mealPlanningStringsFor(language)
        setContent(language) {
            MealPlanningScreen(
                language = language,
                onOpenFoodGuide = {},
                onOpenFood = {},
                onOpenArticle = {},
                onBack = {},
            )
        }

        composeRule.onNodeWithTag(MEAL_PLANNING_LIST_TEST_TAG)
            .performScrollToNode(hasText(strings.sevenDayTitle))
        composeRule.onNodeWithText(strings.sevenDayTitle).assertIsDisplayed()
        composeRule.onNodeWithTag(MEAL_PLANNING_LIST_TEST_TAG)
            .performScrollToNode(hasText(strings.ramadanTitle))
        composeRule.onNodeWithText(strings.ramadanTitle).assertIsDisplayed()
        composeRule.onNodeWithTag(MEAL_PLANNING_LIST_TEST_TAG)
            .performScrollToNode(hasText(strings.sourcesTitle))
        composeRule.onNodeWithText(strings.sourcesTitle).assertIsDisplayed()
    }

    private fun setContent(
        language: AppLanguage,
        content: @androidx.compose.runtime.Composable () -> Unit,
    ) {
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides stringsFor(language)) {
                    content()
                }
            }
        }
    }
}
