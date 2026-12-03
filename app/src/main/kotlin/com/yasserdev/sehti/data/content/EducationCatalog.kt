package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ArticleSection
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import com.yasserdev.sehti.domain.model.EducationTopic
import com.yasserdev.sehti.domain.model.HealthArticle
import com.yasserdev.sehti.domain.model.LocalizedArticle
import com.yasserdev.sehti.domain.model.MedicalSource

object EducationCatalog {
    val sources: Map<String, MedicalSource> = (listOf(
        MedicalSource(
            id = "WHO-DIAB-2026",
            title = "Diabetes",
            publisher = "World Health Organization",
            url = "https://www.who.int/news-room/fact-sheets/detail/diabetes/",
            publishedOrUpdated = "2026-11-11",
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NIDDK-HYPO",
            title = "Low Blood Glucose (Hypoglycemia)",
            publisher = "National Institute of Diabetes and Digestive and Kidney Diseases",
            url = "https://www.niddk.nih.gov/health-information/diabetes/overview/preventing-problems/low-blood-glucose-hypoglycemia",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NIDDK-DIAB-FOOT",
            title = "Diabetes & Foot Problems",
            publisher = "National Institute of Diabetes and Digestive and Kidney Diseases",
            url = "https://www.niddk.nih.gov/health-information/diabetes/overview/preventing-problems/foot-problems",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NICE-GOUT-NG219",
            title = "Gout: diagnosis and management — Recommendations (NG219)",
            publisher = "National Institute for Health and Care Excellence",
            url = "https://www.nice.org.uk/guidance/ng219/chapter/Recommendations",
            publishedOrUpdated = "2022-06-09",
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NHS-GOUT",
            title = "Gout",
            publisher = "National Health Service",
            url = "https://www.nhs.uk/conditions/gout/",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "ACR-GOUT-FACT-2025",
            title = "Gout — Patient Fact Sheet",
            publisher = "American College of Rheumatology",
            url = "https://rheumatology.org/Portals/0/Files/Gout-Fact-Sheet.pdf",
            publishedOrUpdated = "2025-02",
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NIDDK-CKD-LIQUIDS",
            title = "Healthy Eating for Adults with Chronic Kidney Disease",
            publisher = "National Institute of Diabetes and Digestive and Kidney Diseases",
            url = "https://www.niddk.nih.gov/health-information/kidney-disease/chronic-kidney-disease-ckd/healthy-eating-adults-chronic-kidney-disease",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
    ) + EducationCatalogBatch2.sources + EducationCatalogBatch3.sources + EducationCatalogBatch4.sources).associateBy(MedicalSource::id)

    val articles: List<HealthArticle> = listOf(
        diabetesOverview(),
        diabetesHypoglycemia(),
        diabetesFootCare(),
        goutOverview(),
        goutFlareAndRedFlags(),
        combinedKidneyAndHydration(),
    ) + EducationCatalogBatch2.articles + EducationCatalogBatch3.articles + EducationCatalogBatch4.articles

    fun article(id: String): HealthArticle? = articles.firstOrNull { it.id == id }

    private fun diabetesOverview() = HealthArticle(
        id = "diabetes-overview",
        topic = EducationTopic.DIABETES,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("WHO-DIAB-2026"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "ما هو داء السكري؟",
                summary = "تعريف مبسط للسكري وأنواعه وأعراضه ولماذا تختلف الخطة من شخص لآخر.",
                keywords = listOf("السكري", "الأنسولين", "النوع الأول", "النوع الثاني", "الأعراض"),
                sections = listOf(
                    ArticleSection(
                        "الفكرة الأساسية",
                        "داء السكري مرض مزمن يحدث عندما لا ينتج البنكرياس ما يكفي من الأنسولين أو عندما لا يستعمل الجسم الأنسولين بفعالية. الأنسولين يساعد على تنظيم الغلوكوز في الدم، وارتفاع الغلوكوز مدة طويلة قد يضر الأعصاب والأوعية وأعضاء أخرى.",
                    ),
                    ArticleSection(
                        "الأنواع ليست متشابهة",
                        "النوع الأول والنوع الثاني وسكري الحمل حالات مختلفة، وقد تختلف الأدوية والمراقبة والمخاطر بينها. لا يفترض تطبيق Sehti نوع السكري لديك، ولا يمكن للأعراض وحدها أن تؤكد التشخيص.",
                    ),
                    ArticleSection(
                        "أعراض تستحق التقييم",
                        "قد تشمل الأعراض العطش الشديد، كثرة التبول، تشوش الرؤية، التعب أو نقص الوزن دون قصد. قد تكون أعراض النوع الثاني خفيفة لسنوات. اطلب تقييماً مهنياً، واتبع خطة الفحوص والعلاج التي وضعتها مع فريقك الصحي.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "شنو هو السكري؟",
                summary = "شرح بسيط للسكري والأنواع والأعراض وعلاش الخطة كتبدّل من واحد لواحد.",
                keywords = listOf("السكري", "الأنسولين", "النوع الأول", "النوع الثاني", "الأعراض"),
                sections = listOf(
                    ArticleSection(
                        "الفكرة الأساسية",
                        "السكري مرض مزمن كيوقع ملي البنكرياس ما كينتجش الأنسولين كفاية ولا ملي الجسم ما كيستعملوش مزيان. الأنسولين كيساعد ينظم السكر فالدم، وبقاء السكر طالع مدة طويلة يقدر يضر الأعصاب والعروق وأعضاء أخرى.",
                    ),
                    ArticleSection(
                        "الأنواع ماشي بحال بحال",
                        "النوع الأول والنوع الثاني وسكري الحمل حالات مختلفة، وحتى الدوا والمراقبة والمخاطر يقدرو يختلفو. Sehti ما كيفترضش شنو النوع اللي عندك، والأعراض بوحدها ما كتأكدش التشخيص.",
                    ),
                    ArticleSection(
                        "أعراض خاصها تقييم",
                        "من الأعراض الممكنة العطش بزاف، التبول بزاف، الغشاوة فالعينين، العياء ولا نقصان فالوزن بلا قصد. فالنوع الثاني تقدر الأعراض تبقى خفيفة سنين. طلب تقييم طبي وتبع خطة التحاليل والعلاج اللي درتي مع الطاقم الصحي.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Qu’est-ce que le diabète ?",
                summary = "Une introduction simple aux types de diabète, aux symptômes et aux soins individualisés.",
                keywords = listOf("diabète", "insuline", "type 1", "type 2", "symptômes"),
                sections = listOf(
                    ArticleSection(
                        "L’idée essentielle",
                        "Le diabète est une maladie chronique qui apparaît lorsque le pancréas ne produit pas assez d’insuline ou lorsque le corps n’utilise pas efficacement cette insuline. L’insuline aide à réguler le glucose sanguin ; une glycémie élevée pendant longtemps peut endommager les nerfs, les vaisseaux et d’autres organes.",
                    ),
                    ArticleSection(
                        "Les types ne sont pas interchangeables",
                        "Le diabète de type 1, le type 2 et le diabète gestationnel sont différents. Les médicaments, la surveillance et les risques peuvent varier. Sehti ne suppose pas votre type de diabète et des symptômes seuls ne confirment pas un diagnostic.",
                    ),
                    ArticleSection(
                        "Des symptômes à faire évaluer",
                        "Une soif importante, des urines plus fréquentes, une vision floue, de la fatigue ou une perte de poids involontaire peuvent survenir. Dans le type 2, les signes peuvent rester discrets pendant des années. Demandez une évaluation professionnelle et suivez le plan établi avec votre équipe soignante.",
                    ),
                ),
            ),
        ),
    )

    private fun diabetesHypoglycemia() = HealthArticle(
        id = "diabetes-hypoglycemia",
        topic = EducationTopic.DIABETES,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-HYPO"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "انخفاض سكر الدم",
                summary = "من قد يتعرض له، علاماته، ومتى يصبح طارئاً.",
                keywords = listOf("هبوط السكر", "نقص السكر", "الرجفة", "الوعي", "الإنسولين"),
                sections = listOf(
                    ArticleSection(
                        "من قد يتعرض له؟",
                        "يظهر انخفاض سكر الدم أكثر عند من يستعملون الأنسولين أو بعض أدوية السكري. بالنسبة إلى كثير من الناس يعني قراءة أقل من 70 mg/dL، لكن الحد والخطوات قد يختلفان؛ اعتمد الرقم وخطة العلاج اللذين أعطاهما لك فريقك الصحي.",
                    ),
                    ArticleSection(
                        "علامات ممكنة",
                        "قد تبدأ العلامات بسرعة وتشمل الرجفة، الجوع، التعب، الدوخة، الصداع، الخفقان، الارتباك أو صعوبة الرؤية والكلام. قد تختلف العلامات بين الأشخاص، وقد تقل القدرة على ملاحظتها بعد نوبات متكررة.",
                    ),
                    ArticleSection(
                        "متى يكون طارئاً؟",
                        "فقدان الوعي أو التشنج أو عدم القدرة على علاج النفس أو البلع بأمان يعني انخفاضاً شديداً يحتاج مساعدة فورية. لا تعط طعاماً أو شراباً لشخص فاقد الوعي. اتبع خطة الطوارئ الموصوفة واطلب خدمات الإسعاف.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "هبوط السكر فالدم",
                summary = "شكون يقدر يوقع ليه، العلامات، وفاش كيولي طارئ.",
                keywords = listOf("هبوط السكر", "نقص السكر", "الرعشة", "الوعي", "الأنسولين"),
                sections = listOf(
                    ArticleSection(
                        "شكون يقدر يوقع ليه؟",
                        "هبوط السكر كيوقع أكثر للي كياخدو الأنسولين ولا شي أدوية ديال السكري. عند بزاف ديال الناس كيكون أقل من 70 mg/dL، ولكن الرقم والخطوات يقدرو يختلفو؛ خدم غير بالحد والخطة اللي عطاك الطاقم الصحي.",
                    ),
                    ArticleSection(
                        "علامات ممكنة",
                        "العلامات تقدر تبدا بسرعة: الرعشة، الجوع، العياء، الدوخة، الصداع، ضربات القلب السريعين، التخليط ولا صعوبة فالشوف والهضرة. العلامات كتختلف من واحد لواحد وتقدر تولي صعيبة تتلاحظ من بعد نوبات متكررة.",
                    ),
                    ArticleSection(
                        "فاش كيولي طارئ؟",
                        "فقدان الوعي، التشنج، ولا إلا ما قدرش الشخص يعالج راسو ولا يبلع بأمان راه هبوط خطير خاصو المساعدة دابا. ما تعطي لا ماكلة لا شرب لواحد فاقد الوعي. تبع خطة الطوارئ الموصوفة وعيط للإسعاف.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Hypoglycémie",
                summary = "Les personnes exposées, les signes possibles et les situations d’urgence.",
                keywords = listOf("hypoglycémie", "sucre bas", "tremblements", "insuline", "urgence"),
                sections = listOf(
                    ArticleSection(
                        "Qui peut être concerné ?",
                        "L’hypoglycémie touche surtout les personnes qui prennent de l’insuline ou certains médicaments du diabète. Pour beaucoup, elle correspond à moins de 70 mg/dL, mais votre seuil et vos actions peuvent différer : utilisez uniquement le chiffre et le plan fournis par votre équipe soignante.",
                    ),
                    ArticleSection(
                        "Signes possibles",
                        "Les signes peuvent apparaître vite : tremblements, faim, fatigue, vertiges, mal de tête, palpitations, confusion ou difficulté à voir et parler clairement. Ils varient d’une personne à l’autre et peuvent devenir moins perceptibles après des épisodes répétés.",
                    ),
                    ArticleSection(
                        "Quand est-ce une urgence ?",
                        "Une perte de connaissance, une convulsion ou l’incapacité de se traiter ou d’avaler sans danger correspond à une hypoglycémie sévère nécessitant une aide immédiate. Ne donnez rien à boire ou à manger à une personne inconsciente. Suivez le plan d’urgence prescrit et appelez les secours.",
                    ),
                ),
            ),
        ),
    )

    private fun diabetesFootCare() = HealthArticle(
        id = "diabetes-foot-care",
        topic = EducationTopic.DIABETES,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-DIAB-FOOT"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "السكري والعناية بالقدمين",
                summary = "لماذا قد تمر الجروح دون ألم وكيف تساعد المراقبة اليومية.",
                keywords = listOf("القدم", "الجروح", "الأعصاب", "الدورة الدموية", "القرحة"),
                sections = listOf(
                    ArticleSection(
                        "لماذا تحتاج القدمان إلى الانتباه؟",
                        "قد يسبب السكري مع الوقت ضرراً في الأعصاب يقلل الإحساس، كما قد يضعف تدفق الدم ويبطئ التئام الجروح. لذلك قد لا يشعر الشخص بحصاة أو نفطة أو جرح صغير، ثم تتطور عدوى دون ألم واضح.",
                    ),
                    ArticleSection(
                        "فحص يومي بسيط",
                        "انظر إلى أعلى القدم وأسفلها وبين الأصابع حسب الخطة المتفق عليها مع فريقك الصحي. ابحث عن جرح، احمرار، نفطة، تورم أو بقعة دافئة. يمكن استعمال مرآة أو طلب مساعدة شخص موثوق إذا صعبت الرؤية.",
                    ),
                    ArticleSection(
                        "اطلب التقييم مبكراً",
                        "لا تتجاهل جرحاً أو نفطة أو تغيراً جديداً، ولا تعالج مسمار القدم بمواد كاوية من نفسك. اطلب تقييماً سريعاً عند وجود احمرار أو سخونة أو تورم أو إفرازات أو جرح لا يتحسن، وخاصة مع الحمى أو الشعور العام بالمرض.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "السكري والعناية بالرجلين",
                summary = "علاش الجرح يقدر يدوز بلا وجع وكيفاش المراقبة اليومية كتعاون.",
                keywords = listOf("الرجل", "الجرح", "الأعصاب", "الدورة الدموية", "القرحة"),
                sections = listOf(
                    ArticleSection(
                        "علاش خاص الانتباه للرجلين؟",
                        "مع الوقت السكري يقدر يضر الأعصاب وينقص الإحساس، ويقدر حتى ينقص جريان الدم ويبطّأ برا الجرح. بهاد السبب الواحد يقدر ما يحسش بحجرة فالصباط ولا نفطة ولا جرح صغير، والالتهاب يقدر يزيد بلا وجع واضح.",
                    ),
                    ArticleSection(
                        "مراقبة بسيطة كل نهار",
                        "شوف فوق وتحت الرجل وبين الصبيعات على حساب الخطة اللي درتي مع الطاقم الصحي. قلب على جرح، حمورة، نفطة، انتفاخ ولا بلاصة سخونة. استعمل مراية ولا طلب المساعدة من شي واحد كاتيق فيه إلا صعاب عليك تشوف.",
                    ),
                    ArticleSection(
                        "طلب التقييم بكري",
                        "ما تهملش جرح ولا نفطة ولا تبدل جديد، وما تستعملش مواد قوية على مسمار الرجل من راسك. طلب التقييم بسرعة إلا كان الاحمرار، السخونية، الانتفاخ، القيح ولا جرح ما كيبراش، خصوصاً مع السخانة ولا العياء العام.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Diabète et soins des pieds",
                summary = "Pourquoi une blessure peut passer inaperçue et comment l’inspection quotidienne aide.",
                keywords = listOf("pieds", "plaie", "nerfs", "circulation", "ulcère"),
                sections = listOf(
                    ArticleSection(
                        "Pourquoi surveiller les pieds ?",
                        "Avec le temps, le diabète peut endommager les nerfs et diminuer la sensibilité. Il peut aussi réduire la circulation et ralentir la cicatrisation. Une personne peut donc ne pas sentir un caillou, une ampoule ou une petite plaie qui risque ensuite de s’infecter.",
                    ),
                    ArticleSection(
                        "Une inspection quotidienne simple",
                        "Selon le plan convenu avec votre équipe soignante, regardez le dessus, la plante et l’espace entre les orteils. Recherchez une coupure, une rougeur, une ampoule, un gonflement ou une zone chaude. Utilisez un miroir ou demandez de l’aide si voir vos pieds est difficile.",
                    ),
                    ArticleSection(
                        "Demander un avis tôt",
                        "N’ignorez pas une plaie, une ampoule ou un changement récent et n’utilisez pas seul un produit corrosif sur un cor. Demandez rapidement un avis en cas de rougeur, chaleur, gonflement, écoulement ou plaie qui ne s’améliore pas, surtout avec fièvre ou malaise.",
                    ),
                ),
            ),
        ),
    )

    private fun goutOverview() = HealthArticle(
        id = "gout-overview",
        topic = EducationTopic.GOUT,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NICE-GOUT-NG219", "ACR-GOUT-FACT-2025"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "ما هو النقرس؟",
                summary = "شرح حمض اليوريك والنوبات والتشخيص والعلاج طويل المدى.",
                keywords = listOf("النقرس", "حمض اليوريك", "اليورات", "المفاصل", "العلاج"),
                sections = listOf(
                    ArticleSection(
                        "مرض التهابي في المفاصل",
                        "النقرس نوع من التهاب المفاصل يرتبط بتكوّن بلورات اليورات حول المفصل. قد تبدأ النوبة بسرعة، وغالباً بألم شديد مع سخونة وتورم واحمرار. إصبع القدم الكبير شائع، لكن مفاصل أخرى قد تتأثر.",
                    ),
                    ArticleSection(
                        "التشخيص ليس رقماً وحده",
                        "يأخذ المهني الصحي الأعراض والفحص والتاريخ الطبي وقياس اليورات في الحسبان. قد يلزم سحب سائل المفصل أو التصوير عندما يبقى التشخيص غير واضح. ارتفاع اليورات وحده لا يسمح لتطبيق بتأكيد النقرس.",
                    ),
                    ArticleSection(
                        "الخطة طويلة المدى فردية",
                        "النقرس حالة تستفيد من المتابعة على المدى الطويل. قد تشمل الخطة أدوية خافضة لليورات ومراقبة التحاليل وتعديلات في نمط الحياة حسب الشخص. الغذاء ونمط الحياة قد يساعدان، لكنهما لا يحلان محل الدواء الموصوف عند الحاجة.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "شنو هو النقرس؟",
                summary = "شرح حمض اليوريك والنوبات والتشخيص والعلاج على المدى الطويل.",
                keywords = listOf("النقرس", "حمض اليوريك", "اليورات", "المفاصل", "العلاج"),
                sections = listOf(
                    ArticleSection(
                        "التهاب فالمفاصل",
                        "النقرس نوع ديال التهاب المفاصل مرتبط بتجمع بلورات اليورات حدا المفصل. النوبة تقدر تبدا بسرعة بوجع قوي وسخونية وانتفاخ وحمورة. الصبع الكبير ديال الرجل شائع، ولكن مفاصل خرين يقدرو يتصابو.",
                    ),
                    ArticleSection(
                        "التشخيص ماشي رقم بوحدو",
                        "المهني الصحي كيشوف الأعراض والفحص والتاريخ الطبي وقياس اليورات كاملين. مرات كيحتاج سائل من المفصل ولا تصوير إلا بقى التشخيص ما واضحش. رقم حمض اليوريك بوحدو ما كيخليش التطبيق يأكد النقرس.",
                    ),
                    ArticleSection(
                        "الخطة الطويلة كتختلف",
                        "النقرس خاصو متابعة على المدى الطويل. الخطة تقدر تشمل دوا كيهبط اليورات ومراقبة التحاليل وتغييرات فالعادات على حساب كل واحد. الماكلة ونمط العيش يقدرو يعاونو، ولكن ما كيعوضوش الدوا الموصوف ملي كيكون ضروري.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Qu’est-ce que la goutte ?",
                summary = "L’acide urique, les crises, le diagnostic et la prise en charge à long terme.",
                keywords = listOf("goutte", "acide urique", "urate", "articulation", "traitement"),
                sections = listOf(
                    ArticleSection(
                        "Une maladie inflammatoire des articulations",
                        "La goutte est une forme d’arthrite liée à la formation de cristaux d’urate autour d’une articulation. Une crise peut commencer rapidement avec une douleur intense, de la chaleur, un gonflement et une rougeur. Le gros orteil est fréquent, mais d’autres articulations peuvent être touchées.",
                    ),
                    ArticleSection(
                        "Le diagnostic ne repose pas sur un chiffre seul",
                        "Le professionnel tient compte des symptômes, de l’examen, des antécédents et du taux d’urate. Une ponction du liquide articulaire ou une imagerie peut être nécessaire si le diagnostic reste incertain. Un taux élevé seul ne permet pas à une application de confirmer la goutte.",
                    ),
                    ArticleSection(
                        "Un plan de long terme individualisé",
                        "La goutte bénéficie d’un suivi durable. Le plan peut inclure un traitement abaissant l’urate, des contrôles biologiques et des changements de mode de vie adaptés à la personne. L’alimentation et le mode de vie peuvent soutenir le traitement, mais ne remplacent pas un médicament prescrit lorsqu’il est indiqué.",
                    ),
                ),
            ),
        ),
    )

    private fun goutFlareAndRedFlags() = HealthArticle(
        id = "gout-flare-and-red-flags",
        topic = EducationTopic.GOUT,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NICE-GOUT-NG219", "NHS-GOUT"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "نوبة النقرس والعلامات الخطرة",
                summary = "ما يمكن فعله حسب الخطة الموصوفة، ومتى يجب استبعاد التهاب المفصل الجرثومي بسرعة.",
                keywords = listOf("نوبة", "مفصل ساخن", "الحمى", "عدوى", "ثلج"),
                sections = listOf(
                    ArticleSection(
                        "أثناء النوبة",
                        "استعمل الدواء الموصوف للنوبة كما شرحه لك المهني الصحي. أرح المفصل وارفع الطرف إن أمكن. قد تساعد كمادة باردة ملفوفة في منشفة على الألم إلى جانب العلاج الموصوف. لا تبدأ دواءً جديداً ولا تغير الجرعة اعتماداً على التطبيق.",
                    ),
                    ArticleSection(
                        "السوائل ليست توصية واحدة للجميع",
                        "تجنب الجفاف، لكن لا تفرض على نفسك كمية كبيرة من الماء. إذا كان لديك مرض كلوي أو قلبي أو تقييد للسوائل، فاتبع الكمية التي حددها فريقك الصحي.",
                    ),
                    ArticleSection(
                        "متى تطلب مساعدة عاجلة؟",
                        "ألم وتورم مفاجئان في مفصل مع حمى أو قشعريرة أو شعور شديد بالمرض قد يعني عدوى داخل المفصل، وليس نوبة نقرس فقط. يحتاج ذلك تقييماً عاجلاً. اطلب المساعدة أيضاً إذا كانت هذه أول نوبة مشتبهة أو كان العلاج المعتاد لا يساعد.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "نوبة النقرس والعلامات الخطيرة",
                summary = "شنو تقدر تدير مع الخطة الموصوفة، وفاش خاص نستبعدو التهاب خطير فالمفصل بسرعة.",
                keywords = listOf("نوبة", "مفصل سخون", "السخانة", "التهاب", "الثلج"),
                sections = listOf(
                    ArticleSection(
                        "وسط النوبة",
                        "خد غير الدوا الموصوف للنوبة كيف شرح ليك المهني الصحي. ريّح المفصل وطلع الطرف إلا قدرت. كمادة باردة ملفوفة ففوطة تقدر تعاون على الوجع مع العلاج الموصوف. ما تبدا حتى دوا جديد وما تبدلش الجرعة على حساب التطبيق.",
                    ),
                    ArticleSection(
                        "الما ماشي نفس النصيحة للجميع",
                        "حاول ما تنشفش، ولكن ما تفرضش على راسك كمية كبيرة ديال الما. إلا كان عندك مرض فالكلاوي ولا القلب ولا تقييد فالسوائل، تبع الكمية اللي قالها ليك الطاقم الصحي.",
                    ),
                    ArticleSection(
                        "فاش خاص المساعدة بسرعة؟",
                        "وجع وانتفاخ جاو فجأة فمفصل مع السخانة ولا القشعريرة ولا عياء قوي يقدرو يكونو التهاب داخل المفصل، ماشي غير نوبة نقرس. خاص تقييم مستعجل. طلب المساعدة حتى إلا كانت هادي أول نوبة مشكوك فيها ولا العلاج المعتاد ما نفعش.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Crise de goutte et signes d’alerte",
                summary = "Les gestes compatibles avec votre plan prescrit et les signes d’une possible infection articulaire.",
                keywords = listOf("crise", "articulation chaude", "fièvre", "infection", "glace"),
                sections = listOf(
                    ArticleSection(
                        "Pendant une crise",
                        "Prenez uniquement le traitement de crise prescrit comme votre professionnel vous l’a expliqué. Reposez l’articulation et surélevez le membre si possible. Une poche froide enveloppée dans un linge peut aider la douleur en complément du traitement prescrit. Ne commencez aucun médicament et ne changez aucune dose à partir de l’application.",
                    ),
                    ArticleSection(
                        "Les liquides ne suivent pas une règle universelle",
                        "Évitez la déshydratation, mais ne vous imposez pas une grande quantité d’eau. En cas de maladie rénale ou cardiaque ou de restriction hydrique, suivez la quantité indiquée par votre équipe soignante.",
                    ),
                    ArticleSection(
                        "Quand demander une aide urgente ?",
                        "Une douleur et un gonflement soudains d’une articulation avec fièvre, frissons ou malaise important peuvent signaler une infection de l’articulation, pas seulement une crise de goutte. Cela exige une évaluation urgente. Consultez aussi pour une première crise suspectée ou si votre traitement habituel n’aide pas.",
                    ),
                ),
            ),
        ),
    )

    private fun combinedKidneyAndHydration() = HealthArticle(
        id = "diabetes-gout-kidney-hydration",
        topic = EducationTopic.COMBINED,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("WHO-DIAB-2026", "NICE-GOUT-NG219", "NIDDK-CKD-LIQUIDS"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "السكري والنقرس وصحة الكليتين",
                summary = "لماذا يجب أن تكون نصائح السوائل والغذاء والنشاط فردية عند اجتماع الحالتين.",
                keywords = listOf("السكري والنقرس", "الكلى", "السوائل", "الترطيب", "الصيام"),
                sections = listOf(
                    ArticleSection(
                        "لماذا نهتم بالكليتين؟",
                        "قد يؤثر السكري في الكليتين، ويرتبط النقرس وارتفاع اليورات أيضاً بمشكلات كلوية لدى بعض الأشخاص. وجود الحالتين لا يعني بالضرورة وجود مرض كلوي، لكنه يجعل متابعة وظائف الكلى والأدوية مع الفريق الصحي مهمة.",
                    ),
                    ArticleSection(
                        "لا يوجد هدف سوائل واحد للجميع",
                        "الجسم يحتاج السوائل، لكن بعض المصابين بمرض كلوي مزمن قد يحتاجون إلى حد فردي لأن الكليتين لا تتخلصان من السائل الزائد جيداً. لا يحدد Sehti كمية عامة؛ اتبع تعليمات طبيبك أو اختصاصي التغذية، وخاصة عند وجود تورم أو مرض قلبي.",
                    ),
                    ArticleSection(
                        "تجنب الحلول القصوى",
                        "التوازن أهم من قوائم المنع المطلقة. قد تحتاج أحجام الوجبات والكربوهيدرات والبروتينات والأدوية والنشاط والصيام إلى تعديل حسب نوع السكري ووظائف الكلى وعلاج النقرس. تجنب الحميات القاسية والصيام الطويل دون مناقشة الخطة مع فريقك الصحي.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "السكري والنقرس وصحة الكلاوي",
                summary = "علاش نصائح الما والماكلة والحركة خاصها تكون على حساب كل واحد ملي كيجتمعو الحالتين.",
                keywords = listOf("السكري والنقرس", "الكلاوي", "السوائل", "الما", "الصيام"),
                sections = listOf(
                    ArticleSection(
                        "علاش نهتمو بالكلاوي؟",
                        "السكري يقدر يأثر على الكلاوي، والنقرس وارتفاع اليورات حتى هما مرتبطين بمشاكل فالكلاوي عند شي ناس. وجود الحالتين ما كيعنيش بالضرورة مرض فالكلاوي، ولكن كيخلي متابعة الخدمة ديال الكلاوي والدوا مع الطاقم الصحي مهمة.",
                    ),
                    ArticleSection(
                        "ما كاينش هدف واحد ديال الما للجميع",
                        "الجسم محتاج السوائل، ولكن شي ناس عندهم مرض كلوي مزمن يقدرو يحتاجو حد خاص حيث الكلاوي ما كتحيدش السائل الزايد مزيان. Sehti ما كيحدد حتى كمية عامة؛ تبع الطبيب ولا أخصائي التغذية، خصوصاً إلا كان الانتفاخ ولا مرض فالقلب.",
                    ),
                    ArticleSection(
                        "بعد على الحلول القاصحين",
                        "التوازن حسن من لوائح المنع المطلق. حجم الوجبات والكربوهيدرات والبروتين والدوا والحركة والصيام يقدرو يحتاجو تبديل على حساب نوع السكري وخدمة الكلاوي وعلاج النقرس. بعد على الرجيم القاصح والصيام الطويل بلا ما تناقش الخطة مع الطاقم الصحي.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Diabète, goutte et santé rénale",
                summary = "Pourquoi les conseils sur les liquides, l’alimentation et l’activité doivent rester individualisés.",
                keywords = listOf("diabète et goutte", "reins", "liquides", "hydratation", "jeûne"),
                sections = listOf(
                    ArticleSection(
                        "Pourquoi parler des reins ?",
                        "Le diabète peut affecter les reins ; la goutte et un urate élevé sont aussi associés à des problèmes rénaux chez certaines personnes. Avoir les deux maladies ne signifie pas forcément avoir une maladie rénale, mais rend important le suivi de la fonction rénale et des médicaments avec l’équipe soignante.",
                    ),
                    ArticleSection(
                        "Il n’existe pas un objectif hydrique universel",
                        "Le corps a besoin de liquides, mais certaines personnes atteintes de maladie rénale chronique peuvent avoir besoin d’une limite individualisée, car les reins éliminent moins bien l’excès. Sehti ne fixe aucune quantité générale : suivez le médecin ou le diététicien, surtout en cas de gonflement ou de maladie cardiaque.",
                    ),
                    ArticleSection(
                        "Éviter les solutions extrêmes",
                        "L’équilibre compte davantage qu’une liste universelle d’interdits. Portions, glucides, protéines, médicaments, activité et jeûne peuvent devoir être adaptés au type de diabète, à la fonction rénale et au traitement de la goutte. Évitez les régimes extrêmes et le jeûne prolongé sans en discuter avec votre équipe soignante.",
                    ),
                ),
            ),
        ),
    )
}
