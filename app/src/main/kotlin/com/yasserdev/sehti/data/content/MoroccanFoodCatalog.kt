package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import com.yasserdev.sehti.domain.model.FoodCategory
import com.yasserdev.sehti.domain.model.FoodGuidanceLevel
import com.yasserdev.sehti.domain.model.FoodGuidanceProfile
import com.yasserdev.sehti.domain.model.LocalizedFoodIdentity
import com.yasserdev.sehti.domain.model.MedicalSource
import com.yasserdev.sehti.domain.model.MoroccanFood

object MoroccanFoodCatalog {
    private val sharedSourceIds = listOf(
        "HCP-MOROCCAN-FOODS-2026",
        "WHO-HEALTHY-DIET-2026",
        "NIDDK-DIAB-HEALTHY-LIVING",
        "NICE-GOUT-NG219",
        "ACR-GOUT-2020",
        "NIDDK-CKD-LIQUIDS",
    )

    val sources: Map<String, MedicalSource> = buildMap {
        listOf("NIDDK-DIAB-HEALTHY-LIVING", "NICE-GOUT-NG219", "NIDDK-CKD-LIQUIDS")
            .mapNotNull(EducationCatalog.sources::get)
            .forEach { put(it.id, it) }
        put(
            "HCP-MOROCCAN-FOODS-2026",
            MedicalSource(
                id = "HCP-MOROCCAN-FOODS-2026",
                title = "Table marocaine de composition des aliments",
                publisher = "Haut-Commissariat au Plan du Maroc et FAO",
                url = "https://www.hcp.ma/attachment/2888169/",
                publishedOrUpdated = "2026-06-30",
                verifiedOn = "2026-12-03",
            ),
        )
        put(
            "WHO-HEALTHY-DIET-2026",
            MedicalSource(
                id = "WHO-HEALTHY-DIET-2026",
                title = "Healthy diet",
                publisher = "World Health Organization",
                url = "https://www.who.int/news-room/fact-sheets/detail/healthy-diet",
                publishedOrUpdated = "2026-01-26",
                verifiedOn = "2026-12-03",
            ),
        )
        put(
            "ACR-GOUT-2020",
            MedicalSource(
                id = "ACR-GOUT-2020",
                title = "2020 American College of Rheumatology Guideline for the Management of Gout",
                publisher = "American College of Rheumatology",
                url = "https://pmc.ncbi.nlm.nih.gov/articles/PMC10563586/",
                publishedOrUpdated = "2020",
                verifiedOn = "2026-12-03",
            ),
        )
    }

    val foods: List<MoroccanFood> = listOf(
        food(
            id = "couscous-seven-vegetables",
            category = FoodCategory.TRADITIONAL_DISH,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.STARCHY_MIXED_DISH,
            ar = identity("كسكس بسبع خضار", "طبق من حبيبات الكسكس المطهوة على البخار مع خضار متنوعة ومرق؛ الوصفة والحصة تختلفان كثيراً.", "الكسكس", "سكسو"),
            ary = identity("كسكس بسبع خضاري", "طبق مغربي بحبيبات الكسكس مفورين مع خضرة ومرقة؛ الوصفة والكمية كيختلفو بزاف.", "الكسكس", "سكسو"),
            fr = identity("Couscous aux sept légumes", "Semoule de couscous cuite à la vapeur, légumes variés et bouillon ; recettes et portions varient beaucoup.", "couscous", "seksou"),
        ),
        food(
            id = "harira",
            category = FoodCategory.TRADITIONAL_DISH,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.STARCHY_MIXED_DISH,
            ar = identity("الحريرة", "حساء مغربي قد يجمع الطماطم والقطاني والدقيق واللحم أو الشعيرية حسب البيت والموسم.", "حريرة"),
            ary = identity("الحريرة", "شوربة مغربية تقدر تجمع مطيشة وقطاني ودقيق ولحم ولا شعرية على حساب الدار والموسم.", "حريرة"),
            fr = identity("Harira", "Soupe marocaine pouvant réunir tomate, légumineuses, farine, viande ou vermicelles selon la recette.", "soupe harira"),
        ),
        food(
            id = "zaalouk",
            category = FoodCategory.VEGETABLE,
            level = FoodGuidanceLevel.GREEN,
            profile = FoodGuidanceProfile.VEGETABLE_DISH,
            ar = identity("زعلوك", "سلطة مطهوة أساسها الباذنجان والطماطم والتوابل، وقد تختلف كمية الزيت والملح.", "الزعلوك", "باذنجان مطهو"),
            ary = identity("زعلوك", "سلطة مطيبة أساسها الدنجال ومطيشة والعطرية، وكمية الزيت والملحة كتبدل.", "الزعلوك", "الدنجال"),
            fr = identity("Zaalouk", "Salade cuite à base d’aubergine, tomate et épices ; la quantité d’huile et de sel varie.", "salade d'aubergine", "zalouk"),
        ),
        food(
            id = "taktouka",
            category = FoodCategory.VEGETABLE,
            level = FoodGuidanceLevel.GREEN,
            profile = FoodGuidanceProfile.VEGETABLE_DISH,
            ar = identity("تكتوكة", "سلطة مغربية مطهوة من الفلفل والطماطم والتوابل مع زيت يختلف حسب التحضير.", "التكتوكة", "فلفل وطماطم"),
            ary = identity("تكتوكة", "سلطة مغربية مطيبة بالفلفة ومطيشة والعطرية مع زيت كيختلف على حساب التحضير.", "التكتوكة", "الفلفة ومطيشة"),
            fr = identity("Taktouka", "Salade marocaine cuite de poivrons, tomates et épices, avec une quantité d’huile variable.", "salade de poivrons"),
        ),
        food(
            id = "meat-olive-tagine",
            category = FoodCategory.TRADITIONAL_DISH,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.RED_MEAT_DISH,
            ar = identity("طاجين اللحم والزيتون", "لحم مطهو ببطء مع الزيتون والتوابل؛ كمية اللحم والدهن والملح والخبز المرافق مهمة.", "طاجين اللحم", "اللحم بالزيتون"),
            ary = identity("طاجين اللحم والزيتون", "لحم مطيب بشوية مع الزيتون والعطرية؛ كمية اللحم والشحمة والملحة والخبز اللي معاه مهمة.", "طاجين اللحم", "اللحم بالزيتون"),
            fr = identity("Tajine de viande aux olives", "Viande mijotée avec olives et épices ; viande, gras, sel et pain d’accompagnement comptent.", "tajine viande", "viande aux olives"),
        ),
        food(
            id = "rfissa",
            category = FoodCategory.TRADITIONAL_DISH,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.RICH_STARCH,
            ar = identity("الرفيسة", "طبق من الدجاج والعدس وقطع المسمن أو التريد مع المرق؛ يجمع نشويات ودهوناً ومكونات عدة.", "رفيسة", "تريد بالدجاج"),
            ary = identity("الرفيسة", "طبق بالدجاج والعدس وقطع المسمن ولا التريد مع المرقة؛ كيجمع النشويات والدهون ومكونات خرين.", "رفيسة", "التريد بالدجاج"),
            fr = identity("Rfissa", "Poulet, lentilles et morceaux de msemen ou trid avec bouillon ; plat riche en plusieurs composantes.", "trid au poulet"),
        ),
        food(
            id = "moroccan-bread",
            category = FoodCategory.BREAD_GRAIN,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.REFINED_STARCH,
            ar = identity("الخبز المغربي", "خبز دائري يُحضّر من دقيق أبيض أو كامل أو خليط منهما، ويؤكل غالباً مع الأطباق.", "خبز الدار", "الخبز"),
            ary = identity("الخبز المغربي", "خبز مدور كيتدار بالدقيق البيض ولا الكامل ولا خليط، وكيتاكل غالباً مع الطواجن.", "خبز الدار", "الخبز"),
            fr = identity("Pain marocain", "Pain rond préparé avec farine blanche, complète ou mélangée, souvent servi avec les plats.", "khobz", "pain maison"),
        ),
        food(
            id = "msemen",
            category = FoodCategory.BREAD_GRAIN,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.RICH_STARCH,
            ar = identity("المسمن", "فطيرة مورقة من الدقيق والسميد تُطوى مع الزيت أو الزبدة؛ الإضافات الحلوة تغيّر الوجبة.", "رغايف", "ملوي"),
            ary = identity("المسمن", "رغيفة مورقة بالدقيق والسميدة كتطوى بالزيت ولا الزبدة؛ العسل ولا الإضافات الحلوة كيبدلو الوجبة.", "رغايف", "ملوي"),
            fr = identity("Msemen", "Crêpe feuilletée de farine et semoule, pliée avec huile ou beurre ; les garnitures sucrées comptent.", "rghaif", "crêpe feuilletée"),
        ),
        food(
            id = "bissara",
            category = FoodCategory.LEGUME,
            level = FoodGuidanceLevel.GREEN,
            profile = FoodGuidanceProfile.LEGUME,
            ar = identity("البيصارة", "حساء أو هريس من الفول اليابس أو الجلبانة اليابسة، يقدم أحياناً بزيت الزيتون والخبز.", "بيصارة", "هريس الفول"),
            ary = identity("البيصارة", "شوربة ولا هريس بالفول اليابس ولا الجلبانة اليابسة، كتجي مرات بزيت الزيتون والخبز.", "بيصارة", "هريس الفول"),
            fr = identity("Bissara", "Soupe ou purée de fèves ou pois cassés, parfois servie avec huile d’olive et pain.", "purée de fèves", "bessara"),
        ),
        food(
            id = "lentils",
            category = FoodCategory.LEGUME,
            level = FoodGuidanceLevel.GREEN,
            profile = FoodGuidanceProfile.LEGUME,
            ar = identity("العدس", "قطاني مطهوة في المرق أو الصلصة، وقد تدخل في الحريرة والرفيسة وأطباق أخرى.", "عدس", "القطاني"),
            ary = identity("العدس", "قطاني مطيبة فالمرقة ولا الصوص، وكتدخل فالحريرة والرفيسة وماكلات خرين.", "عدس", "القطاني"),
            fr = identity("Lentilles", "Légumineuses cuites en sauce ou bouillon, également présentes dans la harira et la rfissa.", "lentille", "légumineuse"),
        ),
        food(
            id = "chickpeas",
            category = FoodCategory.LEGUME,
            level = FoodGuidanceLevel.GREEN,
            profile = FoodGuidanceProfile.LEGUME,
            ar = identity("الحمص", "من القطاني ويستعمل في الكسكس والحريرة والسلطات وأطباق مطهوة متنوعة.", "حمص", "القطاني"),
            ary = identity("الحمص", "من القطاني وكيدخل فالكسكس والحريرة والسلطات وماكلات مطيبة مختلفة.", "حمص", "القطاني"),
            fr = identity("Pois chiches", "Légumineuse utilisée dans le couscous, la harira, les salades et de nombreux plats cuits.", "pois chiche", "légumineuse"),
        ),
        food(
            id = "sardines",
            category = FoodCategory.PROTEIN,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.OILY_FISH,
            ar = identity("السردين", "سمك دهني شائع بالمغرب، يؤكل مشوياً أو مطهواً أو مقلياً أو محشواً.", "سردين", "سمك أزرق"),
            ary = identity("السردين", "حوت دهني معروف فالمغرب، كيتاكل مشوي ولا مطيب ولا مقلي ولا معمر.", "سردين", "الحوت الأزرق"),
            fr = identity("Sardines", "Poisson gras courant au Maroc, servi grillé, cuit, frit ou farci.", "sardine", "poisson gras"),
        ),
        food(
            id = "chicken",
            category = FoodCategory.PROTEIN,
            level = FoodGuidanceLevel.GREEN,
            profile = FoodGuidanceProfile.LEAN_PROTEIN,
            ar = identity("الدجاج", "مصدر بروتين يدخل في الطواجن والكسكس والرفيسة؛ الجلد والصلصة وطريقة الطبخ تغيّر الطبق.", "دجاج", "لحم الدجاج"),
            ary = identity("الدجاج", "مصدر بروتين كيدخل فالطواجن والكسكس والرفيسة؛ الجلد والمرقة وطريقة الطياب كيبدلو الطبق.", "دجاج", "لحم الدجاج"),
            fr = identity("Poulet", "Source de protéines des tajines, couscous et rfissa ; peau, sauce et cuisson modifient le plat.", "volaille", "poulet marocain"),
        ),
        food(
            id = "organ-meats",
            category = FoodCategory.PROTEIN,
            level = FoodGuidanceLevel.RED,
            profile = FoodGuidanceProfile.ORGAN_MEAT,
            ar = identity("أحشاء الذبيحة", "الكبد والكلى والقلب وأحشاء أخرى تؤكل في أطباق أو أسياخ؛ تحتاج حذراً خاصاً مع النقرس.", "الكبد", "الكلى", "القلب", "الدوارة"),
            ary = identity("الدوارة والأحشاء", "الكبدة والكلاوي والقلب وأحشاء خرين كيتاكلو فالطواجن ولا القطبان؛ خاص الحذر خصوصاً مع النقرس.", "الكبدة", "الكلاوي", "القلب", "الدوارة"),
            fr = identity("Abats", "Foie, rognons, cœur et autres abats servis en plats ou brochettes ; prudence particulière avec la goutte.", "foie", "rognons", "cœur", "douara"),
        ),
        food(
            id = "eggs",
            category = FoodCategory.DAIRY_EGG,
            level = FoodGuidanceLevel.GREEN,
            profile = FoodGuidanceProfile.EGG_OR_PLAIN_DAIRY,
            ar = identity("البيض", "يؤكل مسلوقاً أو مطهواً في الطاجين أو مقلياً؛ الدهون والملح والمرافق تختلف.", "بيض", "البيض المسلوق"),
            ary = identity("البيض", "كيتاكل مسلوق ولا فالطاجين ولا مقلي؛ الذهون والملحة والخبز اللي معاه كيختلفو.", "بيض", "البيض مسلوق"),
            fr = identity("Œufs", "Servis durs, cuits au tajine ou frits ; matières grasses, sel et accompagnements varient.", "oeufs", "œuf dur"),
        ),
        food(
            id = "olive-oil",
            category = FoodCategory.FAT_NUT,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.FAT_DENSE,
            ar = identity("زيت الزيتون", "دهن غير مشبع شائع في الطبخ والسلطات والبيصارة؛ الكمية تظل مهمة.", "زيت بلدية", "الزيتون"),
            ary = identity("زيت الزيتون", "ذهن غير مشبع معروف فالطياب والسلطات والبيصارة؛ الكمية كتبقى مهمة.", "الزيت البلدية", "الزيتون"),
            fr = identity("Huile d’olive", "Matière grasse insaturée utilisée en cuisson, salade et bissara ; la quantité reste importante.", "huile d'olive", "huile d’olive marocaine"),
        ),
        food(
            id = "amlou",
            category = FoodCategory.FAT_NUT,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.FAT_DENSE,
            ar = identity("أملو", "معجون مغربي من اللوز وزيت الأركان، ويضاف إليه العسل في وصفات كثيرة.", "أملو باللوز", "أركان"),
            ary = identity("أملو", "معجون مغربي باللوز وزيت أركان، وكيتزاد ليه العسل فبزاف ديال الوصفات.", "أملو باللوز", "أركان"),
            fr = identity("Amlou", "Pâte marocaine d’amandes et d’huile d’argan, souvent préparée avec du miel.", "amlou aux amandes", "argan"),
        ),
        food(
            id = "dates",
            category = FoodCategory.FRUIT,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.FRUIT,
            ar = identity("التمر", "فاكهة مجففة حلوة تؤكل وحدها أو مع الحليب وتقدم كثيراً في رمضان والمناسبات.", "تمر", "البلح"),
            ary = identity("التمر", "فاكهة يابسة وحلوة كتتاكل بوحدها ولا مع الحليب وكتكون بزاف فرمضان والمناسبات.", "تمر", "البلح"),
            fr = identity("Dattes", "Fruit séché sucré, consommé seul ou avec du lait, fréquent pendant le Ramadan et les fêtes.", "datte", "fruit séché"),
        ),
        food(
            id = "honey",
            category = FoodCategory.SWEET,
            level = FoodGuidanceLevel.RED,
            profile = FoodGuidanceProfile.FREE_SUGAR,
            ar = identity("العسل", "مُحلٍّ يستعمل مع الخبز والمسمن والحلويات؛ كونه طبيعياً لا يلغي كونه سكراً حراً.", "عسل", "العسل الحر"),
            ary = identity("العسل", "مُحلي كيتاكل مع الخبز والمسمن والحلوة؛ طبيعي ما كتعنيش بلا سكر حر.", "عسل", "العسل الحر"),
            fr = identity("Miel", "Produit sucrant servi avec pain, msemen et pâtisseries ; naturel ne veut pas dire sans sucres libres.", "miel pur", "sucre libre"),
        ),
        food(
            id = "sweet-mint-tea",
            category = FoodCategory.DRINK,
            level = FoodGuidanceLevel.RED,
            profile = FoodGuidanceProfile.SWEET_DRINK,
            ar = identity("الشاي بالنعناع المحلى", "شاي أخضر بالنعناع قد يضاف إليه كثير من السكر؛ يمكن طلبه دون سكر أو أقل حلاوة.", "أتاي", "الشاي المغربي", "الشاي الحلو"),
            ary = identity("أتاي بالنعناع ومحلى", "أتاي خضر بالنعناع كيقدر يكون فيه السكر بزاف؛ تقدر تطلبو بلا سكر ولا ناقص حلاوة.", "أتاي", "الشاي المغربي", "أتاي حلو"),
            fr = identity("Thé à la menthe sucré", "Thé vert à la menthe parfois très sucré ; il peut être demandé sans sucre ou moins sucré.", "thé marocain", "atay", "thé sucré"),
        ),
        food(
            id = "sweetened-soft-drinks",
            category = FoodCategory.DRINK,
            level = FoodGuidanceLevel.RED,
            profile = FoodGuidanceProfile.SWEET_DRINK,
            ar = identity("المشروبات الغازية المحلاة", "مشروبات تحتوي عادة سكراً مضافاً ولا تعطي شبع الطعام الكامل؛ النسخة غير المحلاة تختلف.", "الصودا", "مشروب غازي", "كوكا"),
            ary = identity("المشروبات الغازية المحلاة", "مشروبات فيهم غالباً السكر المضاف وما كيشبعوش بحال الماكلة؛ النسخة بلا سكر مختلفة.", "الصودا", "مشروب غازي", "كوكا"),
            fr = identity("Boissons gazeuses sucrées", "Boissons généralement riches en sucre ajouté et peu rassasiantes ; la version non sucrée est différente.", "soda", "boisson sucrée", "limonade"),
        ),
        food(
            id = "fruit-juice",
            category = FoodCategory.DRINK,
            level = FoodGuidanceLevel.RED,
            profile = FoodGuidanceProfile.SWEET_DRINK,
            ar = identity("عصير الفاكهة", "حتى دون سكر مضاف، يحتوي العصير سكريات حرة ويفتقد بنية الفاكهة الكاملة.", "عصير", "عصير البرتقال", "جوس"),
            ary = identity("عصير الفواكه", "حتى إلا ما تزادش ليه السكر، العصير فيه سكريات حرة وماشي بحال الفاكهة كاملة.", "عصير", "عصير الليمون", "جوس"),
            fr = identity("Jus de fruits", "Même sans sucre ajouté, le jus apporte des sucres libres et n’a pas la structure du fruit entier.", "jus", "jus d'orange", "pur jus"),
        ),
        food(
            id = "plain-yogurt",
            category = FoodCategory.DAIRY_EGG,
            level = FoodGuidanceLevel.GREEN,
            profile = FoodGuidanceProfile.EGG_OR_PLAIN_DAIRY,
            ar = identity("الزبادي الطبيعي", "منتج لبني مخمر بلا سكر مضاف؛ تحقق من الملصق لأن الأنواع المنكهة والمحلاة تختلف.", "ياغورت طبيعي", "لبن مخمر"),
            ary = identity("الياغورت طبيعي", "منتوج ديال الحليب مخمر وبلا سكر مضاف؛ شوف اللاصقة حيث المنكه والمحلى مختلف.", "ياغورت طبيعي", "لبن مخمر"),
            fr = identity("Yaourt nature", "Produit laitier fermenté sans sucre ajouté ; vérifier l’étiquette car les versions aromatisées diffèrent.", "yogourt nature", "lait fermenté"),
        ),
        food(
            id = "unsalted-nuts",
            category = FoodCategory.FAT_NUT,
            level = FoodGuidanceLevel.ORANGE,
            profile = FoodGuidanceProfile.FAT_DENSE,
            ar = identity("المكسرات غير المملحة", "لوز أو جوز أو فستق بلا ملح أو سكر مضاف؛ مغذية لكن مركزة الطاقة.", "اللوز", "الجوز", "الفستق", "مكسرات"),
            ary = identity("الفواكه الجافة بلا ملحة", "لوز ولا كركاع ولا بيستاش بلا ملحة ولا سكر مضاف؛ مغذيين ولكن مركزين فالطاقة.", "اللوز", "الكركاع", "البيستاش", "المكسرات"),
            fr = identity("Fruits à coque non salés", "Amandes, noix ou pistaches sans sel ni sucre ajouté ; nutritifs mais concentrés en énergie.", "amandes", "noix", "pistaches"),
        ),
    ) + MoroccanFoodCatalogBatch2.foods + MoroccanFoodCatalogBatch3.foods +
        MoroccanFoodCatalogBatch4.foods + MoroccanFoodCatalogBatch5.foods

    fun food(id: String): MoroccanFood? = foods.firstOrNull { it.id == id }

    private fun food(
        id: String,
        category: FoodCategory,
        level: FoodGuidanceLevel,
        profile: FoodGuidanceProfile,
        ar: LocalizedFoodIdentity,
        ary: LocalizedFoodIdentity,
        fr: LocalizedFoodIdentity,
    ) = MoroccanFood(
        id = id,
        category = category,
        guidanceLevel = level,
        guidanceProfile = profile,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = sharedSourceIds,
        translations = mapOf(
            AppLanguage.ARABIC to ar,
            AppLanguage.DARIJA to ary,
            AppLanguage.FRENCH to fr,
        ),
    )

    private fun identity(
        name: String,
        description: String,
        vararg aliases: String,
    ) = LocalizedFoodIdentity(name, aliases.toList(), description)
}
