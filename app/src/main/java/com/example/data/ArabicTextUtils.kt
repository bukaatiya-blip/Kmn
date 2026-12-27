package com.example.data

object ArabicTextUtils {
    private val diacriticsRegex = Regex("[\\u0610-\\u061A\\u064B-\\u065F\\u0670\\u06D6-\\u06ED\\u0640]")
    private val multiSpaceRegex = Regex("\\s+")

    fun normalize(input: String): String {
        return input
            .trim()
            .lowercase()
            .replace(diacriticsRegex, "")
            .replace('أ', 'ا')
            .replace('إ', 'ا')
            .replace('آ', 'ا')
            .replace('ٱ', 'ا')
            .replace('ى', 'ي')
            .replace('ة', 'ه')
            .replace('ؤ', 'و')
            .replace('ئ', 'ي')
            .replace(multiSpaceRegex, " ")
    }

    fun matchesPlayer(guess: String, player: FootballPlayer): Boolean {
        val normalizedGuess = normalize(guess)
        if (normalizedGuess.length < 2) return false
        val targets = buildList {
            add(player.nameAr)
            addAll(player.acceptedAnswers)
        }.map { normalize(it) }

        if (targets.any { it == normalizedGuess }) return true

        // Allow slight typo tolerance (Levenshtein distance <= 1 for words >= 4 chars)
        return targets.any { target ->
            target.length >= 4 && normalizedGuess.length >= 4 &&
                levenshtein(normalizedGuess, target) <= 1
        }
    }

    fun buildMaskedHint(name: String, level: Int): String {
        if (level <= 0) return ""
        val words = name.split(" ")
        return words.joinToString("   ") { word ->
            word.mapIndexed { index, ch ->
                when {
                    level >= 3 -> ch
                    level == 2 && (index == 0 || index == word.lastIndex || index == word.length / 2) -> ch
                    level == 1 && index == 0 -> ch
                    else -> 'ـ'
                }
            }.joinToString(" ")
        }
    }

    private fun levenshtein(a: String, b: String): Int {
        val dp = IntArray(b.length + 1) { it }
        for (i in 1..a.length) {
            var prev = dp[0]
            dp[0] = i
            for (j in 1..b.length) {
                val temp = dp[j]
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                dp[j] = minOf(
                    dp[j] + 1,
                    dp[j - 1] + 1,
                    prev + cost
                )
                prev = temp
            }
        }
        return dp[b.length]
    }
}
