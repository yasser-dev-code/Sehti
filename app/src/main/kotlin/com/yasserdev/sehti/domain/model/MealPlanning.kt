package com.yasserdev.sehti.domain.model

enum class MealMoment {
    BREAKFAST,
    LUNCH,
    DINNER,
    SNACK,
}

data class LocalizedMealIdea(
    val title: String,
    val components: String,
    val adaptation: String,
    val caution: String,
)

data class MoroccanMealIdea(
    val id: String,
    val moment: MealMoment,
    val affordable: Boolean,
    val reviewStatus: ContentReviewStatus,
    val foodIds: List<String>,
    val articleIds: List<String>,
    val sourceIds: List<String>,
    val translations: Map<AppLanguage, LocalizedMealIdea>,
) {
    fun localized(language: AppLanguage): LocalizedMealIdea = translations.getValue(language)
}

data class LocalizedSampleDay(
    val label: String,
    val note: String,
)

data class SampleMealDay(
    val id: String,
    val breakfastId: String,
    val lunchId: String,
    val dinnerId: String,
    val snackId: String,
    val translations: Map<AppLanguage, LocalizedSampleDay>,
) {
    fun localized(language: AppLanguage): LocalizedSampleDay = translations.getValue(language)
    fun mealIds(): List<String> = listOf(breakfastId, lunchId, dinnerId, snackId)
}
