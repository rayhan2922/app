package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.content.EduGameDefinition
import com.example.data.content.GamesAndAwardsData
import com.example.data.local.GameScoreEntity
import com.example.ui.components.ModuleHeaderBar
import com.example.ui.components.TeacherGuideCard
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary

@Composable
fun GamesHubScreen(
    stars: Int,
    gameScoresMap: Map<String, GameScoreEntity>,
    onBack: () -> Unit,
    onOpenGame: (EduGameDefinition) -> Unit,
    onSpeakGuide: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val games = GamesAndAwardsData.games
    val playedCount = games.count { (gameScoresMap[it.id]?.timesPlayed ?: 0) > 0 }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Game Edukasi",
            subtitle = "$playedCount / ${games.size} permainan sudah dimainkan",
            stars = stars,
            onBack = onBack,
        )

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val cols = when {
                maxWidth >= 900.dp -> 4
                maxWidth >= 600.dp -> 3
                else -> 2
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 1040.dp)
                    .align(Alignment.TopCenter),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item(key = "games_teacher") {
                    TeacherGuideCard(
                        message = "Ayo pilih 1 dari 11 permainan edukasi seru untuk mengumpulkan bintang kebaikan!",
                        onSpeak = onSpeakGuide,
                    )
                }

                val rows = games.chunked(cols)
                items(rows.size, key = { "game_row_$it" }) { rIdx ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        rows[rIdx].forEach { game ->
                            val score = gameScoresMap[game.id]
                            Card(
                                onClick = { onOpenGame(game) },
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(containerColor = game.tileColor),
                                border = BorderStroke(
                                    if ((score?.timesPlayed ?: 0) > 0) 1.5.dp else 1.dp,
                                    if ((score?.timesPlayed ?: 0) > 0) GoldAccent.copy(alpha = 0.7f) else MaterialTheme.colorScheme.outlineVariant,
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("game_card_${game.id}"),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(14.dp),
                                            color = Color.White,
                                            modifier = Modifier.size(46.dp),
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = game.icon,
                                                    contentDescription = game.title,
                                                    tint = game.iconTint,
                                                    modifier = Modifier.size(26.dp),
                                                )
                                            }
                                        }
                                        if ((score?.starsEarned ?: 0) > 0) {
                                            Surface(shape = RoundedCornerShape(50), color = GoldContainer) {
                                                Row(
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                                                ) {
                                                    Icon(Icons.Rounded.Star, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(12.dp))
                                                    Text(
                                                        text = score?.bestScore.toString(),
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = GoldOnContainer,
                                                    )
                                                }
                                            }
                                        } else {
                                            Text(
                                                text = game.number.toString().padStart(2, '0'),
                                                style = MaterialTheme.typography.labelMedium,
                                                color = game.iconTint.copy(alpha = 0.7f),
                                                fontWeight = FontWeight.ExtraBold,
                                            )
                                        }
                                    }

                                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                        Text(
                                            text = game.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = Color(0xFF1F2C22),
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = game.subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFF4A5B4E),
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = SagePrimary,
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                            Text(
                                                text = "Mainkan",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        repeat(cols - rows[rIdx].size) { Spacer(modifier = Modifier.weight(1f)) }
                    }
                }
            }
        }
    }
}
