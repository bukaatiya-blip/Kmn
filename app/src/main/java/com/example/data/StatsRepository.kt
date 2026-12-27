package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.gameDataStore: DataStore<Preferences> by preferencesDataStore(name = "guess_player_stats")

class StatsRepository(private val context: Context) {

    private object Keys {
        val HIGH_SCORE = intPreferencesKey("high_score")
        val TOTAL_POINTS = intPreferencesKey("total_points")
        val GAMES_PLAYED = intPreferencesKey("games_played")
        val TOTAL_CORRECT = intPreferencesKey("total_correct")
        val TOTAL_ANSWERED = intPreferencesKey("total_answered")
        val BEST_STREAK = intPreferencesKey("best_streak")
        val COINS = intPreferencesKey("coins")
        val DISCOVERED_IDS = stringSetPreferencesKey("discovered_ids")
        val LEGENDS_CORRECT = intPreferencesKey("legends_correct")
        val ARAB_CORRECT = intPreferencesKey("arab_correct")
        val MODERN_CORRECT = intPreferencesKey("modern_correct")
        val DEFENDERS_CORRECT = intPreferencesKey("defenders_correct")
        val PERFECT_ROUNDS = intPreferencesKey("perfect_rounds")
        val TYPING_CORRECT = intPreferencesKey("typing_correct")
        val BLITZ_BEST_CORRECT = intPreferencesKey("blitz_best_correct")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
    }

    val statsFlow: Flow<PlayerStats> = context.gameDataStore.data.map { prefs ->
        PlayerStats(
            highScore = prefs[Keys.HIGH_SCORE] ?: 0,
            totalPoints = prefs[Keys.TOTAL_POINTS] ?: 0,
            gamesPlayed = prefs[Keys.GAMES_PLAYED] ?: 0,
            totalCorrect = prefs[Keys.TOTAL_CORRECT] ?: 0,
            totalAnswered = prefs[Keys.TOTAL_ANSWERED] ?: 0,
            bestStreak = prefs[Keys.BEST_STREAK] ?: 0,
            coins = prefs[Keys.COINS] ?: 120,
            discoveredIds = prefs[Keys.DISCOVERED_IDS] ?: emptySet(),
            legendsCorrect = prefs[Keys.LEGENDS_CORRECT] ?: 0,
            arabCorrect = prefs[Keys.ARAB_CORRECT] ?: 0,
            modernCorrect = prefs[Keys.MODERN_CORRECT] ?: 0,
            defendersCorrect = prefs[Keys.DEFENDERS_CORRECT] ?: 0,
            perfectRounds = prefs[Keys.PERFECT_ROUNDS] ?: 0,
            typingCorrect = prefs[Keys.TYPING_CORRECT] ?: 0,
            blitzBestCorrect = prefs[Keys.BLITZ_BEST_CORRECT] ?: 0,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true
        )
    }

    suspend fun spendCoins(amount: Int): Boolean {
        var success = false
        context.gameDataStore.edit { prefs ->
            val current = prefs[Keys.COINS] ?: 120
            if (current >= amount) {
                prefs[Keys.COINS] = current - amount
                success = true
            }
        }
        return success
    }

    suspend fun recordAnswer(
        player: FootballPlayer,
        isCorrect: Boolean,
        mode: GameMode,
        pointsEarned: Int,
        coinsEarned: Int,
        currentStreak: Int
    ) {
        context.gameDataStore.edit { prefs ->
            prefs[Keys.TOTAL_ANSWERED] = (prefs[Keys.TOTAL_ANSWERED] ?: 0) + 1
            if (isCorrect) {
                prefs[Keys.TOTAL_CORRECT] = (prefs[Keys.TOTAL_CORRECT] ?: 0) + 1
                prefs[Keys.TOTAL_POINTS] = (prefs[Keys.TOTAL_POINTS] ?: 0) + pointsEarned
                prefs[Keys.COINS] = (prefs[Keys.COINS] ?: 120) + coinsEarned
                val discovered = (prefs[Keys.DISCOVERED_IDS] ?: emptySet()).toMutableSet()
                discovered.add(player.id)
                prefs[Keys.DISCOVERED_IDS] = discovered

                when (player.category) {
                    PlayerCategory.LEGENDS ->
                        prefs[Keys.LEGENDS_CORRECT] = (prefs[Keys.LEGENDS_CORRECT] ?: 0) + 1
                    PlayerCategory.ARAB_STARS ->
                        prefs[Keys.ARAB_CORRECT] = (prefs[Keys.ARAB_CORRECT] ?: 0) + 1
                    PlayerCategory.MODERN_STARS ->
                        prefs[Keys.MODERN_CORRECT] = (prefs[Keys.MODERN_CORRECT] ?: 0) + 1
                    PlayerCategory.KEEPERS_DEFENDERS ->
                        prefs[Keys.DEFENDERS_CORRECT] = (prefs[Keys.DEFENDERS_CORRECT] ?: 0) + 1
                    PlayerCategory.ALL -> Unit
                }
                if (mode == GameMode.TYPING) {
                    prefs[Keys.TYPING_CORRECT] = (prefs[Keys.TYPING_CORRECT] ?: 0) + 1
                }
                if (currentStreak > (prefs[Keys.BEST_STREAK] ?: 0)) {
                    prefs[Keys.BEST_STREAK] = currentStreak
                }
            }
        }
    }

    suspend fun recordRoundComplete(
        roundScore: Int,
        correctCount: Int,
        totalQuestions: Int,
        mode: GameMode,
        bonusCoins: Int
    ) {
        context.gameDataStore.edit { prefs ->
            prefs[Keys.GAMES_PLAYED] = (prefs[Keys.GAMES_PLAYED] ?: 0) + 1
            if (roundScore > (prefs[Keys.HIGH_SCORE] ?: 0)) {
                prefs[Keys.HIGH_SCORE] = roundScore
            }
            if (bonusCoins > 0) {
                prefs[Keys.COINS] = (prefs[Keys.COINS] ?: 120) + bonusCoins
            }
            if (mode != GameMode.BLITZ && totalQuestions > 0 && correctCount == totalQuestions) {
                prefs[Keys.PERFECT_ROUNDS] = (prefs[Keys.PERFECT_ROUNDS] ?: 0) + 1
            }
            if (mode == GameMode.BLITZ && correctCount > (prefs[Keys.BLITZ_BEST_CORRECT] ?: 0)) {
                prefs[Keys.BLITZ_BEST_CORRECT] = correctCount
            }
        }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.gameDataStore.edit { prefs ->
            prefs[Keys.SOUND_ENABLED] = enabled
        }
    }

    suspend fun resetAllStats() {
        context.gameDataStore.edit { prefs ->
            prefs.clear()
            prefs[Keys.COINS] = 120
            prefs[Keys.SOUND_ENABLED] = true
        }
    }
}
