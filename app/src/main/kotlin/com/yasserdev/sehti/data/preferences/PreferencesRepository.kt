package com.yasserdev.sehti.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.GlucoseTargetRange
import com.yasserdev.sehti.domain.model.ThemeMode
import com.yasserdev.sehti.domain.model.UserSettings
import com.yasserdev.sehti.domain.model.MAX_WATER_AMOUNT_ML
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.sehtiDataStore by preferencesDataStore(name = "sehti_settings")

class PreferencesRepository(private val context: Context) {
    private object Keys {
        val language = stringPreferencesKey("language")
        val themeMode = stringPreferencesKey("theme_mode")
        val fontScale = floatPreferencesKey("font_scale")
        val acceptedDisclaimer = booleanPreferencesKey("accepted_disclaimer")
        val glucoseTargetLowerMgDl = floatPreferencesKey("glucose_target_lower_mg_dl")
        val glucoseTargetUpperMgDl = floatPreferencesKey("glucose_target_upper_mg_dl")
        val waterGoalMl = intPreferencesKey("water_goal_ml")
        val favoriteArticleIds = stringSetPreferencesKey("favorite_article_ids")
        val recentArticleIds = stringPreferencesKey("recent_article_ids")
        val favoriteFoodIds = stringSetPreferencesKey("favorite_food_ids")
        val recentFoodIds = stringPreferencesKey("recent_food_ids")
    }

    val settings: Flow<UserSettings> = context.sehtiDataStore.data
        .catch { error ->
            if (error is IOException) emit(androidx.datastore.preferences.core.emptyPreferences())
            else throw error
        }
        .map { preferences ->
            UserSettings(
                language = preferences[Keys.language]
                    ?.let { value -> AppLanguage.entries.firstOrNull { it.code == value } }
                    ?: AppLanguage.ARABIC,
                themeMode = preferences[Keys.themeMode]
                    ?.let { value -> ThemeMode.entries.firstOrNull { it.name == value } }
                    ?: ThemeMode.LIGHT,
                fontScale = preferences[Keys.fontScale]?.coerceIn(0.9f, 1.3f) ?: 1f,
                acceptedDisclaimer = preferences[Keys.acceptedDisclaimer] ?: false,
                glucoseTargetRange = GlucoseTargetRange.fromOrNull(
                    preferences[Keys.glucoseTargetLowerMgDl]?.toDouble(),
                    preferences[Keys.glucoseTargetUpperMgDl]?.toDouble(),
                ),
                waterGoalMl = preferences[Keys.waterGoalMl]
                    ?.takeIf { it in 1..MAX_WATER_AMOUNT_ML },
                favoriteArticleIds = preferences[Keys.favoriteArticleIds].orEmpty(),
                recentArticleIds = preferences[Keys.recentArticleIds]
                    .orEmpty()
                    .lineSequence()
                    .filter(String::isNotBlank)
                    .distinct()
                    .take(MAX_RECENT_ARTICLES)
                    .toList(),
                favoriteFoodIds = preferences[Keys.favoriteFoodIds].orEmpty(),
                recentFoodIds = preferences[Keys.recentFoodIds]
                    .orEmpty()
                    .lineSequence()
                    .filter(String::isNotBlank)
                    .distinct()
                    .take(MAX_RECENT_FOODS)
                    .toList(),
            )
        }

    suspend fun setLanguage(language: AppLanguage) {
        context.sehtiDataStore.edit { it[Keys.language] = language.code }
    }

    suspend fun setThemeMode(themeMode: ThemeMode) {
        context.sehtiDataStore.edit { it[Keys.themeMode] = themeMode.name }
    }

    suspend fun setFontScale(fontScale: Float) {
        context.sehtiDataStore.edit { it[Keys.fontScale] = fontScale.coerceIn(0.9f, 1.3f) }
    }

    suspend fun acceptDisclaimer() {
        context.sehtiDataStore.edit { it[Keys.acceptedDisclaimer] = true }
    }

    suspend fun setGlucoseTargetRange(targetRange: GlucoseTargetRange?) {
        context.sehtiDataStore.edit { preferences ->
            if (targetRange == null) {
                preferences.remove(Keys.glucoseTargetLowerMgDl)
                preferences.remove(Keys.glucoseTargetUpperMgDl)
            } else {
                preferences[Keys.glucoseTargetLowerMgDl] = targetRange.lowerMgDl.toFloat()
                preferences[Keys.glucoseTargetUpperMgDl] = targetRange.upperMgDl.toFloat()
            }
        }
    }

    suspend fun setWaterGoalMl(goalMl: Int?) {
        require(goalMl == null || goalMl in 1..MAX_WATER_AMOUNT_ML)
        context.sehtiDataStore.edit { preferences ->
            if (goalMl == null) preferences.remove(Keys.waterGoalMl)
            else preferences[Keys.waterGoalMl] = goalMl
        }
    }

    suspend fun toggleFavoriteArticle(articleId: String) {
        require(articleId.isNotBlank() && '\n' !in articleId)
        context.sehtiDataStore.edit { preferences ->
            val updated = preferences[Keys.favoriteArticleIds].orEmpty().toMutableSet()
            if (!updated.add(articleId)) updated.remove(articleId)
            preferences[Keys.favoriteArticleIds] = updated
        }
    }

    suspend fun recordArticleViewed(articleId: String) {
        require(articleId.isNotBlank() && '\n' !in articleId)
        context.sehtiDataStore.edit { preferences ->
            val existing = preferences[Keys.recentArticleIds]
                .orEmpty()
                .lineSequence()
                .filter(String::isNotBlank)
                .filterNot { it == articleId }
                .toList()
            preferences[Keys.recentArticleIds] =
                (listOf(articleId) + existing).take(MAX_RECENT_ARTICLES).joinToString("\n")
        }
    }

    suspend fun toggleFavoriteFood(foodId: String) {
        require(foodId.isNotBlank() && '\n' !in foodId)
        context.sehtiDataStore.edit { preferences ->
            val updated = preferences[Keys.favoriteFoodIds].orEmpty().toMutableSet()
            if (!updated.add(foodId)) updated.remove(foodId)
            preferences[Keys.favoriteFoodIds] = updated
        }
    }

    suspend fun recordFoodViewed(foodId: String) {
        require(foodId.isNotBlank() && '\n' !in foodId)
        context.sehtiDataStore.edit { preferences ->
            val existing = preferences[Keys.recentFoodIds]
                .orEmpty()
                .lineSequence()
                .filter(String::isNotBlank)
                .filterNot { it == foodId }
                .toList()
            preferences[Keys.recentFoodIds] =
                (listOf(foodId) + existing).take(MAX_RECENT_FOODS).joinToString("\n")
        }
    }

    suspend fun clearHealthPreferences() {
        context.sehtiDataStore.edit { preferences ->
            preferences.remove(Keys.glucoseTargetLowerMgDl)
            preferences.remove(Keys.glucoseTargetUpperMgDl)
            preferences.remove(Keys.waterGoalMl)
        }
    }

    private companion object {
        const val MAX_RECENT_ARTICLES = 10
        const val MAX_RECENT_FOODS = 10
    }
}
