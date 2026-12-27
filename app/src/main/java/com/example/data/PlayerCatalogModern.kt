package com.example.data

val modernStarsPlayers: List<FootballPlayer> = listOf(
    FootballPlayer(
        id = "mbappe",
        nameAr = "كيليان مبابي",
        acceptedAnswers = listOf("مبابي", "كيليان", "كليان مبابي"),
        nationalityAr = "فرنسا",
        flagEmoji = "🇫🇷",
        positionAr = "مهاجم",
        peakClubAr = "ريال مدريد",
        shirtNumber = 9,
        careerPath = listOf(
            CareerStep("موناكو", "2015–2017"),
            CareerStep("باريس سان جيرمان", "2017–2024"),
            CareerStep("ريال مدريد", "2024–")
        ),
        hints = listOf(
            "انفجر نجمه في موناكو وأصبح الهداف التاريخي لباريس سان جيرمان قبل انتقاله لإسبانيا",
            "تُوّج بكأس العالم ٢٠١٨ وسجل هاتريك تاريخياً في نهائي مونديال ٢٠٢٢",
            "يُلقب بـ «السلحفاة» ويشتهر بسرعة الانطلاق وحركة وضع اليدين على الصدر"
        ),
        funFactAr = "هو ثاني مراهق في التاريخ بعد بيليه يسجل في نهائي كأس العالم.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.MODERN_STARS,
        jerseyPrimaryHex = 0xFFF4F4F5,
        jerseySecondaryHex = 0xFF1E293B,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "haaland",
        nameAr = "إيرلينغ هالاند",
        acceptedAnswers = listOf("هالاند", "ايرلينج هالاند", "ايرلينغ"),
        nationalityAr = "النرويج",
        flagEmoji = "🇳🇴",
        positionAr = "مهاجم صريح",
        peakClubAr = "مانشستر سيتي",
        shirtNumber = 9,
        careerPath = listOf(
            CareerStep("مولده", "2017–2019"),
            CareerStep("ريد بول سالزبورغ", "2019–2020"),
            CareerStep("بوروسيا دورتموند", "2020–2022"),
            CareerStep("مانشستر سيتي", "2022–")
        ),
        hints = listOf(
            "آلة تهديف أوروبية قادمة من اسكندنافيا وتألقت في النمسا وألمانيا وإنجلترا",
            "حقق الثلاثية التاريخية مع مانشستر سيتي في موسمه الأول وحطم رقم أهداف البريميرليغ",
            "يُلقب بـ «المُدمّر» أو «الفايكنغ» ويحتفل بوضعية التأمل"
        ),
        funFactAr = "سجل هالاند ٣٦ هدفاً في موسمه الأول فقط بالدوري الإنجليزي الممتاز محطماً رقماً صمد قرابة ٣٠ عاماً.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.MODERN_STARS,
        jerseyPrimaryHex = 0xFF6CABDD,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFF1C2C5B,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "bellingham",
        nameAr = "جود بيلينغهام",
        acceptedAnswers = listOf("بيلينغهام", "بيلينجهام", "جود", "بلينغهام"),
        nationalityAr = "إنجلترا",
        flagEmoji = "🏴󠁧󠁢󠁥󠁮󠁧󠁿",
        positionAr = "لاعب وسط مهاجم",
        peakClubAr = "ريال مدريد",
        shirtNumber = 5,
        careerPath = listOf(
            CareerStep("برمنغهام سيتي", "2019–2020"),
            CareerStep("بوروسيا دورتموند", "2020–2023"),
            CareerStep("ريال مدريد", "2023–")
        ),
        hints = listOf(
            "أيقونة وسط شابة حُجب رقمه في ناديه الأول بإنجلترا قبل أن ينتقل لألمانيا ثم إسبانيا",
            "فاز بدوري أبطال أوروبا في موسمه الأول مع ريال مدريد مرتدياً قميص زيدان",
            "يشتهر باحتفاله برفع ذراعيه مفتوحتين أمام المدرجات"
        ),
        funFactAr = "كان بيلينغهام في السابعة عشرة فقط عندما حجب نادي برمنغهام سيتي قميصه رقم ٢٢ تكريماً له.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.MODERN_STARS,
        jerseyPrimaryHex = 0xFFF5F5F5,
        jerseySecondaryHex = 0xFFD4AF37,
        jerseyAccentHex = 0xFF1E293B,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "vinicius",
        nameAr = "فينيسيوس جونيور",
        acceptedAnswers = listOf("فينيسيوس", "فيني", "فيني جونيور"),
        nationalityAr = "البرازيل",
        flagEmoji = "🇧🇷",
        positionAr = "جناح أيسر",
        peakClubAr = "ريال مدريد",
        shirtNumber = 7,
        careerPath = listOf(
            CareerStep("فلامنغو", "2017–2018"),
            CareerStep("ريال مدريد", "2018–")
        ),
        hints = listOf(
            "جناح برازيلي سريع وصل إلى إسبانيا في سن ١٨ عاماً وأصبح نجم الهجوم الأول",
            "سجل في نهائيي دوري أبطال أوروبا ٢٠٢٢ و٢٠٢٤ وتُوج بجائزة «ذا بيست» من الفيفا",
            "ورث الرقم ٧ الأسطوري في النادي الملكي"
        ),
        funFactAr = "انضم فينيسيوس إلى ريال مدريد وهو في السادسة عشرة بموجب اتفاق مسبق مع فلامنغو البرازيلي.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.MODERN_STARS,
        jerseyPrimaryHex = 0xFFF5F5F5,
        jerseySecondaryHex = 0xFF1E293B,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "lamine_yamal",
        nameAr = "لامين يامال",
        acceptedAnswers = listOf("يامال", "لامين", "لامين جمال"),
        nationalityAr = "إسبانيا",
        flagEmoji = "🇪🇸",
        positionAr = "جناح أيمن",
        peakClubAr = "برشلونة",
        shirtNumber = 19,
        careerPath = listOf(
            CareerStep("أكاديمية لا ماسيا", "2014–2023"),
            CareerStep("برشلونة", "2023–")
        ),
        hints = listOf(
            "موهبة استثنائية تخرجت من أكاديمية برشلونة ولعب أساسياً قبل أن يتم السابعة عشرة",
            "تُوّج ببطولة يورو ٢٠٢٤ وسجل هدفاً رائعاً في نصف النهائي ضد فرنسا",
            "يحتفل بإظهار الرقم ٣٠٤ رمزاً لحي نشأته"
        ),
        funFactAr = "أصبح لامين يامال أصغر لاعب يشارك ويسجل في تاريخ بطولة أمم أوروبا بعمر ١٦ عاماً.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.MODERN_STARS,
        jerseyPrimaryHex = 0xFF004D98,
        jerseySecondaryHex = 0xFFA50044,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.HALF_SPLIT
    ),
    FootballPlayer(
        id = "de_bruyne",
        nameAr = "كيفن دي بروين",
        acceptedAnswers = listOf("دي بروين", "ديبروين", "كيفين دي بروين"),
        nationalityAr = "بلجيكا",
        flagEmoji = "🇧🇪",
        positionAr = "صانع ألعاب",
        peakClubAr = "مانشستر سيتي",
        shirtNumber = 17,
        careerPath = listOf(
            CareerStep("جينك", "2008–2012"),
            CareerStep("تشيلسي / فيردر بريمن", "2012–2014"),
            CareerStep("فولفسبورغ", "2014–2015"),
            CareerStep("مانشستر سيتي", "2015–")
        ),
        hints = listOf(
            "أفضل صانع ألعاب في الدوري الإنجليزي خلال العقد الأخير بعد عودته من ألمانيا",
            "عادل الرقم القياسي لأكثر التمريرات الحاسمة في موسم واحد بالبريميرليغ (٢٠ تمريرة)",
            "صاحب تمريرات قاتلة ومقوّسة من الجهة اليمنى إلى داخل منطقة الجزاء"
        ),
        funFactAr = "رغم أن تشيلسي باعه في ٢٠١٤، عاد دي بروين إلى إنجلترا ليحقق ٦ ألقاب دوري مع مانشستر سيتي.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.MODERN_STARS,
        jerseyPrimaryHex = 0xFF6CABDD,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFF1C2C5B,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "lewandowski",
        nameAr = "روبرت ليفاندوفسكي",
        acceptedAnswers = listOf("ليفاندوفسكي", "ليفا", "روبرت"),
        nationalityAr = "بولندا",
        flagEmoji = "🇵🇱",
        positionAr = "مهاجم صريح",
        peakClubAr = "بايرن ميونخ",
        shirtNumber = 9,
        careerPath = listOf(
            CareerStep("ليخ بوزنان", "2008–2010"),
            CareerStep("بوروسيا دورتموند", "2010–2014"),
            CareerStep("بايرن ميونخ", "2014–2022"),
            CareerStep("برشلونة", "2022–")
        ),
        hints = listOf(
            "الهداف التاريخي لمنتخب بولندا وأحد أعظم المهاجمين في تاريخ البوندسليغا",
            "حطم رقم غيرد مولر بتسجيل ٤١ هدفاً في موسم واحد بالدوري الألماني",
            "سجل ٥ أهداف في ٩ دقائق فقط بعد نزوله بديلاً في مباراة شهيرة"
        ),
        funFactAr = "حقق ليفاندوفسكي ٥ أهداف متتالية خلال ٨ دقائق و٥٩ ثانية ضد فولفسبورغ عام ٢٠١٥، ودخل موسوعة غينيس.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.MODERN_STARS,
        jerseyPrimaryHex = 0xFFDC2626,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "modric",
        nameAr = "لوكا مودريتش",
        acceptedAnswers = listOf("مودريتش", "لوكا", "مودرتش"),
        nationalityAr = "كرواتيا",
        flagEmoji = "🇭🇷",
        positionAr = "لاعب وسط",
        peakClubAr = "ريال مدريد",
        shirtNumber = 10,
        careerPath = listOf(
            CareerStep("دينامو زغرب", "2003–2008"),
            CareerStep("توتنهام", "2008–2012"),
            CareerStep("ريال مدريد", "2012–")
        ),
        hints = listOf(
            "ساحر خط الوسط القادم من البلقان، انتقل من لندن إلى مدريد في صيف ٢٠١٢",
            "حصد الكرة الذهبية ٢٠١٨ وقاد منتخب بلاده الصغير إلى نهائي كأس العالم",
            "يشتهر بتمريراته المذهلة بخارج القدم (تريفيلا)"
        ),
        funFactAr = "أنهى مودريتش احتكار ميسي ورونالدو للكرة الذهبية الذي استمر ١٠ سنوات متتالية في ٢٠١٨.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.MODERN_STARS,
        jerseyPrimaryHex = 0xFFFFFFFF,
        jerseySecondaryHex = 0xFFDC2626,
        jerseyAccentHex = 0xFF1D4ED8,
        jerseyPattern = JerseyPattern.HALF_SPLIT
    ),
    FootballPlayer(
        id = "kane",
        nameAr = "هاري كين",
        acceptedAnswers = listOf("كين", "هاري"),
        nationalityAr = "إنجلترا",
        flagEmoji = "🏴󠁧󠁢󠁥󠁮󠁧󠁿",
        positionAr = "مهاجم",
        peakClubAr = "توتنهام",
        shirtNumber = 9,
        careerPath = listOf(
            CareerStep("ليستر / نورويتش (إعارة)", "2011–2013"),
            CareerStep("توتنهام", "2013–2023"),
            CareerStep("بايرن ميونخ", "2023–")
        ),
        hints = listOf(
            "الهداف التاريخي لنادي توتنهام والمنتخب الإنجليزي قبل انتقاله إلى ألمانيا",
            "حقق الحذاء الذهبي الأوروبي ٢٠٢٤ في موسمه الأول مع العملاق البافاري",
            "يجمع بين الحس التهديفي القاتل وصناعة الألعاب من منتصف الملعب"
        ),
        funFactAr = "حصل هاري كين على لقب هداف كأس العالم ٢٠١٨ في روسيا برصيد ٦ أهداف.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.MODERN_STARS,
        jerseyPrimaryHex = 0xFFF4F4F5,
        jerseySecondaryHex = 0xFF1E3A8A,
        jerseyAccentHex = 0xFF1E3A8A,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "rodri",
        nameAr = "رودري",
        acceptedAnswers = listOf("رودريغو هيرنانديز", "رودريغو", "رودري هيرنانديز"),
        nationalityAr = "إسبانيا",
        flagEmoji = "🇪🇸",
        positionAr = "لاعب وسط دفاعي",
        peakClubAr = "مانشستر سيتي",
        shirtNumber = 16,
        careerPath = listOf(
            CareerStep("فياريال", "2015–2018"),
            CareerStep("أتلتيكو مدريد", "2018–2019"),
            CareerStep("مانشستر سيتي", "2019–")
        ),
        hints = listOf(
            "العقل المدبر في وسط الميدان لإسبانيا ومانشستر سيتي",
            "سجل هدف الفوز في نهائي دوري أبطال أوروبا ٢٠٢٣ وتُوّج بالكرة الذهبية ٢٠٢٤",
            "خاض سلسلة قياسية تاريخية من المباريات المتتالية دون خسارة"
        ),
        funFactAr = "فاز رودري بلقب أفضل لاعب في بطولة يورو ٢٠٢٤ قبل أن يحصد الكرة الذهبية في العام نفسه.",
        difficulty = Difficulty.HARD,
        category = PlayerCategory.MODERN_STARS,
        jerseyPrimaryHex = 0xFF6CABDD,
        jerseySecondaryHex = 0xFF1E293B,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.SOLID
    )
)
