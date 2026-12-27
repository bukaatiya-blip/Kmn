package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ArabicTextUtils
import com.example.data.FootballPlayer
import com.example.data.PlayerCatalog
import com.example.data.PlayerCategory
import com.example.ui.GameUiState
import com.example.ui.components.CategoryChipRow
import com.example.ui.components.FootballJerseyBadge
import com.example.ui.components.PlayerDetailDialog
import com.example.ui.theme.ChampionshipGold
import com.example.ui.theme.PitchBorder
import com.example.ui.theme.PitchElevated
import com.example.ui.theme.PitchLime
import com.example.ui.theme.PitchSurface

@Composable
fun EncyclopediaScreen(
    uiState: GameUiState,
    onQueryChange: (String) -> Unit,
    onSelectCategory: (PlayerCategory) -> Unit,
    onPlayerClick: (FootballPlayer) -> Unit,
    onDismissDetail: () -> Unit,
    modifier: Modifier = Modifier
) {
    val allCount = PlayerCatalog.allPlayers.size
    val discoveredCount = uiState.stats.discoveredIds.size

    val filteredPlayers = remember(uiState.encyclopediaCategory, uiState.encyclopediaQuery) {
        val base = PlayerCatalog.playersByCategory(uiState.encyclopediaCategory)
        val q = ArabicTextUtils.normalize(uiState.encyclopediaQuery)
        if (q.isEmpty()) base
        else base.filter { player ->
            ArabicTextUtils.normalize(player.nameAr).contains(q) ||
                ArabicTextUtils.normalize(player.nationalityAr).contains(q) ||
                ArabicTextUtils.normalize(player.peakClubAr).contains(q)
        }
    }

    uiState.selectedDetailPlayer?.let { player ->
        PlayerDetailDialog(player = player, onDismiss = onDismissDetail)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "موسوعة اللاعبين",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "خمّن اللاعبين لفتح بطاقاتهم الكاملة",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = PitchElevated,
                    border = BorderStroke(1.dp, ChampionshipGold.copy(alpha = 0.45f))
                ) {
                    Text(
                        text = "$discoveredCount / $allCount",
                        style = MaterialTheme.typography.labelLarge,
                        color = ChampionshipGold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

            LinearProgressIndicator(
                progress = { (discoveredCount.toFloat() / allCount.coerceAtLeast(1)).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(10.dp)),
                color = PitchLime,
                trackColor = PitchElevated
            )

            OutlinedTextField(
                value = uiState.encyclopediaQuery,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("encyclopedia_search_input"),
                placeholder = {
                    Text(
                        text = stringResource(R.string.search_players_hint),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = stringResource(R.string.cd_search_player),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                trailingIcon = {
                    if (uiState.encyclopediaQuery.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.cd_clear_search),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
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
        }

        CategoryChipRow(
            selected = uiState.encyclopediaCategory,
            onSelect = onSelectCategory
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (filteredPlayers.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "لم نجد لاعباً بهذا الاسم",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "جرّب البحث باسم آخر أو اختر فئة «الكل»",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 148.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(filteredPlayers, key = { it.id }) { player ->
                    val unlocked = player.id in uiState.stats.discoveredIds
                    EncyclopediaPlayerCard(
                        player = player,
                        unlocked = unlocked,
                        onClick = { if (unlocked) onPlayerClick(player) }
                    )
                }
            }
        }
    }
}

@Composable
private fun EncyclopediaPlayerCard(
    player: FootballPlayer,
    unlocked: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("encyclopedia_card_${player.id}")
            .clip(RoundedCornerShape(18.dp))
            .clickable(enabled = unlocked) { onClick() },
        shape = RoundedCornerShape(18.dp),
        color = if (unlocked) PitchElevated else PitchSurface,
        border = BorderStroke(
            1.dp,
            if (unlocked) PitchLime.copy(alpha = 0.45f) else PitchBorder
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            FootballJerseyBadge(
                primaryHex = player.jerseyPrimaryHex,
                secondaryHex = player.jerseySecondaryHex,
                accentHex = player.jerseyAccentHex,
                pattern = player.jerseyPattern,
                numberText = if (unlocked) player.shirtNumber.toString() else "؟",
                size = 78.dp,
                isMystery = !unlocked
            )

            if (unlocked) {
                Text(
                    text = player.nameAr,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${player.flagEmoji} ${player.nationalityAr}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = "لاعب مخفي",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = "${player.flagEmoji} ${player.positionAr}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
        }
    }
}
