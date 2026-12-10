package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import org.junit.Rule
import org.junit.Test

class AccessibilitySemanticsTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun dashboardNavigationCardHasButtonRoleAndClickAction() {
        val strings = stringsFor(AppLanguage.FRENCH)
        composeRule.setContent {
            SehtiTheme(themeMode = ThemeMode.LIGHT, fontScale = 1f) {
                CompositionLocalProvider(LocalAppStrings provides strings) {
                    HomeScreen(
                        language = AppLanguage.FRENCH,
                        onOpenSettings = {},
                        onOpenEducation = {},
                        onOpenSavedArticles = {},
                        onOpenFoods = {},
                        onOpenSavedFoods = {},
                        onOpenMealPlanning = {},
                        onOpenGlobalSearch = {},
                        onOpenGlucoseJournal = {},
                        onOpenGoutJournal = {},
                        onOpenReminders = {},
                        onOpenWater = {},
                        onOpenChecklist = {},
                        onOpenEmergency = {},
                    )
                }
            }
        }

        composeRule.onNode(
            hasText(strings.diabetes) and
                hasClickAction() and
                SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Button),
        ).assertExists()
    }
}
