package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.Achievement
import com.example.data.ActiveQuestion
import com.example.data.AnswerFeedback
import com.example.data.ArabicTextUtils
import com.example.data.FootballPlayer
import com.example.data.GameMode
import com.example.data.PlayerCatalog
import com.example.data.PlayerCategory
import com.example.data.PlayerStats
import com.example.data.RoundSummaryItem
import com.example.data.StatsRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AppScreen {
    HOME,
    QUIZ,
    RESULT,
    ENCYCLOPEDIA,
    ACHIEVEMENTS
}

data class GameUiState(
    val currentScreen: AppScreen = AppScreen.HOME,
    val selectedCategory: PlayerCategory = PlayerCategory.ALL,
    val stats: PlayerStats = PlayerStats(),
    val achievements: List<Achievement> = emptyList(),
    // Active session state
    val activeMode: GameMode = GameMode.CLASSIC,
    val sessionPlayers: List<FootballPlayer> = emptyList(),
    val questionIndex: Int = 0,
    val currentQuestion: ActiveQuestion? = null,
    val score: Int = 0,
    val streak: Int = 0,
    val sessionBestStreak: Int = 0,
    val hearts: Int = 3,
    val roundCoinsEarned: Int = 0,
    val feedback: AnswerFeedback? = null,
    val typedGuess: String = "",
    val wrongGuessShakeTrigger: Int = 0,
    val remainingSeconds: Int = 60,
    val summaryItems: List<RoundSummaryItem> = emptyList(),
    val isNewHighScore: Boolean = false,
    val statusMessage: String? = null,
    // Encyclopedia state
    val encyclopediaQuery: String = "",
    val encyclopediaCategory: PlayerCategory = PlayerCategory.ALL,
    val selectedDetailPlayer: FootballPlayer? = null
) {
    val totalQuestions: Int
        get() = sessionPlayers.size

    val correctCount: Int
        get() = summaryItems.count { it.isCorrect }

    val canAdvance: Boolean
        get() = feedback != null
}

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = StatsRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    companion object {
        const val CLASSIC_ROUNDS = 10
        const val TYPING_ROUNDS = 8
        const val BLITZ_SECONDS = 60
        const val COST_FIFTY_FIFTY = 20
        const val COST_HINT = 15
        const val COST_SHIRT_NUMBER = 10
        const val COST_LETTER_HINT = 15
    }

    init {
        viewModelScope.launch {
            repository.statsFlow.collect { stats ->
                _uiState.update { state ->
                    state.copy(
                        stats = stats,
                        achievements = PlayerCatalog.computeAchievements(stats)
                    )
                }
            }
        }
    }

    fun navigateTo(screen: AppScreen) {
        if (_uiState.value.currentScreen == AppScreen.QUIZ && screen != AppScreen.RESULT) {
            stopTimer()
        }
        _uiState.update {
            it.copy(
                currentScreen = screen,
                statusMessage = null
            )
        }
    }

    fun selectHomeCategory(category: PlayerCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun startGame(mode: GameMode, category: PlayerCategory = _uiState.value.selectedCategory) {
        stopTimer()
        val pool = PlayerCatalog.playersByCategory(category).shuffled()
        val targetCount = when (mode) {
            GameMode.CLASSIC -> minOf(CLASSIC_ROUNDS, pool.size)
            GameMode.TYPING -> minOf(TYPING_ROUNDS, pool.size)
            GameMode.BLITZ -> pool.size
        }
        val selectedList = if (mode == GameMode.BLITZ) pool else pool.take(targetCount)
        val firstPlayer = selectedList.firstOrNull() ?: return

        _uiState.update {
            it.copy(
                currentScreen = AppScreen.QUIZ,
                activeMode = mode,
                selectedCategory = category,
                sessionPlayers = selectedList,
                questionIndex = 0,
                currentQuestion = createQuestion(firstPlayer),
                score = 0,
                streak = 0,
                sessionBestStreak = 0,
                hearts = 3,
                roundCoinsEarned = 0,
                feedback = null,
                typedGuess = "",
                remainingSeconds = BLITZ_SECONDS,
                summaryItems = emptyList(),
                isNewHighScore = false,
                statusMessage = null
            )
        }

        if (mode == GameMode.BLITZ) {
            startBlitzTimer()
        }
    }

    private fun createQuestion(player: FootballPlayer): ActiveQuestion {
        return ActiveQuestion(
            player = player,
            options = PlayerCatalog.generateOptions(player),
            eliminatedOptionIds = emptySet(),
            revealedHintsCount = 1,
            shirtNumberRevealed = false,
            letterHintLevel = 0
        )
    }

    private fun startBlitzTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_uiState.value.remainingSeconds > 0 && _uiState.value.currentScreen == AppScreen.QUIZ) {
                delay(1000L)
                val current = _uiState.value
                if (current.currentScreen != AppScreen.QUIZ) break
                val nextSeconds = (current.remainingSeconds - 1).coerceAtLeast(0)
                _uiState.update { it.copy(remainingSeconds = nextSeconds) }
                if (nextSeconds == 0) {
                    finishRound()
                    break
                }
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    fun submitChoice(option: FootballPlayer) {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        if (state.feedback != null) return

        val isCorrect = option.id == question.player.id
        resolveAnswer(
            player = question.player,
            isCorrect = isCorrect,
            selectedAnswer = option.nameAr,
            isTimeout = false
        )
    }

    fun updateTypedGuess(value: String) {
        _uiState.update { it.copy(typedGuess = value, statusMessage = null) }
    }

    fun submitTypedGuess() {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        if (state.feedback != null) return

        val trimmed = state.typedGuess.trim()
        if (trimmed.isEmpty()) {
            _uiState.update { it.copy(statusMessage = "اكتب اسم اللاعب أولاً") }
            return
        }

        val isCorrect = ArabicTextUtils.matchesPlayer(trimmed, question.player)
        if (isCorrect) {
            resolveAnswer(
                player = question.player,
                isCorrect = true,
                selectedAnswer = trimmed,
                isTimeout = false
            )
        } else {
            // In typing mode, give instant feedback with remaining hints or allow skip/wrong
            resolveAnswer(
                player = question.player,
                isCorrect = false,
                selectedAnswer = trimmed,
                isTimeout = false
            )
            _uiState.update { it.copy(wrongGuessShakeTrigger = it.wrongGuessShakeTrigger + 1) }
        }
    }

    fun skipCurrentQuestion() {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        if (state.feedback != null) return

        resolveAnswer(
            player = question.player,
            isCorrect = false,
            selectedAnswer = "تم التخطي",
            isTimeout = false
        )
    }

    private fun resolveAnswer(
        player: FootballPlayer,
        isCorrect: Boolean,
        selectedAnswer: String,
        isTimeout: Boolean
    ) {
        val state = _uiState.value
        val question = state.currentQuestion ?: return

        val newStreak = if (isCorrect) state.streak + 1 else 0
        val newBestStreak = maxOf(state.sessionBestStreak, newStreak)

        val basePoints = if (state.activeMode == GameMode.TYPING) {
            player.difficulty.points * 2
        } else {
            player.difficulty.points
        }
        val streakBonus = if (isCorrect && newStreak >= 2) (newStreak - 1) * 25 else 0
        val hintPenalty = ((question.revealedHintsCount - 1) * 15) +
            (if (question.shirtNumberRevealed) 10 else 0) +
            (question.letterHintLevel * 15)
        val pointsEarned = if (isCorrect) (basePoints + streakBonus - hintPenalty).coerceAtLeast(40) else 0
        val coinsEarned = if (isCorrect) {
            player.difficulty.coinReward + (if (newStreak >= 3) 5 else 0) +
                (if (state.activeMode == GameMode.TYPING) 10 else 0)
        } else 0

        val newHearts = if (state.activeMode == GameMode.BLITZ || isCorrect) {
            state.hearts
        } else {
            (state.hearts - 1).coerceAtLeast(0)
        }

        val feedback = AnswerFeedback(
            player = player,
            isCorrect = isCorrect,
            selectedAnswer = selectedAnswer,
            pointsEarned = pointsEarned,
            coinsEarned = coinsEarned,
            isTimeout = isTimeout
        )

        val updatedSummary = state.summaryItems + RoundSummaryItem(
            player = player,
            isCorrect = isCorrect,
            pointsEarned = pointsEarned
        )

        _uiState.update {
            it.copy(
                score = it.score + pointsEarned,
                streak = newStreak,
                sessionBestStreak = newBestStreak,
                hearts = newHearts,
                roundCoinsEarned = it.roundCoinsEarned + coinsEarned,
                feedback = feedback,
                summaryItems = updatedSummary,
                statusMessage = null
            )
        }

        viewModelScope.launch {
            repository.recordAnswer(
                player = player,
                isCorrect = isCorrect,
                mode = state.activeMode,
                pointsEarned = pointsEarned,
                coinsEarned = coinsEarned,
                currentStreak = newStreak
            )
        }
    }

    fun nextQuestion() {
        val state = _uiState.value
        val nextIndex = state.questionIndex + 1

        val outOfHearts = state.activeMode != GameMode.BLITZ && state.hearts <= 0
        val outOfQuestions = nextIndex >= state.sessionPlayers.size

        if (outOfHearts || outOfQuestions) {
            if (state.activeMode == GameMode.BLITZ && state.remainingSeconds > 0 && outOfQuestions) {
                // Loop reshuffled pool if blitz player clears all 44!
                val reshuffled = PlayerCatalog.playersByCategory(state.selectedCategory).shuffled()
                val first = reshuffled.first()
                _uiState.update {
                    it.copy(
                        sessionPlayers = reshuffled,
                        questionIndex = 0,
                        currentQuestion = createQuestion(first),
                        feedback = null,
                        typedGuess = "",
                        statusMessage = null
                    )
                }
                return
            }
            finishRound()
            return
        }

        val nextPlayer = state.sessionPlayers[nextIndex]
        _uiState.update {
            it.copy(
                questionIndex = nextIndex,
                currentQuestion = createQuestion(nextPlayer),
                feedback = null,
                typedGuess = "",
                statusMessage = null
            )
        }
    }

    private fun finishRound() {
        stopTimer()
        val state = _uiState.value
        val previousHigh = state.stats.highScore
        val isNewBest = state.score > previousHigh && state.score > 0
        val correctCount = state.summaryItems.count { it.isCorrect }
        val completionBonus = when {
            state.activeMode != GameMode.BLITZ && state.summaryItems.isNotEmpty() &&
                correctCount == state.sessionPlayers.size -> 50
            correctCount >= 5 -> 20
            else -> 5
        }

        _uiState.update {
            it.copy(
                currentScreen = AppScreen.RESULT,
                feedback = null,
                roundCoinsEarned = it.roundCoinsEarned + completionBonus,
                isNewHighScore = isNewBest
            )
        }

        viewModelScope.launch {
            repository.recordRoundComplete(
                roundScore = state.score,
                correctCount = correctCount,
                totalQuestions = state.sessionPlayers.size,
                mode = state.activeMode,
                bonusCoins = completionBonus
            )
        }
    }

    // Lifelines
    fun useFiftyFifty() {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        if (state.feedback != null || state.activeMode == GameMode.TYPING) return
        if (question.eliminatedOptionIds.isNotEmpty()) return

        viewModelScope.launch {
            if (!repository.spendCoins(COST_FIFTY_FIFTY)) {
                _uiState.update { it.copy(statusMessage = "تحتاج إلى $COST_FIFTY_FIFTY عملة لاستخدام ٥٠/٥٠") }
                return@launch
            }
            val toEliminate = question.options
                .filter { it.id != question.player.id }
                .shuffled()
                .take(2)
                .map { it.id }
                .toSet()

            _uiState.update {
                it.copy(
                    currentQuestion = question.copy(eliminatedOptionIds = toEliminate),
                    statusMessage = "تم حذف خيارين خاطئين"
                )
            }
        }
    }

    fun revealNextHint() {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        if (state.feedback != null) return
        if (question.revealedHintsCount >= question.player.hints.size) return

        viewModelScope.launch {
            if (!repository.spendCoins(COST_HINT)) {
                _uiState.update { it.copy(statusMessage = "تحتاج إلى $COST_HINT عملة لكشف تلميح جديد") }
                return@launch
            }
            _uiState.update {
                it.copy(
                    currentQuestion = question.copy(revealedHintsCount = question.revealedHintsCount + 1),
                    statusMessage = "تم كشف تلميح جديد!"
                )
            }
        }
    }

    fun revealShirtNumber() {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        if (state.feedback != null || question.shirtNumberRevealed) return

        viewModelScope.launch {
            if (!repository.spendCoins(COST_SHIRT_NUMBER)) {
                _uiState.update { it.copy(statusMessage = "تحتاج إلى $COST_SHIRT_NUMBER عملة لكشف رقم القميص") }
                return@launch
            }
            _uiState.update {
                it.copy(
                    currentQuestion = question.copy(shirtNumberRevealed = true),
                    statusMessage = "رقم القميص: ${question.player.shirtNumber}"
                )
            }
        }
    }

    fun revealLetterHint() {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        if (state.feedback != null || question.letterHintLevel >= 2) return

        viewModelScope.launch {
            if (!repository.spendCoins(COST_LETTER_HINT)) {
                _uiState.update { it.copy(statusMessage = "تحتاج إلى $COST_LETTER_HINT عملة لكشف حروف من الاسم") }
                return@launch
            }
            _uiState.update {
                it.copy(
                    currentQuestion = question.copy(letterHintLevel = question.letterHintLevel + 1),
                    statusMessage = "تم إظهار حروف مساعدة من الاسم"
                )
            }
        }
    }

    fun clearStatusMessage() {
        _uiState.update { it.copy(statusMessage = null) }
    }

    // Encyclopedia
    fun updateEncyclopediaQuery(query: String) {
        _uiState.update { it.copy(encyclopediaQuery = query) }
    }

    fun selectEncyclopediaCategory(category: PlayerCategory) {
        _uiState.update { it.copy(encyclopediaCategory = category) }
    }

    fun openPlayerDetail(player: FootballPlayer) {
        _uiState.update { it.copy(selectedDetailPlayer = player) }
    }

    fun closePlayerDetail() {
        _uiState.update { it.copy(selectedDetailPlayer = null) }
    }

    // Settings
    fun toggleSound() {
        val next = !_uiState.value.stats.soundEnabled
        viewModelScope.launch {
            repository.setSoundEnabled(next)
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetAllStats()
            _uiState.update { it.copy(statusMessage = "تمت إعادة تعيين التقدم بنجاح") }
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }
}
