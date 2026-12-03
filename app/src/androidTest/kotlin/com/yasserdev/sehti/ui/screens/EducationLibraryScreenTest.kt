package com.yasserdev.sehti.ui.screens

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import com.yasserdev.sehti.data.content.EducationCatalog
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.EducationTopic
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.educationStringsFor
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.theme.SehtiTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class EducationLibraryScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun combinedLibraryShowsOfflineReviewBoundaryAndSourceVerifiedArticle() {
        val language = AppLanguage.FRENCH
        val strings = educationStringsFor(language)
        val article = EducationCatalog.article("diabetes-gout-kidney-hydration")!!
        setContent(language) {
            EducationLibraryScreen(
                language = language,
                favoriteIds = emptySet(),
                recentIds = emptyList(),
                initialTopic = EducationTopic.COMBINED,
                onToggleFavorite = {},
                onOpenArticle = {},
                onBack = {},
            )
        }

        composeRule.onNodeWithText(strings.clinicalReviewPending).assertIsDisplayed()
        composeRule.onNodeWithTag(EDUCATION_LIBRARY_LIST_TEST_TAG)
            .performScrollToNode(hasText(article.localized(language).title))
        composeRule.onNodeWithText(article.localized(language).title).assertIsDisplayed()
        composeRule.onAllNodesWithText(strings.sourceVerified)[0].assertIsDisplayed()
    }

    @Test
    fun articleDetailRecordsViewAndMakesOfflineSourcesReachable() {
        val language = AppLanguage.FRENCH
        val strings = educationStringsFor(language)
        val article = EducationCatalog.article("diabetes-hypoglycemia")!!
        var viewedId: String? = null
        setContent(language) {
            EducationArticleScreen(
                language = language,
                article = article,
                isFavorite = false,
                onToggleFavorite = {},
                onViewed = { viewedId = it },
                onBack = {},
            )
        }

        composeRule.waitForIdle()
        assertEquals(article.id, viewedId)
        composeRule.onNodeWithText(strings.articleSafety).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction())
            .performScrollToNode(hasText(strings.sourcesTitle))
        composeRule.onNodeWithText(strings.sourcesTitle).assertIsDisplayed()
        composeRule.onNode(hasScrollToIndexAction())
            .performScrollToNode(hasText(strings.openSource))
        composeRule.onNodeWithText(strings.openSource).assertIsDisplayed()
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
