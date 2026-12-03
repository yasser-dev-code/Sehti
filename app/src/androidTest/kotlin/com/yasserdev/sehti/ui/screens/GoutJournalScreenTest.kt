package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import org.junit.Rule
import org.junit.Test

class GoutJournalScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun emptyJournalExplainsSafetyAndOffersBothRecordTypes() {
        val strings = stringsFor(AppLanguage.FRENCH)
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides strings) {
                    GoutJournalScreen(
                        flares = emptyList(),
                        uricAcidReadings = emptyList(),
                        language = AppLanguage.FRENCH,
                        onAddFlare = {},
                        onUpdateFlare = {},
                        onDeleteFlare = {},
                        onAddUricAcid = {},
                        onUpdateUricAcid = {},
                        onDeleteUricAcid = {},
                        onBack = {},
                    )
                }
            }
        }

        composeRule.onNodeWithText(strings.goutSafetyNotice).assertIsDisplayed()
        composeRule.onNodeWithText(strings.noFlares).assertIsDisplayed()
        composeRule.onNode(hasScrollAction())
            .performScrollToNode(hasText(strings.noUricAcidReadings))
        composeRule.onNodeWithText(strings.noUricAcidReadings).assertIsDisplayed()
        composeRule.onNode(hasScrollAction())
            .performScrollToNode(hasText(strings.addFlare))
        composeRule.onNodeWithText(strings.addFlare).performClick()
        composeRule.onNodeWithText(strings.affectedJoint).assertIsDisplayed()
        composeRule.onNodeWithText(strings.cancel).performClick()
        composeRule.onNodeWithText(strings.addUricAcid).performClick()
        composeRule.onNodeWithText(strings.uricAcidValue).assertIsDisplayed()
    }
}
