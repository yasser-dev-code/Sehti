package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.BloodGlucoseEntry
import com.yasserdev.sehti.domain.model.MeasurementContext
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import org.junit.Rule
import org.junit.Test

class GlucoseJournalScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun targetHasNoDefaultAndExplainsClinicianDefinedInput() {
        val strings = stringsFor(AppLanguage.FRENCH)
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides strings) {
                    GlucoseJournalScreen(
                        entries = emptyList(),
                        language = AppLanguage.FRENCH,
                        targetRange = null,
                        onAdd = {},
                        onUpdate = {},
                        onDelete = {},
                        onTargetRangeChange = {},
                        onBack = {},
                    )
                }
            }
        }

        composeRule.onNodeWithText(strings.targetNotSet).assertIsDisplayed()
        composeRule.onNodeWithText(strings.noTrendData).assertIsDisplayed()
        composeRule.onNodeWithText(strings.configureTarget).performClick()
        composeRule.onNodeWithText(strings.targetSafetyNotice).assertIsDisplayed()
        composeRule.onNodeWithText(strings.lowerTarget).assertIsDisplayed()
        composeRule.onNodeWithText(strings.upperTarget).assertIsDisplayed()
    }

    @Test
    fun populatedChartExposesLocalizedSpokenSummary() {
        val strings = stringsFor(AppLanguage.FRENCH)
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides strings) {
                    GlucoseJournalScreen(
                        entries = listOf(
                            BloodGlucoseEntry(
                                id = 1,
                                measuredAt = System.currentTimeMillis(),
                                valueMgDl = 120.0,
                                context = MeasurementContext.FASTING,
                                notes = "",
                            ),
                        ),
                        language = AppLanguage.FRENCH,
                        targetRange = null,
                        onAdd = {},
                        onUpdate = {},
                        onDelete = {},
                        onTargetRangeChange = {},
                        onBack = {},
                    )
                }
            }
        }

        composeRule.onNodeWithContentDescription(
            strings.glucoseTrends,
            substring = true,
        ).assertIsDisplayed()
        composeRule.onNodeWithContentDescription(
            "${strings.minimum}: 120 mg/dL",
            substring = true,
        ).assertIsDisplayed()
    }
}
