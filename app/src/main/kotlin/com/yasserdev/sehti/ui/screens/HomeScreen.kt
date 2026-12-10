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
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.EducationTopic
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.educationStringsFor
import com.yasserdev.sehti.localization.foodStringsFor
import com.yasserdev.sehti.localization.mealPlanningStringsFor

private data class DashboardItem(
    val marker: String,
    val title: String,
    val summary: String,
    val color: Color,
    val onClick: (() -> Unit)? = null,
)

@Composable
fun HomeScreen(
    language: AppLanguage,
    onOpenSettings: () -> Unit,
    onOpenEducation: (EducationTopic) -> Unit,
    onOpenSavedArticles: () -> Unit,
    onOpenFoods: () -> Unit,
    onOpenSavedFoods: () -> Unit,
    onOpenMealPlanning: () -> Unit,
    onOpenGlobalSearch: () -> Unit,
    onOpenGlucoseJournal: () -> Unit,
    onOpenGoutJournal: () -> Unit,
    onOpenReminders: () -> Unit,
    onOpenWater: () -> Unit,
    onOpenChecklist: () -> Unit,
    onOpenEmergency: () -> Unit,
) {
    val strings = LocalAppStrings.current
    val educationStrings = educationStringsFor(language)
    val foodStrings = foodStringsFor(language)
    val mealStrings = mealPlanningStringsFor(language)
    val cards = listOf(
        DashboardItem(
            "س",
            strings.diabetes,
            strings.diabetesSummary,
            Color(0xFF0B7285),
        ) { onOpenEducation(EducationTopic.DIABETES) },
        DashboardItem(
            "ن",
            strings.gout,
            strings.goutSummary,
            Color(0xFF7B61A8),
        ) { onOpenEducation(EducationTopic.GOUT) },
        DashboardItem(
            "غ",
            strings.nutrition,
            strings.nutritionSummary,
            Color(0xFF087F5B),
        ) { onOpenEducation(EducationTopic.COMBINED) },
        DashboardItem(
            "★",
            strings.saved,
            educationStrings.savedSummary,
            Color(0xFF9C6B00),
            onOpenSavedArticles,
        ),
        DashboardItem(
            "ط",
            foodStrings.libraryTitle,
            foodStrings.librarySummary,
            Color(0xFF2B8A3E),
            onOpenFoods,
        ),
        DashboardItem(
            "★ط",
            foodStrings.savedFoodTitle,
            foodStrings.savedFoodSummary,
            Color(0xFF5C7C2F),
            onOpenSavedFoods,
        ),
        DashboardItem(
            "و+",
            mealStrings.title,
            mealStrings.homeSummary,
            Color(0xFF2F9E44),
            onOpenMealPlanning,
        ),
        DashboardItem(
            "⌕",
            foodStrings.globalSearchTitle,
            foodStrings.globalSearchSummary,
            Color(0xFF1971C2),
            onOpenGlobalSearch,
        ),
        DashboardItem(
            "م",
            strings.tracking,
            strings.trackingSummary,
            Color(0xFFC56A15),
            onOpenGlucoseJournal,
        ),
        DashboardItem(
            "ن+",
            strings.goutJournal,
            strings.goutJournalSubtitle,
            Color(0xFF7048A8),
            onOpenGoutJournal,
        ),
        DashboardItem(
            "د",
            strings.medications,
            strings.medicationsSummary,
            Color(0xFF4263EB),
            onOpenReminders,
        ),
        DashboardItem(
            "و",
            strings.water,
            strings.waterSummary,
            Color(0xFF0B7285),
            onOpenWater,
        ),
        DashboardItem(
            "✓",
            strings.checklist,
            strings.checklistSummary,
            Color(0xFF5F3DC4),
            onOpenChecklist,
        ),
        DashboardItem(
            "!",
            strings.emergency,
            strings.emergencySummary,
            Color(0xFFB3261E),
            onOpenEmergency,
        ),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(strings.appName, fontWeight = FontWeight.Bold)
                        Text(
                            strings.offlinePrivate,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                },
                actions = {
                    FilledTonalButton(
                        onClick = onOpenSettings,
                        contentPadding = PaddingValues(horizontal = 14.dp),
                    ) {
                        Text(strings.settings)
                    }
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
                Text(
                    text = strings.welcome,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(Modifier.height(12.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                    ),
                    shape = RoundedCornerShape(24.dp),
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            text = strings.dailyAdvice,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(strings.dailyAdviceBody, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
            items(cards) { item ->
                DashboardCard(item)
            }
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                    ),
                ) {
                    Text(
                        text = strings.contentPendingReview,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                    )
                }
            }
        }
    }
}

@Composable
private fun DashboardCard(item: DashboardItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (item.onClick != null) {
                    Modifier.clickable(role = Role.Button, onClick = item.onClick)
                } else {
                    Modifier
                },
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = item.color),
                shape = RoundedCornerShape(16.dp),
            ) {
                Text(
                    text = item.marker,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                )
            }
            Column(Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = item.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
