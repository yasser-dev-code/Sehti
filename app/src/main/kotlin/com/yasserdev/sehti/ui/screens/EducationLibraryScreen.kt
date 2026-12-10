package com.yasserdev.sehti.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yasserdev.sehti.data.content.EducationCatalog
import com.yasserdev.sehti.domain.education.recentArticles
import com.yasserdev.sehti.domain.education.searchArticles
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import com.yasserdev.sehti.domain.model.EducationTopic
import com.yasserdev.sehti.domain.model.HealthArticle
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.educationStringsFor

internal const val EDUCATION_LIBRARY_LIST_TEST_TAG = "education_library_list"

@Composable
fun EducationLibraryScreen(
    language: AppLanguage,
    favoriteIds: Set<String>,
    recentIds: List<String>,
    initialTopic: EducationTopic? = null,
    initialFavoritesOnly: Boolean = false,
    articles: List<HealthArticle> = EducationCatalog.articles,
    onToggleFavorite: (String) -> Unit,
    onOpenArticle: (String) -> Unit,
    onBack: () -> Unit,
) {
    val appStrings = LocalAppStrings.current
    val strings = educationStringsFor(language)
    var query by rememberSaveable { mutableStateOf("") }
    var selectedTopicName by rememberSaveable { mutableStateOf(initialTopic?.name) }
    var favoritesOnly by rememberSaveable { mutableStateOf(initialFavoritesOnly) }
    val selectedTopic = selectedTopicName?.let(EducationTopic::valueOf)
    val results = remember(query, language, selectedTopic, favoriteIds, favoritesOnly, articles) {
        searchArticles(
            articles = articles,
            query = query,
            displayLanguage = language,
            topic = selectedTopic,
            favoriteIds = favoriteIds,
            favoritesOnly = favoritesOnly,
        )
    }
    val recent = remember(recentIds, articles) { recentArticles(articles, recentIds) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.libraryTitle, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text(appStrings.back) }
                },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag(EDUCATION_LIBRARY_LIST_TEST_TAG)
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                    ),
                    shape = RoundedCornerShape(20.dp),
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text(strings.librarySummary, style = MaterialTheme.typography.bodyLarge)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            strings.clinicalReviewPending,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(strings.searchLabel) },
                    singleLine = true,
                )
            }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedTopic == null,
                            onClick = { selectedTopicName = null },
                            label = { Text(strings.allTopics) },
                        )
                    }
                    items(EducationTopic.entries) { topic ->
                        FilterChip(
                            selected = selectedTopic == topic,
                            onClick = { selectedTopicName = topic.name },
                            label = { Text(strings.topicLabel(topic)) },
                        )
                    }
                    item {
                        FilterChip(
                            selected = favoritesOnly,
                            onClick = { favoritesOnly = !favoritesOnly },
                            label = { Text(strings.favoritesOnly) },
                        )
                    }
                }
            }
            if (query.isBlank() && selectedTopic == null && !favoritesOnly && recent.isNotEmpty()) {
                item {
                    Text(
                        strings.recentTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                    )
                }
                items(recent.take(3), key = { "recent-${it.id}" }) { article ->
                    ArticleCard(
                        article = article,
                        language = language,
                        isFavorite = article.id in favoriteIds,
                        onToggleFavorite = onToggleFavorite,
                        onOpenArticle = onOpenArticle,
                    )
                }
                item { HorizontalDivider() }
            }
            item {
                Text(
                    strings.articlesTitle,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                )
            }
            if (results.isEmpty()) {
                item {
                    Card {
                        Text(
                            strings.noResults,
                            modifier = Modifier.padding(18.dp),
                            style = MaterialTheme.typography.bodyLarge,
                        )
                    }
                }
            } else {
                items(results, key = HealthArticle::id) { article ->
                    ArticleCard(
                        article = article,
                        language = language,
                        isFavorite = article.id in favoriteIds,
                        onToggleFavorite = onToggleFavorite,
                        onOpenArticle = onOpenArticle,
                    )
                }
            }
        }
    }
}

@Composable
private fun ArticleCard(
    article: HealthArticle,
    language: AppLanguage,
    isFavorite: Boolean,
    onToggleFavorite: (String) -> Unit,
    onOpenArticle: (String) -> Unit,
) {
    val strings = educationStringsFor(language)
    val localized = article.localized(language)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(role = Role.Button) { onOpenArticle(article.id) },
        shape = RoundedCornerShape(18.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                localized.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Text(
                strings.topicLabel(article.topic),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(localized.summary, style = MaterialTheme.typography.bodyMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    strings.sourceVerified,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                TextButton(onClick = { onToggleFavorite(article.id) }) {
                    Text(if (isFavorite) strings.removeFavorite else strings.addFavorite)
                }
            }
        }
    }
}

@Composable
fun EducationArticleScreen(
    language: AppLanguage,
    article: HealthArticle,
    isFavorite: Boolean,
    onToggleFavorite: (String) -> Unit,
    onViewed: (String) -> Unit,
    onBack: () -> Unit,
) {
    val appStrings = LocalAppStrings.current
    val strings = educationStringsFor(language)
    val localized = article.localized(language)
    val uriHandler = LocalUriHandler.current
    val sources = article.sourceIds.mapNotNull(EducationCatalog.sources::get)

    LaunchedEffect(article.id) { onViewed(article.id) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(localized.title, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text(appStrings.back) }
                },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                    ),
                ) {
                    Text(
                        strings.articleSafety,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                    )
                }
            }
            item {
                Text(
                    localized.summary,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                )
            }
            item {
                Card {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            if (article.reviewStatus == ContentReviewStatus.CLINICALLY_REVIEWED) {
                                strings.sourceVerified
                            } else {
                                strings.sourceVerified
                            },
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text(strings.clinicalReviewPending)
                        TextButton(onClick = { onToggleFavorite(article.id) }) {
                            Text(if (isFavorite) strings.removeFavorite else strings.addFavorite)
                        }
                    }
                }
            }
            items(localized.sections) { section ->
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        section.heading,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(section.body, style = MaterialTheme.typography.bodyLarge)
                }
            }
            item {
                HorizontalDivider()
                Spacer(Modifier.height(4.dp))
                Text(
                    strings.offlineNotice,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            item {
                Text(
                    strings.sourcesTitle,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                )
            }
            items(sources, key = { it.id }) { source ->
                Card {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(source.title, fontWeight = FontWeight.Bold)
                        Text(source.publisher, style = MaterialTheme.typography.bodyMedium)
                        source.publishedOrUpdated?.let {
                            Text("${strings.sourceDate}: $it")
                        }
                        Text("${strings.verifiedDate}: ${source.verifiedOn}")
                        FilledTonalButton(onClick = { uriHandler.openUri(source.url) }) {
                            Text(strings.openSource)
                        }
                    }
                }
            }
        }
    }
}
