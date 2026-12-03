package com.yasserdev.sehti.domain.model

enum class EducationTopic {
    DIABETES,
    GOUT,
    COMBINED,
}

enum class ContentReviewStatus {
    SOURCE_VERIFIED,
    CLINICALLY_REVIEWED,
}

data class MedicalSource(
    val id: String,
    val title: String,
    val publisher: String,
    val url: String,
    val publishedOrUpdated: String?,
    val verifiedOn: String,
)

data class ArticleSection(
    val heading: String,
    val body: String,
)

data class LocalizedArticle(
    val title: String,
    val summary: String,
    val keywords: List<String>,
    val sections: List<ArticleSection>,
)

data class HealthArticle(
    val id: String,
    val topic: EducationTopic,
    val reviewStatus: ContentReviewStatus,
    val sourceIds: List<String>,
    val translations: Map<AppLanguage, LocalizedArticle>,
) {
    fun localized(language: AppLanguage): LocalizedArticle =
        translations.getValue(language)
}
