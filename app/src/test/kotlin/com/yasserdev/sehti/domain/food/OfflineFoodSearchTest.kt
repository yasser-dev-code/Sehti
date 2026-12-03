package com.yasserdev.sehti.domain.food

import com.yasserdev.sehti.data.content.MoroccanFoodCatalog
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.FoodCategory
import com.yasserdev.sehti.domain.model.FoodGuidanceLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OfflineFoodSearchTest {
    @Test
    fun searchMatchesNamesAndAliasesAcrossAllLanguages() {
        val foods = MoroccanFoodCatalog.foods

        assertEquals("amlou", searchFoods(foods, "أملو", AppLanguage.FRENCH).first().id)
        assertEquals("sweet-mint-tea", searchFoods(foods, "atay", AppLanguage.ARABIC).first().id)
        assertEquals("zaalouk", searchFoods(foods, "aubergine", AppLanguage.DARIJA).first().id)
        assertEquals("fruit-juice", searchFoods(foods, "عصير الليمون", AppLanguage.FRENCH).first().id)
        assertEquals("carrots", searchFoods(foods, "خيزو", AppLanguage.FRENCH).first().id)
        assertEquals("fresh-figs", searchFoods(foods, "karmous", AppLanguage.ARABIC).first().id)
        assertEquals(
            "unsweetened-mint-tea",
            searchFoods(foods, "atay sans sucre", AppLanguage.DARIJA).first().id,
        )
        assertEquals("sweet-potatoes", searchFoods(foods, "batata hlouwa", AppLanguage.ARABIC).first().id)
        assertEquals("shrimp", searchFoods(foods, "القمرون", AppLanguage.FRENCH).first().id)
        assertEquals("pomegranate", searchFoods(foods, "rommane", AppLanguage.DARIJA).first().id)
        assertEquals("sesame-seeds", searchFoods(foods, "zenjlane", AppLanguage.FRENCH).first().id)
        assertEquals("preserved-lemon", searchFoods(foods, "hamd mssayer", AppLanguage.ARABIC).first().id)
        assertEquals("okra", searchFoods(foods, "gnaouia", AppLanguage.DARIJA).first().id)
        assertEquals("couscous-tfaya", searchFoods(foods, "tfaya", AppLanguage.ARABIC).first().id)
        assertEquals("zammita-sellou", searchFoods(foods, "sellou", AppLanguage.FRENCH).first().id)
        assertEquals("raisins", searchFoods(foods, "zbib", AppLanguage.DARIJA).first().id)
    }

    @Test
    fun searchIsAccentInsensitiveAndSupportsCategoryLevelAndFavoritesFilters() {
        val foods = MoroccanFoodCatalog.foods

        assertEquals("eggs", searchFoods(foods, "oeufs", AppLanguage.FRENCH).first().id)
        assertTrue(
            searchFoods(
                foods,
                "",
                AppLanguage.FRENCH,
                category = FoodCategory.DRINK,
                guidanceLevel = FoodGuidanceLevel.RED,
            ).all { it.category == FoodCategory.DRINK && it.guidanceLevel == FoodGuidanceLevel.RED },
        )
        assertEquals(
            listOf("amlou"),
            searchFoods(
                foods,
                "",
                AppLanguage.FRENCH,
                favoriteIds = setOf("amlou"),
                favoritesOnly = true,
            ).map { it.id },
        )
    }

    @Test
    fun recentFoodsPreserveStoredOrderAndIgnoreUnknownIds() {
        assertEquals(
            listOf("harira", "amlou"),
            recentFoods(MoroccanFoodCatalog.foods, listOf("harira", "missing", "amlou"))
                .map { it.id },
        )
    }
}
