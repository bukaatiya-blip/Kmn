package com.example.data

val keepersDefendersPlayers: List<FootballPlayer> = listOf(
    FootballPlayer(
        id = "bounou",
        nameAr = "ياسين بونو",
        acceptedAnswers = listOf("بونو", "ياسين", "أسد الأطلس"),
        nationalityAr = "المغرب",
        flagEmoji = "🇲🇦",
        positionAr = "حارس مرمى",
        peakClubAr = "إشبيلية",
        shirtNumber = 13,
        careerPath = listOf(
            CareerStep("الوداد الرياضي", "2010–2012"),
            CareerStep("جيرونا", "2016–2019"),
            CareerStep("إشبيلية", "2019–2023"),
            CareerStep("الهلال السعودي", "2023–")
        ),
        hints = listOf(
            "بدأ في نادي الوداد المغربي وتألق بشكل مذهل في الدوري الإسباني قبل الانتقال إلى السعودية",
            "فاز بجائزة زامورا لأفضل حارس في الليغا وتُوّج بالدوري الأوروبي مرتين",
            "تصدياته الأسطورية قادت المغرب لربع نهائي ثم نصف نهائي مونديال ٢٠٢٢"
        ),
        funFactAr = "خلال ركلات الترجيح ضد إسبانيا في كأس العالم ٢٠٢٢، لم يستقبل بونو أي هدف من ثلاث ركلات متتالية.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.KEEPERS_DEFENDERS,
        jerseyPrimaryHex = 0xFF0F766E,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "ramos",
        nameAr = "سيرخيو راموس",
        acceptedAnswers = listOf("راموس", "سيرجيو راموس", "سيرخيو"),
        nationalityAr = "إسبانيا",
        flagEmoji = "🇪🇸",
        positionAr = "قلب دفاع",
        peakClubAr = "ريال مدريد",
        shirtNumber = 4,
        careerPath = listOf(
            CareerStep("إشبيلية", "2004–2005"),
            CareerStep("ريال مدريد", "2005–2021"),
            CareerStep("باريس سان جيرمان", "2021–2023"),
            CareerStep("إشبيلية", "2023–2024")
        ),
        hints = listOf(
            "قائد تاريخي وصل من الأندلس في سن ١٩ ليصبح رمزاً للدفاع والأهداف الحاسمة",
            "تُوّج بدوري أبطال أوروبا ٤ مرات وكأس العالم ٢٠١٠",
            "لا تُنسى رأسيته القاتلة في الدقيقة ٩٢:٤٨ بنهائي لشبونة ٢٠١٤"
        ),
        funFactAr = "سجل راموس أكثر من ١٠٠ هدف مع الأندية رغم لعبه في مركز قلب الدفاع.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.KEEPERS_DEFENDERS,
        jerseyPrimaryHex = 0xFFF5F5F5,
        jerseySecondaryHex = 0xFFD4AF37,
        jerseyAccentHex = 0xFF1E293B,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "neuer",
        nameAr = "مانويل نوير",
        acceptedAnswers = listOf("نوير", "مانويل"),
        nationalityAr = "ألمانيا",
        flagEmoji = "🇩🇪",
        positionAr = "حارس مرمى",
        peakClubAr = "بايرن ميونخ",
        shirtNumber = 1,
        careerPath = listOf(
            CareerStep("شالكه 04", "2006–2011"),
            CareerStep("بايرن ميونخ", "2011–")
        ),
        hints = listOf(
            "أعاد تعريف دور حارس المرمى بفضل خروجه الجريء ولعبه كمدافع حر",
            "فاز بكأس العالم ٢٠١٤ وحصد القفاز الذهبي ودوري أبطال أوروبا مرتين",
            "قائد ألماني تاريخي واشتهر بتصديه بيد واحدة في نهائيات كبرى"
        ),
        funFactAr = "لعب نوير خارج منطقة الجزاء لمسافات كبيرة جداً أمام الجزائر في مونديال ٢٠١٤ ليبتكر مفهوم «الحارس الليبرو».",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.KEEPERS_DEFENDERS,
        jerseyPrimaryHex = 0xFF0EA5E9,
        jerseySecondaryHex = 0xFF0C4A6E,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.HORIZONTAL_BAND
    ),
    FootballPlayer(
        id = "buffon",
        nameAr = "جانلويجي بوفون",
        acceptedAnswers = listOf("بوفون", "جيجي بوفون", "جانلويجي", "جيانلويجي بوفون"),
        nationalityAr = "إيطاليا",
        flagEmoji = "🇮🇹",
        positionAr = "حارس مرمى",
        peakClubAr = "يوفنتوس",
        shirtNumber = 1,
        careerPath = listOf(
            CareerStep("بارما", "1995–2001"),
            CareerStep("يوفنتوس", "2001–2018"),
            CareerStep("باريس سان جيرمان", "2018–2019"),
            CareerStep("يوفنتوس", "2019–2021"),
            CareerStep("بارما", "2021–2023")
        ),
        hints = listOf(
            "ظل وفياً لناديه رغم الهبوط للدرجة الثانية في إيطاليا عام ٢٠٠٦",
            "تُوّج بكأس العالم ٢٠٠٦ واعتزل في نفس النادي الذي بدأ فيه مسيرته",
            "يُلقب بـ «الأخطبوط» و«جيجي» وشارك في أكثر من ١١٠٠ مباراة رسمية"
        ),
        funFactAr = "استقبل بوفون هدفين فقط طوال مشوار إيطاليا في كأس العالم ٢٠٠٦ (هدف عكسي وركلة جزاء).",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.KEEPERS_DEFENDERS,
        jerseyPrimaryHex = 0xFF1F2937,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.VERTICAL_STRIPES
    ),
    FootballPlayer(
        id = "casillas",
        nameAr = "إيكر كاسياس",
        acceptedAnswers = listOf("كاسياس", "القديس", "ايكر كاسياس", "ايكر"),
        nationalityAr = "إسبانيا",
        flagEmoji = "🇪🇸",
        positionAr = "حارس مرمى",
        peakClubAr = "ريال مدريد",
        shirtNumber = 1,
        careerPath = listOf(
            CareerStep("ريال مدريد", "1999–2015"),
            CareerStep("بورتو", "2015–2020")
        ),
        hints = listOf(
            "حارس أسطوري بدأ مع ريال مدريد في سن ١٨ وخاض معه ٧٢٥ مباراة",
            "رفع كأس العالم ٢٠١٠ بعد تصديه التاريخي بقدمه في وجه روبن",
            "يُلقب في إسبانيا بـ «القديس»"
        ),
        funFactAr = "فاز كاسياس بلقب دوري أبطال أوروبا ٢٠٠٠ وهو بعمر ١٩ عاماً كأصغر حارس يفعل ذلك حينها.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.KEEPERS_DEFENDERS,
        jerseyPrimaryHex = 0xFF16A34A,
        jerseySecondaryHex = 0xFF111827,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "maldini",
        nameAr = "باولو مالديني",
        acceptedAnswers = listOf("مالديني", "باولو"),
        nationalityAr = "إيطاليا",
        flagEmoji = "🇮🇹",
        positionAr = "ظهير أيسر وقلب دفاع",
        peakClubAr = "ميلان",
        shirtNumber = 3,
        careerPath = listOf(
            CareerStep("ميلان", "1985–2009")
        ),
        hints = listOf(
            "أحد أعظم رموز الوفاء في كرة القدم، لعب ٢٥ موسماً كاملاً لنادٍ واحد في إيطاليا",
            "تُوّج بدوري أبطال أوروبا ٥ مرات والدوري الإيطالي ٧ مرات",
            "حُجب قميصه رقم ٣ ولا يُمنح إلا لأبنائه إن لعبوا للفريق الأول"
        ),
        funFactAr = "خاض باولو مالديني أكثر من ٩٠٠ مباراة مع ميلان وفاز بكأس أوروبا في ثلاثة عقود مختلفة.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.KEEPERS_DEFENDERS,
        jerseyPrimaryHex = 0xFFDC2626,
        jerseySecondaryHex = 0xFF111827,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.VERTICAL_STRIPES
    ),
    FootballPlayer(
        id = "roberto_carlos",
        nameAr = "روبرتو كارلوس",
        acceptedAnswers = listOf("كارلوس", "روبرتو", "روبرتو كارلوس"),
        nationalityAr = "البرازيل",
        flagEmoji = "🇧🇷",
        positionAr = "ظهير أيسر",
        peakClubAr = "ريال مدريد",
        shirtNumber = 3,
        careerPath = listOf(
            CareerStep("بالميراس", "1993–1995"),
            CareerStep("إنتر ميلان", "1995–1996"),
            CareerStep("ريال مدريد", "1996–2007"),
            CareerStep("فنربخشة", "2007–2009")
        ),
        hints = listOf(
            "ظهير برازيلي أسطوري امتلك أقوى قدم يسرى في تاريخ الملاعب",
            "سجل أشهر ركلة حرة ملتفة «الموزة» في مرمى فرنسا عام ١٩٩٧",
            "تُوّج بكأس العالم ٢٠٠٢ ودوري أبطال أوروبا ٣ مرات"
        ),
        funFactAr = "انطلقت ركلته الحرة ضد فرنسا عام ١٩٩٧ بسرعة تجاوزت ١٣٥ كم/ساعة قبل أن تنحني بقوة إلى داخل الشباك.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.KEEPERS_DEFENDERS,
        jerseyPrimaryHex = 0xFFFACC15,
        jerseySecondaryHex = 0xFF16A34A,
        jerseyAccentHex = 0xFF1D4ED8,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "van_dijk",
        nameAr = "فيرجيل فان دايك",
        acceptedAnswers = listOf("فان دايك", "فان ديك", "فيرجيل"),
        nationalityAr = "هولندا",
        flagEmoji = "🇳🇱",
        positionAr = "قلب دفاع",
        peakClubAr = "ليفربول",
        shirtNumber = 4,
        careerPath = listOf(
            CareerStep("سلتيك", "2013–2015"),
            CareerStep("ساوثهامبتون", "2015–2018"),
            CareerStep("ليفربول", "2018–")
        ),
        hints = listOf(
            "صخرة الدفاع الهولندية وقائد فريق «الريدز» في الدوري الإنجليزي",
            "تُوّج بجائزة أفضل لاعب في أوروبا ٢٠١٩ ودوري أبطال أوروبا في الموسم نفسه",
            "اشتهر بموسم كامل لم يتعرض فيه لأي مراوغة ناجحة في الدوري الإنجليزي"
        ),
        funFactAr = "خاض فان دايك ٥٠ مباراة متتالية في الدوري الإنجليزي دون أن يتمكن أي مهاجم من مراوغته بنجاح.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.KEEPERS_DEFENDERS,
        jerseyPrimaryHex = 0xFFC8102E,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "puyol",
        nameAr = "كارليس بويول",
        acceptedAnswers = listOf("بويول", "كارليس", "قلب الاسد"),
        nationalityAr = "إسبانيا",
        flagEmoji = "🇪🇸",
        positionAr = "قلب دفاع",
        peakClubAr = "برشلونة",
        shirtNumber = 5,
        careerPath = listOf(
            CareerStep("برشلونة", "1999–2014")
        ),
        hints = listOf(
            "قائد تاريخي بشعر طويل متجعد وروح قتالية لا تعرف الاستسلام في كامب نو",
            "سجل برأسه هدف تأهل إسبانيا إلى نهائي كأس العالم ٢٠١٠ ضد ألمانيا",
            "يُلقب بـ «قلب الأسد» وأهدى شارة القيادة في نهائي ٢٠١١ لزميله أبيدال"
        ),
        funFactAr = "لعب بويول ٥٩٣ مباراة رسمية مع برشلونة وحصد ٦ ألقاب دوري و٣ بطولات دوري أبطال أوروبا.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.KEEPERS_DEFENDERS,
        jerseyPrimaryHex = 0xFF004D98,
        jerseySecondaryHex = 0xFFA50044,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.VERTICAL_STRIPES
    ),
    FootballPlayer(
        id = "courtois",
        nameAr = "تيبو كورتوا",
        acceptedAnswers = listOf("كورتوا", "تيبو"),
        nationalityAr = "بلجيكا",
        flagEmoji = "🇧🇪",
        positionAr = "حارس مرمى",
        peakClubAr = "ريال مدريد",
        shirtNumber = 1,
        careerPath = listOf(
            CareerStep("جينك", "2009–2011"),
            CareerStep("أتلتيكو مدريد (إعارة)", "2011–2014"),
            CareerStep("تشيلسي", "2014–2018"),
            CareerStep("ريال مدريد", "2018–")
        ),
        hints = listOf(
            "حارس عملاق (متران) لعب لقطبي العاصمة الإسبانية ولنادي تشيلسي في لندن",
            "قدم أحد أعظم أداءات الحراس في تاريخ نهائي الأبطال ٢٠٢٢ بـ ٩ تصديات",
            "حصد جائزة ياشين والقفاز الذهبي في كأس العالم ٢٠١٨"
        ),
        funFactAr = "في نهائي دوري أبطال أوروبا ٢٠٢٢ ضد ليفربول، حقق كورتوا رقماً قياسياً بـ ٩ تصديات دون اهتزاز شباكه.",
        difficulty = Difficulty.HARD,
        category = PlayerCategory.KEEPERS_DEFENDERS,
        jerseyPrimaryHex = 0xFF334155,
        jerseySecondaryHex = 0xFFF2C94C,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.SOLID
    )
)
