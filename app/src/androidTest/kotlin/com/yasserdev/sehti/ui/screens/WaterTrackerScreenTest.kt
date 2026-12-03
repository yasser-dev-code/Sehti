package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.domain.model.WaterGlassPreset
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.localization.waterStringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class WaterTrackerScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun emptyScreenShowsSafetyOptionalGoalCustomGlassesRemindersAndHistory() {
        val language = AppLanguage.FRENCH
        val strings = waterStringsFor(language)
        setScreen(language = language)

        composeRule.onNodeWithText(strings.safetyNotice).assertIsDisplayed()
        composeRule.onNodeWithText(strings.noGoal).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(strings.addGlass))
        composeRule.onNodeWithText(strings.addGlass).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(strings.addReminder))
        composeRule.onNodeWithText(strings.addReminder).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(strings.noHistory))
        composeRule.onNodeWithText(strings.noHistory).assertIsDisplayed()
    }

    @Test
    fun savedGlassAddsItsConfiguredAmount() {
        val language = AppLanguage.FRENCH
        val strings = waterStringsFor(language)
        var addedAmount = 0
        setScreen(
            language = language,
            glasses = listOf(WaterGlassPreset(id = 5, label = "Verre cuisine", amountMl = 220)),
            onAddIntake = { addedAmount = it.amountMl },
        )

        composeRule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(strings.useGlass))
        composeRule.onNodeWithText(strings.useGlass).performClick()
        composeRule.runOnIdle { assertEquals(220, addedAmount) }
    }

    private fun setScreen(
        language: AppLanguage,
        glasses: List<WaterGlassPreset> = emptyList(),
        onAddIntake: (com.yasserdev.sehti.domain.model.WaterIntakeEntry) -> Unit = {},
    ) {
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides stringsFor(language)) {
                    WaterTrackerScreen(
                        language = language,
                        intakes = emptyList(),
                        glassPresets = glasses,
                        reminders = emptyList(),
                        goalMl = null,
                        onSetGoal = {},
                        onAddIntake = onAddIntake,
                        onUpdateIntake = {},
                        onDeleteIntake = {},
                        onAddGlass = {},
                        onUpdateGlass = {},
                        onDeleteGlass = {},
                        onAddReminder = {},
                        onUpdateReminder = {},
                        onDeleteReminder = {},
                        onBack = {},
                    )
                }
            }
        }
    }
}
