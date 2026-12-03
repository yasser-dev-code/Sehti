package com.yasserdev.sehti.domain.food

import com.yasserdev.sehti.domain.education.normalizeSearchText
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.FoodCategory
import com.yasserdev.sehti.domain.model.FoodGuidanceLevel
import com.yasserdev.sehti.domain.model.MoroccanFood

private fun MoroccanFood.searchableText(): String = translations.values.joinToString(" ") {
    listOf(it.name, it.aliases.joinToString(" "), it.description).joinToString(" ")
}

fun searchFoods(
    foods: List<MoroccanFood>,
    query: String,
    displayLanguage: AppLanguage,
    category: FoodCategory? = null,
    guidanceLevel: FoodGuidanceLevel? = null,
    favoriteIds: Set<String> = emptySet(),
    favoritesOnly: Boolean = false,
): List<MoroccanFood> {
    val normalizedQuery = normalizeSearchText(query)
    val tokens = normalizedQuery.split(' ').filter(String::isNotBlank)

    return foods.asSequence()
        .filter { category == null || it.category == category }
        .filter { guidanceLevel == null || it.guidanceLevel == guidanceLevel }
        .filter { !favoritesOnly || it.id in favoriteIds }
        .mapNotNull { food ->
            val selected = food.localized(displayLanguage)
            val selectedName = normalizeSearchText(selected.name)
            val selectedAliases = selected.aliases.map(::normalizeSearchText)
            val allNames = food.translations.values.map { normalizeSearchText(it.name) }
            val allAliases = food.translations.values
                .flatMap { it.aliases }
                .map(::normalizeSearchText)
            val selectedText = normalizeSearchText(
                listOf(selected.name, selected.aliases.joinToString(" "), selected.description)
                    .joinToString(" "),
            )
            val allLanguages = normalizeSearchText(food.searchableText())
            if (tokens.any { it !in allLanguages }) return@mapNotNull null

            val score = when {
                normalizedQuery.isBlank() -> 0
                selectedName == normalizedQuery -> 500
                normalizedQuery in selectedAliases -> 475
                normalizedQuery in allNames -> 450
                normalizedQuery in allAliases -> 425
                selectedName.startsWith(normalizedQuery) -> 400
                allNames.any { it.startsWith(normalizedQuery) } -> 350
                normalizedQuery in selectedName -> 300
                allNames.any { normalizedQuery in it } -> 250
                tokens.all { it in selectedText } -> 150
                else -> 50
            } + if (food.id in favoriteIds) 5 else 0
            food to score
        }
        .sortedWith(
            compareByDescending<Pair<MoroccanFood, Int>> { it.second }
                .thenBy { it.first.localized(displayLanguage).name },
        )
        .map { it.first }
        .toList()
}

fun recentFoods(foods: List<MoroccanFood>, recentIds: List<String>): List<MoroccanFood> {
    val byId = foods.associateBy(MoroccanFood::id)
    return recentIds.mapNotNull(byId::get)
}
