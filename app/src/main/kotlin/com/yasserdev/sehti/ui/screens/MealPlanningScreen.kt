package com.yasserdev.sehti.ui.screens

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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yasserdev.sehti.data.content.MealPlanningCatalog
import com.yasserdev.sehti.data.content.MoroccanFoodCatalog
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.MealMoment
import com.yasserdev.sehti.domain.model.MoroccanMealIdea
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.MealPlanningStrings
import com.yasserdev.sehti.localization.mealPlanningStringsFor

internal const val MEAL_PLANNING_LIST_TEST_TAG = "meal_planning_list"

@Composable
fun MealPlanningScreen(
    language: AppLanguage,
    onOpenFoodGuide: () -> Unit,
    onOpenFood: (String) -> Unit,
    onOpenArticle: (String) -> Unit,
    onBack: () -> Unit,
) {
    val appStrings = LocalAppStrings.current
    val strings = mealPlanningStringsFor(language)
    val uriHandler = LocalUriHandler.current
    var selectedMomentName by rememberSaveable { mutableStateOf<String?>(null) }
    val selectedMoment = selectedMomentName?.let(MealMoment::valueOf)
    val visibleIdeas = MealPlanningCatalog.ideas.filter { selectedMoment == null || it.moment == selectedMoment }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.title, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text(appStrings.back) }
                },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag(MEAL_PLANNING_LIST_TEST_TAG)
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                    ),
                    shape = RoundedCornerShape(20.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            strings.safetyNotice,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                        )
                        Text(
                            strings.clinicalReviewPending,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                        )
                    }
                }
            }
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                    ),
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(strings.introduction, style = MaterialTheme.typography.bodyLarge)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            FilledTonalButton(onClick = onOpenFoodGuide, modifier = Modifier.weight(1f)) {
                                Text(strings.openFoodGuide)
                            }
                            FilledTonalButton(
                                onClick = { onOpenArticle("diabetes-gout-meal-planning") },
                                modifier = Modifier.weight(1f),
                            ) {
                                Text(strings.openMealArticle)
                            }
                        }
                    }
                }
            }
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedMoment == null,
                            onClick = { selectedMomentName = null },
                            label = { Text(strings.allMeals) },
                        )
                    }
                    items(MealMoment.entries) { moment ->
                        FilterChip(
                            selected = selectedMoment == moment,
                            onClick = { selectedMomentName = moment.name },
                            label = { Text(strings.momentLabel(moment)) },
                        )
                    }
                }
            }
            items(visibleIdeas, key = MoroccanMealIdea::id) { idea ->
                MealIdeaCard(
                    idea = idea,
                    language = language,
                    strings = strings,
                    onOpenFood = onOpenFood,
                )
            }
            item { SectionHeading(strings.recipeTitle) }
            items(strings.recipeTips, key = { it.title }) { tip ->
                Card {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(tip.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(tip.body, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
            item { SectionHeading(strings.sevenDayTitle) }
            item { Text(strings.sevenDayIntro, style = MaterialTheme.typography.bodyLarge) }
            items(MealPlanningCatalog.sampleWeek, key = { it.id }) { day ->
                val localized = day.localized(language)
                Card {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(localized.label, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        day.mealIds().forEach { mealId ->
                            val idea = MealPlanningCatalog.idea(mealId)!!
                            Text("${strings.momentLabel(idea.moment)}: ${idea.localized(language).title}")
                        }
                        Text(
                            localized.note,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
            item { SectionHeading(strings.shoppingTitle) }
            items(strings.shoppingTips) { tip ->
                Card {
                    Text(
                        text = "• $tip",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            }
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    ),
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(strings.ramadanTitle, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(strings.ramadanBody, style = MaterialTheme.typography.bodyLarge)
                        FilledTonalButton(
                            onClick = { onOpenArticle("diabetes-gout-ramadan-fasting") },
                        ) {
                            Text(strings.openRamadanArticle)
                        }
                    }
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
            item { SectionHeading(strings.sourcesTitle) }
            items(MealPlanningCatalog.sources.values.toList(), key = { it.id }) { source ->
                Card {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(source.title, fontWeight = FontWeight.Bold)
                        Text(source.publisher, style = MaterialTheme.typography.bodyMedium)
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
private fun MealIdeaCard(
    idea: MoroccanMealIdea,
    language: AppLanguage,
    strings: MealPlanningStrings,
    onOpenFood: (String) -> Unit,
) {
    val localized = idea.localized(language)
    val foods = idea.foodIds.mapNotNull(MoroccanFoodCatalog::food)
    Card(shape = RoundedCornerShape(18.dp)) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(localized.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(
                strings.momentLabel(idea.moment),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
            if (idea.affordable) {
                Text(
                    strings.affordable,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.tertiary,
                )
            }
            LabeledText(strings.components, localized.components)
            LabeledText(strings.adaptation, localized.adaptation)
            LabeledText(strings.caution, localized.caution)
            Text(strings.relatedFoods, fontWeight = FontWeight.Bold)
            Text(foods.joinToString(" • ") { it.localized(language).name })
            FilledTonalButton(onClick = { onOpenFood(idea.foodIds.first()) }) {
                Text(strings.openFoodDetails)
            }
            Text(
                strings.sourceVerified,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun LabeledText(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(label, fontWeight = FontWeight.Bold)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun SectionHeading(text: String) {
    Text(text, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
}
