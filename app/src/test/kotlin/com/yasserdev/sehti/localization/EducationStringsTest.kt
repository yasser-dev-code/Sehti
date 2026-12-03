package com.yasserdev.sehti.localization

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.EducationTopic
import org.junit.Assert.assertTrue
import org.junit.Test

class EducationStringsTest {
    @Test
    fun everyLanguageLabelsOfflineSourcesSearchFavoritesAndClinicalReviewBoundary() {
        AppLanguage.entries.forEach { language ->
            val strings = educationStringsFor(language)
            assertTrue(strings.libraryTitle.isNotBlank())
            assertTrue(strings.searchLabel.isNotBlank())
            assertTrue(strings.favoritesOnly.isNotBlank())
            assertTrue(strings.offlineNotice.isNotBlank())
            assertTrue(strings.sourcesTitle.isNotBlank())
            assertTrue(strings.clinicalReviewPending.isNotBlank())
            EducationTopic.entries.forEach { assertTrue(strings.topicLabel(it).isNotBlank()) }
        }
    }
}
