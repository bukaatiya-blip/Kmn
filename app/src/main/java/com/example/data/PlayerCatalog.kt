package com.example.data

object PlayerCatalog {
    val allPlayers: List<FootballPlayer> =
        legendsPlayers + arabStarsPlayers + modernStarsPlayers + keepersDefendersPlayers

    fun playersByCategory(category: PlayerCategory): List<FootballPlayer> {
        return if (category == PlayerCategory.ALL) allPlayers
        else allPlayers.filter { it.category == category }
    }

    fun generateOptions(target: FootballPlayer): List<FootballPlayer> {
        val sameCategoryOthers = allPlayers
            .filter { it.id != target.id && it.category == target.category }
            .shuffled()
        val otherPool = allPlayers
            .filter { it.id != target.id && it.category != target.category }
            .shuffled()

        val distractors = (sameCategoryOthers.take(2) + otherPool).distinctBy { it.id }.take(3)
        return (distractors + target).shuffled()
    }

    fun computeAchievements(stats: PlayerStats): List<Achievement> {
        return listOf(
            Achievement(
                id = "first_win",
                titleAr = "البداية القوية",
                descriptionAr = "خمّن ٥ لاعبين بشكل صحيح",
                unlocked = stats.totalCorrect >= 5,
                progress = stats.totalCorrect.coerceAtMost(5),
                target = 5,
                rewardCoins = 25
            ),
            Achievement(
                id = "arab_expert",
                titleAr = "خبير نجوم العرب",
                descriptionAr = "خمّن ٨ لاعبين من فئة نجوم العرب",
                unlocked = stats.arabCorrect >= 8,
                progress = stats.arabCorrect.coerceAtMost(8),
                target = 8,
                rewardCoins = 40
            ),
            Achievement(
                id = "legend_hunter",
                titleAr = "صائد الأساطير",
                descriptionAr = "خمّن ٨ لاعبين من أساطير العالم",
                unlocked = stats.legendsCorrect >= 8,
                progress = stats.legendsCorrect.coerceAtMost(8),
                target = 8,
                rewardCoins = 40
            ),
            Achievement(
                id = "streak_master",
                titleAr = "سلسلة نارية",
                descriptionAr = "حقق سلسلة ٧ إجابات صحيحة متتالية",
                unlocked = stats.bestStreak >= 7,
                progress = stats.bestStreak.coerceAtMost(7),
                target = 7,
                rewardCoins = 50
            ),
            Achievement(
                id = "typing_pro",
                titleAr = "كاتب التشكيلة",
                descriptionAr = "خمّن ٥ لاعبين في تحدي الكتابة",
                unlocked = stats.typingCorrect >= 5,
                progress = stats.typingCorrect.coerceAtMost(5),
                target = 5,
                rewardCoins = 60
            ),
            Achievement(
                id = "blitz_sniper",
                titleAr = "قناص السرعة",
                descriptionAr = "أجب على ٨ لاعبين في سباق السرعة",
                unlocked = stats.blitzBestCorrect >= 8,
                progress = stats.blitzBestCorrect.coerceAtMost(8),
                target = 8,
                rewardCoins = 50
            ),
            Achievement(
                id = "perfect_match",
                titleAr = "مباراة مثالية",
                descriptionAr = "أنهِ جولة كاملة بدون أي خطأ",
                unlocked = stats.perfectRounds >= 1,
                progress = stats.perfectRounds.coerceAtMost(1),
                target = 1,
                rewardCoins = 75
            ),
            Achievement(
                id = "encyclopedia",
                titleAr = "الموسوعة الكروية",
                descriptionAr = "اكتشف ٣٠ لاعباً مختلفاً في الموسوعة",
                unlocked = stats.discoveredIds.size >= 30,
                progress = stats.discoveredIds.size.coerceAtMost(30),
                target = 30,
                rewardCoins = 100
            )
        )
    }
}
