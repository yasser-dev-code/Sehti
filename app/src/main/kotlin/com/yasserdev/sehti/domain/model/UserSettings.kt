package com.yasserdev.sehti.domain.model

enum class AppLanguage(val code: String) {
    ARABIC("ar"),
    DARIJA("ary"),
    FRENCH("fr"),
}

enum class ThemeMode {
    LIGHT,
    DARK,
    SYSTEM,
}

data class UserSettings(
    val language: AppLanguage = AppLanguage.ARABIC,
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val fontScale: Float = 1f,
    val acceptedDisclaimer: Boolean = false,
    val glucoseTargetRange: GlucoseTargetRange? = null,
    val waterGoalMl: Int? = null,
    val favoriteArticleIds: Set<String> = emptySet(),
    val recentArticleIds: List<String> = emptyList(),
    val favoriteFoodIds: Set<String> = emptySet(),
    val recentFoodIds: List<String> = emptyList(),
)
