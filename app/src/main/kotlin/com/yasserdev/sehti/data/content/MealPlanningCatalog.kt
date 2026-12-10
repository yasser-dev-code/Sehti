package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import com.yasserdev.sehti.domain.model.LocalizedMealIdea
import com.yasserdev.sehti.domain.model.LocalizedSampleDay
import com.yasserdev.sehti.domain.model.MealMoment
import com.yasserdev.sehti.domain.model.MedicalSource
import com.yasserdev.sehti.domain.model.MoroccanMealIdea
import com.yasserdev.sehti.domain.model.SampleMealDay

object MealPlanningCatalog {
    private val coreSourceIds = listOf(
        "HCP-MOROCCAN-FOODS-2026",
        "WHO-HEALTHY-DIET-2026",
        "NIDDK-DIAB-HEALTHY-LIVING",
        "NICE-GOUT-NG219",
        "NIDDK-CKD-LIQUIDS",
    )

    val sourceIds = coreSourceIds + listOf("IDF-DIAB-FASTING", "IDF-DAR-SAFE-FAST")

    val sources: Map<String, MedicalSource> = sourceIds.associateWith { sourceId ->
        MoroccanFoodCatalog.sources[sourceId]
            ?: EducationCatalog.sources.getValue(sourceId)
    }

    val ideas: List<MoroccanMealIdea> = listOf(
        meal(
            id = "breakfast-barley-yogurt",
            moment = MealMoment.BREAKFAST,
            affordable = true,
            foodIds = listOf("barley-bread", "plain-yogurt", "cucumbers", "tomatoes"),
            ar = LocalizedMealIdea(
                title = "خبز الشعير واللبن الرائب مع الخضار",
                components = "خبز الشعير مع لبن رائب طبيعي غير محلى وخيار وطماطم أو خضار موسمية متاحة.",
                adaptation = "اجعل الخضار جزءاً واضحاً من الوجبة، واختر اللبن غير المحلى بدل المنكّه أو المحلى.",
                caution = "كمية الخبز تناسب خطتك ودواءك ونشاطك. اسأل فريقك عن منتجات الحليب والبوتاسيوم أو الفوسفور إذا كانت لديك مشكلة كلوية.",
            ),
            ary = LocalizedMealIdea(
                title = "خبز الشعير والرايب مع الخضرة",
                components = "خبز الشعير مع رايب طبيعي بلا سكر وخيار ومطيشة ولا خضرة موسمية متوفرة.",
                adaptation = "خلي الخضرة باينة فالوجبة، واختار الرايب الطبيعي بلا نكهة وبلا سكر مزاد.",
                caution = "كمية الخبز كتتبع خطتك والدوا والحركة ديالك. سول الطاقم الصحي على الحليب والبوتاسيوم ولا الفوسفور إلا كان عندك مشكل فالكلاوي.",
            ),
            fr = LocalizedMealIdea(
                title = "Pain d’orge, yaourt nature et crudités",
                components = "Pain d’orge avec yaourt nature non sucré, concombre, tomate ou légumes de saison disponibles.",
                adaptation = "Donnez une place visible aux légumes et préférez un yaourt nature aux versions aromatisées ou sucrées.",
                caution = "Adaptez le pain à votre plan, vos médicaments et votre activité. En cas de maladie rénale, demandez conseil pour les laitages, le potassium ou le phosphore.",
            ),
        ),
        meal(
            id = "breakfast-bissara-vegetables",
            moment = MealMoment.BREAKFAST,
            affordable = true,
            foodIds = listOf("bissara", "whole-wheat-bread", "tomatoes", "cucumbers"),
            ar = LocalizedMealIdea(
                title = "بيصارة بالخضار وخبز كامل",
                components = "بيصارة من الفول أو الجلبانة اليابسة مع طماطم وخيار وقليل من الخبز الكامل حسب الخطة.",
                adaptation = "خفف الزيت والملح المضافين، واجعل الخبز مرافقاً محسوباً لا أساس الوجبة كله.",
                caution = "القطاني والخبر كلاهما يؤثران في سكر الدم. تحتاج أمراض الكلى أو تقييد البوتاسيوم والفوسفور إلى خطة شخصية.",
            ),
            ary = LocalizedMealIdea(
                title = "البيصارة بالخضرة وخبز كامل",
                components = "بيصارة بالفول ولا الجلبانة اليابسة مع مطيشة وخيار وشوية خبز كامل على حساب الخطة.",
                adaptation = "نقص الزيت والملحة اللي كيتزادو، وخلي الخبز مرافق محسوب ماشي هو الوجبة كاملة.",
                caution = "القطاني والخبز بجوج كيأثرو على سكر الدم. مرض الكلاوي ولا تقييد البوتاسيوم والفوسفور كيحتاج خطة شخصية.",
            ),
            fr = LocalizedMealIdea(
                title = "Bissara, crudités et pain complet",
                components = "Bissara de fèves ou pois cassés avec tomate, concombre et un accompagnement de pain complet adapté au plan.",
                adaptation = "Réduisez l’huile et le sel ajoutés, et gardez le pain comme accompagnement réfléchi plutôt que base unique du repas.",
                caution = "Légumineuses et pain influencent tous deux la glycémie. Une maladie rénale ou une restriction du potassium ou du phosphore demande un plan personnel.",
            ),
        ),
        meal(
            id = "lunch-vegetable-couscous",
            moment = MealMoment.LUNCH,
            affordable = true,
            foodIds = listOf("couscous-seven-vegetables", "chickpeas", "zucchini", "carrots"),
            ar = LocalizedMealIdea(
                title = "كسكس بالخضار والحمص",
                components = "كسكس بكمية تناسب الخطة مع تشكيلة كبيرة من الخضار والحمص، وبروتين تختاره مع فريقك إن لزم.",
                adaptation = "زد الخضار غير المقلية، وخفف المرق الدسم والملح، ولا تجمع تلقائياً بين حصة كبيرة من الكسكس والخبز.",
                caution = "الكسكس والحمص مصدران للكربوهيدرات. مع النقرس أو مرض الكلى قد يلزم تعديل البروتين والسوائل والمكونات فردياً.",
            ),
            ary = LocalizedMealIdea(
                title = "كسكس بالخضرة والحمص",
                components = "كسكس بكمية كتوافق الخطة مع خضرة كثيرة والحمص، وبروتين تختارو مع الطاقم الصحي إلا كان خاص.",
                adaptation = "كثر الخضرة اللي ماشي مقلية، ونقص المرقة الدسمة والملحة، وما تجمعش بلا حساب بين كسكس بزاف والخبز.",
                caution = "الكسكس والحمص بجوج فيهم النشويات. مع النقرس ولا مرض الكلاوي يقدر البروتين والسوائل والمكونات يحتاجو تعديل شخصي.",
            ),
            fr = LocalizedMealIdea(
                title = "Couscous aux légumes et pois chiches",
                components = "Couscous en quantité adaptée au plan, riche en légumes et pois chiches, avec une protéine choisie avec l’équipe si nécessaire.",
                adaptation = "Augmentez les légumes non frits, allégez le bouillon gras et salé, et n’ajoutez pas automatiquement beaucoup de pain.",
                caution = "Semoule et pois chiches apportent tous deux des glucides. Goutte ou maladie rénale peuvent imposer une adaptation personnelle des protéines, liquides et ingrédients.",
            ),
        ),
        meal(
            id = "lunch-chicken-vegetable-tagine",
            moment = MealMoment.LUNCH,
            affordable = false,
            foodIds = listOf("chicken-preserved-lemon-tagine", "chicken", "carrots", "green-beans"),
            ar = LocalizedMealIdea(
                title = "طاجين دجاج وخضار",
                components = "دجاج مطهو مع الجزر والفاصوليا الخضراء أو خضار الموسم، ومع خبز أو نشويات بكمية تناسب الخطة.",
                adaptation = "انزع الجلد الظاهر، وأكثر من الخضار، واستعمل الليمون المصير والزيتون والملح باعتدال لأن الصوديوم قد يرتفع.",
                caution = "لا توجد حصة بروتين واحدة تناسب الجميع. أمراض الكلى والقلب والنقرس وخطة السكري قد تغير الاختيار والكمية.",
            ),
            ary = LocalizedMealIdea(
                title = "طاجين الدجاج بالخضرة",
                components = "دجاج مطيب مع خيزو واللوبيا الخضرا ولا خضرة الموسم، ومع خبز ولا نشويات بكمية كتوافق الخطة.",
                adaptation = "حيد الجلد اللي باين، كثر الخضرة، واستعمل الحامض المصير والزيتون والملحة بشوية حيت الصوديوم يقدر يطلع.",
                caution = "ما كايناش كمية بروتين وحدة كتناسب كلشي. مرض الكلاوي والقلب والنقرس وخطة السكري يقدرو يبدلو الاختيار والكمية.",
            ),
            fr = LocalizedMealIdea(
                title = "Tajine de poulet aux légumes",
                components = "Poulet mijoté avec carottes, haricots verts ou légumes de saison, accompagné de pain ou féculent selon le plan.",
                adaptation = "Retirez la peau visible, augmentez les légumes et modérez citron confit, olives et sel, qui peuvent augmenter le sodium.",
                caution = "Aucune portion de protéines ne convient à tous. Reins, cœur, goutte et plan du diabète peuvent modifier le choix et la quantité.",
            ),
        ),
        meal(
            id = "dinner-lentil-vegetable-soup",
            moment = MealMoment.DINNER,
            affordable = true,
            foodIds = listOf("lentils", "leafy-greens", "tomatoes", "whole-wheat-bread"),
            ar = LocalizedMealIdea(
                title = "شوربة عدس وخضار",
                components = "عدس مطهو بالطماطم والخضار الورقية أو خضار متاحة، مع سلطة وخبز كامل وفق الخطة.",
                adaptation = "استعمل التوابل والأعشاب للنكهة بدل الإفراط في الملح، وتجنب اللحم الدسم أو المرق الجاهز كإضافة تلقائية.",
                caution = "العدس والخبر كلاهما يؤثران في سكر الدم. خطة الكلى قد تتطلب تعديلاً في القطاني والخضار والسوائل.",
            ),
            ary = LocalizedMealIdea(
                title = "شوربة العدس والخضرة",
                components = "عدس مطيب بمطيشة والخضرة الورقية ولا خضرة موجودة، مع سلطة وخبز كامل على حساب الخطة.",
                adaptation = "استعمل العطرية والأعشاب فالذوق بلا ملحة بزاف، وما تزيدش اللحم الدسم ولا مكعبات المرقة بشكل تلقائي.",
                caution = "العدس والخبز بجوج كيأثرو على سكر الدم. خطة الكلاوي تقدر تحتاج تبديل فالقطاني والخضرة والسوائل.",
            ),
            fr = LocalizedMealIdea(
                title = "Soupe de lentilles et légumes",
                components = "Lentilles cuisinées avec tomate, légumes-feuilles ou légumes disponibles, salade et pain complet selon le plan.",
                adaptation = "Utilisez épices et herbes pour le goût sans excès de sel, et n’ajoutez pas automatiquement viande grasse ou bouillon industriel.",
                caution = "Lentilles et pain influencent tous deux la glycémie. Un plan rénal peut demander d’adapter légumineuses, légumes et liquides.",
            ),
        ),
        meal(
            id = "dinner-sardine-vegetable-tagine",
            moment = MealMoment.DINNER,
            affordable = true,
            foodIds = listOf("fish-tagine", "sardines", "zaalouk", "tomatoes"),
            ar = LocalizedMealIdea(
                title = "طاجين سردين وخضار",
                components = "سردين مطهو أو مشوي مع طماطم وخضار وزعلوك غير مفرط في الزيت، ومع نشويات تناسب الخطة.",
                adaptation = "اختر الطهي أو الشوي بدل القلي المتكرر، وخفف الزيت والملح، واجعل الخضار جزءاً أساسياً.",
                caution = "السردين قد لا يناسب بعض المصابين بالنقرس بنفس التكرار. ناقش التوازن مع فريقك ولا توقف دواءً موصوفاً بسبب وجبة.",
            ),
            ary = LocalizedMealIdea(
                title = "طاجين السردين بالخضرة",
                components = "سردين مطيب ولا مشوي مع مطيشة وخضرة وزعلوك ما فيهش الزيت بزاف، ومع نشويات كتوافق الخطة.",
                adaptation = "اختار الطياب ولا الشوا بدل القلي المتكرر، ونقص الزيت والملحة، وخلي الخضرة جزء أساسي.",
                caution = "السردين يقدر ما يناسبش شي ناس مع النقرس بنفس التكرار. هضر مع الطاقم على التوازن وما توقف حتى دوا موصوف بسبب وجبة.",
            ),
            fr = LocalizedMealIdea(
                title = "Tajine de sardines et légumes",
                components = "Sardines cuites ou grillées avec tomate, légumes et zaalouk peu huileux, avec un féculent adapté au plan.",
                adaptation = "Préférez cuisson ou grillade aux fritures répétées, réduisez huile et sel, et donnez une place centrale aux légumes.",
                caution = "La fréquence des sardines peut devoir être adaptée chez certaines personnes avec goutte. Discutez l’équilibre et n’arrêtez aucun traitement pour un repas.",
            ),
        ),
        meal(
            id = "snack-yogurt-fruit",
            moment = MealMoment.SNACK,
            affordable = false,
            foodIds = listOf("plain-yogurt", "apples", "oranges"),
            ar = LocalizedMealIdea(
                title = "لبن رائب طبيعي وفاكهة كاملة",
                components = "لبن أو زبادي طبيعي غير محلى مع تفاحة أو برتقالة كاملة بدل العصير.",
                adaptation = "اختر الفاكهة الكاملة والمنتج الطبيعي، وتجنب إضافة العسل أو السكر تلقائياً.",
                caution = "الوجبة الخفيفة ليست واجبة للجميع وقد تحتاج تنسيقاً مع دواء السكري. أمراض الكلى قد تغير اختيار الفاكهة أو الحليب.",
            ),
            ary = LocalizedMealIdea(
                title = "رايب طبيعي وفاكهة كاملة",
                components = "رايب ولا ياغورت طبيعي بلا سكر مع تفاحة ولا برتقالة كاملة بدل العصير.",
                adaptation = "اختار الفاكهة كاملة والمنتوج طبيعي، وما تزيدش العسل ولا السكر بشكل تلقائي.",
                caution = "الكاسكروط ماشي ضروري لكلشي ويقدر يحتاج تنسيق مع دوا السكري. مرض الكلاوي يقدر يبدل اختيار الفاكهة ولا الحليب.",
            ),
            fr = LocalizedMealIdea(
                title = "Yaourt nature et fruit entier",
                components = "Yaourt ou lait fermenté nature non sucré avec une pomme ou une orange entière plutôt qu’un jus.",
                adaptation = "Choisissez le fruit entier et le produit nature, sans ajouter automatiquement miel ou sucre.",
                caution = "Une collation n’est pas obligatoire pour tous et peut devoir être coordonnée avec le traitement du diabète. Les reins peuvent modifier le choix du fruit ou du laitage.",
            ),
        ),
        meal(
            id = "snack-fruit-nuts",
            moment = MealMoment.SNACK,
            affordable = true,
            foodIds = listOf("apples", "oranges", "almonds", "peanuts"),
            ar = LocalizedMealIdea(
                title = "فاكهة مع مكسرات غير مملحة",
                components = "فاكهة كاملة موسمية مع كمية صغيرة تناسب الخطة من اللوز أو الفول السوداني غير المملح.",
                adaptation = "اشتر الفاكهة الموسمية، واختر المكسرات غير المقلية وغير المملحة أو استبدلها بخيار يناسب الحساسية والميزانية.",
                caution = "المكسرات كثيفة الطاقة وقد لا تناسب الحساسية أو بعض خطط الكلى. لا تعتبر الفاكهة أو المكسرات طعاماً بلا حدود.",
            ),
            ary = LocalizedMealIdea(
                title = "فاكهة مع فواكه جافة بلا ملحة",
                components = "فاكهة كاملة ديال الموسم مع شوية لوز ولا كاوكاو بلا ملحة بكمية كتوافق الخطة.",
                adaptation = "شري فاكهة الموسم، واختار الفواكه الجافة ماشي مقلية وبلا ملحة ولا بدلها بحاجة كتوافق الحساسية والميزانية.",
                caution = "الفواكه الجافة فيهم الطاقة بزاف وما كيناسبوش الحساسية ولا شي خطط ديال الكلاوي. الفاكهة والفواكه الجافة ماشي بلا حدود.",
            ),
            fr = LocalizedMealIdea(
                title = "Fruit et fruits à coque non salés",
                components = "Fruit entier de saison avec une petite quantité adaptée au plan d’amandes ou de cacahuètes non salées.",
                adaptation = "Achetez de saison et choisissez des fruits à coque non frits et non salés, ou une alternative adaptée à l’allergie et au budget.",
                caution = "Les fruits à coque sont denses en énergie et peuvent ne pas convenir aux allergies ou à certains plans rénaux. Aucun de ces aliments n’est à volonté.",
            ),
        ),
    )

    val sampleWeek: List<SampleMealDay> = listOf(
        day("monday", "breakfast-barley-yogurt", "lunch-vegetable-couscous", "dinner-lentil-vegetable-soup", "snack-yogurt-fruit", "الاثنين", "بدّل المكونات حسب المتاح وخطتك.", "التنين", "بدل المكونات على حساب الموجود وخطتك.", "Lundi", "Interchangez les composants selon les disponibilités et votre plan."),
        day("tuesday", "breakfast-bissara-vegetables", "lunch-chicken-vegetable-tagine", "dinner-sardine-vegetable-tagine", "snack-fruit-nuts", "الثلاثاء", "يمكن تكرار الخضار الموسمية لتقليل الكلفة.", "الثلاث", "تقدر تعاود خضرة الموسم باش تنقص الكلفة.", "Mardi", "Répétez les légumes de saison pour réduire le coût."),
        day("wednesday", "breakfast-barley-yogurt", "lunch-vegetable-couscous", "dinner-lentil-vegetable-soup", "snack-fruit-nuts", "الأربعاء", "الوجبة الخفيفة اختيارية حسب الجوع والخطة.", "الأربع", "الكاسكروط اختياري على حساب الجوع والخطة.", "Mercredi", "La collation est facultative selon la faim et le plan."),
        day("thursday", "breakfast-bissara-vegetables", "lunch-chicken-vegetable-tagine", "dinner-lentil-vegetable-soup", "snack-yogurt-fruit", "الخميس", "يمكن تبديل الغداء والعشاء من دون تغيير الفكرة العامة.", "الخميس", "تقدر تبدل الغدا والعشا بلا ما تبدل الفكرة العامة.", "Jeudi", "Déjeuner et dîner peuvent être inversés sans changer l’idée générale."),
        day("friday", "breakfast-barley-yogurt", "lunch-vegetable-couscous", "dinner-sardine-vegetable-tagine", "snack-yogurt-fruit", "الجمعة", "وجبة الكسكس العائلية تبقى مرنة وليست حصة مفروضة.", "الجمعة", "كسكس العائلة كيبقى مرن وماشي كمية مفروضة.", "Vendredi", "Le couscous familial reste flexible, sans portion imposée."),
        day("saturday", "breakfast-bissara-vegetables", "lunch-chicken-vegetable-tagine", "dinner-sardine-vegetable-tagine", "snack-fruit-nuts", "السبت", "استعمل البقايا الآمنة لتقليل الهدر، مع حفظها وتسخينها جيداً.", "السبت", "استعمل البقايا المأمونة باش تنقص التبذير وحفظها وسخنها مزيان.", "Samedi", "Utilisez les restes sûrs pour limiter le gaspillage, en les conservant et réchauffant correctement."),
        day("sunday", "breakfast-barley-yogurt", "lunch-vegetable-couscous", "dinner-lentil-vegetable-soup", "snack-fruit-nuts", "الأحد", "حضّر القطاني والخضار مسبقاً لتسهيل الأسبوع.", "الحد", "وجد القطاني والخضرة من قبل باش تسهل السيمانة.", "Dimanche", "Préparez légumineuses et légumes à l’avance pour faciliter la semaine."),
    )

    fun idea(id: String): MoroccanMealIdea? = ideas.firstOrNull { it.id == id }

    private fun meal(
        id: String,
        moment: MealMoment,
        affordable: Boolean,
        foodIds: List<String>,
        ar: LocalizedMealIdea,
        ary: LocalizedMealIdea,
        fr: LocalizedMealIdea,
    ) = MoroccanMealIdea(
        id = id,
        moment = moment,
        affordable = affordable,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        foodIds = foodIds,
        articleIds = listOf("diabetes-gout-meal-planning"),
        sourceIds = coreSourceIds,
        translations = mapOf(
            AppLanguage.ARABIC to ar,
            AppLanguage.DARIJA to ary,
            AppLanguage.FRENCH to fr,
        ),
    )

    private fun day(
        id: String,
        breakfast: String,
        lunch: String,
        dinner: String,
        snack: String,
        arLabel: String,
        arNote: String,
        aryLabel: String,
        aryNote: String,
        frLabel: String,
        frNote: String,
    ) = SampleMealDay(
        id = id,
        breakfastId = breakfast,
        lunchId = lunch,
        dinnerId = dinner,
        snackId = snack,
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedSampleDay(arLabel, arNote),
            AppLanguage.DARIJA to LocalizedSampleDay(aryLabel, aryNote),
            AppLanguage.FRENCH to LocalizedSampleDay(frLabel, frNote),
        ),
    )
}
