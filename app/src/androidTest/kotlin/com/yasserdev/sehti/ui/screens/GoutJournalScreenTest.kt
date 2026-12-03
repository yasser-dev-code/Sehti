package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.GoutFlareEntry
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.domain.model.UricAcidEntry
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
        composeRule.onNodeWithText(strings.exportGoutCsv).assertIsNotEnabled()
        composeRule.onNode(hasScrollAction())
            .performScrollToNode(hasText(strings.noFlares))
        composeRule.onNodeWithText(strings.noFlares).assertIsDisplayed()
        composeRule.onNode(hasScrollAction())
            .performScrollToNode(hasText(strings.goutTrends))
        composeRule.onNodeWithText(strings.goutTrends).assertIsDisplayed()
        composeRule.onNode(hasScrollAction())
            .performScrollToNode(hasText(strings.recentCalendar))
        composeRule.onNodeWithText(strings.recentCalendar).assertIsDisplayed()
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

    @Test
    fun exportOfRecordedGoutDataRequiresSensitiveDataWarning() {
        val strings = stringsFor(AppLanguage.FRENCH)
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides strings) {
                    GoutJournalScreen(
                        flares = listOf(
                            GoutFlareEntry(
                                id = 1,
                                startedAt = 1_000,
                                affectedJoint = "Gros orteil",
                                painSeverity = 7,
                                hasSwelling = true,
                                notes = "",
                            ),
                        ),
                        uricAcidReadings = listOf(
                            UricAcidEntry(
                                id = 1,
                                measuredAt = 2_000,
                                valueMgDl = 6.2,
                                notes = "",
                            ),
                        ),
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

        composeRule.onNode(hasScrollAction())
            .performScrollToNode(hasText(strings.exportGoutCsv))
        composeRule.onNodeWithText(strings.exportGoutCsv).performClick()
        composeRule.onNodeWithText(strings.goutExportWarningTitle).assertIsDisplayed()
        composeRule.onNodeWithText(strings.goutExportWarningBody).assertIsDisplayed()
    }
}
