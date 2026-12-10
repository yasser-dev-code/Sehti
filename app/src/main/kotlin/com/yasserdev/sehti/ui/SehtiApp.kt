package com.yasserdev.sehti.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.yasserdev.sehti.data.content.EducationCatalog
import com.yasserdev.sehti.data.content.MoroccanFoodCatalog
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.EducationTopic
import com.yasserdev.sehti.localization.LocalAppStrings
import com.yasserdev.sehti.localization.stringsFor
import com.yasserdev.sehti.ui.screens.HomeScreen
import com.yasserdev.sehti.ui.screens.GlucoseJournalScreen
import com.yasserdev.sehti.ui.screens.GoutJournalScreen
import com.yasserdev.sehti.ui.screens.EmergencyScreen
import com.yasserdev.sehti.ui.screens.OnboardingScreen
import com.yasserdev.sehti.ui.screens.SettingsScreen
import com.yasserdev.sehti.ui.screens.RemindersScreen
import com.yasserdev.sehti.ui.screens.WaterTrackerScreen
import com.yasserdev.sehti.ui.screens.DailyChecklistScreen
import com.yasserdev.sehti.ui.screens.EducationArticleScreen
import com.yasserdev.sehti.ui.screens.EducationLibraryScreen
import com.yasserdev.sehti.ui.screens.FoodDetailScreen
import com.yasserdev.sehti.ui.screens.FoodLibraryScreen
import com.yasserdev.sehti.ui.screens.GlobalSearchScreen
import com.yasserdev.sehti.ui.screens.MealPlanningScreen
import com.yasserdev.sehti.ui.theme.SehtiTheme

private const val HOME = "home"
private const val SETTINGS = "settings"
private const val GLUCOSE_JOURNAL = "glucose_journal"
private const val GOUT_JOURNAL = "gout_journal"
private const val EMERGENCY = "emergency"
private const val REMINDERS = "reminders"
private const val WATER = "water"
private const val CHECKLIST = "checklist"
private const val EDUCATION = "education/{topic}/{favoritesOnly}"
private const val ARTICLE = "article/{articleId}"
private const val FOODS = "foods/{favoritesOnly}"
private const val FOOD = "food/{foodId}"
private const val GLOBAL_SEARCH = "global_search"
private const val MEAL_PLANNING = "meal_planning"

@Composable
fun SehtiApp(viewModel: SehtiViewModel) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value
    val settings = uiState.settings
    val strings = stringsFor(settings.language)
    val direction = if (settings.language == AppLanguage.FRENCH) {
        LayoutDirection.Ltr
    } else {
        LayoutDirection.Rtl
    }

    SehtiTheme(
        themeMode = settings.themeMode,
        fontScale = settings.fontScale,
    ) {
        CompositionLocalProvider(
            LocalAppStrings provides strings,
            LocalLayoutDirection provides direction,
        ) {
            if (uiState.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            } else if (!settings.acceptedDisclaimer) {
                OnboardingScreen(
                    selectedLanguage = settings.language,
                    onLanguageSelected = viewModel::setLanguage,
                    onContinue = viewModel::acceptDisclaimer,
                )
            } else {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = HOME) {
                    composable(HOME) {
                        HomeScreen(
                            language = settings.language,
                            onOpenSettings = { navController.navigate(SETTINGS) },
                            onOpenEducation = { topic ->
                                navController.navigate("education/${topic.name}/false")
                            },
                            onOpenSavedArticles = {
                                navController.navigate("education/all/true")
                            },
                            onOpenFoods = { navController.navigate("foods/false") },
                            onOpenSavedFoods = { navController.navigate("foods/true") },
                            onOpenMealPlanning = { navController.navigate(MEAL_PLANNING) },
                            onOpenGlobalSearch = { navController.navigate(GLOBAL_SEARCH) },
                            onOpenGlucoseJournal = { navController.navigate(GLUCOSE_JOURNAL) },
                            onOpenGoutJournal = { navController.navigate(GOUT_JOURNAL) },
                            onOpenReminders = { navController.navigate(REMINDERS) },
                            onOpenWater = { navController.navigate(WATER) },
                            onOpenChecklist = { navController.navigate(CHECKLIST) },
                            onOpenEmergency = { navController.navigate(EMERGENCY) },
                        )
                    }
                    composable(SETTINGS) {
                        SettingsScreen(
                            settings = settings,
                            onLanguageSelected = viewModel::setLanguage,
                            onThemeSelected = viewModel::setThemeMode,
                            onFontScaleSelected = viewModel::setFontScale,
                            onDeleteAllHealthData = viewModel::deleteAllHealthData,
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(GLUCOSE_JOURNAL) {
                        GlucoseJournalScreen(
                            entries = viewModel.bloodGlucoseEntries.collectAsStateWithLifecycle().value,
                            language = settings.language,
                            targetRange = settings.glucoseTargetRange,
                            onAdd = viewModel::addBloodGlucoseEntry,
                            onUpdate = viewModel::updateBloodGlucoseEntry,
                            onDelete = viewModel::deleteBloodGlucoseEntry,
                            onTargetRangeChange = viewModel::setGlucoseTargetRange,
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(GOUT_JOURNAL) {
                        GoutJournalScreen(
                            flares = viewModel.goutFlares.collectAsStateWithLifecycle().value,
                            uricAcidReadings = viewModel.uricAcidReadings
                                .collectAsStateWithLifecycle().value,
                            language = settings.language,
                            onAddFlare = viewModel::addGoutFlare,
                            onUpdateFlare = viewModel::updateGoutFlare,
                            onDeleteFlare = viewModel::deleteGoutFlare,
                            onAddUricAcid = viewModel::addUricAcidEntry,
                            onUpdateUricAcid = viewModel::updateUricAcidEntry,
                            onDeleteUricAcid = viewModel::deleteUricAcidEntry,
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(EMERGENCY) {
                        EmergencyScreen(onBack = { navController.popBackStack() })
                    }
                    composable(REMINDERS) {
                        RemindersScreen(
                            language = settings.language,
                            medicationReminders = viewModel.medicationReminders
                                .collectAsStateWithLifecycle().value,
                            medicationHistory = viewModel.medicationHistory
                                .collectAsStateWithLifecycle().value,
                            careEvents = viewModel.careEvents.collectAsStateWithLifecycle().value,
                            onAddMedication = viewModel::addMedicationReminder,
                            onUpdateMedication = viewModel::updateMedicationReminder,
                            onDeleteMedication = viewModel::deleteMedicationReminder,
                            onMarkMedicationTaken = viewModel::markMedicationTaken,
                            onAddCareEvent = viewModel::addCareEvent,
                            onUpdateCareEvent = viewModel::updateCareEvent,
                            onDeleteCareEvent = viewModel::deleteCareEvent,
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(WATER) {
                        WaterTrackerScreen(
                            language = settings.language,
                            intakes = viewModel.waterIntakes.collectAsStateWithLifecycle().value,
                            glassPresets = viewModel.waterGlassPresets
                                .collectAsStateWithLifecycle().value,
                            reminders = viewModel.waterReminders.collectAsStateWithLifecycle().value,
                            goalMl = settings.waterGoalMl,
                            onSetGoal = viewModel::setWaterGoal,
                            onAddIntake = viewModel::addWaterIntake,
                            onUpdateIntake = viewModel::updateWaterIntake,
                            onDeleteIntake = viewModel::deleteWaterIntake,
                            onAddGlass = viewModel::addWaterGlass,
                            onUpdateGlass = viewModel::updateWaterGlass,
                            onDeleteGlass = viewModel::deleteWaterGlass,
                            onAddReminder = viewModel::addWaterReminder,
                            onUpdateReminder = viewModel::updateWaterReminder,
                            onDeleteReminder = viewModel::deleteWaterReminder,
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(CHECKLIST) {
                        DailyChecklistScreen(
                            language = settings.language,
                            tasks = viewModel.checklistTasks.collectAsStateWithLifecycle().value,
                            completions = viewModel.checklistCompletions
                                .collectAsStateWithLifecycle().value,
                            onAddTask = viewModel::addChecklistTask,
                            onUpdateTask = viewModel::updateChecklistTask,
                            onDeleteTask = viewModel::deleteChecklistTask,
                            onSetCompleted = viewModel::setChecklistTaskCompleted,
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(
                        route = EDUCATION,
                        arguments = listOf(
                            navArgument("topic") { type = NavType.StringType },
                            navArgument("favoritesOnly") { type = NavType.BoolType },
                        ),
                    ) { backStackEntry ->
                        val topic = backStackEntry.arguments
                            ?.getString("topic")
                            ?.takeUnless { it == "all" }
                            ?.let(EducationTopic::valueOf)
                        val favoritesOnly = backStackEntry.arguments
                            ?.getBoolean("favoritesOnly")
                            ?: false
                        EducationLibraryScreen(
                            language = settings.language,
                            favoriteIds = settings.favoriteArticleIds,
                            recentIds = settings.recentArticleIds,
                            initialTopic = topic,
                            initialFavoritesOnly = favoritesOnly,
                            onToggleFavorite = viewModel::toggleFavoriteArticle,
                            onOpenArticle = { articleId ->
                                navController.navigate("article/$articleId")
                            },
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(
                        route = ARTICLE,
                        arguments = listOf(
                            navArgument("articleId") { type = NavType.StringType },
                        ),
                    ) { backStackEntry ->
                        val articleId = backStackEntry.arguments?.getString("articleId")
                        val article = articleId?.let(EducationCatalog::article)
                        if (article != null) {
                            EducationArticleScreen(
                                language = settings.language,
                                article = article,
                                isFavorite = article.id in settings.favoriteArticleIds,
                                onToggleFavorite = viewModel::toggleFavoriteArticle,
                                onViewed = viewModel::recordArticleViewed,
                                onBack = { navController.popBackStack() },
                            )
                        }
                    }
                    composable(
                        route = FOODS,
                        arguments = listOf(
                            navArgument("favoritesOnly") { type = NavType.BoolType },
                        ),
                    ) { backStackEntry ->
                        val favoritesOnly = backStackEntry.arguments
                            ?.getBoolean("favoritesOnly")
                            ?: false
                        FoodLibraryScreen(
                            language = settings.language,
                            favoriteIds = settings.favoriteFoodIds,
                            recentIds = settings.recentFoodIds,
                            initialFavoritesOnly = favoritesOnly,
                            onToggleFavorite = viewModel::toggleFavoriteFood,
                            onOpenFood = { foodId -> navController.navigate("food/$foodId") },
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(
                        route = FOOD,
                        arguments = listOf(
                            navArgument("foodId") { type = NavType.StringType },
                        ),
                    ) { backStackEntry ->
                        val foodId = backStackEntry.arguments?.getString("foodId")
                        val food = foodId?.let(MoroccanFoodCatalog::food)
                        if (food != null) {
                            FoodDetailScreen(
                                language = settings.language,
                                food = food,
                                isFavorite = food.id in settings.favoriteFoodIds,
                                onToggleFavorite = viewModel::toggleFavoriteFood,
                                onViewed = viewModel::recordFoodViewed,
                                onBack = { navController.popBackStack() },
                            )
                        }
                    }
                    composable(GLOBAL_SEARCH) {
                        GlobalSearchScreen(
                            language = settings.language,
                            favoriteArticleIds = settings.favoriteArticleIds,
                            favoriteFoodIds = settings.favoriteFoodIds,
                            onToggleFavoriteFood = viewModel::toggleFavoriteFood,
                            onOpenArticle = { articleId -> navController.navigate("article/$articleId") },
                            onOpenFood = { foodId -> navController.navigate("food/$foodId") },
                            onBack = { navController.popBackStack() },
                        )
                    }
                    composable(MEAL_PLANNING) {
                        MealPlanningScreen(
                            language = settings.language,
                            onOpenFoodGuide = { navController.navigate("foods/false") },
                            onOpenFood = { foodId -> navController.navigate("food/$foodId") },
                            onOpenArticle = { articleId -> navController.navigate("article/$articleId") },
                            onBack = { navController.popBackStack() },
                        )
                    }
                }
            }
        }
    }
}
