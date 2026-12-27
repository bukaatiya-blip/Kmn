package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.Achievement
import com.example.data.PlayerCatalog
import com.example.data.PlayerCategory
import com.example.ui.GameUiState
import com.example.ui.theme.AmberStreak
import com.example.ui.theme.ChampionshipGold
import com.example.ui.theme.ChampionshipGoldSoft
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.PitchAbyss
import com.example.ui.theme.PitchBorder
import com.example.ui.theme.PitchElevated
import com.example.ui.theme.PitchLime
import com.example.ui.theme.PitchLimeSoft
import com.example.ui.theme.PitchSurface
import com.example.ui.theme.SkyCyan

@Composable
fun AchievementsScreen(
    uiState: GameUiState,
    onToggleSound: () -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showResetDialog by remember { mutableStateOf(false) }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            containerColor = PitchElevated,
            titleContentColor = MaterialTheme.colorScheme.onSurface,
            textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            title = { Text("إعادة تعيين التقدم؟", style = MaterialTheme.typography.titleLarge) },
            text = { Text("سيتم مسح النقاط والإنجازات وإرجاع الموسوعة والعملات لحالتها الأولى.", style = MaterialTheme.typography.bodyMedium) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                    }
                ) {
                    Text("نعم، إعادة التعيين", color = CoralAlert, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("إلغاء", color = ChampionshipGold, fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    val stats = uiState.stats
    val unlockedCount = uiState.achievements.count { it.unlocked }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "الإنجازات والإحصائيات",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "فتحت $unlockedCount من ${uiState.achievements.size} شارات شرفية",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(ChampionshipGoldSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = ChampionshipGold,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        }

        // Overall Mastery Stats Card
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = PitchElevated,
                border = BorderStroke(1.dp, PitchBorder)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatMiniTile("إجمالي النقاط", stats.totalPoints.toString(), ChampionshipGold, Modifier.weight(1f))
                        StatMiniTile("المباريات", stats.gamesPlayed.toString(), SkyCyan, Modifier.weight(1f))
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatMiniTile("إجابات صحيحة", stats.totalCorrect.toString(), PitchLime, Modifier.weight(1f))
                        StatMiniTile("أفضل سلسلة", stats.bestStreak.toString(), AmberStreak, Modifier.weight(1f))
                    }
                }
            }
        }

        // Category progress
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = PitchSurface,
                border = BorderStroke(1.dp, PitchBorder)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "إتقان الفئات",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    CategoryProgressRow(
                        category = PlayerCategory.LEGENDS,
                        discovered = stats.discoveredIds.count { id ->
                            PlayerCatalog.playersByCategory(PlayerCategory.LEGENDS).any { it.id == id }
                        },
                        total = PlayerCatalog.playersByCategory(PlayerCategory.LEGENDS).size,
                        color = ChampionshipGold
                    )
                    CategoryProgressRow(
                        category = PlayerCategory.ARAB_STARS,
                        discovered = stats.discoveredIds.count { id ->
                            PlayerCatalog.playersByCategory(PlayerCategory.ARAB_STARS).any { it.id == id }
                        },
                        total = PlayerCatalog.playersByCategory(PlayerCategory.ARAB_STARS).size,
                        color = PitchLime
                    )
                    CategoryProgressRow(
                        category = PlayerCategory.MODERN_STARS,
                        discovered = stats.discoveredIds.count { id ->
                            PlayerCatalog.playersByCategory(PlayerCategory.MODERN_STARS).any { it.id == id }
                        },
                        total = PlayerCatalog.playersByCategory(PlayerCategory.MODERN_STARS).size,
                        color = SkyCyan
                    )
                    CategoryProgressRow(
                        category = PlayerCategory.KEEPERS_DEFENDERS,
                        discovered = stats.discoveredIds.count { id ->
                            PlayerCatalog.playersByCategory(PlayerCategory.KEEPERS_DEFENDERS).any { it.id == id }
                        },
                        total = PlayerCatalog.playersByCategory(PlayerCategory.KEEPERS_DEFENDERS).size,
                        color = AmberStreak
                    )
                }
            }
        }

        item {
            Text(
                text = "الشارات والأوسمة",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        items(uiState.achievements, key = { it.id }) { achievement ->
            AchievementCard(achievement = achievement)
        }

        // Settings section
        item {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "الإعدادات",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = PitchElevated,
                border = BorderStroke(1.dp, PitchBorder)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = if (stats.soundEnabled) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                            contentDescription = stringResource(R.string.cd_sound_toggle),
                            tint = ChampionshipGold
                        )
                        Column {
                            Text(
                                text = "المؤثرات التفاعلية",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "تفعيل التنبيهات الصوتية والاهتزاز",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Switch(
                        checked = stats.soundEnabled,
                        onCheckedChange = { onToggleSound() },
                        modifier = Modifier.testTag("sound_toggle_switch"),
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = PitchAbyss,
                            checkedTrackColor = ChampionshipGold
                        )
                    )
                }
            }
        }

        item {
            OutlinedButton(
                onClick = { showResetDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("reset_progress_button"),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, CoralAlert.copy(alpha = 0.5f))
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    tint = CoralAlert,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "إعادة تعيين الإحصائيات والتقدم",
                    style = MaterialTheme.typography.labelLarge,
                    color = CoralAlert
                )
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun StatMiniTile(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = PitchSurface,
        border = BorderStroke(1.dp, PitchBorder)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = color
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun CategoryProgressRow(
    category: PlayerCategory,
    discovered: Int,
    total: Int,
    color: Color
) {
    val ratio = (discovered.toFloat() / total.coerceAtLeast(1)).coerceIn(0f, 1f)
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "${category.emoji} ${category.titleAr}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "$discovered / $total",
                style = MaterialTheme.typography.labelMedium,
                color = color
            )
        }
        LinearProgressIndicator(
            progress = { ratio },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(CircleShape),
            color = color,
            trackColor = PitchElevated
        )
    }
}

@Composable
private fun AchievementCard(achievement: Achievement) {
    val icon: ImageVector = when (achievement.id) {
        "streak_master" -> Icons.Default.LocalFireDepartment
        "perfect_match" -> Icons.Default.MilitaryTech
        "encyclopedia" -> Icons.Default.SportsSoccer
        else -> Icons.Default.EmojiEvents
    }
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = if (achievement.unlocked) PitchElevated else PitchSurface,
        border = BorderStroke(
            1.dp,
            if (achievement.unlocked) ChampionshipGold.copy(alpha = 0.55f) else PitchBorder
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (achievement.unlocked) ChampionshipGoldSoft else PitchElevated),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = achievement.titleAr,
                    tint = if (achievement.unlocked) ChampionshipGold else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(24.dp)
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = achievement.titleAr,
                        style = MaterialTheme.typography.titleSmall,
                        color = if (achievement.unlocked) ChampionshipGold else MaterialTheme.colorScheme.onSurface
                    )
                    if (achievement.unlocked) {
                        Surface(
                            shape = CircleShape,
                            color = PitchLimeSoft
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = PitchLime,
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = "مكتمل",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PitchLime
                                )
                            }
                        }
                    } else {
                        Text(
                            text = "${achievement.progress}/${achievement.target}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Text(
                    text = achievement.descriptionAr,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                LinearProgressIndicator(
                    progress = { (achievement.progress.toFloat() / achievement.target.coerceAtLeast(1)).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(CircleShape),
                    color = if (achievement.unlocked) PitchLime else ChampionshipGold,
                    trackColor = PitchAbyss
                )
            }
        }
    }
}
