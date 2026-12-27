package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Filter2
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AnswerFeedback
import com.example.data.ArabicTextUtils
import com.example.data.FootballPlayer
import com.example.data.GameMode
import com.example.ui.GameUiState
import com.example.ui.GameViewModel
import com.example.ui.components.CareerPathTimeline
import com.example.ui.components.CoinPill
import com.example.ui.components.FootballJerseyBadge
import com.example.ui.components.HintCardItem
import com.example.ui.components.LifelineButton
import com.example.ui.theme.AmberStreak
import com.example.ui.theme.AmberStreakSoft
import com.example.ui.theme.ChampionshipGold
import com.example.ui.theme.ChampionshipGoldSoft
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CoralAlertSoft
import com.example.ui.theme.PitchAbyss
import com.example.ui.theme.PitchBorder
import com.example.ui.theme.PitchElevated
import com.example.ui.theme.PitchHighlight
import com.example.ui.theme.PitchLime
import com.example.ui.theme.PitchLimeSoft
import com.example.ui.theme.PitchSurface
import com.example.ui.theme.SkyCyan

@Composable
fun QuizScreen(
    uiState: GameUiState,
    onSelectChoice: (FootballPlayer) -> Unit,
    onTypedGuessChange: (String) -> Unit,
    onSubmitTypedGuess: () -> Unit,
    onSkip: () -> Unit,
    onNext: () -> Unit,
    onUseFiftyFifty: () -> Unit,
    onRevealHint: () -> Unit,
    onRevealShirtNumber: () -> Unit,
    onRevealLetterHint: () -> Unit,
    onExitToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showExitDialog by remember { mutableStateOf(false) }

    BackHandler {
        showExitDialog = true
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            containerColor = PitchElevated,
            titleContentColor = MaterialTheme.colorScheme.onSurface,
            textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            title = { Text("إنهاء الجولة الحالية؟", style = MaterialTheme.typography.titleLarge) },
            text = { Text("سيتم حفظ اللاعبين الذين خمّنتهم بالفعل، لكن الجولة الحالية ستنتهي.", style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showExitDialog = false
                        onExitToHome()
                    }
                ) {
                    Text("خروج", color = CoralAlert, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text("متابعة اللعب", color = ChampionshipGold, fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    val question = uiState.currentQuestion ?: return
    val player = question.player
    val feedback = uiState.feedback
    val isRevealed = feedback != null
    val isBlitz = uiState.activeMode == GameMode.BLITZ
    val isTyping = uiState.activeMode == GameMode.TYPING

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        // Top HUD bar
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    IconButton(
                        onClick = { showExitDialog = true },
                        modifier = Modifier.testTag("quiz_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = PitchElevated,
                        border = BorderStroke(1.dp, PitchBorder)
                    ) {
                        Text(
                            text = if (isBlitz) {
                                "سؤال ${uiState.questionIndex + 1}"
                            } else {
                                "${uiState.questionIndex + 1} / ${uiState.totalQuestions}"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }

                // Right side: Timer (Blitz) or Hearts (Classic/Typing) + CoinPill
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (isBlitz) {
                        val urgent = uiState.remainingSeconds <= 15
                        Surface(
                            shape = CircleShape,
                            color = if (urgent) CoralAlertSoft else PitchElevated,
                            border = BorderStroke(1.dp, if (urgent) CoralAlert else SkyCyan)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Timer,
                                    contentDescription = null,
                                    tint = if (urgent) CoralAlert else SkyCyan,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "${uiState.remainingSeconds}ث",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (urgent) CoralAlert else SkyCyan
                                )
                            }
                        }
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            repeat(3) { index ->
                                Icon(
                                    imageVector = if (index < uiState.hearts) {
                                        Icons.Default.Favorite
                                    } else {
                                        Icons.Default.FavoriteBorder
                                    },
                                    contentDescription = stringResource(R.string.cd_hearts),
                                    tint = if (index < uiState.hearts) CoralAlert else PitchBorder,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                    CoinPill(coins = uiState.stats.coins)
                }
            }

            // Progress bar & Score / Streak strip
            val progress = if (isBlitz) {
                uiState.remainingSeconds / GameViewModel.BLITZ_SECONDS.toFloat()
            } else {
                (uiState.questionIndex + if (isRevealed) 1 else 0).toFloat() /
                    uiState.totalQuestions.coerceAtLeast(1)
            }
            LinearProgressIndicator(
                progress = { progress.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape),
                color = if (isBlitz && uiState.remainingSeconds <= 15) CoralAlert else ChampionshipGold,
                trackColor = PitchElevated
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "النقاط: ${uiState.score}",
                    style = MaterialTheme.typography.labelLarge,
                    color = ChampionshipGold
                )
                AnimatedVisibility(visible = uiState.streak >= 2) {
                    Surface(
                        shape = CircleShape,
                        color = AmberStreakSoft,
                        border = BorderStroke(1.dp, AmberStreak.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = stringResource(R.string.cd_streak),
                                tint = AmberStreak,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "سلسلة ${uiState.streak}x",
                                style = MaterialTheme.typography.labelSmall,
                                color = AmberStreak
                            )
                        }
                    }
                }
                Text(
                    text = "${player.difficulty.titleAr} • ${player.category.shortTitleAr}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Scrollable quiz body
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Mystery Player Spotlight Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = PitchElevated,
                    border = BorderStroke(
                        1.5.dp,
                        when {
                            feedback?.isCorrect == true -> PitchLime.copy(alpha = 0.7f)
                            feedback?.isCorrect == false -> CoralAlert.copy(alpha = 0.7f)
                            else -> PitchBorder
                        }
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        PitchHighlight.copy(alpha = 0.75f),
                                        PitchElevated
                                    ),
                                    radius = 520f
                                )
                            )
                            .padding(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Top attribute pills
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = PitchSurface,
                                    border = BorderStroke(1.dp, PitchBorder)
                                ) {
                                    Text(
                                        text = "${player.flagEmoji} ${player.nationalityAr}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = PitchSurface,
                                    border = BorderStroke(1.dp, PitchBorder)
                                ) {
                                    Text(
                                        text = player.positionAr,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = ChampionshipGold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            FootballJerseyBadge(
                                primaryHex = player.jerseyPrimaryHex,
                                secondaryHex = player.jerseySecondaryHex,
                                accentHex = player.jerseyAccentHex,
                                pattern = player.jerseyPattern,
                                numberText = if (isRevealed || question.shirtNumberRevealed) {
                                    player.shirtNumber.toString()
                                } else {
                                    "؟"
                                },
                                size = 122.dp,
                                isMystery = !isRevealed && !question.shirtNumberRevealed
                            )

                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isRevealed) player.nameAr else "من هو هذا اللاعب؟",
                                style = MaterialTheme.typography.headlineSmall,
                                color = if (isRevealed) ChampionshipGold else MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )

                            if (isTyping && !isRevealed && question.letterHintLevel > 0) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = ChampionshipGoldSoft,
                                    border = BorderStroke(1.dp, ChampionshipGold.copy(alpha = 0.45f))
                                ) {
                                    Text(
                                        text = ArabicTextUtils.buildMaskedHint(
                                            player.nameAr,
                                            question.letterHintLevel
                                        ),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = ChampionshipGold,
                                        letterSpacing = 1.sp,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // Career path label & scrollable timeline
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Shield,
                                    contentDescription = null,
                                    tint = ChampionshipGold,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = "مسيرة الأندية",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = ChampionshipGold
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            CareerPathTimeline(steps = player.careerPath)
                        }
                    }
                }
            }

            // Hints section
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    player.hints.forEachIndexed { idx, hintText ->
                        val isUnlocked = idx < question.revealedHintsCount || isRevealed
                        HintCardItem(
                            index = idx,
                            text = if (isUnlocked) hintText else null,
                            cost = GameViewModel.COST_HINT,
                            onUnlock = { if (!isRevealed) onRevealHint() }
                        )
                    }
                }
            }

            // Status message (e.g. coin warning or hint unlocked)
            if (!uiState.statusMessage.isNullOrBlank()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = ChampionshipGoldSoft,
                        border = BorderStroke(1.dp, ChampionshipGold.copy(alpha = 0.45f))
                    ) {
                        Text(
                            text = uiState.statusMessage,
                            style = MaterialTheme.typography.labelLarge,
                            color = ChampionshipGold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 12.dp)
                        )
                    }
                }
            }

            // Lifelines bar (hidden after answering)
            if (!isRevealed) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (!isTyping) {
                            LifelineButton(
                                label = "حذف خيارين",
                                cost = GameViewModel.COST_FIFTY_FIFTY,
                                icon = Icons.Default.Filter2,
                                enabled = true,
                                used = question.eliminatedOptionIds.isNotEmpty(),
                                onClick = onUseFiftyFifty,
                                testTag = "lifeline_fifty_fifty",
                                modifier = Modifier.weight(1f)
                            )
                        } else {
                            LifelineButton(
                                label = "كشف حروف",
                                cost = GameViewModel.COST_LETTER_HINT,
                                icon = Icons.Default.Abc,
                                enabled = question.letterHintLevel < 2,
                                used = question.letterHintLevel >= 2,
                                onClick = onRevealLetterHint,
                                testTag = "lifeline_letter_hint",
                                modifier = Modifier.weight(1f)
                            )
                        }

                        LifelineButton(
                            label = "تلميح جديد",
                            cost = GameViewModel.COST_HINT,
                            icon = Icons.Default.Lightbulb,
                            enabled = question.revealedHintsCount < player.hints.size,
                            used = question.revealedHintsCount >= player.hints.size,
                            onClick = onRevealHint,
                            testTag = "lifeline_hint",
                            modifier = Modifier.weight(1f)
                        )

                        LifelineButton(
                            label = "رقم القميص",
                            cost = GameViewModel.COST_SHIRT_NUMBER,
                            icon = Icons.Default.ConfirmationNumber,
                            enabled = !question.shirtNumberRevealed,
                            used = question.shirtNumberRevealed,
                            onClick = onRevealShirtNumber,
                            testTag = "lifeline_shirt_number",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Answer Section: Multiple Choice OR Typing Input
            item {
                if (!isTyping) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        question.options.chunked(2).forEach { rowOptions ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rowOptions.forEach { option ->
                                    val eliminated = option.id in question.eliminatedOptionIds
                                    OptionChoiceCard(
                                        option = option,
                                        isTarget = option.id == player.id,
                                        feedback = feedback,
                                        eliminated = eliminated,
                                        onClick = { onSelectChoice(option) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                } else if (!isRevealed) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = uiState.typedGuess,
                            onValueChange = onTypedGuessChange,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("typing_answer_input"),
                            placeholder = {
                                Text(
                                    text = stringResource(R.string.hint_type_player_name),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                            keyboardActions = KeyboardActions(onDone = { onSubmitTypedGuess() }),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = PitchElevated,
                                unfocusedContainerColor = PitchSurface,
                                focusedBorderColor = ChampionshipGold,
                                unfocusedBorderColor = PitchBorder,
                                cursorColor = ChampionshipGold,
                                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                                unfocusedTextColor = MaterialTheme.colorScheme.onSurface
                            )
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = onSkip,
                                modifier = Modifier
                                    .weight(0.38f)
                                    .height(52.dp)
                                    .testTag("skip_question_button"),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, PitchBorder)
                            ) {
                                Text(
                                    text = stringResource(R.string.btn_skip_question),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Button(
                                onClick = onSubmitTypedGuess,
                                modifier = Modifier
                                    .weight(0.62f)
                                    .height(52.dp)
                                    .testTag("submit_typed_answer_button"),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = ChampionshipGold,
                                    contentColor = PitchAbyss
                                )
                            ) {
                                Text(
                                    text = stringResource(R.string.btn_submit_answer),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(6.dp)) }
        }

        // Bottom Feedback Drawer with spring animation
        AnimatedVisibility(
            visible = feedback != null,
            enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            feedback?.let { fb ->
                val isLastQuestion = !isBlitz &&
                    (uiState.questionIndex + 1 >= uiState.totalQuestions || uiState.hearts <= 0)
                AnswerFeedbackPanel(
                    feedback = fb,
                    isLastQuestion = isLastQuestion,
                    onNext = onNext
                )
            }
        }
    }
}

@Composable
private fun OptionChoiceCard(
    option: FootballPlayer,
    isTarget: Boolean,
    feedback: AnswerFeedback?,
    eliminated: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isRevealed = feedback != null
    val isWrongSelection = isRevealed && !feedback.isCorrect && feedback.selectedAnswer == option.nameAr

    val bgColor = when {
        isRevealed && isTarget -> PitchLimeSoft
        isWrongSelection -> CoralAlertSoft
        eliminated -> PitchSurface.copy(alpha = 0.4f)
        else -> PitchElevated
    }
    val borderColor = when {
        isRevealed && isTarget -> PitchLime
        isWrongSelection -> CoralAlert
        eliminated -> PitchBorder.copy(alpha = 0.3f)
        else -> PitchBorder
    }
    val textColor = when {
        isRevealed && isTarget -> PitchLime
        isWrongSelection -> CoralAlert
        else -> MaterialTheme.colorScheme.onSurface
    }

    Surface(
        modifier = modifier
            .height(68.dp)
            .alpha(if (eliminated && !isRevealed) 0.35f else 1f)
            .testTag("option_card_${option.id}")
            .clip(RoundedCornerShape(16.dp))
            .clickable(enabled = !isRevealed && !eliminated) { onClick() },
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        border = BorderStroke(1.5.dp, borderColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = option.nameAr,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = textColor,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
            if (isRevealed && isTarget) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = PitchLime,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 6.dp, end = 6.dp)
                        .size(18.dp)
                )
            } else if (isWrongSelection) {
                Icon(
                    imageVector = Icons.Default.Cancel,
                    contentDescription = null,
                    tint = CoralAlert,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 6.dp, end = 6.dp)
                        .size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun AnswerFeedbackPanel(
    feedback: AnswerFeedback,
    isLastQuestion: Boolean,
    onNext: () -> Unit
) {
    val accent = if (feedback.isCorrect) PitchLime else CoralAlert
    val containerBg = if (feedback.isCorrect) PitchLimeSoft else CoralAlertSoft

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp),
        color = containerBg,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.65f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = if (feedback.isCorrect) Icons.Default.CheckCircle else Icons.Default.Cancel,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(26.dp)
                    )
                    Column {
                        Text(
                            text = if (feedback.isCorrect) "إجابة رائعة! أحسنت" else "الإجابة الصحيحة:",
                            style = MaterialTheme.typography.titleMedium,
                            color = accent
                        )
                        if (!feedback.isCorrect) {
                            Text(
                                text = feedback.player.nameAr,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                if (feedback.isCorrect) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "+${feedback.pointsEarned} نقطة",
                            style = MaterialTheme.typography.labelLarge,
                            color = ChampionshipGold
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.MonetizationOn,
                                contentDescription = null,
                                tint = ChampionshipGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "+${feedback.coinsEarned}",
                                style = MaterialTheme.typography.labelMedium,
                                color = ChampionshipGold
                            )
                        }
                    }
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = PitchAbyss.copy(alpha = 0.55f)
            ) {
                Text(
                    text = "هل تعلم؟ ${feedback.player.funFactAr}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(10.dp)
                )
            }

            Button(
                onClick = onNext,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("next_question_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (feedback.isCorrect) PitchLime else ChampionshipGold,
                    contentColor = PitchAbyss
                )
            ) {
                Text(
                    text = stringResource(if (isLastQuestion) R.string.btn_finish_round else R.string.btn_next),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}
