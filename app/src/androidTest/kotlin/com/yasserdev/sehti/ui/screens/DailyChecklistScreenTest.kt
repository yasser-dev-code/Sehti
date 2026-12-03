package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ChecklistTask
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.checklistStringsFor
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class DailyChecklistScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun emptyChecklistShowsSafetyOptInSuggestionsAndNoHistory() {
        val language = AppLanguage.FRENCH
        val strings = checklistStringsFor(language)
        setScreen(language = language)

        composeRule.onNodeWithText(strings.safetyNotice).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(strings.addTask))
        composeRule.onNodeWithText(strings.addTask).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction())
            .performScrollToNode(hasText(strings.suggestionsList.first()))
        composeRule.onNodeWithText(strings.suggestionsList.first()).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(strings.noHistory))
        composeRule.onNodeWithText(strings.noHistory).assertIsDisplayed()
    }

    @Test
    fun checkingTaskReportsTodayWithoutPenaltyScoring() {
        val language = AppLanguage.FRENCH
        val task = ChecklistTask(id = 42, title = "Tâche fictive")
        var checkedId = 0L
        var checkedDate: LocalDate? = null
        var checkedValue = false
        setScreen(
            language = language,
            tasks = listOf(task),
            onSetCompleted = { selected, date, completed ->
                checkedId = selected.id
                checkedDate = date
                checkedValue = completed
            },
        )

        composeRule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(task.title))
        composeRule.onNode(isToggleable()).performClick()
        composeRule.runOnIdle {
            assertEquals(42L, checkedId)
            assertEquals(LocalDate.now(), checkedDate)
            assertTrue(checkedValue)
        }
    }

    private fun setScreen(
        language: AppLanguage,
        tasks: List<ChecklistTask> = emptyList(),
        onSetCompleted: (ChecklistTask, LocalDate, Boolean) -> Unit = { _, _, _ -> },
    ) {
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides stringsFor(language)) {
                    DailyChecklistScreen(
                        language = language,
                        tasks = tasks,
                        completions = emptyList(),
                        onAddTask = {},
                        onUpdateTask = {},
                        onDeleteTask = {},
                        onSetCompleted = onSetCompleted,
                        onBack = {},
                    )
                }
            }
        }
    }
}
