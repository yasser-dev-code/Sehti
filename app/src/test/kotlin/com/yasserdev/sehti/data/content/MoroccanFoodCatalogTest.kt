package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import com.yasserdev.sehti.domain.model.FoodCategory
import com.yasserdev.sehti.domain.model.FoodGuidanceLevel
import com.yasserdev.sehti.domain.model.FoodGuidanceProfile
import java.io.File
import java.net.URI
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MoroccanFoodCatalogTest {
    @Test
    fun catalogHasOneHundredTwentyCompleteTrilingualFoodsAndAllGuidanceFields() {
        val foods = MoroccanFoodCatalog.foods

        assertEquals(120, foods.size)
        assertEquals(foods.size, foods.map { it.id }.distinct().size)
        assertEquals(FoodCategory.entries.toSet(), foods.map { it.category }.toSet())
        assertEquals(FoodGuidanceLevel.entries.toSet(), foods.map { it.guidanceLevel }.toSet())
        assertEquals(FoodGuidanceProfile.entries.toSet(), foods.map { it.guidanceProfile }.toSet())
        foods.forEach { food ->
            assertEquals(ContentReviewStatus.SOURCE_VERIFIED, food.reviewStatus)
            assertEquals(AppLanguage.entries.toSet(), food.translations.keys)
            assertEquals(MoroccanFoodCatalog.sources.keys, food.sourceIds.toSet())
            assertEquals(food.sourceIds.size, food.sourceIds.distinct().size)
            food.translations.values.forEach { localized ->
                assertTrue(localized.name.isNotBlank())
                assertTrue(localized.description.length >= 30)
                assertTrue(localized.aliases.isNotEmpty())
                assertTrue(localized.aliases.all(String::isNotBlank))
            }
            AppLanguage.entries.forEach { language ->
                val guidance = foodGuidanceFor(food.guidanceProfile, language)
                listOf(
                    guidance.diabetes,
                    guidance.gout,
                    guidance.combined,
                    guidance.portion,
                    guidance.preparation,
                    guidance.precautions,
                ).forEach { assertTrue(it.length >= 30) }
            }
        }
        AppLanguage.entries.forEach { language ->
            val names = foods.map { it.localized(language).name.lowercase().trim() }
            assertEquals("Food names must be unique in $language", names.size, names.distinct().size)
        }
    }

    @Test
    fun catalogDoesNotClaimClinicalReviewOrInventNumericNutritionValues() {
        assertFalse(
            MoroccanFoodCatalog.foods.any {
                it.reviewStatus == ContentReviewStatus.CLINICALLY_REVIEWED
            },
        )
        val allText = MoroccanFoodCatalog.foods.flatMap { food ->
            food.translations.values.flatMap { listOf(it.name, it.description) + it.aliases } +
                AppLanguage.entries.flatMap { language ->
                    val guidance = foodGuidanceFor(food.guidanceProfile, language)
                    listOf(
                        guidance.diabetes,
                        guidance.gout,
                        guidance.combined,
                        guidance.portion,
                        guidance.preparation,
                        guidance.precautions,
                    )
                }
        }.joinToString(" ")

        assertFalse("Food content must not contain invented numeric values", Regex("\\d").containsMatchIn(allText))
        assertFalse(Regex("(?i)\\b(mg|grammes?|grams?|kcal)\\b").containsMatchIn(allText))
    }

    @Test
    fun foodSourceRegistryUsesApprovedHttpsHostsAndValidDates() {
        val allowedHosts = setOf(
            "www.hcp.ma",
            "www.who.int",
            "www.niddk.nih.gov",
            "www.nice.org.uk",
            "pmc.ncbi.nlm.nih.gov",
        )
        val sources = MoroccanFoodCatalog.sources
        assertEquals(6, sources.size)
        assertEquals(sources.keys, sources.values.map { it.id }.toSet())
        sources.values.forEach { source ->
            val uri = URI(source.url)
            assertEquals("https", uri.scheme)
            assertTrue("Unexpected food-source host ${uri.host}", uri.host in allowedHosts)
            assertTrue(source.verifiedOn.matches(Regex("\\d{4}-\\d{2}-\\d{2}")))
            assertTrue(!LocalDate.parse(source.verifiedOn).isAfter(LocalDate.now()))
        }
    }

    @Test
    fun medicalInventoryLinksEveryFoodToItsExactSources() {
        val inventory = findProjectFile("docs/medical-content-inventory.json")
        assertNotNull("Medical inventory must be present", inventory)
        val raw = inventory!!.readText()

        MoroccanFoodCatalog.foods.forEach { food ->
            val idMarker = "\"id\": \"${food.id}\""
            val start = raw.indexOf(idMarker)
            assertTrue("Inventory is missing ${food.id}", start >= 0)
            val nextObject = raw.indexOf("\n    {", start + idMarker.length)
            val arrayEnd = raw.indexOf("\n  ]", start + idMarker.length)
            val end = listOf(nextObject, arrayEnd).filter { it >= 0 }.minOrNull() ?: raw.length
            val block = raw.substring(start, end)
            assertTrue(block.contains("\"status\": \"source_verified\""))
            val sourceList = Regex("\"sourceIds\"\\s*:\\s*\\[([^]]*)]")
                .find(block)?.groupValues?.get(1)
            assertNotNull("Inventory citations are missing for ${food.id}", sourceList)
            val inventoryIds = Regex("\"([^\"]+)\"")
                .findAll(sourceList!!).map { it.groupValues[1] }.toSet()
            assertEquals(food.sourceIds.toSet(), inventoryIds)
            assertEquals(3, Regex("translation_review_pending").findAll(block).count())
        }
    }

    private fun findProjectFile(relativePath: String): File? =
        generateSequence(File(requireNotNull(System.getProperty("user.dir")))) { it.parentFile }
            .map { File(it, relativePath) }
            .firstOrNull(File::isFile)
}
