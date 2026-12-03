package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ArticleSection
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import com.yasserdev.sehti.domain.model.EducationTopic
import com.yasserdev.sehti.domain.model.HealthArticle
import com.yasserdev.sehti.domain.model.LocalizedArticle
import com.yasserdev.sehti.domain.model.MedicalSource

internal object EducationCatalogBatch4 {
    val sources = listOf(
        MedicalSource(
            id = "IDF-DIAB-FASTING",
            title = "Diabetes and Fasting",
            publisher = "International Diabetes Federation",
            url = "https://idf.org/managing-diabetes/fasting/",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "IDF-DAR-SAFE-FAST",
            title = "Diabetes and Ramadan: Guide to a Safe Fast",
            publisher = "International Diabetes Federation and Diabetes & Ramadan International Alliance",
            url = "https://media.idf.org/media/uploads/2024/08/DAR-guide-to-safe-fast-EN.pdf",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
    )

    val articles = listOf(
        diabetesDailyCareSleepAndStress(),
        goutPurinesWeightAndPrevention(),
        combinedMealPlanning(),
        combinedProteinDairyAndKidneys(),
        combinedWeightAndExtremeDiets(),
        combinedRamadanFasting(),
    )

    private fun diabetesDailyCareSleepAndStress() = HealthArticle(
        id = "diabetes-daily-care-sleep-and-stress",
        topic = EducationTopic.DIABETES,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-DIAB-HEALTHY-LIVING", "NIDDK-DIAB-HEART", "NIDDK-DIAB-FOOT"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "العناية اليومية والنوم والضغط النفسي مع السكري",
                summary = "عادات مرنة تساعد المتابعة من دون لوم أو برنامج واحد لكل الناس.",
                keywords = listOf("النوم", "الضغط النفسي", "العادات اليومية", "التدخين", "المتابعة"),
                sections = listOf(
                    ArticleSection(
                        "الخطة اليومية شخصية",
                        "قد تجمع الخطة بين الدواء الموصوف، والقياس عندما ينصح به الفريق، ووجبات منتظمة، ونشاط مناسب، وفحص القدمين. يختلف التوقيت والتكرار حسب نوع السكري والأدوية والعمر والعمل والحمل والحالة الصحية؛ لا يضع Sehti جدولاً طبياً موحداً.",
                    ),
                    ArticleSection(
                        "النوم والضغط النفسي جزء من الصحة",
                        "قد يؤثر النوم القليل أو المضطرب والضغط النفسي في المزاج والطاقة والقدرة على إدارة السكري، وقد يؤثران في سكر الدم. جرّب روتيناً هادئاً يناسبك واطلب المساعدة إذا استمر الأرق أو القلق أو الحزن؛ هذه ليست علامة على الفشل.",
                    ),
                    ArticleSection(
                        "عادات تقلل المخاطر",
                        "تجنب التدخين واطلب دعماً للإقلاع، وراجع فحوص العينين والكليتين والقلب والقدمين حسب مواعيد فريقك. لا تؤجل الاستشارة عند جرح قدم، أو تغير مفاجئ في الرؤية، أو ألم صدر، أو أعراض جديدة. العادات تدعم العلاج ولا تستبدله.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "العناية اليومية والنعاس والستريس مع السكري",
                summary = "عادات مرنة كتعاون المتابعة بلا لوم وبلا برنامج واحد للناس كاملين.",
                keywords = listOf("النعاس", "الستريس", "العادات اليومية", "التدخين", "المتابعة"),
                sections = listOf(
                    ArticleSection(
                        "الخطة اليومية ديال كل واحد",
                        "الخطة تقدر تجمع الدوا الموصوف، والقياس ملي ينصح به الطاقم، وماكلة منتظمة، وحركة مناسبة، ومراقبة الرجلين. الوقت والتكرار كيتبدلو على حساب نوع السكري والدوا والعمر والخدمة والحمل والحالة الصحية؛ Sehti ما كيحطش جدول طبي واحد للجميع.",
                    ),
                    ArticleSection(
                        "النعاس والستريس داخلين فالصحة",
                        "قلة النعاس ولا النعاس مقطع والستريس يقدرو يأثرو على النفسية والطاقة والقدرة على تدبير السكري، ويقدرو يأثرو على السكر. جرب روتين هادئ كيناسبك وطلب المساعدة إلا بقا الأرق ولا القلق ولا الحزن؛ هاد الشي ماشي فشل.",
                    ),
                    ArticleSection(
                        "عادات كتعاون تنقص الخطر",
                        "بعد على التدخين وطلب المساعدة باش تحبس، وتبع فحوصات العينين والكلاوي والقلب والرجلين فالمواعيد اللي عطاك الطاقم. ما تأخرش النصيحة مع جرح فالرجل ولا تبدل فجأة فالنظر ولا وجع الصدر ولا أعراض جداد. العادات كتعاون العلاج وما كتعوضوش.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Soins quotidiens, sommeil et stress avec le diabète",
                summary = "Des habitudes souples pour soutenir le suivi, sans culpabilité ni programme identique pour tous.",
                keywords = listOf("sommeil", "stress", "habitudes", "tabac", "suivi"),
                sections = listOf(
                    ArticleSection(
                        "Une routine individualisée",
                        "Le plan peut associer traitement prescrit, mesures conseillées par l’équipe, repas réguliers, activité adaptée et inspection des pieds. Horaires et fréquence dépendent du type de diabète, des médicaments, de l’âge, du travail, d’une grossesse et de la santé ; Sehti ne fixe pas de calendrier médical universel.",
                    ),
                    ArticleSection(
                        "Sommeil et stress comptent aussi",
                        "Un sommeil insuffisant ou perturbé et le stress peuvent affecter l’humeur, l’énergie, l’autogestion et parfois la glycémie. Cherchez une routine apaisante réaliste et demandez de l’aide si insomnie, anxiété ou tristesse persistent ; ce n’est pas un échec personnel.",
                    ),
                    ArticleSection(
                        "Réduire les risques au quotidien",
                        "Évitez le tabac et demandez un accompagnement pour arrêter. Suivez les contrôles des yeux, reins, cœur et pieds au rythme défini par votre équipe. Plaie du pied, changement soudain de vision, douleur thoracique ou nouveau symptôme justifient un avis sans attendre. Les habitudes soutiennent le traitement, elles ne le remplacent pas.",
                    ),
                ),
            ),
        ),
    )

    private fun goutPurinesWeightAndPrevention() = HealthArticle(
        id = "gout-purines-weight-and-prevention",
        topic = EducationTopic.GOUT,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NICE-GOUT-NG219", "NIAMS-GOUT-2023", "NHS-GOUT"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "البيورينات والوزن والوقاية من نوبات النقرس",
                summary = "دور الغذاء والوزن من دون قوائم منع مطلقة أو وعود بالشفاء.",
                keywords = listOf("البيورينات", "الوزن", "الوقاية", "المشروبات المحلاة", "حمية النقرس"),
                sections = listOf(
                    ArticleSection(
                        "لا توجد حمية واحدة تمنع النوبات",
                        "لا تكفي الأدلة للقول إن حمية محددة تمنع كل نوبات النقرس أو تخفض اليورات عند الجميع. قد يناقش الفريق تقليل الكحول والمشروبات المحلاة واللحوم الحمراء والأحشاء وبعض المأكولات البحرية ضمن غذاء متوازن، لكن لا تجعل قائمة طعام تشخيصاً ولا تمنع مجموعات كاملة من نفسك.",
                    ),
                    ArticleSection(
                        "إنقاص الوزن يكون تدريجياً وعند الحاجة",
                        "إذا كان الوزن الزائد يؤثر في صحتك فقد تساعد خطة تدريجية مستدامة، لكن الوزن ليس مقياساً للأخلاق ولا يحتاج كل شخص إلى إنقاصه. تجنب الحميات القاسية والسريعة؛ ناقش الخطة مع مهني، خصوصاً مع السكري أو الحمل أو مرض الكلى أو القلب.",
                    ),
                    ArticleSection(
                        "الوقاية أكثر من الطعام",
                        "تشمل الوقاية أخذ علاج خفض اليورات كما وصف، ومراجعة القياسات والأدوية، ونشاطاً مناسباً خارج النوبة، وسوائل وفق خطة الكلى والقلب. الغذاء يدعم الرعاية لكنه لا يستبدل العلاج الموصوف عند النوبات المتكررة أو التوفات، ولا يثبت أن وجبة واحدة سببت نوبة بعينها.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "البيورينات والوزن والوقاية من نوبات النقرس",
                summary = "الدور ديال الماكلة والوزن بلا لوائح منع مطلقة وبلا وعود بالشفاء.",
                keywords = listOf("البيورينات", "الوزن", "الوقاية", "المشروبات المحلاة", "رجيم النقرس"),
                sections = listOf(
                    ArticleSection(
                        "ما كاينش رجيم واحد كيمنع النوبات",
                        "الدليل ما كافيش باش نقولو رجيم معين كيمنع نوبات النقرس كاملة ولا كيهبط اليورات عند كلشي. الطاقم يقدر يناقش تنقيص الكحول والمشروبات المحلاة واللحم الحمر والدوارة وشي حوت فوسط ماكلة متوازنة، ولكن ما تخليش لائحة ماكلة تشخصك وما تحيدش مجموعات كاملة بوحدك.",
                    ),
                    ArticleSection(
                        "تنقيص الوزن يكون بشوية وإلا كان محتاج",
                        "إلا كان الوزن الزايد كيأثر على صحتك تقدر تعاون خطة تدريجية كتقدر تكمل عليها، ولكن الوزن ماشي حكم على الشخص وماشي كل واحد خاصو ينقص. بعد على الرجيم القاصح والسريع وناقش الخطة مع مهني، خصوصاً مع السكري ولا الحمل ولا مرض الكلاوي ولا القلب.",
                    ),
                    ArticleSection(
                        "الوقاية ماشي غير الماكلة",
                        "الوقاية كتدخل فيها دوا تنقيص اليورات كيف توصف، ومراجعة القياسات والدوا، وحركة مناسبة برا النوبة، والما على حساب خطة الكلاوي والقلب. الماكلة كتعاون العناية وما كتعوضش العلاج مع النوبات الكثار ولا التوفات، وما كتثبتش أن وجبة وحدة سببت نوبة معينة.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Purines, poids et prévention des crises de goutte",
                summary = "La place de l’alimentation et du poids, sans interdits absolus ni promesse de guérison.",
                keywords = listOf("purines", "poids", "prévention", "boissons sucrées", "régime goutte"),
                sections = listOf(
                    ArticleSection(
                        "Aucun régime unique ne prévient toutes les crises",
                        "Les preuves ne suffisent pas à affirmer qu’un régime précis prévient toutes les crises ou abaisse l’urate chez tous. L’équipe peut proposer de réduire alcool, boissons sucrées, viande rouge, abats et certains fruits de mer dans une alimentation équilibrée ; une liste d’aliments ne pose pas le diagnostic et ne justifie pas d’exclure seul des groupes entiers.",
                    ),
                    ArticleSection(
                        "Une évolution du poids progressive, si indiquée",
                        "Si un excès de poids affecte votre santé, une démarche progressive et durable peut aider. Le poids n’est ni une faute ni un objectif identique pour tous. Évitez les régimes brutaux ou rapides et préparez le plan avec un professionnel, surtout avec diabète, grossesse, maladie rénale ou cardiaque.",
                    ),
                    ArticleSection(
                        "La prévention dépasse l’alimentation",
                        "Elle comprend le traitement hypouricémiant pris comme prescrit, la révision des résultats et médicaments, une activité adaptée hors crise et les liquides permis par le plan rénal ou cardiaque. L’alimentation soutient les soins mais ne remplace pas le traitement des crises répétées ou tophus, et un repas isolé ne prouve pas la cause d’une crise.",
                    ),
                ),
            ),
        ),
    )

    private fun combinedMealPlanning() = HealthArticle(
        id = "diabetes-gout-meal-planning",
        topic = EducationTopic.COMBINED,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-DIAB-HEALTHY-LIVING", "NIAMS-GOUT-2023", "NICE-GOUT-NG219", "NIDDK-CKD-LIQUIDS"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "تخطيط الوجبات مع السكري والنقرس",
                summary = "طريقة عملية لبناء وجبة مرنة تراعي الكربوهيدرات والبيورينات والأدوية والكليتين.",
                keywords = listOf("تخطيط الوجبات", "الحصص", "الكربوهيدرات", "البيورينات", "طبق متوازن"),
                sections = listOf(
                    ArticleSection(
                        "ابدأ بتوازن يمكن رؤيته",
                        "يمكن استعمال الطبق كأداة مرنة: خضروات غير نشوية، وجزء من الحبوب الكاملة أو البقول أو نشويات أخرى، ومصدر بروتين مناسب، مع فاكهة أو لبن حسب الخطة. ليست هذه وصفة أو حصة ثابتة؛ الكمية والتوقيت يتبعان دواء السكري والقياسات والشهية والثقافة والميزانية.",
                    ),
                    ArticleSection(
                        "احسب الصورة الكاملة لا اسماً واحداً",
                        "ترفع الكربوهيدرات سكر الدم بدرجات تختلف حسب النوع والكمية والوجبة، بينما ترتبط بعض الأغذية الغنية بالبيورينات بالنقرس لدى بعض الناس. لا تحذف الفاكهة أو البقول أو كل البروتينات تلقائياً؛ انتبه إلى الحصة والمشروبات المحلاة وطريقة الطهي ومجموع الوجبة.",
                    ),
                    ArticleSection(
                        "خطط حول العلاج والكليتين",
                        "تأخير وجبة أو تقليل الكربوهيدرات قد يحتاج خطة مختلفة مع الإنسولين أو بعض الأدوية. مرض الكلى قد يغير البروتين والبوتاسيوم والفوسفور والصوديوم والسوائل، لذلك لا تنسخ خطة شخص آخر. اختصاصي التغذية والفريق المعالج يستطيعان تكييف أطباق مغربية تحبها.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "تخطيط الماكلة مع السكري والنقرس",
                summary = "طريقة عملية باش تبني وجبة مرنة كترد البال للنشويات والبيورينات والدوا والكلاوي.",
                keywords = listOf("تخطيط الماكلة", "الحصة", "النشويات", "البيورينات", "طبق متوازن"),
                sections = listOf(
                    ArticleSection(
                        "بدا بتوازن باين فالطبق",
                        "تقدر تستعمل الطبق كوسيلة مرنة: خضرة ماشي نشوية، وجزء ديال الحبوب الكاملة ولا القطاني ولا نشويات خرين، ومصدر بروتين مناسب، مع الفاكهة ولا اللبن على حساب الخطة. هادي ماشي وصفة ولا حصة ثابتة؛ الكمية والوقت تابعين لدوا السكري والقياسات والشهية والعادات والميزانية.",
                    ),
                    ArticleSection(
                        "شوف الوجبة كاملة ماشي اسم واحد",
                        "النشويات كترفع السكر على حساب النوع والكمية والوجبة، وشي ماكولات فيهم البيورينات يقدرو يرتبطو بالنقرس عند شي ناس. ما تحيدش الفاكهة ولا القطاني ولا البروتين كامل بوحدك؛ رد البال للحصة والمشروبات المحلاة وطريقة الطياب ومجموع الوجبة.",
                    ),
                    ArticleSection(
                        "خطط مع الدوا والكلاوي",
                        "تأخير وجبة ولا تنقيص النشويات يقدر يحتاج خطة أخرى مع الإنسولين ولا شي دوا. مرض الكلاوي يقدر يبدل البروتين والبوتاسيوم والفوسفور والملح والما، وما خاصكش تنسخ خطة ديال شي حد. أخصائي التغذية والطاقم يقدرو يكيفو الماكلة المغربية اللي كتعجبك.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Planifier les repas avec diabète et goutte",
                summary = "Une méthode souple qui tient compte des glucides, purines, médicaments et reins.",
                keywords = listOf("planification", "portions", "glucides", "purines", "assiette équilibrée"),
                sections = listOf(
                    ArticleSection(
                        "Commencer par un équilibre visible",
                        "L’assiette peut servir de repère souple : légumes non féculents, une part de céréales complètes, légumineuses ou autre féculent, et une protéine adaptée, avec fruit ou laitage selon le plan. Ce n’est ni une ordonnance ni une portion fixe ; quantité et horaire dépendent des médicaments, mesures, appétit, culture et budget.",
                    ),
                    ArticleSection(
                        "Regarder l’ensemble, pas un seul aliment",
                        "Les glucides influencent la glycémie selon leur type, quantité et le reste du repas, tandis que certains aliments riches en purines peuvent compter dans la goutte chez certaines personnes. N’excluez pas automatiquement fruits, légumineuses ou toutes les protéines ; considérez portion, boissons sucrées, cuisson et repas complet.",
                    ),
                    ArticleSection(
                        "Planifier autour du traitement et des reins",
                        "Retarder un repas ou réduire les glucides peut demander un plan différent avec l’insuline ou certains médicaments. Une maladie rénale peut modifier protéines, potassium, phosphore, sodium et liquides : ne copiez pas le plan d’une autre personne. Un diététicien et l’équipe peuvent adapter les plats marocains que vous aimez.",
                    ),
                ),
            ),
        ),
    )

    private fun combinedProteinDairyAndKidneys() = HealthArticle(
        id = "diabetes-gout-protein-dairy-and-kidneys",
        topic = EducationTopic.COMBINED,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-DIAB-HEALTHY-LIVING", "NIAMS-GOUT-2023", "NIDDK-CKD-LIQUIDS"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "البروتين والألبان وصحة الكليتين",
                summary = "اختيارات متنوعة من دون منع كل اللحوم أو البقول أو الحليب، مع تكييف مرض الكلى.",
                keywords = listOf("البروتين", "الحليب", "اللبن", "البقول", "مرض الكلى"),
                sections = listOf(
                    ArticleSection(
                        "نوّع مصادر البروتين",
                        "قد تشمل الخيارات البيض والدجاج ومقادير مناسبة من السمك والبقول والمكسرات ومنتجات الصويا، مع تقليل الأحشاء واللحوم الحمراء وبعض المأكولات البحرية حسب خطة النقرس. البقول تحتوي كربوهيدرات أيضاً، لذلك تُحسب داخل الوجبة بدلاً من وصفها بأنها مجانية أو ممنوعة.",
                    ),
                    ArticleSection(
                        "يمكن أن تدخل الألبان في الخطة",
                        "قد يناسب الحليب أو اللبن الطبيعي غير المحلى أو الجبن بعض الأشخاص، مع الانتباه إلى الكربوهيدرات والدسم والملح والحصة. لا تعالج الألبان النقرس أو السكري، ولا تناسب الجميع بسبب الحساسية أو عدم التحمل أو تفضيلات الطعام.",
                    ),
                    ArticleSection(
                        "مرض الكلى يغيّر القاعدة",
                        "قد يحتاج بعض المصابين بمرض الكلى إلى تعديل كمية البروتين أو مصادره والفوسفور والبوتاسيوم والسوائل، بينما قد تختلف الحاجة مع غسيل الكلى. تقليل البروتين أكثر من اللازم قد يسبب سوء تغذية؛ لا تضع حداً بنفسك واطلب خطة من اختصاصي تغذية كلوية أو الفريق المعالج.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "البروتين والحليب وصحة الكلاوي",
                summary = "اختيارات متنوعة بلا ما تحيد اللحم ولا القطاني ولا الحليب كاملين، مع تكييف مرض الكلاوي.",
                keywords = listOf("البروتين", "الحليب", "اللبن", "القطاني", "مرض الكلاوي"),
                sections = listOf(
                    ArticleSection(
                        "نوع مصادر البروتين",
                        "الاختيارات تقدر تدخل فيها البيض والدجاج وكمية مناسبة من الحوت والقطاني واللوزيات ومنتوجات الصوجا، مع تنقيص الدوارة واللحم الحمر وشي حوت على حساب خطة النقرس. القطاني فيهم النشويات حتى هما، وكيحسبو فالوجبة بلا ما نقولو عليهم حرين ولا ممنوعين.",
                    ),
                    ArticleSection(
                        "الحليب يقدر يدخل فالخطة",
                        "الحليب ولا اللبن الطبيعي بلا سكر ولا الجبن يقدرو يناسبو شي ناس، مع الانتباه للنشويات والدسم والملح والحصة. الحليب ما كيعالجش النقرس ولا السكري وما كيناسبش كلشي بسبب الحساسية ولا عدم التحمل ولا الاختيارات ديال الماكلة.",
                    ),
                    ArticleSection(
                        "مرض الكلاوي كيبدل القاعدة",
                        "شي ناس بمرض الكلاوي يقدرو يحتاجو يبدلو كمية البروتين ولا المصدر والفوسفور والبوتاسيوم والما، والحاجة كتختلف مع تصفية الدم. تنقيص البروتين بزاف يقدر يدير سوء التغذية؛ ما تحطش الحد بوحدك وطلب خطة من أخصائي تغذية الكلاوي ولا الطاقم.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Protéines, laitages et santé rénale",
                summary = "Varier sans supprimer toutes les viandes, légumineuses ou laitages, avec adaptation rénale.",
                keywords = listOf("protéines", "lait", "yaourt", "légumineuses", "maladie rénale"),
                sections = listOf(
                    ArticleSection(
                        "Varier les sources de protéines",
                        "Les choix peuvent inclure œufs, volaille, portions adaptées de poisson, légumineuses, noix et soja, en réduisant abats, viande rouge et certains fruits de mer selon le plan de goutte. Les légumineuses apportent aussi des glucides : elles se comptent dans le repas au lieu d’être dites gratuites ou interdites.",
                    ),
                    ArticleSection(
                        "Les laitages peuvent avoir une place",
                        "Lait, yaourt nature non sucré ou fromage peuvent convenir à certaines personnes en considérant glucides, matières grasses, sel et portion. Ils ne traitent ni goutte ni diabète et ne conviennent pas à tous en cas d’allergie, d’intolérance ou selon les préférences.",
                    ),
                    ArticleSection(
                        "La maladie rénale change les repères",
                        "Certaines personnes doivent adapter quantité ou sources de protéines, phosphore, potassium et liquides, tandis que les besoins peuvent différer sous dialyse. Une restriction excessive expose à la dénutrition : ne fixez pas seul une limite et demandez un plan à un diététicien rénal ou à l’équipe.",
                    ),
                ),
            ),
        ),
    )

    private fun combinedWeightAndExtremeDiets() = HealthArticle(
        id = "diabetes-gout-weight-and-extreme-diets",
        topic = EducationTopic.COMBINED,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-DIAB-HEALTHY-LIVING", "NIAMS-GOUT-2023", "NICE-GOUT-NG219", "NHS-GOUT", "IDF-DIAB-FASTING"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "الوزن والحميات القاسية مع السكري والنقرس",
                summary = "تغيير تدريجي بلا لوم، ولماذا تحتاج الحميات السريعة والصيام الطويل إلى مراجعة طبية.",
                keywords = listOf("الوزن", "حمية قاسية", "صيام طويل", "حمية قليلة الكربوهيدرات", "إنقاص الوزن"),
                sections = listOf(
                    ArticleSection(
                        "الصحة أهم من رقم الميزان",
                        "قد يفيد الوصول إلى وزن صحي بعض الأشخاص، لكن الحاجة والهدف والطريقة فردية. ركز على عادات قابلة للاستمرار ونوم ونشاط مناسبين بدلاً من اللوم أو الوعود السريعة. الحمل والعمر والمرض والأدوية قد تجعل إنقاص الوزن غير مناسب أو تحتاج إشرافاً خاصاً.",
                    ),
                    ArticleSection(
                        "تجنب الحلول القاسية من نفسك",
                        "الحميات السريعة جداً أو الصيام الطويل أو خفض الكربوهيدرات بقوة قد يغير السكر والسوائل والوجبات اللازمة للأدوية، كما تنصح مصادر النقرس بتجنب الحميات الصادمة. لا يعني اسم الحمية أنها آمنة للكليتين أو القلب، ولا توجد حمية تشفي السكري أو النقرس.",
                    ),
                    ArticleSection(
                        "ابن خطة يمكن متابعتها",
                        "إذا كان التغيير مناسباً لك فليكن تدريجياً مع وجبات متوازنة وحركة حسب القدرة ومراجعة القياسات والأدوية. اسأل من يصف الدواء قبل تغيير توقيت الأكل، واستعن باختصاصي تغذية عند الإمكان. أوقف التجربة واطلب المساعدة مع هبوط السكر أو القيء أو الدوخة الشديدة أو الجفاف أو تدهور النقرس.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "الوزن والرجيم القاصح مع السكري والنقرس",
                summary = "تبديل بشوية بلا لوم، وعلاش الرجيم السريع والصيام الطويل خاصهم مراجعة طبية.",
                keywords = listOf("الوزن", "رجيم قاصح", "الصيام الطويل", "تنقيص النشويات", "تنقيص الوزن"),
                sections = listOf(
                    ArticleSection(
                        "الصحة أهم من رقم الميزان",
                        "الوصول لوزن صحي يقدر ينفع شي ناس، ولكن الحاجة والهدف والطريقة ديال كل واحد. ركز على عادات تقدر تكمل عليها والنعاس والحركة المناسبة بلا لوم وبلا وعود سريعة. الحمل والعمر والمرض والدوا يقدرو يخليو تنقيص الوزن ما مناسبش ولا خاصو متابعة خاصة.",
                    ),
                    ArticleSection(
                        "ما تديرش الحلول القاصحين بوحدك",
                        "الرجيم السريع بزاف ولا الصيام الطويل ولا تنقيص النشويات بقوة يقدرو يبدلو السكر والما والوجبات اللي محتاجها الدوا، ومصادر النقرس كتنصح تبعد على الرجيم الصادم. اسم الرجيم ما كيعنيش آمن للكلاوي ولا القلب، وما كاين حتى رجيم كيشفي السكري ولا النقرس.",
                    ),
                    ArticleSection(
                        "بني خطة تقدر تتبعها",
                        "إلا كان التبديل مناسب ليك خليه بشوية مع ماكلة متوازنة وحركة على حساب القدرة ومراجعة القياسات والدوا. سول اللي وصف الدوا قبل ما تبدل وقت الماكلة، واستعن بأخصائي تغذية إلا أمكن. وقف التجربة وطلب المساعدة مع هبوط السكر ولا القيء ولا الدوخة القوية ولا الجفاف ولا تدهور النقرس.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Poids et régimes extrêmes avec diabète et goutte",
                summary = "Évoluer progressivement sans culpabilité et encadrer régimes rapides ou jeûnes prolongés.",
                keywords = listOf("poids", "régime extrême", "jeûne prolongé", "très pauvre en glucides", "perte de poids"),
                sections = listOf(
                    ArticleSection(
                        "La santé compte plus qu’un chiffre",
                        "Atteindre un poids favorable peut aider certaines personnes, mais besoin, objectif et méthode sont individuels. Privilégiez habitudes durables, sommeil et activité adaptée plutôt que culpabilité ou promesse rapide. Grossesse, âge, maladie et traitements peuvent rendre une perte inadaptée ou exiger un suivi particulier.",
                    ),
                    ArticleSection(
                        "Ne pas entreprendre seul une méthode extrême",
                        "Régime très rapide, jeûne prolongé ou forte réduction des glucides peuvent modifier glycémie, liquides et repas nécessaires aux médicaments ; les sources sur la goutte déconseillent aussi les régimes brutaux. Le nom d’un régime ne garantit pas sa sécurité rénale ou cardiaque, et aucun régime ne guérit diabète ou goutte.",
                    ),
                    ArticleSection(
                        "Construire un plan tenable",
                        "Si le changement vous convient, avancez progressivement avec repas équilibrés, activité selon vos capacités et révision des mesures et traitements. Consultez le prescripteur avant de changer les horaires alimentaires et un diététicien si possible. Arrêtez l’essai et demandez de l’aide en cas d’hypoglycémie, vomissements, vertige intense, déshydratation ou aggravation de la goutte.",
                    ),
                ),
            ),
        ),
    )

    private fun combinedRamadanFasting() = HealthArticle(
        id = "diabetes-gout-ramadan-fasting",
        topic = EducationTopic.COMBINED,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("IDF-DIAB-FASTING", "IDF-DAR-SAFE-FAST", "NIDDK-CKD-LIQUIDS", "NIAMS-GOUT-2023", "NIDDK-DIAB-MEDICINES"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "صيام رمضان مع السكري والنقرس",
                summary = "التقييم قبل رمضان وخطة مكتوبة للقياس والدواء والغذاء والسوائل ومتى توقف الصيام.",
                keywords = listOf("رمضان", "الصيام", "الإفطار", "السحور", "الجفاف"),
                sections = listOf(
                    ArticleSection(
                        "قيّم الخطر قبل رمضان",
                        "قد يكون الصيام خطراً على بعض المصابين بالسكري. اطلب تقييماً مبكراً يراعي نوع السكري، والإنسولين والأدوية، ونوبات الهبوط أو الحماض السابقة، والحمل، والعمر، والمرض الحاد، وصحة الكلى والقلب، والسيطرة على النقرس. لا يستطيع Sehti تحديد من يمكنه الصيام.",
                    ),
                    ArticleSection(
                        "خذ خطة مكتوبة ولا تغيّر الدواء بنفسك",
                        "اتفق مع الفريق على القياس ومراقبة الأعراض وتوقيت العلاج ومتى يجب قطع الصيام وطلب المساعدة. لا تؤخر أو تضاعف أو توقف دواء السكري أو النقرس من نفسك. علامات الهبوط أو الارتفاع الشديد أو الحماض الكيتوني أو الجفاف أو القيء أو تدهور سريع تعني اتباع خطة الأمان فوراً وعدم مواصلة الصيام رغم المرض.",
                    ),
                    ArticleSection(
                        "وازن السحور والإفطار والسوائل",
                        "إذا وافق الفريق على الصيام فخطط لسحور وإفطار متوازنين، وانتبه للحصص والحلويات والمشروبات المحلاة والوجبات الكبيرة. عوض السوائل بين المغرب والفجر فقط ضمن الخطة المسموحة للكلى والقلب. ألم مفصل حاد أو حمى أو عدم القدرة على الشرب يحتاج تقييماً، وليس تجربة علاج منزلي بالصيام.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "صيام رمضان مع السكري والنقرس",
                summary = "التقييم قبل رمضان وخطة مكتوبة للقياس والدوا والماكلة والما وفاش توقف الصيام.",
                keywords = listOf("رمضان", "الصيام", "الفطور", "السحور", "الجفاف"),
                sections = listOf(
                    ArticleSection(
                        "قيم الخطر قبل رمضان",
                        "الصيام يقدر يكون خطر على شي ناس بالسكري. طلب تقييم بكري كيرد البال لنوع السكري والإنسولين والدوا، وهبوط السكر ولا الحموضة من قبل، والحمل والعمر والمرض الحاد، وصحة الكلاوي والقلب، واش النقرس متحكم فيه. Sehti ما يقدرش يقرر شكون يقدر يصوم.",
                    ),
                    ArticleSection(
                        "خد خطة مكتوبة وما تبدلش الدوا بوحدك",
                        "اتفق مع الطاقم على القياس ومراقبة العلامات ووقت العلاج وفاش خاص توقف الصيام وتطلب المساعدة. ما تأخرش ولا تضاعف ولا توقف دوا السكري ولا النقرس من راسك. علامات الهبوط ولا الطلوع الخطير ولا الحموضة ولا الجفاف ولا القيء ولا تدهور سريع كتعني تبع خطة الأمان دابا وما تكملش الصيام وانت مريض.",
                    ),
                    ArticleSection(
                        "وازن السحور والفطور والما",
                        "إلا وافق الطاقم على الصيام خطط لسحور وفطور متوازنين، ورد البال للحصص والحلوى والمشروبات المحلاة والوجبات الكبار. عوض الما بين المغرب والفجر غير على حساب خطة الكلاوي والقلب. وجع حاد فالمفصل ولا السخانة ولا ما قدرتش تشرب كيحتاج تقييم، ماشي تجربة علاج فالدّار بالصيام.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Jeûne du Ramadan avec diabète et goutte",
                summary = "Évaluation avant Ramadan et plan écrit pour mesures, médicaments, repas, liquides et arrêt du jeûne.",
                keywords = listOf("Ramadan", "jeûne", "iftar", "suhoor", "déshydratation"),
                sections = listOf(
                    ArticleSection(
                        "Évaluer le risque avant Ramadan",
                        "Le jeûne peut être dangereux pour certaines personnes diabétiques. Demandez tôt une évaluation tenant compte du type de diabète, de l’insuline et des médicaments, d’anciennes hypoglycémies ou acidocétoses, de la grossesse, de l’âge, d’une maladie aiguë, des reins, du cœur et du contrôle de la goutte. Sehti ne peut pas décider qui peut jeûner.",
                    ),
                    ArticleSection(
                        "Obtenir un plan écrit sans modifier seul le traitement",
                        "Convenez avec l’équipe des mesures, symptômes à surveiller, horaires de traitement et situations où interrompre le jeûne et demander de l’aide. Ne retardez, doublez ni arrêtez seul un médicament du diabète ou de la goutte. Signes d’hypoglycémie, hyperglycémie sévère, acidocétose, déshydratation, vomissements ou aggravation rapide imposent d’appliquer immédiatement le plan de sécurité et de ne pas poursuivre malade.",
                    ),
                    ArticleSection(
                        "Équilibrer suhoor, iftar et liquides",
                        "Si l’équipe valide le jeûne, prévoyez suhoor et iftar équilibrés en surveillant portions, desserts, boissons sucrées et repas très copieux. Compensez les liquides entre le coucher du soleil et l’aube uniquement dans les limites du plan rénal ou cardiaque. Articulation très douloureuse, fièvre ou impossibilité de boire demandent une évaluation, pas un traitement maison par le jeûne.",
                    ),
                ),
            ),
        ),
    )
}
