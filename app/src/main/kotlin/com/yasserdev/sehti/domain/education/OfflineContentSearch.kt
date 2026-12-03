package com.yasserdev.sehti.domain.education

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.EducationTopic
import com.yasserdev.sehti.domain.model.HealthArticle
import java.text.Normalizer
import java.util.Locale

private val combiningMarks = Regex("\\p{M}+")
private val punctuation = Regex("[^\\p{L}\\p{N}]+")
private val whitespace = Regex("\\s+")

fun normalizeSearchText(value: String): String {
    val foldedArabic = value
        .replace('أ', 'ا')
        .replace('إ', 'ا')
        .replace('آ', 'ا')
        .replace('ٱ', 'ا')
        .replace('ى', 'ي')
        .replace('ئ', 'ي')
        .replace('ؤ', 'و')
        .replace('ة', 'ه')
        .replace("ـ", "")
    return Normalizer.normalize(foldedArabic, Normalizer.Form.NFD)
        .replace(combiningMarks, "")
        .lowercase(Locale.ROOT)
        .replace(punctuation, " ")
        .replace(whitespace, " ")
        .trim()
}

private fun HealthArticle.searchableText(): String = translations.values.joinToString(" ") { article ->
    buildString {
        append(article.title)
        append(' ')
        append(article.summary)
        append(' ')
        append(article.keywords.joinToString(" "))
        append(' ')
        append(article.sections.joinToString(" ") { "${it.heading} ${it.body}" })
    }
}

fun searchArticles(
    articles: List<HealthArticle>,
    query: String,
    displayLanguage: AppLanguage,
    topic: EducationTopic? = null,
    favoriteIds: Set<String> = emptySet(),
    favoritesOnly: Boolean = false,
): List<HealthArticle> {
    val normalizedQuery = normalizeSearchText(query)
    val tokens = normalizedQuery.split(' ').filter(String::isNotBlank)

    return articles
        .asSequence()
        .filter { topic == null || it.topic == topic }
        .filter { !favoritesOnly || it.id in favoriteIds }
        .mapNotNull { article ->
            val selected = article.localized(displayLanguage)
            val selectedTitle = normalizeSearchText(selected.title)
            val selectedKeywords = selected.keywords.map(::normalizeSearchText)
            val allTitles = article.translations.values.map { normalizeSearchText(it.title) }
            val allKeywords = article.translations.values.flatMap { localized ->
                localized.keywords.map(::normalizeSearchText)
            }
            val selectedText = normalizeSearchText(
                listOf(
                    selected.title,
                    selected.summary,
                    selected.keywords.joinToString(" "),
                    selected.sections.joinToString(" ") { "${it.heading} ${it.body}" },
                ).joinToString(" "),
            )
            val allLanguages = normalizeSearchText(article.searchableText())
            if (tokens.any { it !in allLanguages }) return@mapNotNull null

            val score = when {
                normalizedQuery.isBlank() -> 0
                selectedTitle == normalizedQuery -> 500
                allTitles.any { it == normalizedQuery } -> 475
                selectedTitle.startsWith(normalizedQuery) -> 450
                allTitles.any { it.startsWith(normalizedQuery) } -> 425
                normalizedQuery in selectedTitle -> 400
                allTitles.any { normalizedQuery in it } -> 375
                normalizedQuery in selectedKeywords -> 350
                normalizedQuery in allKeywords -> 325
                tokens.all { it in selectedText } -> 150
                else -> 50
            } + if (article.id in favoriteIds) 5 else 0
            article to score
        }
        .sortedWith(
            compareByDescending<Pair<HealthArticle, Int>> { it.second }
                .thenBy { it.first.localized(displayLanguage).title },
        )
        .map { it.first }
        .toList()
}

fun recentArticles(
    articles: List<HealthArticle>,
    recentIds: List<String>,
): List<HealthArticle> {
    val byId = articles.associateBy(HealthArticle::id)
    return recentIds.mapNotNull(byId::get)
}
