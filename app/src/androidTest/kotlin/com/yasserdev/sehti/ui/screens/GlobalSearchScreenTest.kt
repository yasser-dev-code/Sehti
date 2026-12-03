package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import com.yasserdev.sehti.data.content.EducationCatalog
import com.yasserdev.sehti.data.content.MoroccanFoodCatalog
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.foodStringsFor
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import org.junit.Rule
import org.junit.Test

class GlobalSearchScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun globalSearchFindsArticleAndFoodOffline() {
        val language = AppLanguage.FRENCH
        val strings = foodStringsFor(language)
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides stringsFor(language)) {
                    GlobalSearchScreen(
                        language = language,
                        favoriteArticleIds = emptySet(),
                        favoriteFoodIds = emptySet(),
                        onToggleFavoriteFood = {},
                        onOpenArticle = {},
                        onOpenFood = {},
                        onBack = {},
                    )
                }
            }
        }

        composeRule.onNodeWithText(strings.searchLabel).performTextInput("équilibre")
        composeRule.onNodeWithText(
            EducationCatalog.article("diabetes-gout-balanced-eating")!!.localized(language).title,
        ).assertIsDisplayed()

        composeRule.onNodeWithText(strings.searchLabel).performTextClearance()
        composeRule.onNodeWithText(strings.searchLabel).performTextInput("amlou")
        composeRule.onNodeWithText(
            MoroccanFoodCatalog.food("amlou")!!.localized(language).name,
        ).assertIsDisplayed()
    }
}
