package com.yasserdev.sehti.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yasserdev.sehti.data.content.EducationCatalog
import com.yasserdev.sehti.data.content.MoroccanFoodCatalog
import com.yasserdev.sehti.domain.education.searchArticles
import com.yasserdev.sehti.domain.food.searchFoods
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.HealthArticle
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.foodStringsFor

internal const val GLOBAL_SEARCH_LIST_TEST_TAG = "global_search_list"

@Composable
fun GlobalSearchScreen(
    language: AppLanguage,
    favoriteArticleIds: Set<String>,
    favoriteFoodIds: Set<String>,
    onToggleFavoriteFood: (String) -> Unit,
    onOpenArticle: (String) -> Unit,
    onOpenFood: (String) -> Unit,
    onBack: () -> Unit,
) {
    val appStrings = LocalAppStrings.current
    val strings = foodStringsFor(language)
    var query by rememberSaveable { mutableStateOf("") }
    val articles = remember(query, language, favoriteArticleIds) {
        if (query.isBlank()) emptyList() else searchArticles(
            articles = EducationCatalog.articles,
            query = query,
            displayLanguage = language,
            favoriteIds = favoriteArticleIds,
        )
    }
    val foods = remember(query, language, favoriteFoodIds) {
        if (query.isBlank()) emptyList() else searchFoods(
            foods = MoroccanFoodCatalog.foods,
            query = query,
            displayLanguage = language,
            favoriteIds = favoriteFoodIds,
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.globalSearchTitle, fontWeight = FontWeight.Bold) },
                navigationIcon = { TextButton(onClick = onBack) { Text(appStrings.back) } },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag(GLOBAL_SEARCH_LIST_TEST_TAG)
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item { Text(strings.globalSearchSummary, style = MaterialTheme.typography.bodyLarge) }
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(strings.searchLabel) },
                    singleLine = true,
                )
            }
            when {
                query.isBlank() -> item { MessageCard(strings.searchPrompt) }
                articles.isEmpty() && foods.isEmpty() -> item { MessageCard(strings.noGlobalResults) }
                else -> {
                    if (articles.isNotEmpty()) {
                        item { ResultHeading(strings.articlesSection) }
                        items(articles, key = { "article-${it.id}" }) { article ->
                            ArticleSearchCard(article, language, onOpenArticle)
                        }
                    }
                    if (foods.isNotEmpty()) {
                        item { ResultHeading(strings.foodsSection) }
                        items(foods, key = { "food-${it.id}" }) { food ->
                            FoodResultCard(
                                food = food,
                                language = language,
                                isFavorite = food.id in favoriteFoodIds,
                                onToggleFavorite = onToggleFavoriteFood,
                                onOpenFood = onOpenFood,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ArticleSearchCard(
    article: HealthArticle,
    language: AppLanguage,
    onOpenArticle: (String) -> Unit,
) {
    val localized = article.localized(language)
    Card(
        modifier = Modifier.fillMaxWidth().clickable(role = Role.Button) { onOpenArticle(article.id) },
        shape = RoundedCornerShape(18.dp),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(localized.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(localized.summary)
        }
    }
}

@Composable
private fun MessageCard(text: String) {
    Card { Text(text, Modifier.fillMaxWidth().padding(18.dp)) }
}

@Composable
private fun ResultHeading(text: String) {
    Text(text, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
}
