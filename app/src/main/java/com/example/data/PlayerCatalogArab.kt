package com.example.data

val arabStarsPlayers: List<FootballPlayer> = listOf(
    FootballPlayer(
        id = "salah",
        nameAr = "محمد صلاح",
        acceptedAnswers = listOf("صلاح", "مو صلاح", "فخر العرب", "ابو مكة"),
        nationalityAr = "مصر",
        flagEmoji = "🇪🇬",
        positionAr = "جناح أيمن",
        peakClubAr = "ليفربول",
        shirtNumber = 11,
        careerPath = listOf(
            CareerStep("المقاولون العرب", "2010–2012"),
            CareerStep("بازل", "2012–2014"),
            CareerStep("تشيلسي", "2014–2015"),
            CareerStep("فيورنتينا / روما", "2015–2017"),
            CareerStep("ليفربول", "2017–")
        ),
        hints = listOf(
            "انتقل من الدوري المصري إلى سويسرا قبل أن يتألق بقوة في إيطاليا وإنجلترا",
            "تُوّج بدوري أبطال أوروبا ٢٠١٩ وحقق الحذاء الذهبي للدوري الإنجليزي عدة مرات",
            "يُلقب بـ «فخر العرب» و«الملك المصري» في ملعب أنفيلد"
        ),
        funFactAr = "حطم صلاح رقم الأهداف في موسم واحد من ٣٨ جولة في الدوري الإنجليزي موسم ٢٠١٧–٢٠١٨ بتسجيل ٣٢ هدفاً.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFFC8102E,
        jerseySecondaryHex = 0xFFF2C94C,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "mahrez",
        nameAr = "رياض محرز",
        acceptedAnswers = listOf("محرز", "رياض"),
        nationalityAr = "الجزائر",
        flagEmoji = "🇩🇿",
        positionAr = "جناح أيمن",
        peakClubAr = "مانشستر سيتي",
        shirtNumber = 26,
        careerPath = listOf(
            CareerStep("لوهافر", "2011–2014"),
            CareerStep("ليستر سيتي", "2014–2018"),
            CareerStep("مانشستر سيتي", "2018–2023"),
            CareerStep("الأهلي السعودي", "2023–")
        ),
        hints = listOf(
            "كان بطل معجزة تاريخية في الدوري الإنجليزي عام ٢٠١٦ قبل انتقاله إلى السيتي",
            "فاز بجائزة أفضل لاعب في إفريقيا ٢٠١٦ وكأس أمم إفريقيا ٢٠١٩",
            "يُلقب بـ «ساحر العرب» ويشتهر بلمسته الأولى الخرافية في الاستلام"
        ),
        funFactAr = "أصبح محرز أول لاعب جزائري وعربي يتوج بجائزة أفضل لاعب في الدوري الإنجليزي من رابطة المحترفين.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFF6CABDD,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFF1C2C5B,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "hakimi",
        nameAr = "أشرف حكيمي",
        acceptedAnswers = listOf("حكيمي", "اشرف حكيمي", "اشرف"),
        nationalityAr = "المغرب",
        flagEmoji = "🇲🇦",
        positionAr = "ظهير أيمن",
        peakClubAr = "باريس سان جيرمان",
        shirtNumber = 2,
        careerPath = listOf(
            CareerStep("ريال مدريد", "2017–2018"),
            CareerStep("بوروسيا دورتموند", "2018–2020"),
            CareerStep("إنتر ميلان", "2020–2021"),
            CareerStep("باريس سان جيرمان", "2021–")
        ),
        hints = listOf(
            "تدرج في أكاديمية ريال مدريد ولعب في ألمانيا وإيطاليا قبل فرنسا",
            "كان أحد أبطال الإنجاز التاريخي ببلوغ نصف نهائي كأس العالم ٢٠٢٢",
            "يشتهر بسرعته الفائقة وتنفيذه ركلة «بانينكا» الحاسمة ضد إسبانيا"
        ),
        funFactAr = "يُعد حكيمي من اللاعبين القلائل الذين حققوا دوريات كبرى في إسبانيا (أبطال أوروبا) وإيطاليا وفرنسا قبل سن ٢٤.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFF004170,
        jerseySecondaryHex = 0xFFDA291C,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.HORIZONTAL_BAND
    ),
    FootballPlayer(
        id = "salem_aldawsari",
        nameAr = "سالم الدوسري",
        acceptedAnswers = listOf("الدوسري", "سالم", "التورنيدو"),
        nationalityAr = "السعودية",
        flagEmoji = "🇸🇦",
        positionAr = "جناح أيسر",
        peakClubAr = "الهلال",
        shirtNumber = 29,
        careerPath = listOf(
            CareerStep("الهلال السعودي", "2011–2018"),
            CareerStep("فياريال (إعارة)", "2018"),
            CareerStep("الهلال السعودي", "2018–")
        ),
        hints = listOf(
            "قائد كتيبة «الأزرق» وخاض تجربة احترافية قصيرة في الدوري الإسباني",
            "تُوّج بجائزة أفضل لاعب في آسيا وسجل هدف الفوز الشهير ضد الأرجنتين في مونديال ٢٠٢٢",
            "يُلقب بـ «التورنيدو» ويشتهر بحركته البهلوانية بعد التسجيل"
        ),
        funFactAr = "أصبح سالم الدوسري الهداف العربي التاريخي في بطولات كأس العالم بالتساوي مع سامي الجابر (٣ أهداف).",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFF1D4ED8,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFF38BDF8,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "ziyech",
        nameAr = "حكيم زياش",
        acceptedAnswers = listOf("زياش", "حكيم"),
        nationalityAr = "المغرب",
        flagEmoji = "🇲🇦",
        positionAr = "جناح وصانع ألعاب",
        peakClubAr = "أياكس",
        shirtNumber = 22,
        careerPath = listOf(
            CareerStep("تفينتي", "2014–2016"),
            CareerStep("أياكس", "2016–2020"),
            CareerStep("تشيلسي", "2020–2023"),
            CareerStep("غلطة سراي", "2023–")
        ),
        hints = listOf(
            "تألق بشكل لافت في الدوري الهولندي وبلغ نصف نهائي دوري الأبطال ٢٠١٩",
            "حقق دوري أبطال أوروبا ٢٠٢١ مع نادٍ إنجليزي في لندن",
            "يُلقب بـ «الساحر المغربي» ويتميز بقدمه اليسرى المتقنة في العرضيات والتسديد"
        ),
        funFactAr = "حقق زياش جائزة أفضل لاعب في الدوري الهولندي ونادي أياكس ثلاث سنوات متتالية قبل انتقاله إلى إنجلترا.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFFB91C1C,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFF16A34A,
        jerseyPattern = JerseyPattern.DIAGONAL_SASH
    ),
    FootballPlayer(
        id = "marmoush",
        nameAr = "عمر مرموش",
        acceptedAnswers = listOf("مرموش", "عمر"),
        nationalityAr = "مصر",
        flagEmoji = "🇪🇬",
        positionAr = "مهاجم وجناح",
        peakClubAr = "آينتراخت فرانكفورت",
        shirtNumber = 7,
        careerPath = listOf(
            CareerStep("وادي دجلة", "2016–2017"),
            CareerStep("فولفسبورغ", "2017–2023"),
            CareerStep("آينتراخت فرانكفورت", "2023–2025"),
            CareerStep("مانشستر سيتي", "2025–")
        ),
        hints = listOf(
            "تطور سريعاً في الدوري الألماني بعد خروجه من نادي وادي دجلة",
            "انفجر تهديفياً في البوندسليغا بركلات حرة مذهلة قبل انتقاله للدوري الإنجليزي",
            "زميل محمد صلاح في هجوم منتخب الفراعنة"
        ),
        funFactAr = "سجل مرموش ثلاث ركلات حرة مباشرة في ثلاث مباريات متتالية مع آينتراخت فرانكفورت في موسم تاريخي.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFF6CABDD,
        jerseySecondaryHex = 0xFF111827,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "aboutrika",
        nameAr = "محمد أبو تريكة",
        acceptedAnswers = listOf("ابو تريكة", "ابوتريكة", "ابوتريكه", "تريكة", "الماجيكو"),
        nationalityAr = "مصر",
        flagEmoji = "🇪🇬",
        positionAr = "صانع ألعاب",
        peakClubAr = "الأهلي المصري",
        shirtNumber = 22,
        careerPath = listOf(
            CareerStep("الترسانة", "1997–2004"),
            CareerStep("الأهلي المصري", "2004–2013"),
            CareerStep("بني ياس (إعارة)", "2013")
        ),
        hints = listOf(
            "أيقونة القلعة الحمراء وأحد أكثر اللاعبين شعبية في تاريخ الكرة العربية",
            "تُوّج بدوري أبطال إفريقيا ٥ مرات وبكأس أمم إفريقيا مرتين متتاليتين",
            "يُلقب بـ «الماجيكو» و«أمير القلوب» واشتهر بالرقم ٢٢"
        ),
        funFactAr = "سجل أبو تريكة ركلة الترجيح الحاسمة في نهائي أمم إفريقيا ٢٠٠٦ وهدف الفوز في نهائي ٢٠٠٨.",
        difficulty = Difficulty.EASY,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFFC8102E,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "majed_abdullah",
        nameAr = "ماجد عبد الله",
        acceptedAnswers = listOf("ماجد", "ماجد عبدالله", "اسطورة الكرة السعودية", "بيليه الصحراء"),
        nationalityAr = "السعودية",
        flagEmoji = "🇸🇦",
        positionAr = "مهاجم",
        peakClubAr = "النصر السعودي",
        shirtNumber = 9,
        careerPath = listOf(
            CareerStep("النصر السعودي", "1977–1998")
        ),
        hints = listOf(
            "أمضى مسيرته الكروية الكاملة لأكثر من ٢٠ عاماً بقميص نادٍ واحد باللونين الأصفر والأزرق",
            "تُوّج بكأس آسيا مرتين وحصد جائزة هداف الدوري السعودي ٦ مرات",
            "يُلقب بـ «الجوهرة العربية» و«بيليه الصحراء»"
        ),
        funFactAr = "يُعد ماجد عبد الله الهداف التاريخي للمنتخب السعودي ونادي النصر عبر العصور.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFFFACC15,
        jerseySecondaryHex = 0xFF1D4ED8,
        jerseyAccentHex = 0xFF1D4ED8,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "madjer",
        nameAr = "رابح ماجر",
        acceptedAnswers = listOf("ماجر", "رابح"),
        nationalityAr = "الجزائر",
        flagEmoji = "🇩🇿",
        positionAr = "مهاجم",
        peakClubAr = "بورتو",
        shirtNumber = 8,
        careerPath = listOf(
            CareerStep("نصر حسين داي", "1975–1983"),
            CareerStep("راسينغ باريس", "1983–1985"),
            CareerStep("بورتو", "1985–1991"),
            CareerStep("فالنسيا", "1988")
        ),
        hints = listOf(
            "أول لاعب عربي يتوج بلقب دوري أبطال أوروبا في التاريخ (١٩٨٧)",
            "سجل في المباراة النهائية هدفاً خالداً بكعب قدمه ضد بايرن ميونخ",
            "أطلق العالم اسم عائلته على طريقة التسجيل بالكعب"
        ),
        funFactAr = "لا يزال يُطلق على كل هدف يُسجّل بالكعب في أوروبا وإفريقيا مصطلح «الماجر» تيمناً بهدفه التاريخي.",
        difficulty = Difficulty.HARD,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFF1D4ED8,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.VERTICAL_STRIPES
    ),
    FootballPlayer(
        id = "afif",
        nameAr = "أكرم عفيف",
        acceptedAnswers = listOf("عفيف", "اكرم عفيف", "اكرم"),
        nationalityAr = "قطر",
        flagEmoji = "🇶🇦",
        positionAr = "جناح أيسر",
        peakClubAr = "السد القطري",
        shirtNumber = 11,
        careerPath = listOf(
            CareerStep("يوبين البلجيكي", "2015–2016"),
            CareerStep("فياريال", "2016–2018"),
            CareerStep("السد القطري", "2018–")
        ),
        hints = listOf(
            "نجم «العنابي» الأول وخاض تجربة شبابية في إسبانيا وبلجيكا",
            "فاز بجائزة أفضل لاعب في آسيا مرتين وقاد بلاده لتحقيق كأس آسيا ٢٠١٩ و٢٠٢٣",
            "اشتهر باحتفاله بورقة اللعب السحرية بعد تسجيله ثلاثية في نهائي ٢٠٢٣"
        ),
        funFactAr = "سجل أكرم عفيف هاتريك تاريخياً في نهائي كأس آسيا ٢٠٢٣ أمام الأردن ليحسم اللقب الثاني لقطر.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFF7F1D1D,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "amrabat",
        nameAr = "سفيان أمرابط",
        acceptedAnswers = listOf("امرابط", "سفيان امرابط", "سفيان"),
        nationalityAr = "المغرب",
        flagEmoji = "🇲🇦",
        positionAr = "لاعب وسط دفاعي",
        peakClubAr = "فيورنتينا",
        shirtNumber = 4,
        careerPath = listOf(
            CareerStep("أوتريخت / فينورد", "2014–2018"),
            CareerStep("كلوب بروج", "2018–2019"),
            CareerStep("فيورنتينا", "2020–2024"),
            CareerStep("مانشستر يونايتد (إعارة)", "2023–2024"),
            CareerStep("فنربخشة", "2024–")
        ),
        hints = listOf(
            "لاعب وسط قتالي برز بقوة في الدوري الإيطالي ثم خطف أنظار إنجلترا",
            "كان صمام الأمان الحقيقي في خط وسط المغرب خلال مونديال قطر ٢٠٢٢",
            "لا تُنسى لقطة مطاردته الخرافية لمبابي ومشاركته في حسم التأهل أمام إسبانيا والبرتغال"
        ),
        funFactAr = "لعب سفيان أمرابط مباراة إسبانيا في كأس العالم ٢٠٢٢ بعد تلقيه حقن مسكنة بسبب إصابة في الظهر.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFF6D28D9,
        jerseySecondaryHex = 0xFFFFFFFF,
        jerseyAccentHex = 0xFFF2C94C,
        jerseyPattern = JerseyPattern.SOLID
    ),
    FootballPlayer(
        id = "al_hadary",
        nameAr = "عصام الحضري",
        acceptedAnswers = listOf("الحضري", "السد العالي", "عصام"),
        nationalityAr = "مصر",
        flagEmoji = "🇪🇬",
        positionAr = "حارس مرمى",
        peakClubAr = "الأهلي المصري",
        shirtNumber = 1,
        careerPath = listOf(
            CareerStep("دمياط", "1993–1996"),
            CareerStep("الأهلي المصري", "1996–2008"),
            CareerStep("سيون السويسري", "2008–2009"),
            CareerStep("الإسماعيلي / وادي دجلة", "2009–2017"),
            CareerStep("التعاون السعودي", "2017–2018")
        ),
        hints = listOf(
            "أسطورة حراسة المرمى المصرية والإفريقية وصاحب مسيرة استثنائية في الملاعب",
            "تُوّج بكأس أمم إفريقيا ٤ مرات ودخل التاريخ كأكبر لاعب يشارك في كأس العالم بعمر ٤٥ عاماً",
            "يُلقب بـ «السد العالي» واشتهر بالصعود فوق العارضة للاحتفال"
        ),
        funFactAr = "في مونديال روسيا ٢٠١٨، تصدى الحضري لركلة جزاء أمام السعودية ليصبح أكبر حارس يتصدى لركلة جزاء في تاريخ البطولة.",
        difficulty = Difficulty.MEDIUM,
        category = PlayerCategory.ARAB_STARS,
        jerseyPrimaryHex = 0xFF15803D,
        jerseySecondaryHex = 0xFFF2C94C,
        jerseyAccentHex = 0xFFFFFFFF,
        jerseyPattern = JerseyPattern.SOLID
    )
)
