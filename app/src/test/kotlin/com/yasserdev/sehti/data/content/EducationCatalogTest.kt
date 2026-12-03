package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import java.io.File
import java.net.URI
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class EducationCatalogTest {
    @Test
    fun everyBundledArticleHasThreeCompleteTranslationsAndResolvableSources() {
        val articles = EducationCatalog.articles

        assertEquals(22, articles.size)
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

    @Test
    fun sourceRegistryHasNoOrphansDuplicatesOrUnverifiedMetadata() {
        val sources = EducationCatalog.sources
        val usedSourceIds = EducationCatalog.articles.flatMap { it.sourceIds }.toSet()
        val allowedHosts = setOf(
            "www.who.int",
            "www.niddk.nih.gov",
            "www.nice.org.uk",
            "www.nhs.uk",
            "rheumatology.org",
            "www.cdc.gov",
            "www.niams.nih.gov",
            "idf.org",
            "media.idf.org",
        )

        assertEquals(19, sources.size)
        assertEquals(sources.keys, sources.values.map { it.id }.toSet())
        assertEquals("Every packaged source must support readable content", sources.keys, usedSourceIds)
        sources.values.forEach { source ->
            assertTrue(source.id.matches(Regex("[A-Z0-9-]+")))
            assertTrue(source.title.isNotBlank())
            assertTrue(source.publisher.isNotBlank())
            assertTrue(source.verifiedOn.matches(Regex("\\d{4}-\\d{2}-\\d{2}")))
            assertTrue(!LocalDate.parse(source.verifiedOn).isAfter(LocalDate.now()))
            assertTrue(
                source.publishedOrUpdated == null ||
                    source.publishedOrUpdated.matches(Regex("\\d{4}(-\\d{2}){0,2}")),
            )
            val uri = URI(source.url)
            assertEquals("https", uri.scheme)
            assertTrue("Unexpected medical-source host ${uri.host}", uri.host in allowedHosts)
        }
    }

    @Test
    fun contentHasNoDuplicateIdsTitlesOrArticleBodies() {
        val articles = EducationCatalog.articles

        assertEquals(articles.size, articles.map { it.id }.distinct().size)
        assertTrue(articles.all { it.id.matches(Regex("[a-z0-9]+(?:-[a-z0-9]+)*")) })
        articles.forEach { article ->
            assertEquals(article.sourceIds.size, article.sourceIds.distinct().size)
            article.translations.forEach { (_, localized) ->
                assertEquals(localized.keywords.size, localized.keywords.distinct().size)
                assertTrue(localized.keywords.all(String::isNotBlank))
                assertTrue(localized.sections.all { it.body.length >= 40 })
            }
            val translationFingerprints = article.translations.values.map(::fingerprint)
            assertEquals(
                "Translations for ${article.id} must not be duplicated placeholders",
                translationFingerprints.size,
                translationFingerprints.distinct().size,
            )
        }
        AppLanguage.entries.forEach { language ->
            val localized = articles.map { it.localized(language) }
            assertEquals(localized.size, localized.map { normalize(it.title) }.distinct().size)
            assertEquals(localized.size, localized.map(::fingerprint).distinct().size)
        }
    }

    @Test
    fun medicalInventoryLinksEveryBundledArticleToItsExactSources() {
        val inventory = findProjectFile("docs/medical-content-inventory.json")
        assertNotNull("Medical inventory must be present in the project", inventory)
        val raw = inventory!!.readText()

        EducationCatalog.articles.forEach { article ->
            val idMarker = "\"id\": \"${article.id}\""
            val start = raw.indexOf(idMarker)
            assertTrue("Inventory is missing ${article.id}", start >= 0)
            val nextObject = raw.indexOf("\n    {", start + idMarker.length)
            val end = if (nextObject >= 0) nextObject else raw.length
            val block = raw.substring(start, end)
            assertTrue(block.contains("\"status\": \"source_verified\""))
            val sourceList = Regex("\"sourceIds\"\\s*:\\s*\\[([^]]*)]")
                .find(block)
                ?.groupValues
                ?.get(1)
            assertNotNull("Inventory citations are missing for ${article.id}", sourceList)
            val inventorySourceIds = Regex("\"([^\"]+)\"")
                .findAll(sourceList!!)
                .map { it.groupValues[1] }
                .toSet()
            assertEquals(article.sourceIds.toSet(), inventorySourceIds)
            assertEquals(3, Regex("translation_review_pending").findAll(block).count())
        }
    }

    @Test
    fun offlineManifestDoesNotRequestInternetPermission() {
        val manifest = findProjectFile("app/src/main/AndroidManifest.xml")
        assertNotNull("Android manifest must be present in the project", manifest)
        val raw = manifest!!.readText()

        assertFalse(raw.contains("android.permission.INTERNET"))
        assertTrue(raw.contains("android:usesCleartextTraffic=\"false\""))
    }

    private fun fingerprint(article: com.yasserdev.sehti.domain.model.LocalizedArticle): String =
        normalize(
            buildString {
                append(article.title)
                append(article.summary)
                article.sections.forEach {
                    append(it.heading)
                    append(it.body)
                }
            },
        )

    private fun normalize(value: String): String =
        value.lowercase().replace(Regex("\\s+"), " ").trim()

    private fun findProjectFile(relativePath: String): File? =
        generateSequence(File(requireNotNull(System.getProperty("user.dir")))) { it.parentFile }
            .map { File(it, relativePath) }
            .firstOrNull(File::isFile)
}
