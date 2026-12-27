package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.CareerStep
import com.example.data.FootballPlayer
import com.example.data.PlayerCategory
import com.example.ui.theme.ChampionshipGold
import com.example.ui.theme.ChampionshipGoldSoft
import com.example.ui.theme.PitchAbyss
import com.example.ui.theme.PitchBorder
import com.example.ui.theme.PitchElevated
import com.example.ui.theme.PitchHighlight
import com.example.ui.theme.PitchLime
import com.example.ui.theme.PitchSurface

@Composable
fun CoinPill(
    coins: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = ChampionshipGoldSoft,
        border = BorderStroke(1.dp, ChampionshipGold.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = Icons.Default.MonetizationOn,
                contentDescription = stringResource(R.string.cd_coins),
                tint = ChampionshipGold,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = coins.toString(),
                style = MaterialTheme.typography.labelLarge,
                color = ChampionshipGold
            )
        }
    }
}

@Composable
fun CategoryChipRow(
    selected: PlayerCategory,
    onSelect: (PlayerCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(PlayerCategory.entries) { category ->
            val isSelected = category == selected
            Surface(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("category_chip_${category.name.lowercase()}")
                    .clip(RoundedCornerShape(14.dp))
                    .clickable { onSelect(category) },
                shape = RoundedCornerShape(14.dp),
                color = if (isSelected) ChampionshipGold else PitchElevated,
                border = BorderStroke(
                    1.dp,
                    if (isSelected) ChampionshipGold else PitchBorder
                )
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(text = category.emoji, style = MaterialTheme.typography.bodyMedium)
                    Text(
                        text = category.shortTitleAr,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isSelected) PitchAbyss else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun CareerPathTimeline(
    steps: List<CareerStep>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        steps.forEachIndexed { index, step ->
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = PitchSurface,
                border = BorderStroke(1.dp, PitchBorder)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = step.clubAr,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = step.years,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }
            if (index < steps.lastIndex) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = ChampionshipGold.copy(alpha = 0.7f),
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun HintCardItem(
    index: Int,
    text: String?,
    cost: Int,
    onUnlock: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (text != null) {
        Surface(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = PitchSurface,
            border = BorderStroke(1.dp, PitchLime.copy(alpha = 0.35f))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(ChampionshipGoldSoft),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = null,
                        tint = ChampionshipGold,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "تلميح ${index + 1}",
                        style = MaterialTheme.typography.labelSmall,
                        color = ChampionshipGold
                    )
                    Text(
                        text = text,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    } else {
        Surface(
            modifier = modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("unlock_hint_$index")
                .clip(RoundedCornerShape(14.dp))
                .clickable { onUnlock() },
            shape = RoundedCornerShape(14.dp),
            color = PitchElevated.copy(alpha = 0.65f),
            border = BorderStroke(1.dp, PitchBorder)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "كشف التلميح ${index + 1}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MonetizationOn,
                        contentDescription = null,
                        tint = ChampionshipGold,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = "$cost",
                        style = MaterialTheme.typography.labelLarge,
                        color = ChampionshipGold
                    )
                }
            }
        }
    }
}

@Composable
fun LifelineButton(
    label: String,
    cost: Int,
    icon: ImageVector,
    enabled: Boolean,
    used: Boolean,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    val active = enabled && !used
    Surface(
        modifier = modifier
            .testTag(testTag)
            .clip(RoundedCornerShape(14.dp))
            .clickable(enabled = active) { onClick() },
        shape = RoundedCornerShape(14.dp),
        color = when {
            used -> PitchSurface.copy(alpha = 0.45f)
            active -> PitchHighlight
            else -> PitchSurface.copy(alpha = 0.5f)
        },
        border = BorderStroke(
            1.dp,
            when {
                used -> PitchLime.copy(alpha = 0.35f)
                active -> ChampionshipGold.copy(alpha = 0.5f)
                else -> PitchBorder.copy(alpha = 0.4f)
            }
        )
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = if (used) Icons.Default.CheckCircle else icon,
                contentDescription = label,
                tint = when {
                    used -> PitchLime
                    active -> ChampionshipGold
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                },
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (active) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                textAlign = TextAlign.Center
            )
            if (!used) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MonetizationOn,
                        contentDescription = null,
                        tint = ChampionshipGold,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = cost.toString(),
                        style = MaterialTheme.typography.labelSmall,
                        color = ChampionshipGold
                    )
                }
            } else {
                Text(
                    text = "مُستخدم",
                    style = MaterialTheme.typography.labelSmall,
                    color = PitchLime
                )
            }
        }
    }
}

@Composable
fun PlayerDetailDialog(
    player: FootballPlayer,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(26.dp),
            color = PitchElevated,
            border = BorderStroke(1.dp, PitchBorder)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = ChampionshipGoldSoft
                    ) {
                        Text(
                            text = "${player.category.emoji} ${player.category.shortTitleAr}",
                            style = MaterialTheme.typography.labelMedium,
                            color = ChampionshipGold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = stringResource(R.string.cd_close),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                FootballJerseyBadge(
                    primaryHex = player.jerseyPrimaryHex,
                    secondaryHex = player.jerseySecondaryHex,
                    accentHex = player.jerseyAccentHex,
                    pattern = player.jerseyPattern,
                    numberText = player.shirtNumber.toString(),
                    size = 122.dp,
                    isMystery = false
                )

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = player.nameAr,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${player.flagEmoji} ${player.nationalityAr}  •  ${player.positionAr}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Shield,
                        contentDescription = null,
                        tint = ChampionshipGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "المسيرة الكروية",
                        style = MaterialTheme.typography.labelLarge,
                        color = ChampionshipGold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                CareerPathTimeline(steps = player.careerPath)

                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = PitchSurface,
                    border = BorderStroke(1.dp, PitchLime.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "هل تعلم؟",
                            style = MaterialTheme.typography.labelLarge,
                            color = PitchLime
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = player.funFactAr,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ChampionshipGold,
                        contentColor = PitchAbyss
                    )
                ) {
                    Text(
                        text = "إغلاق",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun PitchAmbientBox(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier.background(
            brush = Brush.verticalGradient(
                colors = listOf(
                    PitchAbyss,
                    Color(0xFF0A241B),
                    PitchAbyss
                )
            )
        )
    ) {
        content()
    }
}
