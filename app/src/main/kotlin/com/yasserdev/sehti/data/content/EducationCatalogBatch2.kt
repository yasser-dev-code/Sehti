package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ArticleSection
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import com.yasserdev.sehti.domain.model.EducationTopic
import com.yasserdev.sehti.domain.model.HealthArticle
import com.yasserdev.sehti.domain.model.LocalizedArticle
import com.yasserdev.sehti.domain.model.MedicalSource

internal object EducationCatalogBatch2 {
    val sources = listOf(
        MedicalSource(
            id = "NIDDK-A1C",
            title = "The A1C Test & Diabetes",
            publisher = "National Institute of Diabetes and Digestive and Kidney Diseases",
            url = "https://www.niddk.nih.gov/health-information/diagnostic-tests/a1c-test",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "CDC-GLUCOSE-MONITORING-2024",
            title = "Monitoring Your Blood Sugar",
            publisher = "Centers for Disease Control and Prevention",
            url = "https://www.cdc.gov/diabetes/diabetes-testing/monitoring-blood-sugar.html",
            publishedOrUpdated = "2024-05-15",
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "CDC-DKA-2024",
            title = "Diabetic Ketoacidosis",
            publisher = "Centers for Disease Control and Prevention",
            url = "https://www.cdc.gov/diabetes/about/diabetic-ketoacidosis.html",
            publishedOrUpdated = "2024-05-15",
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NIDDK-DIAB-HEALTHY-LIVING",
            title = "Healthy Living with Diabetes",
            publisher = "National Institute of Diabetes and Digestive and Kidney Diseases",
            url = "https://www.niddk.nih.gov/health-information/diabetes/overview/healthy-living-with-diabetes",
            publishedOrUpdated = "2023-10",
            verifiedOn = "2026-12-03",
        ),
    )

    val articles = listOf(
        diabetesMonitoringAndA1c(),
        diabetesHyperglycemiaAndDka(),
        goutLongTermTreatment(),
        combinedBalancedEating(),
    )

    private fun diabetesMonitoringAndA1c() = HealthArticle(
        id = "diabetes-monitoring-and-hba1c",
        topic = EducationTopic.DIABETES,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-A1C", "CDC-GLUCOSE-MONITORING-2024"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "مراقبة سكر الدم وفحص HbA1c",
                summary = "الفرق بين قراءة لحظية ومتوسط تقريبي لثلاثة أشهر، ولماذا تبقى الأهداف فردية.",
                keywords = listOf("مراقبة السكر", "HbA1c", "السكر التراكمي", "جهاز القياس", "الهدف"),
                sections = listOf(
                    ArticleSection(
                        "صورتان مختلفتان",
                        "قراءة جهاز القياس أو الحساس تصف لحظة محددة، وقد تتغير مع الطعام والنشاط والدواء والمرض. أما HbA1c فهو فحص دم يعطي صورة عن متوسط سكر الدم خلال نحو ثلاثة أشهر. الفحصان متكاملان، ولا يستخدم Sehti أيّاً منهما لتشخيص السكري.",
                    ),
                    ArticleSection(
                        "موعد القياس والهدف شخصيان",
                        "يحدد الفريق الصحي متى وكم مرة تقيس وما المجال المناسب لك. يتأثر ذلك بنوع السكري والأدوية والعمر والحمل والحالة الصحية وخطة العلاج. سجّل سياق القراءة لمناقشة الأنماط، ولا تغيّر جرعة أو دواء اعتماداً على التطبيق.",
                    ),
                    ArticleSection(
                        "قد يحتاج HbA1c إلى تفسير خاص",
                        "قد تؤثر بعض أنواع فقر الدم واضطرابات الهيموغلوبين وأمراض الكلى أو الكبد والحمل وفقد الدم أو نقله في دقة HbA1c. إذا لم يتوافق مع القراءات اليومية، ناقش الفرق مع الطبيب بدلاً من استنتاج معنى بمفردك.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "مراقبة السكر وتحليل HbA1c",
                summary = "الفرق بين قياس ديال اللحظة ومتوسط تقريبي ديال ثلاثة الشهور، وعلاش الهدف خاص بكل واحد.",
                keywords = listOf("مراقبة السكر", "HbA1c", "السكر التراكمي", "جهاز القياس", "الهدف"),
                sections = listOf(
                    ArticleSection(
                        "جوج صور مختلفين",
                        "قياس الجهاز ولا الحساس كيعطي السكر فواحد اللحظة، ويقدر يتبدل مع الماكلة والحركة والدوا والمرض. HbA1c تحليل دم كيعطي صورة على المتوسط ديال السكر فقرابة ثلاثة الشهور. بجوج كيكملو بعضياتهم، وSehti ما كيشخصش السكري بأي واحد فيهم.",
                    ),
                    ArticleSection(
                        "وقت القياس والهدف خاصين بكل واحد",
                        "الطاقم الصحي هو اللي كيحدد إمتى وشحال من مرة تقيس وشنو المجال المناسب ليك. هادشي كيتبدل على حساب نوع السكري والدوا والعمر والحمل والحالة الصحية وخطة العلاج. سجل شنو كان واقع مع القياس باش تناقش النمط، وما تبدل حتى جرعة ولا دوا بالتطبيق.",
                    ),
                    ArticleSection(
                        "HbA1c يقدر يحتاج تفسير خاص",
                        "شي أنواع ديال فقر الدم ومشاكل الهيموغلوبين ومرض الكلاوي ولا الكبد والحمل وفقدان الدم ولا نقله يقدرو يأثرو على دقة HbA1c. إلا ما توافقش مع القياسات اليومية، ناقش الفرق مع الطبيب وما تستنتجش بوحدك.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Surveillance glycémique et HbA1c",
                summary = "La différence entre une mesure ponctuelle et une moyenne approximative sur trois mois, avec des objectifs individualisés.",
                keywords = listOf("surveillance", "HbA1c", "hémoglobine glyquée", "lecteur", "objectif"),
                sections = listOf(
                    ArticleSection(
                        "Deux images différentes",
                        "Une mesure par lecteur ou capteur décrit un moment précis et peut varier avec les repas, l’activité, les médicaments ou la maladie. L’HbA1c est une analyse de sang qui renseigne sur la glycémie moyenne des trois derniers mois environ. Les deux se complètent ; Sehti n’utilise aucun résultat pour diagnostiquer un diabète.",
                    ),
                    ArticleSection(
                        "Fréquence et objectifs sont personnels",
                        "L’équipe soignante détermine quand mesurer, à quelle fréquence et quelle plage vous convient. Cela dépend notamment du type de diabète, des médicaments, de l’âge, d’une grossesse, de l’état de santé et du plan de soins. Notez le contexte pour discuter des tendances et ne modifiez jamais une dose à partir de l’application.",
                    ),
                    ArticleSection(
                        "L’HbA1c peut nécessiter une interprétation particulière",
                        "Certaines anémies, variantes de l’hémoglobine, maladies rénales ou hépatiques, la grossesse, une perte de sang ou une transfusion peuvent fausser l’HbA1c. Si elle ne correspond pas aux mesures quotidiennes, demandez au médecin d’expliquer l’écart au lieu de l’interpréter seul.",
                    ),
                ),
            ),
        ),
    )

    private fun diabetesHyperglycemiaAndDka() = HealthArticle(
        id = "diabetes-hyperglycemia-and-dka",
        topic = EducationTopic.DIABETES,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("CDC-DKA-2024"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "ارتفاع السكر والحماض الكيتوني",
                summary = "علامات قد تشير إلى الحماض الكيتوني ولماذا يحتاج إلى مساعدة طبية عاجلة.",
                keywords = listOf("ارتفاع السكر", "الحماض الكيتوني", "الكيتونات", "القيء", "التنفس"),
                sections = listOf(
                    ArticleSection(
                        "ما هو الحماض الكيتوني؟",
                        "قد يحدث الحماض الكيتوني السكري عندما لا يكفي الإنسولين لاستعمال الغلوكوز، فيستعمل الجسم الدهون وتتراكم الكيتونات. هو أكثر شيوعاً في السكري من النوع الأول، لكنه قد يحدث أيضاً في النوع الثاني، وقد يهدد الحياة.",
                    ),
                    ArticleSection(
                        "علامات لا ينبغي تجاهلها",
                        "العطش الشديد وكثرة التبول قد يسبقان تنفساً سريعاً وعميقاً، ورائحة فاكهية للنفس، وغثياناً أو قيئاً، وألم البطن، وجفافاً أو تعباً شديداً. لا يستطيع التطبيق التمييز بين الأسباب أو تأكيد الحماض الكيتوني.",
                    ),
                    ArticleSection(
                        "متى تتصرف بسرعة؟",
                        "اتبع خطة المرض وقياس الكيتونات التي أعطاها لك الفريق الصحي، وخذ الأدوية كما وُصفت ما لم يوجّهك مختص بخلاف ذلك. اطلب تقييماً عاجلاً عند ارتفاع الكيتونات أو صعوبة التنفس أو القيء الذي يمنع الاحتفاظ بالسوائل أو اجتماع عدة علامات. اتصل بخدمات الطوارئ المحلية إذا كانت الحالة شديدة.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "طلوع السكر والحموضة الكيتونية",
                summary = "علامات تقدر تدل على الحموضة الكيتونية وعلاش كتحتاج مساعدة طبية بسرعة.",
                keywords = listOf("طلوع السكر", "الحموضة الكيتونية", "الكيتونات", "القيء", "التنفس"),
                sections = listOf(
                    ArticleSection(
                        "شنو هي الحموضة الكيتونية؟",
                        "الحموضة الكيتونية ديال السكري تقدر توقع ملي الإنسولين ما كافيش باش الجسم يستعمل السكر، وكيبدا يستعمل الدهون وكتجمع الكيتونات. كتوقع أكثر فالنوع الأول ولكن تقدر توقع حتى فالنوع الثاني، وتقدر تكون خطيرة على الحياة.",
                    ),
                    ArticleSection(
                        "علامات ما خاصهاش تتهمّل",
                        "العطش بزاف وكثرة البول يقدرو يسبقو تنفس سريع وعميق، ريحة بحال الفواكه فالنفس، الغثيان ولا القيء، وجع الكرش، الجفاف ولا العيا القوي. التطبيق ما يقدرش يفرق بين الأسباب ولا يأكد الحموضة الكيتونية.",
                    ),
                    ArticleSection(
                        "إمتى خاصك تتحرك بسرعة؟",
                        "تبع خطة المرض وقياس الكيتونات اللي عطاك الطاقم الصحي، وخذ الدوا كيف توصف ليك إلا ما قالش المختص العكس. طلب التقييم المستعجل إلا طلعات الكيتونات، ولا صعاب عليك التنفس، ولا بقى القيء مانعك من السوائل، ولا تجمعو بزاف ديال العلامات. عيط للطوارئ المحلية إلا كانت الحالة قوية.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Hyperglycémie et acidocétose",
                summary = "Les signes pouvant évoquer une acidocétose et la raison d’une évaluation médicale urgente.",
                keywords = listOf("hyperglycémie", "acidocétose", "cétones", "vomissements", "respiration"),
                sections = listOf(
                    ArticleSection(
                        "Qu’est-ce que l’acidocétose ?",
                        "L’acidocétose diabétique peut apparaître lorsque l’insuline ne suffit pas à utiliser le glucose : le corps utilise alors les graisses et les cétones s’accumulent. Elle est plus fréquente dans le diabète de type 1, mais peut aussi survenir dans le type 2, et peut menacer la vie.",
                    ),
                    ArticleSection(
                        "Des signes à ne pas ignorer",
                        "Une soif intense et des urines fréquentes peuvent précéder une respiration rapide et profonde, une haleine fruitée, des nausées ou vomissements, une douleur abdominale, une bouche sèche ou une fatigue marquée. L’application ne peut ni distinguer les causes ni confirmer une acidocétose.",
                    ),
                    ArticleSection(
                        "Quand agir rapidement ?",
                        "Suivez le plan de maladie et de contrôle des cétones donné par votre équipe, et prenez les médicaments comme prescrits sauf consigne professionnelle contraire. Demandez une évaluation urgente en cas de cétones élevées, difficulté à respirer, vomissements empêchant de garder les liquides ou plusieurs signes associés. Appelez les secours locaux si l’état est sévère.",
                    ),
                ),
            ),
        ),
    )

    private fun goutLongTermTreatment() = HealthArticle(
        id = "gout-long-term-treatment",
        topic = EducationTopic.GOUT,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NICE-GOUT-NG219"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "المتابعة والعلاج الطويل الأمد للنقرس",
                summary = "لماذا لا تنتهي رعاية النقرس بانتهاء النوبة، وكيف يختلف العلاج من شخص لآخر.",
                keywords = listOf("علاج النقرس", "خفض اليورات", "المتابعة", "حمض اليوريك", "النوبات"),
                sections = listOf(
                    ArticleSection(
                        "المتابعة بعد النوبة",
                        "النقرس حالة طويلة الأمد مرتبطة بتراكم بلورات اليورات. بعد هدوء النوبة قد يراجع المختص مستوى اليورات، ووظائف الكلى، وعوامل القلب والأوعية، والأدوية، ويشرح خيارات الوقاية من نوبات أخرى.",
                    ),
                    ArticleSection(
                        "دواء خفض اليورات قرار طبي",
                        "قد يناقش الطبيب علاجاً طويل الأمد لخفض اليورات ويعدّل الجرعة تدريجياً وفق التحاليل والتحمل والأمراض المصاحبة. يكون العلاج عادة مستمراً حتى بعد الوصول إلى الهدف الطبي. لا تبدأه أو توقفه أو تغيّر جرعته من نفسك أو بسبب رقم في Sehti.",
                    ),
                    ArticleSection(
                        "الغذاء يدعم ولا يستبدل العلاج",
                        "توصي NICE بغذاء صحي متوازن، وتذكر أن الدليل لا يكفي لاعتبار حمية محددة مانعة للنوبات أو خافضة لليورات. إدارة الوزن والكحول قد تكون مهمة لبعض الأشخاص، لكنها لا تستبدل العلاج الموصوف ولا المتابعة، خاصة مع مرض الكلى أو أدوية أخرى.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "المتابعة والعلاج الطويل ديال النقرس",
                summary = "علاش العناية بالنقرس ما كتساليش ملي كتسالي النوبة، وكيفاش العلاج كيختلف بين الناس.",
                keywords = listOf("علاج النقرس", "تنقيص اليورات", "المتابعة", "حمض اليوريك", "النوبات"),
                sections = listOf(
                    ArticleSection(
                        "المتابعة من بعد النوبة",
                        "النقرس حالة طويلة مرتبطة بتجمع بلورات اليورات. من بعد ما تهدأ النوبة، المختص يقدر يراجع مستوى اليورات وخدمة الكلاوي وعوامل القلب والدوا، ويشرح طرق الوقاية من نوبات خرين.",
                    ),
                    ArticleSection(
                        "دوا تنقيص اليورات قرار طبي",
                        "الطبيب يقدر يناقش علاج طويل لتنقيص اليورات ويبدل الجرعة بشوية على حساب التحاليل والتحمل والأمراض المرافقة. غالباً العلاج كيبقى مستمر حتى من بعد الوصول للهدف الطبي. ما تبداش ولا تحبس ولا تبدل الجرعة بوحدك ولا بسبب رقم فـSehti.",
                    ),
                    ArticleSection(
                        "الماكلة كتعاون وما كتعوضش العلاج",
                        "NICE كتنصح بماكلة صحية ومتوازنة، وكتقول الدليل ما كافيش باش نقولو رجيم محدد كيمنع النوبات ولا كيهبط اليورات. الوزن والكحول يقدرو يكونو مهمين عند شي ناس، ولكن ما كيعوضوش الدوا الموصوف والمتابعة، خصوصاً مع مرض الكلاوي ولا دوايات خرين.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Suivi et traitement de fond de la goutte",
                summary = "Pourquoi les soins continuent après la crise et pourquoi le traitement doit rester individualisé.",
                keywords = listOf("traitement de fond", "baisse de l’urate", "suivi", "acide urique", "crises"),
                sections = listOf(
                    ArticleSection(
                        "Le suivi après une crise",
                        "La goutte est une maladie durable liée à des dépôts de cristaux d’urate. Une fois la crise calmée, le professionnel peut revoir l’urate, la fonction rénale, les facteurs cardiovasculaires et les médicaments, puis discuter de la prévention de nouvelles crises.",
                    ),
                    ArticleSection(
                        "Le traitement hypouricémiant est une décision médicale",
                        "Le médecin peut proposer un traitement de fond et ajuster progressivement la dose selon les analyses, la tolérance et les maladies associées. Il est généralement poursuivi même après l’atteinte de la cible médicale. Ne le commencez, arrêtez ou modifiez jamais seul ni à cause d’un chiffre dans Sehti.",
                    ),
                    ArticleSection(
                        "L’alimentation soutient mais ne remplace pas le traitement",
                        "NICE conseille une alimentation saine et équilibrée et juge les preuves insuffisantes pour affirmer qu’un régime précis prévient les crises ou baisse l’urate. Le poids et l’alcool peuvent compter selon la personne, sans remplacer le traitement prescrit ni le suivi, surtout en cas de maladie rénale ou d’autres médicaments.",
                    ),
                ),
            ),
        ),
    )

    private fun combinedBalancedEating() = HealthArticle(
        id = "diabetes-gout-balanced-eating",
        topic = EducationTopic.COMBINED,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-DIAB-HEALTHY-LIVING", "NICE-GOUT-NG219", "NIDDK-CKD-LIQUIDS"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "غذاء متوازن مع السكري والنقرس",
                summary = "مبادئ عملية بلا قوائم منع مطلقة، مع مراعاة الحصص والأدوية والكلى.",
                keywords = listOf("غذاء متوازن", "السكري والنقرس", "الحصص", "الكربوهيدرات", "المشروبات"),
                sections = listOf(
                    ArticleSection(
                        "لا توجد قائمة واحدة للجميع",
                        "يمكن أن تشمل الخطة المتوازنة خضراً غير نشوية وفواكه وحبوباً كاملة ومصادر بروتين ومنتجات ألبان أو بدائلها. الكمية والتوقيت ومجموع الكربوهيدرات أهم من وصف طعام بأنه آمن أو ممنوع للجميع. اختر الطريقة مع الطبيب أو أخصائي التغذية.",
                    ),
                    ArticleSection(
                        "الحصص والمشروبات",
                        "قد تساعد حصص أصغر أو تناول بعض الأطعمة بوتيرة أقل. المشروبات المحلاة تضيف كربوهيدرات بسرعة؛ يكون الماء أو مشروب بلا سكر خياراً عملياً فقط إذا كانت خطة السوائل تسمح. لا يحتاج كل مريض إلى عد الكربوهيدرات، وقد يختلف ذلك خصوصاً مع الإنسولين.",
                    ),
                    ArticleSection(
                        "النقرس والكلى والأدوية تغير الخطة",
                        "لا يثبت الدليل أن حمية واحدة تمنع نوبات النقرس، والغذاء لا يستبدل دواء خفض اليورات الموصوف. قد يزيد الكحول الأعراض عند بعض الأشخاص وقد يسبب هبوط السكر مع الإنسولين أو بعض الأدوية. مرض الكلى أو القلب قد يفرض تعديلات في السوائل والبروتين والأملاح، لذلك تجنب الحميات القاسية والصيام الطويل دون إشراف.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "ماكلة متوازنة مع السكري والنقرس",
                summary = "مبادئ عملية بلا لوائح ديال المنع المطلق، مع الحصص والدوا والكلاوي.",
                keywords = listOf("ماكلة متوازنة", "السكري والنقرس", "الحصص", "الكربوهيدرات", "المشروبات"),
                sections = listOf(
                    ArticleSection(
                        "ما كايناش لائحة وحدة للجميع",
                        "الخطة المتوازنة تقدر تشمل خضرة ماشي نشوية وفواكه وحبوب كاملة ومصادر البروتين والحليب ولا البدائل ديالو. الكمية والوقت ومجموع الكربوهيدرات أهم من نقولو على ماكلة آمنة ولا ممنوعة للجميع. اختار الطريقة مع الطبيب ولا أخصائي التغذية.",
                    ),
                    ArticleSection(
                        "الحصص والمشروبات",
                        "الحصص الصغار ولا تاكل شي حاجات مرات أقل يقدرو يعاونو. المشروبات المحلاة كيزيدو الكربوهيدرات بسرعة؛ الما ولا مشروب بلا سكر اختيار عملي غير إلا خطة السوائل كتسمح. ماشي كل مريض خاصو يحسب الكربوهيدرات، وهادشي يقدر يختلف خصوصاً مع الإنسولين.",
                    ),
                    ArticleSection(
                        "النقرس والكلاوي والدوا كيبدلو الخطة",
                        "الدليل ما كيأكدش أن رجيم واحد كيمنع نوبات النقرس، والماكلة ما كتعوضش دوا تنقيص اليورات الموصوف. الكحول يقدر يزيد الأعراض عند شي ناس ويقدر يهبط السكر مع الإنسولين ولا شي دوايات. مرض الكلاوي ولا القلب يقدر يبدل السوائل والبروتين والملح، بعد على الرجيم القاصح والصيام الطويل بلا متابعة.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Manger équilibré avec diabète et goutte",
                summary = "Des principes pratiques sans interdits universels, adaptés aux portions, médicaments et reins.",
                keywords = listOf("alimentation équilibrée", "diabète et goutte", "portions", "glucides", "boissons"),
                sections = listOf(
                    ArticleSection(
                        "Il n’existe pas une liste pour tout le monde",
                        "Un plan équilibré peut inclure légumes non féculents, fruits, céréales complètes, sources de protéines et produits laitiers ou alternatives. Quantité, horaire et total de glucides comptent davantage qu’une étiquette universelle « autorisé » ou « interdit ». Choisissez la méthode avec le médecin ou le diététicien.",
                    ),
                    ArticleSection(
                        "Portions et boissons",
                        "Des portions plus petites ou certains aliments moins souvent peuvent aider. Les boissons sucrées apportent rapidement des glucides ; l’eau ou une boisson non sucrée n’est un choix pratique que si votre plan hydrique l’autorise. Tout le monde n’a pas besoin de compter les glucides, notamment selon l’usage d’insuline.",
                    ),
                    ArticleSection(
                        "Goutte, reins et médicaments changent le plan",
                        "Les preuves ne montrent pas qu’un régime unique prévient les crises de goutte, et l’alimentation ne remplace pas le traitement hypouricémiant prescrit. L’alcool peut aggraver les symptômes chez certaines personnes et favoriser une hypoglycémie avec l’insuline ou certains médicaments. Une maladie rénale ou cardiaque peut modifier liquides, protéines et sel : évitez les régimes extrêmes et le jeûne prolongé sans suivi.",
                    ),
                ),
            ),
        ),
    )
}
