package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.domain.model.UserSettings
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import org.junit.Rule
import org.junit.Test

class SettingsScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun deleteAllRequiresExplicitIrreversibleConfirmation() {
        val strings = stringsFor(AppLanguage.FRENCH)
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides strings) {
                    SettingsScreen(
                        settings = UserSettings(language = AppLanguage.FRENCH),
                        onLanguageSelected = {},
                        onThemeSelected = {},
                        onFontScaleSelected = {},
                        onDeleteAllHealthData = { onComplete -> onComplete() },
                        onBack = {},
                    )
                }
            }
        }

        composeRule.onNodeWithText(strings.deleteAllHealthData)
            .performScrollTo()
            .assertIsDisplayed()
            .performClick()
        composeRule.onNodeWithText(strings.deleteAllConfirmTitle).assertIsDisplayed()
        composeRule.onNodeWithText(strings.deleteAllConfirmBody).assertIsDisplayed()
        composeRule.onNodeWithText(strings.deleteAllConfirm).assertIsDisplayed()
        composeRule.onNodeWithText(strings.cancel).performClick()
    }
}
