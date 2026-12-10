package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import com.yasserdev.sehti.domain.model.MealMoment
import java.io.File
import java.net.URI
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MealPlanningCatalogTest {
    @Test
    fun catalogHasEightCompleteTrilingualIdeasAndBalancedMoments() {
        val ideas = MealPlanningCatalog.ideas

        assertEquals(8, ideas.size)
        assertEquals(ideas.size, ideas.map { it.id }.distinct().size)
        MealMoment.entries.forEach { moment ->
            assertEquals(2, ideas.count { it.moment == moment })
        }
        assertTrue(ideas.count { it.affordable } >= 4)
        ideas.forEach { idea ->
            assertEquals(ContentReviewStatus.SOURCE_VERIFIED, idea.reviewStatus)
            assertEquals(AppLanguage.entries.toSet(), idea.translations.keys)
            assertTrue(idea.foodIds.isNotEmpty())
            assertTrue(idea.articleIds.isNotEmpty())
            assertTrue(idea.sourceIds.isNotEmpty())
            assertEquals(idea.foodIds.size, idea.foodIds.distinct().size)
            assertEquals(idea.sourceIds.size, idea.sourceIds.distinct().size)
            idea.translations.values.forEach { localized ->
                assertTrue(localized.title.isNotBlank())
                assertTrue(localized.components.length >= 40)
                assertTrue(localized.adaptation.length >= 40)
                assertTrue(localized.caution.length >= 40)
            }
        }
    }

    @Test
    fun allFoodArticleAndSourceLinksResolveInsideOfflineCatalogs() {
        MealPlanningCatalog.ideas.forEach { idea ->
            idea.foodIds.forEach { foodId ->
                assertNotNull("Missing food $foodId", MoroccanFoodCatalog.food(foodId))
            }
            idea.articleIds.forEach { articleId ->
                assertNotNull("Missing article $articleId", EducationCatalog.article(articleId))
            }
            idea.sourceIds.forEach { sourceId ->
                assertNotNull("Missing source $sourceId", MealPlanningCatalog.sources[sourceId])
            }
        }
        assertNotNull(EducationCatalog.article("diabetes-gout-ramadan-fasting"))
        assertEquals(MealPlanningCatalog.sourceIds.toSet(), MealPlanningCatalog.sources.keys)
        val approvedHosts = setOf(
            "www.hcp.ma",
            "www.who.int",
            "www.niddk.nih.gov",
            "www.nice.org.uk",
            "idf.org",
            "media.idf.org",
        )
        MealPlanningCatalog.sources.values.forEach { source ->
            val uri = URI(source.url)
            assertEquals("https", uri.scheme)
            assertTrue("Unexpected meal-planning source ${uri.host}", uri.host in approvedHosts)
        }
    }

    @Test
    fun sampleWeekHasSevenValidDaysWithoutPrescriptiveNumbers() {
        val week = MealPlanningCatalog.sampleWeek
        val ideaIds = MealPlanningCatalog.ideas.map { it.id }.toSet()

        assertEquals(7, week.size)
        assertEquals(week.size, week.map { it.id }.distinct().size)
        week.forEach { day ->
            assertEquals(AppLanguage.entries.toSet(), day.translations.keys)
            assertTrue(day.mealIds().all { it in ideaIds })
            assertEquals(4, day.mealIds().size)
            day.translations.values.forEach { localized ->
                assertTrue(localized.label.isNotBlank())
                assertTrue(localized.note.length >= 30)
            }
        }
        val allText = MealPlanningCatalog.ideas.flatMap { idea ->
            idea.translations.values.flatMap {
                listOf(it.title, it.components, it.adaptation, it.caution)
            }
        }.joinToString(" ")
        assertFalse("Meal examples must stay qualitative", Regex("\\d").containsMatchIn(allText))
        assertFalse(Regex("(?i)\\b(kcal|calories?|grams?|grammes?|mg|ml)\\b").containsMatchIn(allText))
    }

    @Test
    fun medicalInventoryRecordsEveryIdeaWithExactLinksAndReviewState() {
        val inventory = findProjectFile("docs/medical-content-inventory.json")
        assertNotNull("Medical inventory must be present", inventory)
        val raw = inventory!!.readText()

        MealPlanningCatalog.ideas.forEach { idea ->
            val marker = "\"id\": \"${idea.id}\""
            val start = raw.indexOf(marker)
            assertTrue("Inventory is missing ${idea.id}", start >= 0)
            val nextObject = raw.indexOf("\n    {", start + marker.length)
            val arrayEnd = raw.indexOf("\n  ]", start + marker.length)
            val end = listOf(nextObject, arrayEnd).filter { it >= 0 }.minOrNull() ?: raw.length
            val block = raw.substring(start, end)
            assertTrue(block.contains("\"status\": \"source_verified\""))
            assertEquals(idea.sourceIds.toSet(), arrayValues(block, "sourceIds"))
            assertEquals(idea.foodIds.toSet(), arrayValues(block, "foodIds"))
            assertEquals(idea.articleIds.toSet(), arrayValues(block, "articleIds"))
            assertEquals(3, Regex("translation_review_pending").findAll(block).count())
        }
    }

    private fun arrayValues(block: String, field: String): Set<String> {
        val values = Regex("\"$field\"\\s*:\\s*\\[([^]]*)]")
            .find(block)?.groupValues?.get(1)
        assertNotNull("Inventory field $field is missing", values)
        return Regex("\"([^\"]+)\"").findAll(values!!).map { it.groupValues[1] }.toSet()
    }

    private fun findProjectFile(relativePath: String): File? =
        generateSequence(File(requireNotNull(System.getProperty("user.dir")))) { it.parentFile }
            .map { File(it, relativePath) }
            .firstOrNull(File::isFile)
}
