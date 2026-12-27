package com.example.data

enum class PlayerCategory(val titleAr: String, val shortTitleAr: String, val emoji: String) {
    ALL("جميع النجوم", "الكل", "⭐"),
    LEGENDS("أساطير العالم", "الأساطير", "👑"),
    ARAB_STARS("نجوم العرب", "العرب", "🌙"),
    MODERN_STARS("نجوم اليوم", "اليوم", "⚡"),
    KEEPERS_DEFENDERS("حراس ومدافعون", "دفاع وحراسة", "🧤")
}

enum class Difficulty(val titleAr: String, val points: Int, val coinReward: Int) {
    EASY("سهل", 100, 10),
    MEDIUM("متوسط", 150, 15),
    HARD("صعب", 220, 22)
}

enum class GameMode(val titleAr: String, val subtitleAr: String, val badgeAr: String) {
    CLASSIC(
        titleAr = "تحدي المسيرة",
        subtitleAr = "خمّن اللاعب من مسيرته وتلميحاته عبر 4 خيارات",
        badgeAr = "١٠ جولات"
    ),
    TYPING(
        titleAr = "تحدي الكتابة",
        subtitleAr = "اختبر ذاكرتك واكتب اسم اللاعب بالعربية مباشرة",
        badgeAr = "نقاط مضاعفة"
    ),
    BLITZ(
        titleAr = "سباق السرعة",
        subtitleAr = "أجب على أكبر عدد من اللاعبين في ٦٠ ثانية",
        badgeAr = "٦٠ ثانية"
    )
}

enum class JerseyPattern {
    SOLID,
    VERTICAL_STRIPES,
    HORIZONTAL_BAND,
    HALF_SPLIT,
    DIAGONAL_SASH
}

data class CareerStep(
    val clubAr: String,
    val years: String
)

data class FootballPlayer(
    val id: String,
    val nameAr: String,
    val acceptedAnswers: List<String>,
    val nationalityAr: String,
    val flagEmoji: String,
    val positionAr: String,
    val peakClubAr: String,
    val shirtNumber: Int,
    val careerPath: List<CareerStep>,
    val hints: List<String>,
    val funFactAr: String,
    val difficulty: Difficulty,
    val category: PlayerCategory,
    val jerseyPrimaryHex: Long,
    val jerseySecondaryHex: Long,
    val jerseyAccentHex: Long = 0xFFFFFFFF,
    val jerseyPattern: JerseyPattern = JerseyPattern.SOLID
)

data class ActiveQuestion(
    val player: FootballPlayer,
    val options: List<FootballPlayer>,
    val eliminatedOptionIds: Set<String> = emptySet(),
    val revealedHintsCount: Int = 1,
    val shirtNumberRevealed: Boolean = false,
    val letterHintLevel: Int = 0
)

data class AnswerFeedback(
    val player: FootballPlayer,
    val isCorrect: Boolean,
    val selectedAnswer: String,
    val pointsEarned: Int,
    val coinsEarned: Int,
    val isTimeout: Boolean = false
)

data class RoundSummaryItem(
    val player: FootballPlayer,
    val isCorrect: Boolean,
    val pointsEarned: Int
)

data class Achievement(
    val id: String,
    val titleAr: String,
    val descriptionAr: String,
    val unlocked: Boolean,
    val progress: Int,
    val target: Int,
    val rewardCoins: Int
)

data class PlayerStats(
    val highScore: Int = 0,
    val totalPoints: Int = 0,
    val gamesPlayed: Int = 0,
    val totalCorrect: Int = 0,
    val totalAnswered: Int = 0,
    val bestStreak: Int = 0,
    val coins: Int = 120,
    val discoveredIds: Set<String> = emptySet(),
    val legendsCorrect: Int = 0,
    val arabCorrect: Int = 0,
    val modernCorrect: Int = 0,
    val defendersCorrect: Int = 0,
    val perfectRounds: Int = 0,
    val typingCorrect: Int = 0,
    val blitzBestCorrect: Int = 0,
    val soundEnabled: Boolean = true
) {
    val accuracyPercent: Int
        get() = if (totalAnswered == 0) 0 else ((totalCorrect * 100f) / totalAnswered).toInt()
}
