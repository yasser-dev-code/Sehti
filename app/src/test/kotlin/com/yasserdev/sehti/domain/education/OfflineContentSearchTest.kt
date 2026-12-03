package com.yasserdev.sehti.domain.education

import com.yasserdev.sehti.data.content.EducationCatalog
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.EducationTopic
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OfflineContentSearchTest {
    @Test
    fun normalizationFoldsArabicVariantsDiacriticsTatweelAndFrenchAccents() {
        assertEquals("السكري", normalizeSearchText("ٱلسُّــكَرِي"))
        assertEquals("hypoglycemie", normalizeSearchText("Hypoglycémie"))
        assertEquals("كليه", normalizeSearchText("كِلْيَة"))
    }

    @Test
    fun searchMatchesAnyBundledLanguageButReturnsSelectedLocalizationOrder() {
        val byArabicWhileFrench = searchArticles(
            articles = EducationCatalog.articles,
            query = "هبوط السكر",
            displayLanguage = AppLanguage.FRENCH,
        )
        val byFrenchWhileArabic = searchArticles(
            articles = EducationCatalog.articles,
            query = "hypoglycemie",
            displayLanguage = AppLanguage.ARABIC,
        )

        assertEquals("diabetes-hypoglycemia", byArabicWhileFrench.first().id)
        assertEquals("diabetes-hypoglycemia", byFrenchWhileArabic.first().id)
        assertEquals(
            "gout-kidney-stones-joints-and-myths",
            searchArticles(
                EducationCatalog.articles,
                "حصى الكلى",
                AppLanguage.FRENCH,
            ).first().id,
        )
        assertEquals(
            "diabetes-gout-physical-activity",
            searchArticles(
                EducationCatalog.articles,
                "activité",
                AppLanguage.ARABIC,
            ).first().id,
        )
        assertEquals(
            "diabetes-daily-care-sleep-and-stress",
            searchArticles(
                EducationCatalog.articles,
                "sommeil",
                AppLanguage.ARABIC,
            ).first().id,
        )
        assertEquals(
            "diabetes-gout-ramadan-fasting",
            searchArticles(
                EducationCatalog.articles,
                "رمضان",
                AppLanguage.FRENCH,
            ).first().id,
        )
    }

    @Test
    fun topicAndFavoritesFiltersComposeWithoutNetworkOrDatabase() {
        val favorites = setOf("gout-overview", "diabetes-overview")
        val results = searchArticles(
            articles = EducationCatalog.articles,
            query = "",
            displayLanguage = AppLanguage.FRENCH,
            topic = EducationTopic.GOUT,
            favoriteIds = favorites,
            favoritesOnly = true,
        )

        assertEquals(listOf("gout-overview"), results.map { it.id })
    }

    @Test
    fun recentArticlesPreserveOrderIgnoreUnknownIdsAndDoNotDuplicateCatalogEntries() {
        val results = recentArticles(
            articles = EducationCatalog.articles,
            recentIds = listOf("gout-overview", "unknown", "diabetes-overview"),
        )

        assertEquals(listOf("gout-overview", "diabetes-overview"), results.map { it.id })
        assertTrue(results.distinctBy { it.id }.size == results.size)
    }
}
