package com.yasserdev.sehti.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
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

    suspend fun clearHealthPreferences() {
        context.sehtiDataStore.edit { preferences ->
            preferences.remove(Keys.glucoseTargetLowerMgDl)
            preferences.remove(Keys.glucoseTargetUpperMgDl)
            preferences.remove(Keys.waterGoalMl)
        }
    }
}
