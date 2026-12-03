package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.ArticleSection
import com.yasserdev.sehti.domain.model.ContentReviewStatus
import com.yasserdev.sehti.domain.model.EducationTopic
import com.yasserdev.sehti.domain.model.HealthArticle
import com.yasserdev.sehti.domain.model.LocalizedArticle
import com.yasserdev.sehti.domain.model.MedicalSource

internal object EducationCatalogBatch3 {
    val sources = listOf(
        MedicalSource(
            id = "NIDDK-DIAB-EYE",
            title = "Diabetic Eye Disease",
            publisher = "National Institute of Diabetes and Digestive and Kidney Diseases",
            url = "https://www.niddk.nih.gov/health-information/diabetes/overview/preventing-problems/diabetic-eye-disease",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NIDDK-DIAB-KIDNEY",
            title = "Diabetic Kidney Disease",
            publisher = "National Institute of Diabetes and Digestive and Kidney Diseases",
            url = "https://www.niddk.nih.gov/health-information/diabetes/overview/preventing-problems/diabetic-kidney-disease",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NIDDK-DIAB-HEART",
            title = "Diabetes, Heart Disease, & Stroke",
            publisher = "National Institute of Diabetes and Digestive and Kidney Diseases",
            url = "https://www.niddk.nih.gov/health-information/diabetes/overview/preventing-problems/heart-disease-stroke",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NIDDK-DIAB-MEDICINES",
            title = "Insulin, Medicines, & Other Diabetes Treatments",
            publisher = "National Institute of Diabetes and Digestive and Kidney Diseases",
            url = "https://www.niddk.nih.gov/health-information/diabetes/overview/insulin-medicines-treatments",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NIAMS-GOUT-2023",
            title = "Gout: Diagnosis, Treatment, and Steps to Take",
            publisher = "National Institute of Arthritis and Musculoskeletal and Skin Diseases",
            url = "https://www.niams.nih.gov/health-topics/gout/diagnosis-treatment-and-steps-to-take",
            publishedOrUpdated = "2023-12",
            verifiedOn = "2026-12-03",
        ),
        MedicalSource(
            id = "NIDDK-KIDNEY-STONES",
            title = "Definition & Facts for Kidney Stones",
            publisher = "National Institute of Diabetes and Digestive and Kidney Diseases",
            url = "https://www.niddk.nih.gov/health-information/urologic-diseases/kidney-stones/definition-facts",
            publishedOrUpdated = null,
            verifiedOn = "2026-12-03",
        ),
    )

    val articles = listOf(
        diabetesComplicationsAndChecks(),
        diabetesMedicinesAndSickDays(),
        goutDiagnosisAndUrate(),
        goutKidneyStonesJointProtectionAndMyths(),
        combinedPhysicalActivity(),
        combinedMedicineSafety(),
    )

    private fun diabetesComplicationsAndChecks() = HealthArticle(
        id = "diabetes-eye-kidney-heart-checks",
        topic = EducationTopic.DIABETES,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-DIAB-EYE", "NIDDK-DIAB-KIDNEY", "NIDDK-DIAB-HEART"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "متابعة العينين والكليتين والقلب مع السكري",
                summary = "لماذا قد تبدأ بعض المضاعفات بلا أعراض، وما الفحوص التي يناقشها الفريق الصحي.",
                keywords = listOf("فحص العين", "فحص الكلى", "القلب", "الزلال", "ضغط الدم"),
                sections = listOf(
                    ArticleSection(
                        "العينان قد تتأثران قبل ظهور الأعراض",
                        "قد تبدأ أمراض العين المرتبطة بالسكري من دون تغير واضح في الرؤية. فحص العين الموسع يستطيع كشف مشكلات الشبكية وغيرها مبكراً. يحدد اختصاصي العين والفريق المعالج موعد الفحص المناسب لك؛ لا تنتظر ضعف النظر لتطلب المتابعة.",
                    ),
                    ArticleSection(
                        "فحص الكلى يحتاج دماً وبولاً",
                        "غالباً لا يسبب مرض الكلى السكري أعراضاً في بدايته. يستعمل المهنيون فحص البول للبحث عن الألبومين وفحص الدم لتقدير قدرة الكليتين على الترشيح، ثم يحددون تكرار المتابعة حسب نوع السكري ومدته والنتائج والحالة الصحية.",
                    ),
                    ArticleSection(
                        "القلب والأوعية جزء من الخطة",
                        "يزيد السكري احتمال أمراض القلب والسكتة لدى بعض الأشخاص. تشمل المتابعة ضغط الدم والدهون والتدخين والنشاط والأدوية وفق الخطة الفردية. ألم الصدر الشديد أو ضيق النفس المفاجئ أو ضعف جهة من الجسم أو اضطراب الكلام يحتاج مساعدة طبية عاجلة.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "متابعة العينين والكلاوي والقلب مع السكري",
                summary = "علاش شي مضاعفات كتقدر تبدا بلا أعراض، وشنو الفحوصات اللي كيناقش الطاقم الصحي.",
                keywords = listOf("فحص العين", "فحص الكلاوي", "القلب", "الزلال", "ضغط الدم"),
                sections = listOf(
                    ArticleSection(
                        "العينين يقدرو يتأثرو قبل ما تبان العلامات",
                        "مشاكل العين المرتبطة بالسكري تقدر تبدا بلا تبدل واضح فالنظر. فحص العين موسع كيعاون يلقى مشاكل الشبكية بكري. طبيب العين والطاقم المعالج هما اللي كيحددو الموعد المناسب ليك؛ ما تسناش حتى يضعف النظر باش تطلب المتابعة.",
                    ),
                    ArticleSection(
                        "فحص الكلاوي كيحتاج الدم والبول",
                        "مرض الكلاوي ديال السكري غالباً ما كيعطيش أعراض فالبداية. المهنيين كيديرو تحليل البول باش يقلبو على الألبومين وتحليل الدم باش يقدرو التصفية، ومن بعد كيحددو المتابعة على حساب نوع السكري والمدة والنتائج والحالة الصحية.",
                    ),
                    ArticleSection(
                        "القلب والعروق داخلين فالخطة",
                        "السكري كيزيد احتمال مرض القلب والجلطة عند شي ناس. المتابعة كتدخل فيها الضغطة والدهون والتدخين والحركة والدوا على حساب الخطة الشخصية. وجع قوي فالصدر ولا ضيق نفس جا فجأة ولا ضعف فجهة ولا تخلاط الكلام كيحتاج مساعدة طبية مستعجلة.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Suivi des yeux, des reins et du cœur",
                summary = "Pourquoi certaines complications commencent sans symptôme et quels contrôles discuter avec l’équipe soignante.",
                keywords = listOf("fond d’œil", "reins", "cœur", "albumine", "pression artérielle"),
                sections = listOf(
                    ArticleSection(
                        "Les yeux peuvent être atteints sans symptôme",
                        "Une maladie oculaire liée au diabète peut débuter sans changement visible. Un examen complet avec dilatation peut repérer tôt une atteinte de la rétine ou un autre problème. L’ophtalmologue et l’équipe déterminent votre calendrier ; n’attendez pas une baisse de vision pour demander le suivi.",
                    ),
                    ArticleSection(
                        "Le contrôle rénal associe urine et sang",
                        "La maladie rénale diabétique ne donne souvent aucun symptôme au début. Les professionnels recherchent l’albumine dans les urines et estiment la filtration par une analyse sanguine, puis adaptent le rythme au type et à la durée du diabète, aux résultats et à votre santé.",
                    ),
                    ArticleSection(
                        "Le cœur et les vaisseaux font partie du plan",
                        "Le diabète augmente chez certaines personnes le risque cardiaque et d’AVC. Le suivi individualisé tient compte de la pression artérielle, des lipides, du tabac, de l’activité et des médicaments. Douleur thoracique intense, essoufflement soudain, faiblesse d’un côté ou trouble de la parole exigent une aide urgente.",
                    ),
                ),
            ),
        ),
    )

    private fun diabetesMedicinesAndSickDays() = HealthArticle(
        id = "diabetes-medicines-and-sick-days",
        topic = EducationTopic.DIABETES,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-DIAB-MEDICINES", "NIDDK-HYPO", "CDC-DKA-2024"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "أدوية السكري وخطة أيام المرض",
                summary = "لماذا يختلف الدواء والجرعة، وكيف تستعد للمرض من دون تغيير العلاج بنفسك.",
                keywords = listOf("أدوية السكري", "الأنسولين", "أيام المرض", "هبوط السكر", "الكيتونات"),
                sections = listOf(
                    ArticleSection(
                        "العلاج يختلف حسب الشخص",
                        "يعتمد اختيار الأنسولين أو غيره من أدوية السكري على نوع السكري، والنتائج، وأمراض أخرى، والآثار الجانبية، وإمكان الوصول للعلاج. لا يقترح Sehti دواء أو جرعة، ولا يعني تشابه رقمين أن شخصين يحتاجان العلاج نفسه.",
                    ),
                    ArticleSection(
                        "اعرف خطر الهبوط والتعليمات المكتوبة",
                        "قد تسبب بعض الأدوية هبوط سكر الدم إذا لم تتوازن مع الطعام والنشاط. اسأل الطبيب أو الصيدلي هل دواؤك قد يسبب الهبوط، وما العلامات وخطة العلاج المناسبة لك، وماذا تفعل عند نسيان الجرعة. لا تضاعف جرعة من نفسك.",
                    ),
                    ArticleSection(
                        "جهز خطة لأيام المرض قبل أن تمرض",
                        "قد يرفع المرض السكر أو يمنعك من الأكل والشرب، وقد تحتاج الأدوية والقياس والكيتونات إلى تعليمات خاصة. اطلب خطة مكتوبة توضح متى تتصل بالفريق. القيء المتكرر أو صعوبة التنفس أو عدم القدرة على الاحتفاظ بالسوائل أو علامات الحماض الكيتوني تحتاج تقييماً عاجلاً.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "دوا السكري وخطة أيام المرض",
                summary = "علاش الدوا والجرعة كيختلفو، وكيفاش توجد للمرض بلا ما تبدل العلاج بوحدك.",
                keywords = listOf("دوا السكري", "الإنسولين", "أيام المرض", "هبوط السكر", "الكيتونات"),
                sections = listOf(
                    ArticleSection(
                        "العلاج كيختلف من واحد لواحد",
                        "اختيار الإنسولين ولا دوا آخر ديال السكري كيتبدل على حساب النوع والنتائج والأمراض الخرين والأعراض الجانبية وإمكانية العلاج. Sehti ما كيقترح لا دوا لا جرعة، وتشابه جوج قياسات ما كيعنيش أن جوج ناس خاصهم نفس العلاج.",
                    ),
                    ArticleSection(
                        "عرف خطر الهبوط وخذ التعليمات مكتوبين",
                        "شي أدوية تقدر تهبط السكر إلا ما توازنش الدوا مع الماكلة والحركة. سول الطبيب ولا الصيدلي واش دواك يقدر يدير الهبوط، وشنو العلامات والخطة ديالك، وشنو تدير إلا نسيتي الجرعة. ما تضاعف حتى جرعة من راسك.",
                    ),
                    ArticleSection(
                        "وجد خطة أيام المرض قبل ما تمرض",
                        "المرض يقدر يطلع السكر ولا يمنعك من الماكلة والشرب، والدوا والقياس والكيتونات يقدرو يحتاجو تعليمات خاصة. طلب خطة مكتوبة كتوضح فاش تتاصل بالطاقم. القيء اللي كيتعاود ولا صعوبة التنفس ولا ما قدرتش تحتافظ بالسوائل ولا علامات الحموضة الكيتونية كيحتاجو تقييم مستعجل.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Médicaments du diabète et jours de maladie",
                summary = "Pourquoi traitement et dose varient, et comment préparer un plan sans modifier seul ses médicaments.",
                keywords = listOf("médicaments", "insuline", "jours de maladie", "hypoglycémie", "cétones"),
                sections = listOf(
                    ArticleSection(
                        "Le traitement dépend de la personne",
                        "Le choix de l’insuline ou d’un autre médicament dépend du type de diabète, des résultats, des autres maladies, des effets indésirables et de l’accès aux soins. Sehti ne propose ni produit ni dose ; deux mesures semblables n’impliquent pas le même traitement.",
                    ),
                    ArticleSection(
                        "Connaître le risque d’hypoglycémie",
                        "Certains médicaments peuvent provoquer une hypoglycémie s’ils ne sont pas équilibrés avec repas et activité. Demandez au médecin ou au pharmacien si le vôtre présente ce risque, quel plan suivre et quoi faire après un oubli. Ne doublez jamais une dose de votre propre initiative.",
                    ),
                    ArticleSection(
                        "Préparer un plan pour les jours de maladie",
                        "Une maladie peut élever la glycémie ou empêcher de manger et boire ; médicaments, contrôles et cétones peuvent demander des consignes particulières. Demandez un plan écrit. Vomissements répétés, difficulté à respirer, impossibilité de garder les liquides ou signes d’acidocétose exigent une évaluation urgente.",
                    ),
                ),
            ),
        ),
    )

    private fun goutDiagnosisAndUrate() = HealthArticle(
        id = "gout-diagnosis-and-urate-results",
        topic = EducationTopic.GOUT,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NICE-GOUT-NG219", "NIAMS-GOUT-2023", "ACR-GOUT-FACT-2025"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "تشخيص النقرس وفهم قياس اليورات",
                summary = "لماذا لا يكفي رقم حمض اليوريك وحده، وما الفحوص التي قد يستعملها المختص.",
                keywords = listOf("تشخيص النقرس", "اليورات", "حمض اليوريك", "سائل المفصل", "التصوير"),
                sections = listOf(
                    ArticleSection(
                        "الرقم وحده لا يشخص النقرس",
                        "يبدأ التشخيص من قصة الأعراض وفحص المفصل وقياس اليورات. كثير من الناس لديهم يورات مرتفعة ولا يصابون بالنقرس، وقد ينخفض القياس أثناء النوبة. لذلك قد يطلب الطبيب إعادة الفحص بعد هدوئها إذا بقي الاشتباه قوياً.",
                    ),
                    ArticleSection(
                        "عندما يبقى التشخيص غير واضح",
                        "قد يفحص المختص سائلاً مأخوذاً من المفصل للبحث عن بلورات اليورات، أو يستعمل الأشعة أو الموجات فوق الصوتية أو تصويراً متخصصاً. المفصل الأحمر الساخن المؤلم قد يكون التهاباً جرثومياً أو حالة أخرى، لذلك لا ينبغي للتطبيق تأكيد السبب.",
                    ),
                    ArticleSection(
                        "الهدف العلاجي يحدده الفريق الصحي",
                        "قد يستعمل الطبيب قياسات متكررة لمتابعة علاج خفض اليورات ويضبط الجرعة تدريجياً. لا يفسر Sehti النتيجة ولا يضع مجالاً طبيعياً أو هدفاً علاجياً؛ سجّل الوحدة والوقت واعرض الاتجاه والنتائج الأصلية على الفريق المعالج.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "تشخيص النقرس وفهم قياس اليورات",
                summary = "علاش رقم حمض اليوريك بوحدو ما كافيش، وشنو الفحوصات اللي يقدر يدير المختص.",
                keywords = listOf("تشخيص النقرس", "اليورات", "حمض اليوريك", "ما المفصل", "التصوير"),
                sections = listOf(
                    ArticleSection(
                        "الرقم بوحدو ما كيشخصش النقرس",
                        "التشخيص كيبدا من قصة الأعراض وفحص المفصل وقياس اليورات. بزاف ديال الناس عندهم اليورات طالع وما كيجيهمش النقرس، والقياس يقدر يهبط وسط النوبة. الطبيب يقدر يعاود التحليل من بعد ما تهدأ إلا بقى الشك قوي.",
                    ),
                    ArticleSection(
                        "إلا بقى التشخيص ما واضحش",
                        "المختص يقدر يفحص شوية من الما ديال المفصل باش يقلب على بلورات اليورات، ولا يستعمل الراديو ولا الإيكو ولا تصوير خاص. المفصل حمر وسخون وكيوجع يقدر يكون التهاب جرثومي ولا سبب آخر، والتطبيق ما يقدرش يأكد السبب.",
                    ),
                    ArticleSection(
                        "الهدف ديال العلاج كيحددو الطاقم",
                        "الطبيب يقدر يستعمل قياسات متعاودين باش يتبع دوا تنقيص اليورات ويبدل الجرعة بشوية. Sehti ما كيفسرش النتيجة وما كيحطش مجال طبيعي ولا هدف علاجي؛ سجل الوحدة والوقت ووري الاتجاه والورقة الأصلية للطاقم المعالج.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Diagnostic de goutte et résultats d’urate",
                summary = "Pourquoi une valeur d’acide urique ne suffit pas et quels examens peuvent confirmer le diagnostic.",
                keywords = listOf("diagnostic", "urate", "acide urique", "liquide articulaire", "imagerie"),
                sections = listOf(
                    ArticleSection(
                        "Une valeur seule ne diagnostique pas la goutte",
                        "Le diagnostic associe histoire des symptômes, examen articulaire et mesure de l’urate. Beaucoup de personnes ont un urate élevé sans goutte, et la valeur peut baisser pendant une crise. Le médecin peut donc répéter l’analyse après la crise si le doute persiste.",
                    ),
                    ArticleSection(
                        "Quand le diagnostic reste incertain",
                        "Un professionnel peut analyser du liquide articulaire pour rechercher des cristaux, ou utiliser radiographie, échographie ou imagerie spécialisée. Une articulation rouge, chaude et douloureuse peut aussi être infectée ou avoir une autre cause ; l’application ne peut pas trancher.",
                    ),
                    ArticleSection(
                        "La cible de traitement appartient au plan médical",
                        "Le médecin peut suivre l’urate pour ajuster progressivement un traitement hypouricémiant. Sehti n’interprète pas le résultat et ne fixe ni norme ni cible thérapeutique : notez unité et moment, puis montrez tendance et compte rendu original à l’équipe.",
                    ),
                ),
            ),
        ),
    )

    private fun goutKidneyStonesJointProtectionAndMyths() = HealthArticle(
        id = "gout-kidney-stones-joints-and-myths",
        topic = EducationTopic.GOUT,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIAMS-GOUT-2023", "NIDDK-KIDNEY-STONES", "NICE-GOUT-NG219"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "النقرس وحصى الكلى وحماية المفصل",
                summary = "العلاقة الممكنة مع الحصى، والعناية بالمفصل، وتصحيح أفكار شائعة عن الطعام والعلاج.",
                keywords = listOf("حصى الكلى", "حماية المفصل", "بلورات", "حمية النقرس", "توفات"),
                sections = listOf(
                    ArticleSection(
                        "الحصى ليست كلها من النوع نفسه",
                        "قد يرتبط النقرس بحصى الكلى، وقد تتشكل حصى حمض اليوريك عندما يكون البول شديد الحموضة، لكن للحصى أنواع وأسباب أخرى. ألم شديد في الخاصرة أو دم في البول أو ألم مع حمى يحتاج تقييماً سريعاً لتحديد السبب والعلاج.",
                    ),
                    ArticleSection(
                        "احم المفصل أثناء النوبة وبعدها",
                        "أثناء النوبة يمكن إراحة المفصل ورفع الطرف واستعمال كمادة باردة ملفوفة مع الدواء الموصوف. بعد هدوئها، تناقش العودة التدريجية للنشاط والعلاج الذي يمنع تراكم البلورات؛ النوبات المتكررة أو التوفات قد تضر المفصل إن لم تعالج.",
                    ),
                    ArticleSection(
                        "الحمية وحدها ليست علاجاً كاملاً",
                        "ارتفاع اليورات لا يعني دائماً وجود النقرس، وطعام واحد لا يسبب كل النوبات أو يمنعها. الغذاء المتوازن والوزن والكحول قد تؤثر، لكن التغييرات وحدها لا تكفي عند النقرس المتكرر أو التوفات. لا توقف علاج خفض اليورات عندما تشعر بتحسن إلا بتوجيه طبي.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "النقرس وحجر الكلاوي وحماية المفصل",
                summary = "العلاقة الممكنة مع الحجر، كيفاش تحمي المفصل، وتصحيح أفكار معروفة على الماكلة والعلاج.",
                keywords = listOf("حجر الكلاوي", "حماية المفصل", "البلورات", "رجيم النقرس", "التوفات"),
                sections = listOf(
                    ArticleSection(
                        "ماشي كل حجر بحال الآخر",
                        "النقرس يقدر يرتبط بحجر الكلاوي، وحجر حمض اليوريك يقدر يتكون ملي البول كيكون حامض بزاف، ولكن كاينين أنواع وأسباب خرين. وجع قوي فالخاصرة ولا الدم فالبول ولا الوجع مع السخانة كيحتاج تقييم بسرعة باش يتعرف السبب والعلاج.",
                    ),
                    ArticleSection(
                        "حمي المفصل وسط النوبة ومن بعدها",
                        "وسط النوبة ريح المفصل وطلع الطرف ودير كمادة باردة ملفوفة مع الدوا الموصوف. من بعد ما تهدأ، ناقش الرجوع للحركة بشوية والعلاج اللي كيمنع تجمع البلورات؛ النوبات المتعاودين ولا التوفات يقدرو يضرو المفصل إلا ما تعالجوش.",
                    ),
                    ArticleSection(
                        "الرجيم بوحدو ماشي العلاج كامل",
                        "طلوع اليورات ما كيعنيش ديما النقرس، وماكلة وحدة ما كتسببش كل النوبات وما كتمنعهمش. الماكلة المتوازنة والوزن والكحول يقدرو يأثرو، ولكن التبديلات بوحدهم ما كافيينش مع النوبات الكثار ولا التوفات. ما توقفش دوا تنقيص اليورات حيث تحسنت بلا توجيه طبي.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Goutte, calculs rénaux et protection articulaire",
                summary = "Le lien possible avec les calculs, les soins de l’articulation et des idées reçues sur alimentation et traitement.",
                keywords = listOf("calculs rénaux", "articulation", "cristaux", "régime goutte", "tophus"),
                sections = listOf(
                    ArticleSection(
                        "Tous les calculs ne sont pas identiques",
                        "La goutte peut être associée aux calculs rénaux, et un calcul d’acide urique peut se former dans une urine très acide, mais il existe d’autres types et causes. Douleur intense du flanc, sang dans les urines ou douleur avec fièvre nécessitent une évaluation rapide.",
                    ),
                    ArticleSection(
                        "Protéger l’articulation pendant et après la crise",
                        "Pendant une crise, reposez l’articulation, surélevez le membre et utilisez une poche froide enveloppée avec le traitement prescrit. Après, discutez d’une reprise progressive et du traitement préventif ; crises répétées et tophus peuvent endommager l’articulation sans prise en charge.",
                    ),
                    ArticleSection(
                        "Le régime seul n’est pas un traitement complet",
                        "Un urate élevé ne signifie pas toujours goutte, et aucun aliment isolé n’explique ou ne prévient toutes les crises. Équilibre alimentaire, poids et alcool peuvent compter, mais ne suffisent pas avec crises fréquentes ou tophus. N’arrêtez pas le traitement hypouricémiant parce que vous allez mieux sans avis médical.",
                    ),
                ),
            ),
        ),
    )

    private fun combinedPhysicalActivity() = HealthArticle(
        id = "diabetes-gout-physical-activity",
        topic = EducationTopic.COMBINED,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-DIAB-HEALTHY-LIVING", "NIAMS-GOUT-2023", "NIDDK-DIAB-FOOT"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "نشاط آمن مع السكري والنقرس",
                summary = "كيف تبدأ تدريجياً، وتراعي سكر الدم والقدم، وتعدل الحركة أثناء نوبة النقرس.",
                keywords = listOf("النشاط", "الرياضة", "نوبة النقرس", "القدم", "هبوط السكر"),
                sections = listOf(
                    ArticleSection(
                        "ابدأ من قدرتك الحالية",
                        "قد يساعد النشاط المنتظم على سكر الدم والقلب والوزن والمزاج، لكن النوع والوقت والشدة يجب أن تناسب القدرة والأدوية وأمراض القلب أو الكلى أو الأعصاب. ابدأ تدريجياً بنشاط تستطيع الاستمرار فيه وناقش أي تغيير كبير مع الفريق الصحي.",
                    ),
                    ArticleSection(
                        "خطط للسكر والقدمين",
                        "قد يخفض الإنسولين وبعض الأدوية السكر أثناء الحركة أو عند تأخير وجبة. اتبع تعليمات القياس والطعام وعلاج الهبوط الخاصة بك، وافحص الحذاء والقدمين. أوقف النشاط واطلب المشورة عند جرح أو فقاعة أو احمرار لا يتحسن.",
                    ),
                    ArticleSection(
                        "عدّل الحركة حول نوبة النقرس",
                        "أرح المفصل الملتهب أثناء النوبة ولا تجبره على تمرين مؤلم. بعد هدوء الألم والانتفاخ، ارجع بالتدريج وفق حالتك. النشاط لا يذيب بلورات اليورات ولا يستبدل العلاج الموصوف، وSehti لا يحدد برنامجاً واحداً للجميع.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "حركة آمنة مع السكري والنقرس",
                summary = "كيفاش تبدا بشوية، ترد البال للسكر والرجلين، وتبدل الحركة وسط نوبة النقرس.",
                keywords = listOf("الحركة", "الرياضة", "نوبة النقرس", "الرجلين", "هبوط السكر"),
                sections = listOf(
                    ArticleSection(
                        "بدا من القدرة ديالك دابا",
                        "الحركة المنتظمة تقدر تعاون السكر والقلب والوزن والنفسية، ولكن النوع والوقت والقوة خاصهم يناسبو القدرة والدوا ومرض القلب ولا الكلاوي ولا الأعصاب. بدا بشوية بحركة تقدر تكمل عليها وناقش التبديل الكبير مع الطاقم الصحي.",
                    ),
                    ArticleSection(
                        "خطط للسكر والرجلين",
                        "الإنسولين وشي أدوية يقدرو يهبطو السكر مع الحركة ولا تأخير الماكلة. تبع تعليمات القياس والماكلة وعلاج الهبوط ديالك، وشوف الصباط والرجلين. وقف الحركة وطلب النصيحة إلا كان جرح ولا فقاعة ولا حمورة ما كتصلحش.",
                    ),
                    ArticleSection(
                        "بدل الحركة مع نوبة النقرس",
                        "ريح المفصل ملتهب وسط النوبة وما تجبروش على تمرين كيوجع. من بعد ما يهبط الوجع والانتفاخ، رجع بشوية على حساب حالتك. الحركة ما كتدوبش بلورات اليورات وما كتعوضش الدوا الموصوف، وSehti ما كيحطش برنامج واحد للجميع.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Activité sûre avec diabète et goutte",
                summary = "Commencer progressivement, anticiper glycémie et pieds, et adapter l’activité pendant une crise.",
                keywords = listOf("activité", "exercice", "crise de goutte", "pieds", "hypoglycémie"),
                sections = listOf(
                    ArticleSection(
                        "Partir de ses capacités actuelles",
                        "Une activité régulière peut aider glycémie, cœur, poids et moral, mais type, moment et intensité doivent tenir compte des capacités, médicaments et maladies cardiaques, rénales ou neurologiques. Commencez progressivement et discutez d’un changement important avec l’équipe.",
                    ),
                    ArticleSection(
                        "Prévoir la glycémie et protéger les pieds",
                        "L’insuline et certains médicaments peuvent abaisser la glycémie pendant l’effort ou après un repas retardé. Suivez votre plan de mesure, d’alimentation et de traitement de l’hypoglycémie, inspectez chaussures et pieds, et demandez conseil pour une plaie, ampoule ou rougeur persistante.",
                    ),
                    ArticleSection(
                        "Adapter l’activité autour d’une crise",
                        "Reposez l’articulation enflammée pendant la crise et ne forcez pas un mouvement douloureux. Quand douleur et gonflement diminuent, reprenez progressivement selon votre situation. L’activité ne dissout pas les cristaux et ne remplace pas le traitement prescrit ; Sehti ne fixe aucun programme universel.",
                    ),
                ),
            ),
        ),
    )

    private fun combinedMedicineSafety() = HealthArticle(
        id = "diabetes-gout-medicine-safety",
        topic = EducationTopic.COMBINED,
        reviewStatus = ContentReviewStatus.SOURCE_VERIFIED,
        sourceIds = listOf("NIDDK-DIAB-MEDICINES", "NIAMS-GOUT-2023", "NICE-GOUT-NG219", "NIDDK-DIAB-KIDNEY"),
        translations = mapOf(
            AppLanguage.ARABIC to LocalizedArticle(
                title = "سلامة الأدوية مع السكري والنقرس",
                summary = "لماذا يحتاج كل طبيب وصيدلي إلى القائمة الكاملة، ولماذا لا يغيّر التطبيق أي علاج.",
                keywords = listOf("سلامة الأدوية", "التداخلات", "مسكنات", "مدرات البول", "وظائف الكلى"),
                sections = listOf(
                    ArticleSection(
                        "شارك قائمة واحدة كاملة",
                        "أخبر الطبيب والصيدلي بكل الأدوية الموصوفة وغير الموصوفة والمكملات. قد تؤثر وظائف الكلى والقلب، وأدوية السكري، ومميعات الدم، وعلاجات أخرى في اختيار دواء نوبة النقرس أو خفض اليورات. لا يوجد دواء نوبة مناسب للجميع.",
                    ),
                    ArticleSection(
                        "لا توقف دواءً لأن له علاقة محتملة بالنقرس",
                        "قد ترتبط بعض الأدوية مثل مدرات البول أو جرعات معينة من الأسبرين بارتفاع احتمال النقرس، لكنها قد تعالج حالة مهمة. لا توقفها ولا تبدلها بنفسك؛ اطلب مراجعة الفائدة والخطر والبدائل من الواصف، مع عدم إخفاء أي دواء آخر.",
                    ),
                    ArticleSection(
                        "استعمل خطة مكتوبة عند التغيير أو المرض",
                        "اسأل ماذا تفعل عند بدء علاج جديد أو ظهور أثر جانبي أو نسيان جرعة أو عدم القدرة على الأكل والشرب. لا يستعمل Sehti نتائج السكر أو اليورات لاقتراح جرعة. طفح شديد أو صعوبة تنفس أو تدهور سريع بعد دواء يحتاج مساعدة طبية عاجلة.",
                    ),
                ),
            ),
            AppLanguage.DARIJA to LocalizedArticle(
                title = "سلامة الدوا مع السكري والنقرس",
                summary = "علاش الطبيب والصيدلي خاصهم اللائحة كاملة، وعلاش التطبيق ما كيبدل حتى علاج.",
                keywords = listOf("سلامة الدوا", "تداخل الدوا", "المسكنات", "مدرات البول", "خدمة الكلاوي"),
                sections = listOf(
                    ArticleSection(
                        "شارك لائحة وحدة وكاملة",
                        "قول للطبيب والصيدلي على الدوا الموصوف واللي بلا وصفة والمكملات كاملين. خدمة الكلاوي والقلب، ودوا السكري، ومميعات الدم، وعلاجات خرين يقدرو يبدلو اختيار دوا النوبة ولا تنقيص اليورات. ما كاينش دوا نوبة مناسب للجميع.",
                    ),
                    ArticleSection(
                        "ما توقفش دوا حيث عندو علاقة ممكنة بالنقرس",
                        "شي أدوية بحال مدرات البول ولا جرعات معينة ديال الأسبرين يقدرو يرتبطو باحتمال النقرس، ولكن يقدرو يكونو كيعالجو حالة مهمة. ما توقفهمش وما تبدلهمش بوحدك؛ طلب من اللي وصفهم يراجع الفائدة والخطر والبدائل وهو عارف الدوا كامل.",
                    ),
                    ArticleSection(
                        "خد خطة مكتوبة مع التبديل ولا المرض",
                        "سول شنو تدير ملي يبدا دوا جديد ولا يبان عرض جانبي ولا تنسى جرعة ولا ما تقدرش تاكل وتشرب. Sehti ما كيستعملش قياس السكر ولا اليورات باش يقترح جرعة. طفح قوي ولا صعوبة التنفس ولا تدهور سريع من بعد دوا كيحتاج مساعدة طبية مستعجلة.",
                    ),
                ),
            ),
            AppLanguage.FRENCH to LocalizedArticle(
                title = "Sécurité des médicaments avec diabète et goutte",
                summary = "Pourquoi médecin et pharmacien doivent connaître la liste complète, et pourquoi l’application ne modifie aucun traitement.",
                keywords = listOf("sécurité", "interactions", "antalgiques", "diurétiques", "fonction rénale"),
                sections = listOf(
                    ArticleSection(
                        "Partager une liste unique et complète",
                        "Indiquez au médecin et au pharmacien tous les médicaments prescrits, en vente libre et compléments. Fonction rénale ou cardiaque, traitements du diabète, anticoagulants et autres soins peuvent modifier le choix d’un traitement de crise ou hypouricémiant. Aucun médicament de crise ne convient à tous.",
                    ),
                    ArticleSection(
                        "Ne pas arrêter un médicament à cause d’un lien possible",
                        "Certains traitements, comme les diurétiques ou certaines doses d’aspirine, peuvent être associés au risque de goutte tout en traitant une maladie importante. Ne les arrêtez ni ne les remplacez seul : demandez au prescripteur de revoir bénéfices, risques et alternatives avec votre liste complète.",
                    ),
                    ArticleSection(
                        "Obtenir un plan écrit en cas de changement ou maladie",
                        "Demandez quoi faire lors d’un nouveau traitement, d’un effet indésirable, d’un oubli ou si vous ne pouvez plus manger et boire. Sehti n’utilise ni glycémie ni urate pour suggérer une dose. Éruption sévère, difficulté à respirer ou aggravation rapide après un médicament exigent une aide urgente.",
                    ),
                ),
            ),
        ),
    )
}
