package com.yasserdev.sehti.data.content

import com.yasserdev.sehti.domain.model.AppLanguage
import com.yasserdev.sehti.domain.model.FoodGuidanceProfile
import com.yasserdev.sehti.domain.model.LocalizedFoodGuidance

fun foodGuidanceFor(
    profile: FoodGuidanceProfile,
    language: AppLanguage,
): LocalizedFoodGuidance = when (language) {
    AppLanguage.ARABIC -> arabicGuidance(profile)
    AppLanguage.DARIJA -> darijaGuidance(profile)
    AppLanguage.FRENCH -> frenchGuidance(profile)
}

private fun arabicGuidance(profile: FoodGuidanceProfile) = LocalizedFoodGuidance(
    diabetes = when (profile) {
        FoodGuidanceProfile.VEGETABLE_DISH ->
            "الخضر غير النشوية تلائم عادة وجبة متوازنة، لكن كمية الزيت والخبز المرافق قد تغيّر أثر الوجبة على سكر الدم."
        FoodGuidanceProfile.STARCHY_MIXED_DISH ->
            "الحبوب أو العجين في هذا الطبق مصدر كربوهيدرات؛ احسب الحصة والمكونات الأخرى ضمن خطة الوجبة التي أعطاها لك الفريق الصحي."
        FoodGuidanceProfile.LEGUME ->
            "القطاني تجمع الكربوهيدرات والألياف والبروتين النباتي. قد تكون جزءاً من الخطة، مع احتساب الكمية بدل اعتبارها بلا كربوهيدرات."
        FoodGuidanceProfile.REFINED_STARCH,
        FoodGuidanceProfile.RICH_STARCH,
        -> "العجين أو الدقيق يرفع كمية الكربوهيدرات في الوجبة، وقد تزيد الدهون المضافة كثافة الطبق. راقب الحصة وما يؤكل معه."
        FoodGuidanceProfile.RED_MEAT_DISH,
        FoodGuidanceProfile.OILY_FISH,
        FoodGuidanceProfile.LEAN_PROTEIN,
        FoodGuidanceProfile.ORGAN_MEAT,
        -> "البروتين نفسه ليس بديلاً عن توازن الوجبة؛ طريقة الطبخ والدهون والخبز أو البطاطس المصاحبة تؤثر في الخطة."
        FoodGuidanceProfile.EGG_OR_PLAIN_DAIRY ->
            "يمكن أن يدخل ضمن وجبة متوازنة. تحقق من السكر المضاف في منتجات الألبان ومن طريقة الطبخ وما يرافق الطعام."
        FoodGuidanceProfile.FAT_DENSE ->
            "الدهون لا ترفع السكر مثل الكربوهيدرات مباشرة، لكنها مركزة الطاقة؛ الكمية الصغيرة جزء مهم من تخطيط الوجبة والوزن."
        FoodGuidanceProfile.FRUIT ->
            "الفاكهة تحتوي سكريات طبيعية وكربوهيدرات. تؤكل كحصة محسوبة، والفواكه المجففة أكثر تركيزاً وأصغر حجماً."
        FoodGuidanceProfile.FREE_SUGAR ->
            "هذا مصدر للسكريات الحرة؛ لا يعالج السكري ولا يُعد أفضل تلقائياً من السكر العادي. الكمية والتوقيت يحددهما مخطط الوجبة."
        FoodGuidanceProfile.SWEET_DRINK ->
            "السكر السائل يصل بسرعة ويصعب ضبط حصته. توصي الإرشادات بالحد من المشروبات المحلاة، ولا تُستخدم لعلاج هبوط السكر إلا وفق الخطة الشخصية."
        FoodGuidanceProfile.UNSWEETENED_DRINK ->
            "المشروب بلا سكر مضاف لا يضيف السكر السائل نفسه، لكن الحليب والمرافق وما تضيفه للكأس يدخل في خطة الوجبة."
        FoodGuidanceProfile.STARCHY_SIDE ->
            "الخضر النشوية مثل البطاطس تدخل في حساب الكربوهيدرات؛ الحصة وطريقة الطهي وما يرافقها جزء من خطة الوجبة."
        FoodGuidanceProfile.SALTY_CONDIMENT ->
            "يُستعمل هذا الطعام غالباً كمرافق صغير وليس علاجاً للسكري؛ انتبه للملح وللخبز أو النشويات في الوجبة كاملة."
    },
    gout = when (profile) {
        FoodGuidanceProfile.ORGAN_MEAT ->
            "الأحشاء مصدر مركز للبيورينات؛ توصي إرشادات ACR بالحد من تناول البيورينات عند المصابين بالنقرس، مع بقاء الدواء الموصوف أساس العلاج."
        FoodGuidanceProfile.RED_MEAT_DISH,
        FoodGuidanceProfile.OILY_FISH,
        -> "قد يساهم هذا الطعام في مجموع البيورينات. لا توجد حصة واحدة تناسب الجميع؛ راقب محفزاتك وناقش الكمية مع المختص."
        FoodGuidanceProfile.SWEET_DRINK ->
            "توصي ACR بالحد من شراب الذرة عالي الفركتوز. افحص مكونات المشروب، ولا تعتبر تغيير الشراب بديلاً عن علاج خفض اليورات."
        FoodGuidanceProfile.FREE_SUGAR ->
            "ليس كل سكر هو شراب ذرة عالي الفركتوز، لكن الإكثار من السكريات لا يشكل علاجاً للنقرس وقد يصعّب ضبط الوزن."
        else ->
            "لا تثبت الأدلة أن طعاماً واحداً يمنع نوبات النقرس. النظام المتوازن يدعم الخطة، لكنه لا يستبدل دواء خفض اليورات الموصوف."
    },
    combined = when (profile) {
        FoodGuidanceProfile.SWEET_DRINK,
        FoodGuidanceProfile.FREE_SUGAR,
        -> "عند اجتماع السكري والنقرس، يكون الحد من السكر المضاف عملياً للحالتين، مع تجنب استبدال العلاج بحمية أو وصفة منزلية."
        FoodGuidanceProfile.ORGAN_MEAT ->
            "يجمع هذا الطعام بين تركيز البيورينات والحاجة إلى ضبط الدهون والحصة؛ الأفضل مناقشة بدائل أقل تركيزاً مع المختص."
        else ->
            "وازن الحصة مع الخضر ومصدر البروتين والكربوهيدرات في كامل الوجبة. لا يصنف Sehti هذا الطعام كآمن أو ممنوع لكل شخص."
    },
    portion = when (profile) {
        FoodGuidanceProfile.VEGETABLE_DISH -> "ابدأ بحصة صغيرة في الطبق وانتبه للزيت والملح والخبز المرافق؛ الوصفة المنزلية قد تختلف كثيراً."
        FoodGuidanceProfile.LEGUME -> "استعمل حصة تتوافق مع خطة الكربوهيدرات والبروتين؛ وعاء كبير ليس مكافئاً لملعقة أو طبق جانبي."
        FoodGuidanceProfile.STARCHY_MIXED_DISH,
        FoodGuidanceProfile.REFINED_STARCH,
        FoodGuidanceProfile.RICH_STARCH,
        -> "قسّم الطبق أولاً وخذ كمية محددة بدل الأكل من الوعاء المشترك؛ اجمع كل الحبوب والخبز في حساب الوجبة."
        FoodGuidanceProfile.FAT_DENSE,
        FoodGuidanceProfile.FREE_SUGAR,
        -> "استعمل مقداراً صغيراً مقصوداً؛ سهولة إضافة المزيد قد تخفي كمية كبيرة من الطاقة أو السكر."
        FoodGuidanceProfile.FRUIT -> "اختر عدداً أو قطعة محددة واحتسب الفاكهة المجففة بحصة أصغر من الطازجة."
        FoodGuidanceProfile.SWEET_DRINK -> "الحجم مهم؛ الكأس الكبير وإعادة الملء يزيدان السكر سريعاً. ناقش بديلاً غير محلى يناسب خطة السوائل."
        FoodGuidanceProfile.UNSWEETENED_DRINK -> "احتسب عدد الأكواب ضمن خطة السوائل الشخصية، خاصة عند مرض الكلى أو القلب، ولا تفترض أن المزيد أفضل."
        FoodGuidanceProfile.STARCHY_SIDE -> "ضع كمية محددة في الطبق واحسبها مع الخبز والحبوب الأخرى بدل جمع عدة مصادر نشوية بلا انتباه."
        FoodGuidanceProfile.SALTY_CONDIMENT -> "استعمل كمية صغيرة كمرافق واحتسب الملح من بقية الطبق، خاصة إذا طلب منك الفريق الصحي الحد منه."
        else -> "اجعل الكمية جزءاً من طبق متوازن وتجنب مضاعفة اللحم أو السمك أو البيض من دون مراعاة الخطة الكاملة."
    },
    preparation = when (profile) {
        FoodGuidanceProfile.VEGETABLE_DISH,
        FoodGuidanceProfile.LEGUME,
        -> "حضّره بملح أقل وزيت مقاس، واستعمل الأعشاب والتوابل والليمون حسب ملاءمتها لك."
        FoodGuidanceProfile.STARCHY_MIXED_DISH,
        FoodGuidanceProfile.REFINED_STARCH,
        -> "زد الخضر وقلل السكر والدهون المضافة، واختر الحبوب الكاملة عندما تلائم الوصفة وخطتك."
        FoodGuidanceProfile.RICH_STARCH -> "قلل الزيت أو الزبدة المضافة وتجنب جمع عدة نشويات أو حلويات في الوجبة نفسها."
        FoodGuidanceProfile.RED_MEAT_DISH,
        FoodGuidanceProfile.OILY_FISH,
        FoodGuidanceProfile.LEAN_PROTEIN,
        FoodGuidanceProfile.ORGAN_MEAT,
        FoodGuidanceProfile.EGG_OR_PLAIN_DAIRY,
        -> "فضّل الشوي أو الطهي في الفرن أو السلق على القلي، وانزع الدهون الظاهرة وخفف الملح."
        FoodGuidanceProfile.FAT_DENSE -> "قس الزيت أو الدهن بملعقة بدل سكبه مباشرة، وتجنب إضافة السكر غير الضروري."
        FoodGuidanceProfile.FRUIT -> "اختر الفاكهة كاملة بدل عصرها، ومن دون سكر أو شراب مضاف."
        FoodGuidanceProfile.FREE_SUGAR -> "خفف الكمية تدريجياً ولا تضف السكر أو العسل لمجرد أن الوصفة تقليدية."
        FoodGuidanceProfile.SWEET_DRINK -> "حضّره أو اطلبه بلا سكر أو بسكر أقل، ولا تعوضه تلقائياً بعصير محلى."
        FoodGuidanceProfile.UNSWEETENED_DRINK -> "حضّره بلا سكر أو عسل مضاف، وانتبه للحليب أو الحلويات التي تقدم معه."
        FoodGuidanceProfile.STARCHY_SIDE -> "فضّل السلق أو الفرن مع زيت وملح مقاسين على القلي، وأضف خضراً غير نشوية عند الإمكان."
        FoodGuidanceProfile.SALTY_CONDIMENT -> "صفّه أو اشطفه عند ملاءمة ذلك للطعام، ولا تضف ملحاً آخر تلقائياً إلى الطبق."
    },
    precautions = "الوصفات والأحجام تختلف بين البيوت والمطاعم. عند مرض الكلى أو القلب قد تتغير حدود السوائل والبوتاسيوم والفوسفور والبروتين والملح؛ اتبع الطبيب أو أخصائي التغذية.",
)

private fun darijaGuidance(profile: FoodGuidanceProfile) = LocalizedFoodGuidance(
    diabetes = when (profile) {
        FoodGuidanceProfile.VEGETABLE_DISH -> "الخضرة اللي ماشي نشوية كتدخل غالباً فطبق متوازن، ولكن الزيت والخبز اللي معاها يقدرو يبدلو تأثير الوجبة على السكر."
        FoodGuidanceProfile.STARCHY_MIXED_DISH -> "الحبوب ولا العجين فهاد الطبق فيهم الكربوهيدرات؛ حسب الحصة والمكونات كاملين مع خطة الماكلة ديالك."
        FoodGuidanceProfile.LEGUME -> "القطاني فيهم الكربوهيدرات والألياف والبروتين النباتي. يقدرو يدخلو فالخطة، ولكن خاص الكمية تتحسب."
        FoodGuidanceProfile.REFINED_STARCH,
        FoodGuidanceProfile.RICH_STARCH,
        -> "العجين ولا الدقيق كيزيد الكربوهيدرات، والدهنيات المضافة كتخلي الطبق مركز أكثر. رد البال للحصة وشنو كتاكل معاه."
        FoodGuidanceProfile.RED_MEAT_DISH,
        FoodGuidanceProfile.OILY_FISH,
        FoodGuidanceProfile.LEAN_PROTEIN,
        FoodGuidanceProfile.ORGAN_MEAT,
        -> "البروتين بوحدو ما كيعوضش توازن الوجبة؛ الطياب والدهون والخبز ولا البطاطا اللي معاه كيدخلو فالحساب."
        FoodGuidanceProfile.EGG_OR_PLAIN_DAIRY -> "يقدر يدخل فطبق متوازن. شوف واش كاين السكر المضاف فالحليب ومشتقاته ورد البال للطياب والمرافق."
        FoodGuidanceProfile.FAT_DENSE -> "الدهون ما كترفعش السكر بحال الكربوهيدرات مباشرة، ولكن مركزة فالطاقة؛ حتى الكمية الصغيرة كتهم فخطة الوجبة والوزن."
        FoodGuidanceProfile.FRUIT -> "الفاكهة فيها السكر الطبيعي والكربوهيدرات. كتتاكل بحصة محسوبة، والفاكهة الناشفة مركزة أكثر."
        FoodGuidanceProfile.FREE_SUGAR -> "هادشي مصدر ديال السكر الحر؛ ما كيداويش السكري وماشي حسن تلقائياً من السكر العادي. الكمية والوقت داخلين فخطة الوجبة."
        FoodGuidanceProfile.SWEET_DRINK -> "السكر فالمشروب كيوصل بسرعة والحصة ديالو كتضيع بسهولة. خاص المشروبات المحلاة تنقص، وما تعالجش بها هبوط السكر إلا حسب خطتك."
        FoodGuidanceProfile.UNSWEETENED_DRINK -> "المشروب بلا سكر مضاف ما فيهش نفس السكر السائل، ولكن الحليب وشنو كتاكل معاه وشنو كتزيد للكاس كيدخلو فالخطة."
        FoodGuidanceProfile.STARCHY_SIDE -> "الخضرة النشوية بحال البطاطا كتدخل فحساب الكربوهيدرات؛ الكمية والطياب وشنو كيتاكل معاها داخلين فالخطة."
        FoodGuidanceProfile.SALTY_CONDIMENT -> "هاد الماكلة كتكون غالباً مرافق صغير وماشي علاج للسكري؛ رد البال للملحة والخبز ولا النشويات فالوجبة كاملة."
    },
    gout = when (profile) {
        FoodGuidanceProfile.ORGAN_MEAT -> "الدوارة والكبدة مركزين فالبيورينات؛ ACR كتنصح بنقص البيورينات عند مرضى النقرس، والدوا الموصوف كيبقى أساس العلاج."
        FoodGuidanceProfile.RED_MEAT_DISH,
        FoodGuidanceProfile.OILY_FISH,
        -> "هاد الماكلة تقدر تدخل فمجموع البيورينات. ما كايناش حصة وحدة للجميع؛ راقب شنو كيحرك ليك النوبة وناقش الكمية مع المختص."
        FoodGuidanceProfile.SWEET_DRINK -> "ACR كتنصح بنقص شراب الذرة العالي فالفركتوز. قرا المكونات، وما تعوضش دوا تنقيص اليورات بتبديل المشروب بوحدو."
        FoodGuidanceProfile.FREE_SUGAR -> "ماشي كل سكر هو شراب الذرة العالي فالفركتوز، ولكن كثرة السكر ما كتداويش النقرس وتقدر تصعب ضبط الوزن."
        else -> "الدليل ما كيثبتش أن ماكلة وحدة كتمنع نوبات النقرس. الماكلة المتوازنة كتعاون الخطة وما كتعوضش دوا تنقيص اليورات."
    },
    combined = when (profile) {
        FoodGuidanceProfile.SWEET_DRINK,
        FoodGuidanceProfile.FREE_SUGAR,
        -> "ملي كيجتمعو السكري والنقرس، نقص السكر المضاف كينفع عملياً، ولكن ما تعوضش العلاج برجيم ولا وصفة ديال الدار."
        FoodGuidanceProfile.ORGAN_MEAT -> "هاد الماكلة كتجمع تركيز البيورينات مع ضرورة ضبط الدهون والحصة؛ ناقش بدائل أقل تركيزاً مع المختص."
        else -> "وازن الحصة مع الخضرة والبروتين والكربوهيدرات فالوجبة كاملة. Sehti ما كيقولش هاد الماكلة آمنة ولا ممنوعة على الجميع."
    },
    portion = when (profile) {
        FoodGuidanceProfile.VEGETABLE_DISH -> "بدا بحصة صغيرة ورد البال للزيت والملح والخبز؛ وصفة كل دار تقدر تختلف بزاف."
        FoodGuidanceProfile.LEGUME -> "خد حصة موافقة لخطة الكربوهيدرات والبروتين؛ الزلافة الكبيرة ماشي بحال شوية فالطبق."
        FoodGuidanceProfile.STARCHY_MIXED_DISH,
        FoodGuidanceProfile.REFINED_STARCH,
        FoodGuidanceProfile.RICH_STARCH,
        -> "قسم الطبق وخد كمية محددة بلا ما تاكل من الطبق المشترك؛ جمع الحبوب والخبز كاملين فحساب الوجبة."
        FoodGuidanceProfile.FAT_DENSE,
        FoodGuidanceProfile.FREE_SUGAR,
        -> "خد مقدار صغير ومقصود؛ الزيادة السهلة تقدر تخبي طاقة ولا سكر بزاف."
        FoodGuidanceProfile.FRUIT -> "حدد عدد ولا قطعة، وخلي حصة الفاكهة الناشفة أصغر من الطرية."
        FoodGuidanceProfile.SWEET_DRINK -> "الحجم كيفرق؛ الكاس الكبير والتعاود كيزيد السكر بسرعة. اختار غير المحلى إلا ناسب خطة السوائل."
        FoodGuidanceProfile.UNSWEETENED_DRINK -> "حسب الكيسان مع خطة السوائل ديالك، خصوصاً مع مرض الكلاوي ولا القلب، وما تفترضش أن الكثرة حسن."
        FoodGuidanceProfile.STARCHY_SIDE -> "حط كمية محددة فالطبق وحسبها مع الخبز والحبوب الخرين بلا ما تجمع بزاف ديال النشويات بلا ما ترد البال."
        FoodGuidanceProfile.SALTY_CONDIMENT -> "خد كمية صغيرة كمرافق وحسب الملحة ديال الطبق كامل، خصوصاً إلا قال ليك الطاقم الصحي تنقصها."
        else -> "دخل الكمية فطبق متوازن وما تضاعفش اللحم ولا الحوت ولا البيض بلا ما تحسب الخطة كاملة."
    },
    preparation = when (profile) {
        FoodGuidanceProfile.VEGETABLE_DISH,
        FoodGuidanceProfile.LEGUME,
        -> "طيب بملح أقل وزيت مقاس، واستعمل العطرية والتوابل والحامض إلا كانو مناسبين ليك."
        FoodGuidanceProfile.STARCHY_MIXED_DISH,
        FoodGuidanceProfile.REFINED_STARCH,
        -> "كثر الخضرة ونقص السكر والدهون المضافة، واختار الحبوب الكاملة إلا ناسبت الوصفة والخطة."
        FoodGuidanceProfile.RICH_STARCH -> "نقص الزيت ولا الزبدة وما تجمعش بزاف ديال النشويات والحلوة فنفس الوجبة."
        FoodGuidanceProfile.RED_MEAT_DISH,
        FoodGuidanceProfile.OILY_FISH,
        FoodGuidanceProfile.LEAN_PROTEIN,
        FoodGuidanceProfile.ORGAN_MEAT,
        FoodGuidanceProfile.EGG_OR_PLAIN_DAIRY,
        -> "الشوا ولا الفرن ولا السلق حسن من القلي، وحيد الشحمة اللي باينة ونقص الملح."
        FoodGuidanceProfile.FAT_DENSE -> "قيس الزيت ولا الدهن بالمعلقة وما تصبوش مباشرة، وما تزيدش السكر بلا ضرورة."
        FoodGuidanceProfile.FRUIT -> "اختار الفاكهة كاملة بلا ما تعصرها وبلا سكر ولا سيرو مضاف."
        FoodGuidanceProfile.FREE_SUGAR -> "نقص الكمية بشوية وما تزيدش السكر ولا العسل غير حيث الوصفة تقليدية."
        FoodGuidanceProfile.SWEET_DRINK -> "وجد ولا طلب المشروب بلا سكر ولا بسكر أقل، وما تعوضوش تلقائياً بعصير محلى."
        FoodGuidanceProfile.UNSWEETENED_DRINK -> "وجدو بلا سكر ولا عسل مضاف، ورد البال للحليب ولا الحلوة اللي كتجي معاه."
        FoodGuidanceProfile.STARCHY_SIDE -> "اختار السلق ولا الفرن بزيت وملحة مقاسين حسن من القلي، وزيد خضرة ماشي نشوية إلا أمكن."
        FoodGuidanceProfile.SALTY_CONDIMENT -> "صفيه ولا غسلو إلا كانت الماكلة كتسمح، وما تزيدش الملحة تلقائياً فالطبق."
    },
    precautions = "الوصفة والحجم كيختلفو بين الديور والمطاعم. مع مرض الكلاوي ولا القلب تقدر تتبدل السوائل والبوتاسيوم والفوسفور والبروتين والملح؛ تبع الطبيب ولا أخصائي التغذية.",
)

private fun frenchGuidance(profile: FoodGuidanceProfile) = LocalizedFoodGuidance(
    diabetes = when (profile) {
        FoodGuidanceProfile.VEGETABLE_DISH -> "Les légumes non féculents s’intègrent souvent à un repas équilibré, mais l’huile et le pain servis avec peuvent modifier l’effet global sur la glycémie."
        FoodGuidanceProfile.STARCHY_MIXED_DISH -> "Les céréales ou la pâte apportent des glucides : comptez la portion et les autres ingrédients dans le plan de repas défini avec l’équipe soignante."
        FoodGuidanceProfile.LEGUME -> "Les légumineuses associent glucides, fibres et protéines végétales. Elles peuvent faire partie du plan, mais leur quantité compte."
        FoodGuidanceProfile.REFINED_STARCH,
        FoodGuidanceProfile.RICH_STARCH,
        -> "La farine ou la pâte augmente les glucides du repas et les matières grasses ajoutées concentrent le plat. Surveillez la portion et les accompagnements."
        FoodGuidanceProfile.RED_MEAT_DISH,
        FoodGuidanceProfile.OILY_FISH,
        FoodGuidanceProfile.LEAN_PROTEIN,
        FoodGuidanceProfile.ORGAN_MEAT,
        -> "La protéine ne remplace pas l’équilibre du repas : cuisson, matières grasses, pain ou pommes de terre servis avec comptent aussi."
        FoodGuidanceProfile.EGG_OR_PLAIN_DAIRY -> "Cet aliment peut entrer dans un repas équilibré. Vérifiez les sucres ajoutés des laitages, la cuisson et les accompagnements."
        FoodGuidanceProfile.FAT_DENSE -> "Les matières grasses n’élèvent pas la glycémie comme les glucides, mais concentrent l’énergie : même une petite quantité compte dans le repas et la gestion du poids."
        FoodGuidanceProfile.FRUIT -> "Le fruit apporte des sucres naturels et des glucides. Prévoyez une portion, plus petite pour un fruit séché que pour un fruit frais."
        FoodGuidanceProfile.FREE_SUGAR -> "C’est une source de sucres libres : elle ne traite pas le diabète et n’est pas automatiquement meilleure que le sucre ordinaire. Quantité et moment dépendent du plan."
        FoodGuidanceProfile.SWEET_DRINK -> "Le sucre liquide arrive rapidement et la portion est facile à sous-estimer. Limitez les boissons sucrées et ne les utilisez pour une hypoglycémie que selon votre plan personnel."
        FoodGuidanceProfile.UNSWEETENED_DRINK -> "Sans sucre ajouté, la boisson n’apporte pas le même sucre liquide ; lait, accompagnements et ajouts dans la tasse comptent toutefois dans le plan."
        FoodGuidanceProfile.STARCHY_SIDE -> "Un légume féculent comme la pomme de terre compte parmi les glucides ; portion, cuisson et accompagnements font partie du plan de repas."
        FoodGuidanceProfile.SALTY_CONDIMENT -> "Souvent utilisé en petit accompagnement, cet aliment ne traite pas le diabète ; surveillez sel, pain et autres féculents du repas entier."
    },
    gout = when (profile) {
        FoodGuidanceProfile.ORGAN_MEAT -> "Les abats sont une source concentrée de purines. L’ACR recommande conditionnellement de limiter les purines dans la goutte ; le traitement prescrit reste central."
        FoodGuidanceProfile.RED_MEAT_DISH,
        FoodGuidanceProfile.OILY_FISH,
        -> "Cet aliment peut contribuer à l’apport total en purines. Il n’existe pas une portion universelle : observez vos déclencheurs et discutez de la quantité avec un professionnel."
        FoodGuidanceProfile.SWEET_DRINK -> "L’ACR recommande de limiter le sirop de maïs riche en fructose. Lisez les ingrédients et ne remplacez pas le traitement hypouricémiant par un simple changement de boisson."
        FoodGuidanceProfile.FREE_SUGAR -> "Tous les sucres ne sont pas du sirop de maïs riche en fructose, mais un excès de sucre ne traite pas la goutte et peut compliquer la gestion du poids."
        else -> "Les preuves ne montrent pas qu’un aliment isolé prévient les crises. Une alimentation équilibrée soutient le plan sans remplacer le traitement hypouricémiant prescrit."
    },
    combined = when (profile) {
        FoodGuidanceProfile.SWEET_DRINK,
        FoodGuidanceProfile.FREE_SUGAR,
        -> "Avec diabète et goutte, limiter les sucres ajoutés est pratique pour les deux, sans substituer un régime ou un remède maison au traitement."
        FoodGuidanceProfile.ORGAN_MEAT -> "Cet aliment cumule une forte concentration en purines et la nécessité de contrôler graisse et portion ; discutez d’alternatives moins concentrées."
        else -> "Équilibrez la portion avec les légumes, protéines et glucides du repas entier. Sehti ne classe pas cet aliment comme sûr ou interdit pour tout le monde."
    },
    portion = when (profile) {
        FoodGuidanceProfile.VEGETABLE_DISH -> "Commencez par une portion modeste et regardez huile, sel et pain servi avec ; une recette maison peut varier fortement."
        FoodGuidanceProfile.LEGUME -> "Choisissez une portion compatible avec votre plan de glucides et de protéines ; un grand bol n’équivaut pas à un accompagnement."
        FoodGuidanceProfile.STARCHY_MIXED_DISH,
        FoodGuidanceProfile.REFINED_STARCH,
        FoodGuidanceProfile.RICH_STARCH,
        -> "Servez d’abord une quantité définie au lieu de manger dans le plat commun ; additionnez toutes les céréales et le pain du repas."
        FoodGuidanceProfile.FAT_DENSE,
        FoodGuidanceProfile.FREE_SUGAR,
        -> "Utilisez une petite quantité décidée à l’avance ; en rajouter facilement peut masquer beaucoup d’énergie ou de sucre."
        FoodGuidanceProfile.FRUIT -> "Définissez un nombre ou une pièce ; une portion de fruit séché est plus petite que celle du fruit frais."
        FoodGuidanceProfile.SWEET_DRINK -> "Le volume compte : grand verre et resservice augmentent vite le sucre. Choisissez une option non sucrée compatible avec le plan hydrique."
        FoodGuidanceProfile.UNSWEETENED_DRINK -> "Comptez les tasses dans votre plan hydrique, surtout en cas de maladie rénale ou cardiaque ; davantage n’est pas automatiquement préférable."
        FoodGuidanceProfile.STARCHY_SIDE -> "Servez une quantité définie et comptez-la avec pain et autres céréales pour éviter d’accumuler plusieurs féculents sans le remarquer."
        FoodGuidanceProfile.SALTY_CONDIMENT -> "Utilisez une petite quantité en accompagnement et comptez le sel du plat entier, surtout si l’équipe soignante vous demande de le limiter."
        else -> "Intégrez la quantité à une assiette équilibrée et évitez de doubler viande, poisson ou œufs sans considérer le plan complet."
    },
    preparation = when (profile) {
        FoodGuidanceProfile.VEGETABLE_DISH,
        FoodGuidanceProfile.LEGUME,
        -> "Préparez avec moins de sel et une huile mesurée ; utilisez herbes, épices et citron s’ils vous conviennent."
        FoodGuidanceProfile.STARCHY_MIXED_DISH,
        FoodGuidanceProfile.REFINED_STARCH,
        -> "Ajoutez des légumes, réduisez sucres et graisses ajoutés, et choisissez des céréales complètes si elles conviennent à la recette et à votre plan."
        FoodGuidanceProfile.RICH_STARCH -> "Réduisez huile ou beurre ajouté et évitez d’accumuler plusieurs féculents ou desserts dans le même repas."
        FoodGuidanceProfile.RED_MEAT_DISH,
        FoodGuidanceProfile.OILY_FISH,
        FoodGuidanceProfile.LEAN_PROTEIN,
        FoodGuidanceProfile.ORGAN_MEAT,
        FoodGuidanceProfile.EGG_OR_PLAIN_DAIRY,
        -> "Préférez gril, four ou cuisson à l’eau à la friture ; retirez le gras visible et réduisez le sel."
        FoodGuidanceProfile.FAT_DENSE -> "Mesurez l’huile ou la pâte à la cuillère plutôt que de verser directement, et évitez le sucre inutile."
        FoodGuidanceProfile.FRUIT -> "Choisissez le fruit entier plutôt que pressé, sans sucre ni sirop ajouté."
        FoodGuidanceProfile.FREE_SUGAR -> "Réduisez progressivement la quantité et n’ajoutez pas sucre ou miel uniquement parce que la recette est traditionnelle."
        FoodGuidanceProfile.SWEET_DRINK -> "Préparez ou commandez sans sucre ou moins sucré, sans le remplacer automatiquement par un jus sucré."
        FoodGuidanceProfile.UNSWEETENED_DRINK -> "Préparez sans sucre ni miel ajouté et tenez compte du lait ou des pâtisseries servis avec."
        FoodGuidanceProfile.STARCHY_SIDE -> "Préférez eau ou four avec huile et sel mesurés à la friture, et ajoutez des légumes non féculents si possible."
        FoodGuidanceProfile.SALTY_CONDIMENT -> "Égouttez ou rincez si l’aliment s’y prête, et n’ajoutez pas automatiquement davantage de sel au plat."
    },
    precautions = "Recettes et portions varient entre foyers et restaurants. Une maladie rénale ou cardiaque peut modifier liquides, potassium, phosphore, protéines et sel : suivez le médecin ou le diététicien.",
)
