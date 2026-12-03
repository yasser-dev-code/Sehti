package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import com.yasserdev.sehti.data.content.MoroccanFoodCatalog
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.foodStringsFor
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class FoodLibraryScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun librarySearchesAcrossLanguagesAndAlwaysExplainsColor() {
        val language = AppLanguage.FRENCH
        val strings = foodStringsFor(language)
        val amlou = MoroccanFoodCatalog.food("amlou")!!
        setContent(language) {
            FoodLibraryScreen(
                language = language,
                favoriteIds = emptySet(),
                recentIds = emptyList(),
                onToggleFavorite = {},
                onOpenFood = {},
                onBack = {},
            )
        }

        composeRule.onNodeWithText(strings.searchLabel).performTextInput("أملو")
        composeRule.onNodeWithText(amlou.localized(language).name).assertIsDisplayed()
        composeRule.onNodeWithText(strings.orangeExplanation).assertIsDisplayed()
    }

    @Test
    fun detailRecordsViewAndShowsCompleteGuidanceAndSources() {
        val language = AppLanguage.FRENCH
        val strings = foodStringsFor(language)
        val food = MoroccanFoodCatalog.food("organ-meats")!!
        var viewedId: String? = null
        setContent(language) {
            FoodDetailScreen(
                language = language,
                food = food,
                isFavorite = false,
                onToggleFavorite = {},
                onViewed = { viewedId = it },
                onBack = {},
            )
        }

        composeRule.waitForIdle()
        assertEquals(food.id, viewedId)
        composeRule.onNodeWithText(strings.redExplanation).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction())
            .performScrollToNode(hasText(strings.precautions))
        composeRule.onNodeWithText(strings.precautions).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction())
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
