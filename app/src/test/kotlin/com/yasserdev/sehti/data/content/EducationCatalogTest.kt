package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EducationCatalogTest {
    @Test
    fun everyBundledArticleHasThreeCompleteTranslationsAndResolvableSources() {
        val articles = EducationCatalog.articles

        assertEquals(6, articles.size)
        assertEquals(articles.size, articles.map { it.id }.distinct().size)
        articles.forEach { article ->
            assertEquals(ContentReviewStatus.SOURCE_VERIFIED, article.reviewStatus)
            assertEquals(AppLanguage.entries.toSet(), article.translations.keys)
            assertTrue(article.sourceIds.isNotEmpty())
            article.sourceIds.forEach { sourceId ->
                val source = EducationCatalog.sources[sourceId]
                assertTrue("Missing source $sourceId", source != null)
                assertTrue(source!!.url.startsWith("https://"))
            }
            article.translations.values.forEach { localized ->
                assertTrue(localized.title.isNotBlank())
                assertTrue(localized.summary.isNotBlank())
                assertTrue(localized.keywords.isNotEmpty())
                assertTrue(localized.sections.size >= 3)
                assertTrue(localized.sections.all { it.heading.isNotBlank() && it.body.isNotBlank() })
            }
        }
    }

    @Test
    fun noBundledArticleClaimsClinicalReview() {
        assertFalse(
            EducationCatalog.articles.any {
                it.reviewStatus == ContentReviewStatus.CLINICALLY_REVIEWED
            },
        )
    }
}
