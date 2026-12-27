package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.GameMode
import com.example.data.PlayerCatalog
import com.example.data.PlayerCategory
import com.example.ui.GameUiState
import com.example.ui.components.CategoryChipRow
import com.example.ui.components.CoinPill
import com.example.ui.theme.AmberStreak
import com.example.ui.theme.AmberStreakSoft
import com.example.ui.theme.ChampionshipGold
import com.example.ui.theme.ChampionshipGoldSoft
import com.example.ui.theme.PitchAbyss
import com.example.ui.theme.PitchBorder
import com.example.ui.theme.PitchElevated
import com.example.ui.theme.PitchLime
import com.example.ui.theme.PitchLimeSoft
import com.example.ui.theme.PitchSurface
import com.example.ui.theme.SkyCyan
import com.example.ui.theme.SkyCyanSoft

@Composable
fun HomeScreen(
    uiState: GameUiState,
    onSelectCategory: (PlayerCategory) -> Unit,
    onStartGame: (GameMode) -> Unit,
    onOpenEncyclopedia: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalCatalogCount = PlayerCatalog.allPlayers.size
    val categoryPlayerCount = PlayerCatalog.playersByCategory(uiState.selectedCategory).size

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Hero stadium banner with floodlights fading into pitch abyss
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(276.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_stadium_hero_1797626613976),
                    contentDescription = stringResource(R.string.cd_hero_stadium),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    PitchAbyss.copy(alpha = 0.52f),
                                    PitchAbyss.copy(alpha = 0.25f),
                                    PitchAbyss.copy(alpha = 0.88f),
                                    PitchAbyss
                                )
                            )
                        )
                )

                // Top header bar over stadium image
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                        .align(Alignment.TopCenter),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = PitchAbyss.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, ChampionshipGold.copy(alpha = 0.45f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.SportsSoccer,
                                contentDescription = null,
                                tint = ChampionshipGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "${uiState.stats.discoveredIds.size}/$totalCatalogCount نجم",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    CoinPill(coins = uiState.stats.coins)
                }

                // Title & subtitle anchored bottom
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 20.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = stringResource(R.string.app_tagline),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Quick Stats Strip
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                HomeStatCard(
                    icon = Icons.Default.EmojiEvents,
                    iconTint = ChampionshipGold,
                    iconBg = ChampionshipGoldSoft,
                    label = "أعلى نتيجة",
                    value = uiState.stats.highScore.toString(),
                    modifier = Modifier.weight(1f)
                )
                HomeStatCard(
                    icon = Icons.Default.LocalFireDepartment,
                    iconTint = AmberStreak,
                    iconBg = AmberStreakSoft,
                    label = "أطول سلسلة",
                    value = uiState.stats.bestStreak.toString(),
                    modifier = Modifier.weight(1f)
                )
                HomeStatCard(
                    icon = Icons.Default.SportsSoccer,
                    iconTint = PitchLime,
                    iconBg = PitchLimeSoft,
                    label = "نسبة الدقة",
                    value = "${uiState.stats.accuracyPercent}%",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Primary Quick Play CTA
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Button(
                    onClick = { onStartGame(GameMode.CLASSIC) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp)
                        .testTag("start_classic_button"),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ChampionshipGold,
                        contentColor = PitchAbyss
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(
                        text = stringResource(R.string.btn_play_now),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        // Category Selection
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "اختر الفئة",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "$categoryPlayerCount لاعباً",
                        style = MaterialTheme.typography.labelLarge,
                        color = ChampionshipGold
                    )
                }
                CategoryChipRow(
                    selected = uiState.selectedCategory,
                    onSelect = onSelectCategory
                )
            }
        }

        // Game Modes Section
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "أنماط اللعب",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                GameModeCard(
                    mode = GameMode.CLASSIC,
                    icon = Icons.Default.Timeline,
                    accentColor = ChampionshipGold,
                    accentBg = ChampionshipGoldSoft,
                    testTag = "mode_classic_card",
                    onClick = { onStartGame(GameMode.CLASSIC) }
                )

                GameModeCard(
                    mode = GameMode.TYPING,
                    icon = Icons.Default.Edit,
                    accentColor = PitchLime,
                    accentBg = PitchLimeSoft,
                    testTag = "mode_typing_card",
                    onClick = { onStartGame(GameMode.TYPING) }
                )

                GameModeCard(
                    mode = GameMode.BLITZ,
                    icon = Icons.Default.Bolt,
                    accentColor = SkyCyan,
                    accentBg = SkyCyanSoft,
                    testTag = "mode_blitz_card",
                    onClick = { onStartGame(GameMode.BLITZ) }
                )
            }
        }

        // Encyclopedia teaser card
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .testTag("home_encyclopedia_banner")
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { onOpenEncyclopedia() },
                shape = RoundedCornerShape(18.dp),
                color = PitchSurface,
                border = BorderStroke(1.dp, PitchBorder)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "موسوعة النجوم",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "اكتشفت ${uiState.stats.discoveredIds.size} من أصل $totalCatalogCount لاعباً",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = null,
                        tint = ChampionshipGold,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeStatCard(
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = PitchElevated,
        border = BorderStroke(1.dp, PitchBorder)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun GameModeCard(
    mode: GameMode,
    icon: ImageVector,
    accentColor: Color,
    accentBg: Color,
    testTag: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
            .clip(RoundedCornerShape(20.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        color = PitchElevated,
        border = BorderStroke(1.dp, PitchBorder)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(15.dp))
                    .background(accentBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = mode.titleAr,
                    tint = accentColor,
                    modifier = Modifier.size(26.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = mode.titleAr,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = accentBg
                    ) {
                        Text(
                            text = mode.badgeAr,
                            style = MaterialTheme.typography.labelSmall,
                            color = accentColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = mode.subtitleAr,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
