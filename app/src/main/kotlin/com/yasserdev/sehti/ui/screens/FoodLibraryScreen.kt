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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yasserdev.sehti.data.content.MoroccanFoodCatalog
import com.yasserdev.sehti.data.content.foodGuidanceFor
import com.yasserdev.sehti.domain.food.recentFoods
import com.yasserdev.sehti.domain.food.searchFoods
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.FoodCategory
import com.yasserdev.sehti.domain.model.FoodGuidanceLevel
import com.yasserdev.sehti.domain.model.MoroccanFood
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.foodStringsFor

internal const val FOOD_LIBRARY_LIST_TEST_TAG = "food_library_list"

@Composable
fun FoodLibraryScreen(
    language: AppLanguage,
    favoriteIds: Set<String>,
    recentIds: List<String>,
    initialFavoritesOnly: Boolean = false,
    foods: List<MoroccanFood> = MoroccanFoodCatalog.foods,
    onToggleFavorite: (String) -> Unit,
    onOpenFood: (String) -> Unit,
    onBack: () -> Unit,
) {
    val appStrings = LocalAppStrings.current
    val strings = foodStringsFor(language)
    var query by rememberSaveable { mutableStateOf("") }
    var categoryName by rememberSaveable { mutableStateOf<String?>(null) }
    var levelName by rememberSaveable { mutableStateOf<String?>(null) }
    var favoritesOnly by rememberSaveable { mutableStateOf(initialFavoritesOnly) }
    val category = categoryName?.let(FoodCategory::valueOf)
    val level = levelName?.let(FoodGuidanceLevel::valueOf)
    val results = remember(query, language, category, level, favoriteIds, favoritesOnly, foods) {
        searchFoods(
            foods = foods,
            query = query,
            displayLanguage = language,
            category = category,
            guidanceLevel = level,
            favoriteIds = favoriteIds,
            favoritesOnly = favoritesOnly,
        )
    }
    val recent = remember(recentIds, foods) { recentFoods(foods, recentIds) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.libraryTitle, fontWeight = FontWeight.Bold) },
                navigationIcon = { TextButton(onClick = onBack) { Text(appStrings.back) } },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag(FOOD_LIBRARY_LIST_TEST_TAG)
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
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(strings.librarySummary, style = MaterialTheme.typography.bodyLarge)
                        Text(strings.clinicalReviewPending, fontWeight = FontWeight.SemiBold)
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
                            selected = category == null,
                            onClick = { categoryName = null },
                            label = { Text(strings.allCategories) },
                        )
                    }
                    items(FoodCategory.entries) { item ->
                        FilterChip(
                            selected = category == item,
                            onClick = { categoryName = item.name },
                            label = { Text(strings.categoryLabel(item)) },
                        )
                    }
                }
            }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = level == null,
                            onClick = { levelName = null },
                            label = { Text(strings.allLevels) },
                        )
                    }
                    items(FoodGuidanceLevel.entries) { item ->
                        FilterChip(
                            selected = level == item,
                            onClick = { levelName = item.name },
                            label = { Text(strings.levelLabel(item)) },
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
            if (query.isBlank() && category == null && level == null && !favoritesOnly && recent.isNotEmpty()) {
                item { SectionTitle(strings.recentTitle) }
                items(recent.take(3), key = { "recent-${it.id}" }) { food ->
                    FoodResultCard(food, language, food.id in favoriteIds, onToggleFavorite, onOpenFood)
                }
                item { HorizontalDivider() }
            }
            item { SectionTitle(strings.foodsTitle) }
            if (results.isEmpty()) {
                item { Card { Text(strings.noResults, Modifier.padding(18.dp)) } }
            } else {
                items(results, key = MoroccanFood::id) { food ->
                    FoodResultCard(food, language, food.id in favoriteIds, onToggleFavorite, onOpenFood)
                }
            }
        }
    }
}

@Composable
internal fun FoodResultCard(
    food: MoroccanFood,
    language: AppLanguage,
    isFavorite: Boolean,
    onToggleFavorite: (String) -> Unit,
    onOpenFood: (String) -> Unit,
) {
    val strings = foodStringsFor(language)
    val localized = food.localized(language)
    Card(
        modifier = Modifier.fillMaxWidth().clickable(role = Role.Button) { onOpenFood(food.id) },
        shape = RoundedCornerShape(18.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(localized.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(strings.categoryLabel(food.category), color = MaterialTheme.colorScheme.primary)
            Text(localized.description)
            GuidanceLevelBlock(food.guidanceLevel, language)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(strings.sourceVerified, style = MaterialTheme.typography.labelMedium)
                TextButton(onClick = { onToggleFavorite(food.id) }) {
                    Text(if (isFavorite) strings.removeFavorite else strings.addFavorite)
                }
            }
        }
    }
}

@Composable
fun FoodDetailScreen(
    language: AppLanguage,
    food: MoroccanFood,
    isFavorite: Boolean,
    onToggleFavorite: (String) -> Unit,
    onViewed: (String) -> Unit,
    onBack: () -> Unit,
) {
    val appStrings = LocalAppStrings.current
    val strings = foodStringsFor(language)
    val localized = food.localized(language)
    val guidance = foodGuidanceFor(food.guidanceProfile, language)
    val uriHandler = LocalUriHandler.current
    val sources = food.sourceIds.mapNotNull(MoroccanFoodCatalog.sources::get)
    LaunchedEffect(food.id) { onViewed(food.id) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(localized.name, fontWeight = FontWeight.Bold) },
                navigationIcon = { TextButton(onClick = onBack) { Text(appStrings.back) } },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                    Text(strings.foodSafety, Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onErrorContainer)
                }
            }
            item {
                Text(localized.description, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(10.dp))
                GuidanceLevelBlock(food.guidanceLevel, language)
            }
            item {
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(strings.sourceVerified, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text(strings.clinicalReviewPending)
                        TextButton(onClick = { onToggleFavorite(food.id) }) {
                            Text(if (isFavorite) strings.removeFavorite else strings.addFavorite)
                        }
                    }
                }
            }
            item { GuidanceSection(strings.diabetes, guidance.diabetes) }
            item { GuidanceSection(strings.gout, guidance.gout) }
            item { GuidanceSection(strings.combined, guidance.combined) }
            item { GuidanceSection(strings.portion, guidance.portion) }
            item { GuidanceSection(strings.preparation, guidance.preparation) }
            item { GuidanceSection(strings.precautions, guidance.precautions) }
            item {
                HorizontalDivider()
                Spacer(Modifier.height(8.dp))
                Text(strings.offlineNotice, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            item { SectionTitle(strings.sourcesTitle) }
            items(sources, key = { it.id }) { source ->
                Card {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(source.title, fontWeight = FontWeight.Bold)
                        Text(source.publisher)
                        source.publishedOrUpdated?.let { Text("${strings.sourceDate}: $it") }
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

@Composable
private fun GuidanceLevelBlock(level: FoodGuidanceLevel, language: AppLanguage) {
    val strings = foodStringsFor(language)
    val color = when (level) {
        FoodGuidanceLevel.GREEN -> Color(0xFF146C43)
        FoodGuidanceLevel.ORANGE -> Color(0xFF9A5A00)
        FoodGuidanceLevel.RED -> MaterialTheme.colorScheme.error
    }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(strings.levelLabel(level), fontWeight = FontWeight.Bold, color = color)
        Text(strings.levelExplanation(level), style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun GuidanceSection(title: String, body: String) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(body, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
}
