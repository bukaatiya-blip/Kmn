package com.example.data

val legendsPlayers: List<FootballPlayer> = listOf(
    FootballPlayer(
        id = "messi",
        nameAr = "ليونيل ميسي",
        acceptedAnswers = listOf("ميسي", "ليو ميسي", "ليونيل اندريس ميسي"),
        nationalityAr = "الأرجنتين",
        flagEmoji = "🇦🇷",
        positionAr = "مهاجم وصانع ألعاب",
        peakClubAr = "برشلونة",
        shirtNumber = 10,
        careerPath = listOf(
            CareerStep("برشلونة", "2004–2021"),
            CareerStep("باريس سان جيرمان", "2021–2023"),
            CareerStep("إنتر ميامي", "2023–")
        ),
        hints = listOf(
            "نشأ في أكاديمية لا ماسيا الشهيرة وتألق في الدوري الإسباني",
            "حصد الكرة الذهبية ٨ مرات وقاد منتخب بلاده للتتويج بكأس العالم ٢٠٢٢",
            "يُلقب بـ «البرغوث» وهو الهداف التاريخي لنادي برشلونة"
        ),
        funFactAr = "سجل ميسي ٩١ هدفاً رسمياً في عام ميلادي واحد (٢٠١٢)، وهو رقم قياسي عالمي مذهل.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFF004D98,
        jerseySecondaryHex = 0xFFA50044,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.VERTICAL_STRIPES
    ),
    FootballPlayer(
        id = "ronaldo_cr7",
        nameAr = "كريستيانو رونالدو",
        acceptedAnswers = listOf("رونالدو", "كريستيانو", "الدون", "سي ار سفن", "كرستيانو رونالدو"),
        nationalityAr = "البرتغال",
        flagEmoji = "🇵🇹",
        positionAr = "مهاجم",
        peakClubAr = "ريال مدريد",
        shirtNumber = 7,
        careerPath = listOf(
            CareerStep("سبورتينغ لشبونة", "2002–2003"),
            CareerStep("مانشستر يونايتد", "2003–2009"),
            CareerStep("ريال مدريد", "2009–2018"),
            CareerStep("يوفنتوس", "2018–2021"),
            CareerStep("النصر السعودي", "2023–")
        ),
        hints = listOf(
            "بدأ مسيرته في لشبونة وحقق المجد في إنجلترا وإسبانيا وإيطاليا",
            "تُوّج بدوري أبطال أوروبا ٥ مرات وبطولة يورو ٢٠١٦ مع منتخب بلاده",
            "يُلقب بـ «الدون» ويشتهر باحتفاله العالمي بالقفزة الشهيرة"
        ),
        funFactAr = "هو أول لاعب في التاريخ يسجل أكثر من ١٠٠ هدف في أربع دوريات مختلفة ومع منتخب بلاده.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFFF5F5F5,
        jerseySecondaryHex = 0xFFD4AF37,
        jerseyAccentHex = 0xFF1E293B,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "pele",
        nameAr = "بيليه",
        acceptedAnswers = listOf("ادسون ارانتيس دو ناسيمنتو", "الجوهرة السوداء", "بليه"),
        nationalityAr = "البرازيل",
        flagEmoji = "🇧🇷",
        positionAr = "مهاجم",
        peakClubAr = "سانتوس",
        shirtNumber = 10,
        careerPath = listOf(
            CareerStep("سانتوس", "1956–1974"),
            CareerStep("نيويورك كوزموس", "1975–1977")
        ),
        hints = listOf(
            "قضى معظم مسيرته في أحد أعرق الأندية البرازيلية بالقميص الأبيض",
            "اللاعب الوحيد في التاريخ الذي تُوّج بكأس العالم ٣ مرات",
            "يُلقب بـ «ملك كرة القدم» و«الجوهرة السوداء»"
        ),
        funFactAr = "حقق بيليه أول لقب كأس عالم له عام ١٩٥٨ وهو بعمر ١٧ عاماً فقط مسجلاً هدفين في النهائي.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFFF7D117,
        jerseySecondaryHex = 0xFF009C3B,
        jerseyAccentHex = 0xFF009C3B,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "maradona",
        nameAr = "دييغو مارادونا",
        acceptedAnswers = listOf("مارادونا", "دييجو مارادونا", "ماردونا", "دييغو"),
        nationalityAr = "الأرجنتين",
        flagEmoji = "🇦🇷",
        positionAr = "صانع ألعاب",
        peakClubAr = "نابولي",
        shirtNumber = 10,
        careerPath = listOf(
            CareerStep("بوكا جونيورز", "1981–1982"),
            CareerStep("برشلونة", "1982–1984"),
            CareerStep("نابولي", "1984–1991"),
            CareerStep("إشبيلية", "1992–1993")
        ),
        hints = listOf(
            "تحول إلى أسطورة خالدة في جنوب إيطاليا وقاد فريقه للقب الدوري مرتين",
            "تُوّج بكأس العالم ١٩٨٦ وسجل في ربع النهائي هدفاً وُصف بهدف القرن",
            "يحمل ملعب نادي نابولي الإيطالي اسمه تخليداً لإنجازاته"
        ),
        funFactAr = "عام ١٩٨٦، راوغ مارادونا ٥ لاعبين إنجليز مع الحارس في ١٠ ثوانٍ ليسجل أشهر هدف في تاريخ المونديال.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFF38BDF8,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.VERTICAL_STRIPES
    ),
    FootballPlayer(
        id = "zidane",
        nameAr = "زين الدين زيدان",
        acceptedAnswers = listOf("زيدان", "زيزو"),
        nationalityAr = "فرنسا",
        flagEmoji = "🇫🇷",
        positionAr = "لاعب وسط مهاجم",
        peakClubAr = "ريال مدريد",
        shirtNumber = 5,
        careerPath = listOf(
            CareerStep("بوردو", "1992–1996"),
            CareerStep("يوفنتوس", "1996–2001"),
            CareerStep("ريال مدريد", "2001–2006")
        ),
        hints = listOf(
            "أحد أعظم لاعبي خط الوسط من أصول جزائرية وتألق في إيطاليا وإسبانيا",
            "سجل هدفين بالرأس في نهائي كأس العالم ١٩٩٨ وهدفاً طائراً أسطورياً في نهائي أبطال ٢٠٠٢",
            "يُلقب بـ «زيزو» وقاد ريال مدريد كمدرب لتحقيق ٣ بطولات أبطال أوروبا متتالية"
        ),
        funFactAr = "هو أول مدرب في العصر الحديث يحقق دوري أبطال أوروبا ٣ مواسم متتالية مع ريال مدريد.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFF1D4ED8,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFEF4444,
        jerseyPattern = JerseyPattern.HORIZONTAL_BAND
    ),
    FootballPlayer(
        id = "ronaldinho",
        nameAr = "رونالدينيو",
        acceptedAnswers = listOf("رونالدينهو", "الساحر", "رونالدينيو غاوتشو"),
        nationalityAr = "البرازيل",
        flagEmoji = "🇧🇷",
        positionAr = "صانع ألعاب وجناح",
        peakClubAr = "برشلونة",
        shirtNumber = 10,
        careerPath = listOf(
            CareerStep("غريميو", "1998–2001"),
            CareerStep("باريس سان جيرمان", "2001–2003"),
            CareerStep("برشلونة", "2003–2008"),
            CareerStep("ميلان", "2008–2011")
        ),
        hints = listOf(
            "اكتُشف في البرازيل وتألق في باريس قبل أن يعيد البسمة إلى ملعب كامب نو",
            "تُوّج بكأس العالم ٢٠٠٢ وبالكرة الذهبية عام ٢٠٠٥",
            "يُعرف بابتسامته الدائمة ومهاراته السحرية وصفّقت له جماهير البرنابيو وقوفاً"
        ),
        funFactAr = "يُعد رونالدينيو من القلة القليلة التي حققت كأس العالم ودوري أبطال أوروبا وكوبا ليبرتادوريس والكرة الذهبية.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFF004D98,
        jerseySecondaryHex = 0xFFA50044,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.HALF_SPLIT
    ),
    FootballPlayer(
        id = "ronaldo_r9",
        nameAr = "رونالدو نازاريو",
        acceptedAnswers = listOf("الظاهرة", "رونالدو الظاهرة", "نازاريو", "رونالدو البرازيلي"),
        nationalityAr = "البرازيل",
        flagEmoji = "🇧🇷",
        positionAr = "مهاجم صريح",
        peakClubAr = "إنتر ميلان",
        shirtNumber = 9,
        careerPath = listOf(
            CareerStep("آيندهوفن", "1994–1996"),
            CareerStep("برشلونة", "1996–1997"),
            CareerStep("إنتر ميلان", "1997–2002"),
            CareerStep("ريال مدريد", "2002–2007"),
            CareerStep("ميلان", "2007–2008")
        ),
        hints = listOf(
            "مهاجم استثنائي ارتدى قميصي الغريمين في إسبانيا وفي مدينة ميلانو أيضاً",
            "فاز بالكرة الذهبية مرتين وتصدّر هدافي كأس العالم ٢٠٠٢ برصيد ٨ أهداف",
            "يُلقب بـ «الظاهرة» ولا تُنسى قصة شعره الشهيرة في مونديال كوريا واليابان"
        ),
        funFactAr = "فاز بجائزة أفضل لاعب في العالم من الفيفا عام ١٩٩٦ وهو في سن العشرين فقط.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFF1E3A8A,
        jerseySecondaryHex = 0xFF111827,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.VERTICAL_STRIPES
    ),
    FootballPlayer(
        id = "iniesta",
        nameAr = "أندريس إنييستا",
        acceptedAnswers = listOf("انييستا", "اندريس انييستا", "الرسام", "انيستا"),
        nationalityAr = "إسبانيا",
        flagEmoji = "🇪🇸",
        positionAr = "لاعب وسط",
        peakClubAr = "برشلونة",
        shirtNumber = 8,
        careerPath = listOf(
            CareerStep("برشلونة", "2002–2018"),
            CareerStep("فيسيل كوبي", "2018–2023"),
            CareerStep("الإمارات الإماراتي", "2023–2024")
        ),
        hints = listOf(
            "أحد ركائز الجيل الذهبي لإسبانيا وبرشلونة وقضى ١٦ موسماً مع الفريق الكتالوني",
            "سجل هدف التتويج التاريخي لمنتخب إسبانيا في نهائي كأس العالم ٢٠١٠",
            "يُلقب بـ «الرسام» ويشتهر بأناقته الفائقة وتمريرته الهادئة"
        ),
        funFactAr = "بعد تسجيله هدف نهائي كأس العالم ٢٠١٠، كشف عن رسالة وفاء على قميصه الداخلي لصديقه الراحل داني خاركي.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFFB91C1C,
        jerseySecondaryHex = 0xFFF2C94C,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "xavi",
        nameAr = "تشافي هيرنانديز",
        acceptedAnswers = listOf("تشافي", "اكزافي", "تشافي هرنانديز"),
        nationalityAr = "إسبانيا",
        flagEmoji = "🇪🇸",
        positionAr = "لاعب وسط",
        peakClubAr = "برشلونة",
        shirtNumber = 6,
        careerPath = listOf(
            CareerStep("برشلونة", "1998–2015"),
            CareerStep("السد القطري", "2015–2019")
        ),
        hints = listOf(
            "مهندس أسلوب «التيكي تاكا» واختتم مسيرته لاعباً في الملاعب القطرية",
            "تُوّج مع منتخب بلاده ببطولتي يورو وكأس العالم ٢٠١٠",
            "يُلقب بـ «المايسترو» وعاد لاحقاً لتدريب ناديه الأم برشلونة"
        ),
        funFactAr = "خاض تشافي أكثر من ٧٦٠ مباراة رسمية مع برشلونة قبل انتقاله إلى نادي السد القطري.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFF004D98,
        jerseySecondaryHex = 0xFFA50044,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.VERTICAL_STRIPES
    ),
    FootballPlayer(
        id = "henry",
        nameAr = "تيري هنري",
        acceptedAnswers = listOf("هنري", "تييري هنري", "تيري هينري"),
        nationalityAr = "فرنسا",
        flagEmoji = "🇫🇷",
        positionAr = "مهاجم",
        peakClubAr = "أرسنال",
        shirtNumber = 14,
        careerPath = listOf(
            CareerStep("موناكو", "1994–1999"),
            CareerStep("يوفنتوس", "1999"),
            CareerStep("أرسنال", "1999–2007"),
            CareerStep("برشلونة", "2007–2010"),
            CareerStep("نيويورك ريد بولز", "2010–2014")
        ),
        hints = listOf(
            "أسطورة هجومية قاد فريق «اللا هزيمة» الشهير في الدوري الإنجليزي",
            "فاز بكأس العالم ١٩٩٨ ودوري أبطال أوروبا ٢٠٠٩ مع برشلونة",
            "يُلقب بـ «الغزال» وأُقيم له تمثال أمام ملعب الإمارات في لندن"
        ),
        funFactAr = "حقق تيري هنري لقب هداف الدوري الإنجليزي الممتاز ٤ مرات وهو الهداف التاريخي لنادي أرسنال.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFFDC2626,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.HALF_SPLIT
    ),
    FootballPlayer(
        id = "cruyff",
        nameAr = "يوهان كرويف",
        acceptedAnswers = listOf("كرويف", "يوهان كرايف", "الطائر الهولندي"),
        nationalityAr = "هولندا",
        flagEmoji = "🇳🇱",
        positionAr = "مهاجم وصانع ألعاب",
        peakClubAr = "أياكس",
        shirtNumber = 14,
        careerPath = listOf(
            CareerStep("أياكس", "1964–1973"),
            CareerStep("برشلونة", "1973–1978"),
            CareerStep("فينورد", "1983–1984")
        ),
        hints = listOf(
            "رمز الكرة الشاملة وصنع فلسفة هجومية غيّرت تاريخ كرة القدم",
            "حصد الكرة الذهبية ٣ مرات وقاد أياكس لتحقيق ٣ كؤوس أوروبية متتالية",
            "سُمّيت إحدى أشهر المراوغات في تاريخ اللعبة باسمه وتنتهي بلفة ذكية بالقدم"
        ),
        funFactAr = "اختار كرويف ارتداء الرقم ١٤ بشكل غير تقليدي بعد أن كان الرقم غير مألوف للنجوم الكبار حينها.",
        difficulty = Difficulty.HARD,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFFEA580C,
        jerseySecondaryHex = 0xFF111827,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "kaka",
        nameAr = "ريكاردو كاكا",
        acceptedAnswers = listOf("كاكا", "ريكاردو ايزيكسون"),
        nationalityAr = "البرازيل",
        flagEmoji = "🇧🇷",
        positionAr = "لاعب وسط مهاجم",
        peakClubAr = "ميلان",
        shirtNumber = 22,
        careerPath = listOf(
            CareerStep("ساو باولو", "2001–2003"),
            CareerStep("ميلان", "2003–2009"),
            CareerStep("ريال مدريد", "2009–2013"),
            CareerStep("أورلاندو سيتي", "2014–2017")
        ),
        hints = listOf(
            "اشتهر بانطلاقاته السريعة وأخلاقه العالية في الدوري الإيطالي مع الروسونيري",
            "آخر لاعب فاز بالكرة الذهبية عام ٢٠٠٧ قبل هيمنة ميسي ورونالدو الطويلة",
            "تُوّج بدوري أبطال أوروبا ٢٠٠٧ وتصدر قائمة هدافي البطولة في ذلك الموسم"
        ),
        funFactAr = "سجل كاكا أحد أجمل أهداف دوري الأبطال ضد مانشستر يونايتد عام ٢٠٠٧ عندما تسبب بتصادم مدافعين في لقطة شهيرة.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.LEGENDS,
        jerseyPrimaryHex = 0xFFDC2626,
        jerseySecondaryHex = 0xFF111827,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.VERTICAL_STRIPES
    )
)
