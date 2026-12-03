package com.yasserdev.sehti.localization

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.EducationTopic

data class EducationStrings(
    val libraryTitle: String,
    val librarySummary: String,
    val searchLabel: String,
    val allTopics: String,
    val diabetesTopic: String,
    val goutTopic: String,
    val combinedTopic: String,
    val favoritesOnly: String,
    val savedSummary: String,
    val recentTitle: String,
    val articlesTitle: String,
    val noResults: String,
    val addFavorite: String,
    val removeFavorite: String,
    val sourceVerified: String,
    val clinicalReviewPending: String,
    val offlineNotice: String,
    val sourcesTitle: String,
    val sourceDate: String,
    val verifiedDate: String,
    val openSource: String,
    val articleSafety: String,
) {
    fun topicLabel(topic: EducationTopic): String = when (topic) {
        EducationTopic.DIABETES -> diabetesTopic
        EducationTopic.GOUT -> goutTopic
        EducationTopic.COMBINED -> combinedTopic
    }
}

private val arabic = EducationStrings(
    libraryTitle = "المكتبة الصحية",
    librarySummary = "مقالات مبسطة تعمل دون إنترنت ومربوطة بمصادر طبية موثوقة.",
    searchLabel = "ابحث في كل اللغات",
    allTopics = "الكل",
    diabetesTopic = "السكري",
    goutTopic = "النقرس",
    combinedTopic = "السكري والنقرس معاً",
    favoritesOnly = "المفضلة فقط",
    savedSummary = "مقالاتك المحفوظة تبقى على هذا الجهاز وتعمل دون إنترنت.",
    recentTitle = "شوهدت مؤخراً",
    articlesTitle = "المقالات",
    noResults = "لا توجد نتيجة مطابقة. جرّب كلمة أخرى أو أزل أحد المرشحات.",
    addFavorite = "حفظ في المفضلة",
    removeFavorite = "إزالة من المفضلة",
    sourceVerified = "تم التحقق من المصادر",
    clinicalReviewPending = "لم تتم مراجعة المحتوى سريرياً بشكل مستقل بعد",
    offlineNotice = "المقال كامل داخل التطبيق. فتح المصدر الخارجي اختياري وقد يحتاج الإنترنت.",
    sourcesTitle = "المصادر الداعمة",
    sourceDate = "نشر/تحديث",
    verifiedDate = "آخر تحقق",
    openSource = "فتح المصدر الخارجي",
    articleSafety = "معلومات تعليمية عامة لا تشخّص ولا تصف علاجاً. اتبع خطة فريقك الصحي.",
)

private val darija = EducationStrings(
    libraryTitle = "المكتبة الصحية",
    librarySummary = "مقالات بسيطة خدامة بلا إنترنت ومربوطة بمصادر طبية موثوقة.",
    searchLabel = "قلب فاللغات كاملين",
    allTopics = "كاع المواضيع",
    diabetesTopic = "السكري",
    goutTopic = "النقرس",
    combinedTopic = "السكري والنقرس بجوج",
    favoritesOnly = "غير المفضلة",
    savedSummary = "المقالات اللي حفظتي كيبقاو فهاد التليفون وكيخدمو بلا إنترنت.",
    recentTitle = "تشافو مؤخراً",
    articlesTitle = "المقالات",
    noResults = "ما لقاينا حتى نتيجة. جرّب كلمة أخرى ولا حيد شي تصفية.",
    addFavorite = "حفظ فالمفضلة",
    removeFavorite = "حيد من المفضلة",
    sourceVerified = "تأكدنا من المصادر",
    clinicalReviewPending = "المحتوى ما تراجعش طبياً بشكل مستقل حتى لدابا",
    offlineNotice = "المقال كامل داخل التطبيق. فتح المصدر برا اختياري ويقدر يحتاج الإنترنت.",
    sourcesTitle = "المصادر اللي كاتدعم المقال",
    sourceDate = "النشر/التحديث",
    verifiedDate = "آخر تحقق",
    openSource = "حل المصدر برا التطبيق",
    articleSafety = "معلومات عامة للتثقيف، ما كتشخّصش وما كتوصفش العلاج. تبع خطة الطاقم الصحي ديالك.",
)

private val french = EducationStrings(
    libraryTitle = "Bibliothèque santé",
    librarySummary = "Des articles simples, entièrement hors ligne et reliés à des sources médicales fiables.",
    searchLabel = "Rechercher dans les trois langues",
    allTopics = "Tous",
    diabetesTopic = "Diabète",
    goutTopic = "Goutte",
    combinedTopic = "Diabète et goutte",
    favoritesOnly = "Favoris uniquement",
    savedSummary = "Vos articles enregistrés restent sur cet appareil et sont disponibles hors ligne.",
    recentTitle = "Consultés récemment",
    articlesTitle = "Articles",
    noResults = "Aucun résultat. Essayez un autre mot ou retirez un filtre.",
    addFavorite = "Ajouter aux favoris",
    removeFavorite = "Retirer des favoris",
    sourceVerified = "Sources vérifiées",
    clinicalReviewPending = "Contenu pas encore revu cliniquement de façon indépendante",
    offlineNotice = "L’article complet est inclus dans l’application. Ouvrir une source externe est facultatif et peut nécessiter Internet.",
    sourcesTitle = "Sources à l’appui",
    sourceDate = "Publication/mise à jour",
    verifiedDate = "Dernière vérification",
    openSource = "Ouvrir la source externe",
    articleSafety = "Information éducative générale, sans diagnostic ni prescription. Suivez le plan de votre équipe soignante.",
)

fun educationStringsFor(language: AppLanguage): EducationStrings = when (language) {
    AppLanguage.ARABIC -> arabic
    AppLanguage.DARIJA -> darija
    AppLanguage.FRENCH -> french
}
