package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.test.performScrollToNode
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.MedicationReminder
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.reminderStringsFor
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class RemindersScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun emptyScreenShowsMedicalSafetySchedulingLimitAndAllReminderTypes() {
        val language = AppLanguage.FRENCH
        val appStrings = stringsFor(language)
        val strings = reminderStringsFor(language)
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides appStrings) {
                    RemindersScreen(
                        language = language,
                        medicationReminders = emptyList(),
                        medicationHistory = emptyList(),
                        careEvents = emptyList(),
                        onAddMedication = {},
                        onUpdateMedication = {},
                        onDeleteMedication = {},
                        onMarkMedicationTaken = {},
                        onAddCareEvent = {},
                        onUpdateCareEvent = {},
                        onDeleteCareEvent = {},
                        onBack = {},
                    )
                }
            }
        }

        composeRule.onNodeWithText(strings.safetyNotice).assertIsDisplayed()
        composeRule.onNodeWithText(strings.schedulingLimit).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction())
            .performScrollToNode(hasText(strings.addMedication))
        composeRule.onNodeWithText(strings.addMedication).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction())
            .performScrollToNode(hasText(strings.addAppointment))
        composeRule.onNodeWithText(strings.addAppointment).assertIsDisplayed()
        composeRule.onNodeWithText(strings.addLabTest).assertIsDisplayed()
    }

    @Test
    fun medicationCanBeMarkedTakenFromTheJournal() {
        val language = AppLanguage.FRENCH
        val appStrings = stringsFor(language)
        val strings = reminderStringsFor(language)
        var markedId = 0L
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides appStrings) {
                    RemindersScreen(
                        language = language,
                        medicationReminders = listOf(
                            MedicationReminder(
                                id = 42,
                                medicationName = "Médicament prescrit",
                                prescribedDose = "Dose de l’ordonnance",
                                minuteOfDay = 8 * 60,
                            ),
                        ),
                        medicationHistory = emptyList(),
                        careEvents = emptyList(),
                        onAddMedication = {},
                        onUpdateMedication = {},
                        onDeleteMedication = {},
                        onMarkMedicationTaken = { markedId = it },
                        onAddCareEvent = {},
                        onUpdateCareEvent = {},
                        onDeleteCareEvent = {},
                        onBack = {},
                    )
                }
            }
        }

        val markTakenButton = hasText(strings.markTaken) and hasClickAction()
        composeRule.onNode(hasScrollToIndexAction())
            .performScrollToNode(markTakenButton)
        composeRule.onNode(markTakenButton).performSemanticsAction(SemanticsActions.OnClick)
        composeRule.runOnIdle { assertEquals(42L, markedId) }
    }
}
