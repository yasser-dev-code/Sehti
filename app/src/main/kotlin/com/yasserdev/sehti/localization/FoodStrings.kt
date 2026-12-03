package com.yasserdev.sehti.localization

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.FoodCategory
import com.yasserdev.sehti.domain.model.FoodGuidanceLevel

data class FoodStrings(
    val libraryTitle: String,
    val librarySummary: String,
    val searchLabel: String,
    val allCategories: String,
    val allLevels: String,
    val favoritesOnly: String,
    val savedFoodTitle: String,
    val savedFoodSummary: String,
    val recentTitle: String,
    val foodsTitle: String,
    val noResults: String,
    val addFavorite: String,
    val removeFavorite: String,
    val sourceVerified: String,
    val clinicalReviewPending: String,
    val foodSafety: String,
    val diabetes: String,
    val gout: String,
    val combined: String,
    val portion: String,
    val preparation: String,
    val precautions: String,
    val sourcesTitle: String,
    val sourceDate: String,
    val verifiedDate: String,
    val openSource: String,
    val offlineNotice: String,
    val globalSearchTitle: String,
    val globalSearchSummary: String,
    val articlesSection: String,
    val foodsSection: String,
    val searchPrompt: String,
    val noGlobalResults: String,
    val green: String,
    val greenExplanation: String,
    val orange: String,
    val orangeExplanation: String,
    val red: String,
    val redExplanation: String,
) {
    fun categoryLabel(category: FoodCategory): String = when (category) {
        FoodCategory.TRADITIONAL_DISH -> categoryTraditional
        FoodCategory.BREAD_GRAIN -> categoryBread
        FoodCategory.LEGUME -> categoryLegume
        FoodCategory.VEGETABLE -> categoryVegetable
        FoodCategory.FRUIT -> categoryFruit
        FoodCategory.PROTEIN -> categoryProtein
        FoodCategory.DAIRY_EGG -> categoryDairyEgg
        FoodCategory.FAT_NUT -> categoryFatNut
        FoodCategory.DRINK -> categoryDrink
        FoodCategory.SWEET -> categorySweet
    }

    fun levelLabel(level: FoodGuidanceLevel): String = when (level) {
        FoodGuidanceLevel.GREEN -> green
        FoodGuidanceLevel.ORANGE -> orange
        FoodGuidanceLevel.RED -> red
    }

    fun levelExplanation(level: FoodGuidanceLevel): String = when (level) {
        FoodGuidanceLevel.GREEN -> greenExplanation
        FoodGuidanceLevel.ORANGE -> orangeExplanation
        FoodGuidanceLevel.RED -> redExplanation
    }

    lateinit var categoryTraditional: String
    lateinit var categoryBread: String
    lateinit var categoryLegume: String
    lateinit var categoryVegetable: String
    lateinit var categoryFruit: String
    lateinit var categoryProtein: String
    lateinit var categoryDairyEgg: String
    lateinit var categoryFatNut: String
    lateinit var categoryDrink: String
    lateinit var categorySweet: String
}

private fun FoodStrings.categories(
    traditional: String,
    bread: String,
    legume: String,
    vegetable: String,
    fruit: String,
    protein: String,
    dairyEgg: String,
    fatNut: String,
    drink: String,
    sweet: String,
) = apply {
    categoryTraditional = traditional
    categoryBread = bread
    categoryLegume = legume
    categoryVegetable = vegetable
    categoryFruit = fruit
    categoryProtein = protein
    categoryDairyEgg = dairyEgg
    categoryFatNut = fatNut
    categoryDrink = drink
    categorySweet = sweet
}

private val arabic = FoodStrings(
    libraryTitle = "دليل الأغذية المغربية",
    librarySummary = "أغذية وأطباق مغربية بشرح عام للسكري والنقرس. الألوان تحتاج دائماً قراءة التفسير المكتوب.",
    searchLabel = "ابحث في أسماء ووصف اللغات الثلاث",
    allCategories = "كل الأصناف",
    allLevels = "كل الألوان",
    favoritesOnly = "المفضلة فقط",
    savedFoodTitle = "الأغذية المحفوظة",
    savedFoodSummary = "اختياراتك المحفوظة تبقى على هذا الجهاز وتعمل دون إنترنت.",
    recentTitle = "شوهدت مؤخراً",
    foodsTitle = "الأغذية والأطباق",
    noResults = "لا توجد نتيجة. جرّب كلمة أخرى أو أزل أحد المرشحات.",
    addFavorite = "حفظ في المفضلة",
    removeFavorite = "إزالة من المفضلة",
    sourceVerified = "تم التحقق من المصادر",
    clinicalReviewPending = "لم تتم مراجعة المحتوى سريرياً أو لغوياً بشكل مستقل بعد",
    foodSafety = "هذه فئة تعليمية عامة وليست وصفة أو قائمة منع شخصية. خطتك وأدويتك ووظائف الكلى أهم من اللون.",
    diabetes = "اعتبارات السكري",
    gout = "اعتبارات النقرس",
    combined = "عند اجتماع السكري والنقرس",
    portion = "إرشاد الحصة",
    preparation = "تحضير أفضل",
    precautions = "احتياطات",
    sourcesTitle = "المصادر الداعمة",
    sourceDate = "نشر/تحديث",
    verifiedDate = "آخر تحقق",
    openSource = "فتح المصدر الخارجي",
    offlineNotice = "كل الشرح داخل التطبيق. فتح المصدر اختياري وقد يحتاج الإنترنت.",
    globalSearchTitle = "البحث الشامل",
    globalSearchSummary = "ابحث دون إنترنت في المقالات والأغذية وباللغات الثلاث.",
    articlesSection = "المقالات",
    foodsSection = "الأغذية",
    searchPrompt = "اكتب كلمة لبدء البحث.",
    noGlobalResults = "لا توجد نتيجة في المقالات أو الأغذية.",
    green = "أخضر",
    greenExplanation = "غالباً أسهل للدمج في وجبة متوازنة، لكن الكمية والتحضير والخطة الشخصية تظل مهمة.",
    orange = "برتقالي",
    orangeExplanation = "يحتاج انتباهاً للحصة أو التحضير أو المرافق؛ ليس ممنوعاً تلقائياً.",
    red = "أحمر",
    redExplanation = "يحتاج تقليلاً أو حذراً في الظروف الموضحة؛ لا يعني ممنوعاً على الجميع.",
).categories("أطباق مغربية", "خبز وحبوب", "قطاني", "خضر", "فواكه", "بروتين", "ألبان وبيض", "دهون ومكسرات", "مشروبات", "حلويات ومحليات")

private val darija = FoodStrings(
    libraryTitle = "دليل الماكلة المغربية",
    librarySummary = "ماكلات وأطباق مغربية بشرح عام للسكري والنقرس. اللون خاصو ديما يتقرا مع التفسير.",
    searchLabel = "قلب فالسميات والشرح باللغات الثلاثة",
    allCategories = "كاع الأصناف",
    allLevels = "كاع الألوان",
    favoritesOnly = "غير المفضلة",
    savedFoodTitle = "الماكلة المحفوظة",
    savedFoodSummary = "الاختيارات اللي حفظتي كيبقاو فهاد التليفون وكيخدمو بلا إنترنت.",
    recentTitle = "تشافو مؤخراً",
    foodsTitle = "الماكلات والأطباق",
    noResults = "ما لقاينا والو. جرّب كلمة أخرى ولا حيد شي تصفية.",
    addFavorite = "حفظ فالمفضلة",
    removeFavorite = "حيد من المفضلة",
    sourceVerified = "تأكدنا من المصادر",
    clinicalReviewPending = "المحتوى ما تراجعش طبياً ولا لغوياً بشكل مستقل حتى لدابا",
    foodSafety = "هاد اللون للتثقيف العام، ماشي وصفة ولا لائحة منع شخصية. خطتك والدوا وخدمة الكلاوي أهم من اللون.",
    diabetes = "مع السكري",
    gout = "مع النقرس",
    combined = "ملي كيجتمعو السكري والنقرس",
    portion = "توجيه فالكمية",
    preparation = "تحضير حسن",
    precautions = "الحذر",
    sourcesTitle = "المصادر اللي كاتدعم الشرح",
    sourceDate = "النشر/التحديث",
    verifiedDate = "آخر تحقق",
    openSource = "حل المصدر برا التطبيق",
    offlineNotice = "الشرح كامل داخل التطبيق. حل المصدر اختياري ويقدر يحتاج الإنترنت.",
    globalSearchTitle = "القلب الشامل",
    globalSearchSummary = "قلب بلا إنترنت فالمقالات والماكلة وباللغات الثلاثة.",
    articlesSection = "المقالات",
    foodsSection = "الماكلة",
    searchPrompt = "كتب كلمة باش يبدا البحث.",
    noGlobalResults = "ما كاين حتى نتيجة فالمقالات ولا فالماكلة.",
    green = "خضر",
    greenExplanation = "غالباً ساهل يدخل فوجبة متوازنة، ولكن الكمية والطياب والخطة ديالك باقي مهمين.",
    orange = "برتقالي",
    orangeExplanation = "خاص الانتباه للكمية ولا الطياب ولا شنو كيتاكل معاه؛ ماشي ممنوع بوحدو.",
    red = "حمر",
    redExplanation = "خاص يتنقص ولا الحذر فالظروف المشروحة؛ ما كيعنيش ممنوع على كلشي.",
).categories("ماكلات مغربية", "خبز وحبوب", "قطاني", "خضرة", "فواكه", "بروتين", "حليب وبيض", "ذهون وفواكه جافة", "مشروبات", "حلوة ومحليات")

private val french = FoodStrings(
    libraryTitle = "Guide des aliments marocains",
    librarySummary = "Aliments et plats marocains avec repères généraux pour diabète et goutte. Toujours lire l’explication avec la couleur.",
    searchLabel = "Rechercher dans les noms et descriptions des trois langues",
    allCategories = "Toutes catégories",
    allLevels = "Toutes couleurs",
    favoritesOnly = "Favoris uniquement",
    savedFoodTitle = "Aliments enregistrés",
    savedFoodSummary = "Vos choix enregistrés restent sur cet appareil et fonctionnent hors ligne.",
    recentTitle = "Consultés récemment",
    foodsTitle = "Aliments et plats",
    noResults = "Aucun résultat. Essayez un autre mot ou retirez un filtre.",
    addFavorite = "Ajouter aux favoris",
    removeFavorite = "Retirer des favoris",
    sourceVerified = "Sources vérifiées",
    clinicalReviewPending = "Contenu pas encore revu cliniquement ou linguistiquement de façon indépendante",
    foodSafety = "Catégorie éducative générale, ni prescription ni interdit personnel. Votre plan, vos médicaments et vos reins priment sur la couleur.",
    diabetes = "Considérations diabète",
    gout = "Considérations goutte",
    combined = "Diabète et goutte ensemble",
    portion = "Repère de portion",
    preparation = "Préparation préférable",
    precautions = "Précautions",
    sourcesTitle = "Sources à l’appui",
    sourceDate = "Publication/mise à jour",
    verifiedDate = "Dernière vérification",
    openSource = "Ouvrir la source externe",
    offlineNotice = "Tout le contenu est dans l’application. Ouvrir une source est facultatif et peut nécessiter Internet.",
    globalSearchTitle = "Recherche globale",
    globalSearchSummary = "Recherchez hors ligne dans les articles et les aliments, dans les trois langues.",
    articlesSection = "Articles",
    foodsSection = "Aliments",
    searchPrompt = "Saisissez un mot pour commencer.",
    noGlobalResults = "Aucun résultat dans les articles ou les aliments.",
    green = "Vert",
    greenExplanation = "Souvent plus simple à intégrer à un repas équilibré, mais portion, préparation et plan personnel comptent toujours.",
    orange = "Orange",
    orangeExplanation = "Demande de surveiller portion, préparation ou accompagnement ; ce n’est pas automatiquement interdit.",
    red = "Rouge",
    redExplanation = "À limiter ou à traiter avec prudence dans les situations décrites ; pas interdit à tout le monde.",
).categories("Plats marocains", "Pains et céréales", "Légumineuses", "Légumes", "Fruits", "Protéines", "Laitages et œufs", "Matières grasses et noix", "Boissons", "Sucreries et édulcorants")

fun foodStringsFor(language: AppLanguage): FoodStrings = when (language) {
    AppLanguage.ARABIC -> arabic
    AppLanguage.DARIJA -> darija
    AppLanguage.FRENCH -> french
}
