package com.yasserdev.sehti.domain.model

enum class FoodCategory {
    TRADITIONAL_DISH,
    BREAD_GRAIN,
    LEGUME,
    VEGETABLE,
    FRUIT,
    PROTEIN,
    DAIRY_EGG,
    FAT_NUT,
    DRINK,
    SWEET,
}

enum class FoodGuidanceLevel {
    GREEN,
    ORANGE,
    RED,
}

enum class FoodGuidanceProfile {
    VEGETABLE_DISH,
    STARCHY_MIXED_DISH,
    LEGUME,
    REFINED_STARCH,
    RICH_STARCH,
    RED_MEAT_DISH,
    OILY_FISH,
    LEAN_PROTEIN,
    ORGAN_MEAT,
    EGG_OR_PLAIN_DAIRY,
    FAT_DENSE,
    FRUIT,
    FREE_SUGAR,
    SWEET_DRINK,
    UNSWEETENED_DRINK,
    STARCHY_SIDE,
    SALTY_CONDIMENT,
}

data class LocalizedFoodIdentity(
    val name: String,
    val aliases: List<String>,
    val description: String,
)

data class LocalizedFoodGuidance(
    val diabetes: String,
    val gout: String,
    val combined: String,
    val portion: String,
    val preparation: String,
    val precautions: String,
)

data class MoroccanFood(
    val id: String,
    val category: FoodCategory,
    val guidanceLevel: FoodGuidanceLevel,
    val guidanceProfile: FoodGuidanceProfile,
    val reviewStatus: ContentReviewStatus,
    val sourceIds: List<String>,
    val translations: Map<AppLanguage, LocalizedFoodIdentity>,
) {
    fun localized(language: AppLanguage): LocalizedFoodIdentity = translations.getValue(language)
}
