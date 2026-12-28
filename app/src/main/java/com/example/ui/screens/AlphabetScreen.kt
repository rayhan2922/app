package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SpeechLang
import com.example.data.content.AlphabetNumbersData
import com.example.data.local.ItemMasteryEntity
import com.example.ui.components.MasteryChipButton
import com.example.ui.components.ModuleHeaderBar
import com.example.ui.components.PulsingSpeakerRing
import com.example.ui.components.TeacherGuideCard
import com.example.ui.components.islamicPatternBackground
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary

@Composable
fun AlphabetScreen(
    stars: Int,
    isSpeaking: Boolean,
    itemMasteryMap: Map<String, ItemMasteryEntity>,
    onBack: () -> Unit,
    onListen: (String, String, SpeechLang) -> Unit,
    onToggleMastered: (String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val letters = AlphabetNumbersData.alphabet
    var selectedIdx by rememberSaveable { mutableIntStateOf(0) }
    val active = letters[selectedIdx]
    val isMastered = itemMasteryMap["alphabet:${active.letter}"]?.isMastered == true
    val masteredTotal = letters.count { itemMasteryMap["alphabet:${it.letter}"]?.isMastered == true }
    val accent = Color(active.accentHex)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Alphabet ABC",
            subtitle = "$masteredTotal / ${letters.size} huruf dikuasai",
            stars = stars,
            onBack = onBack,
        )

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item(key = "abc_teacher") {
                    TeacherGuideCard(
                        message = "Yuk kenali huruf besar dan kecil A–Z! Ketuk kartu huruf untuk mendengar suaranya.",
                        onSpeak = { onListen("alphabet_guide", "Yuk kenali huruf besar dan kecil A sampai Z!", SpeechLang.INDONESIAN) },
                    )
                }

                item(key = "abc_card") {
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(if (isMastered) 2.dp else 1.5.dp, if (isMastered) GoldAccent else accent.copy(alpha = 0.35f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .islamicPatternBackground(accent.copy(alpha = 0.06f), stepDp = 64.dp)
                                .padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Surface(shape = CircleShape, color = Color.White, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                                    IconButton(
                                        onClick = {
                                            selectedIdx = (selectedIdx - 1 + letters.size) % letters.size
                                            val item = letters[selectedIdx]
                                            onListen(item.letter, "${item.letter}. ${item.word}", SpeechLang.INDONESIAN)
                                        },
                                        modifier = Modifier.testTag("abc_prev_button"),
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowLeft, contentDescription = "Sebelumnya", tint = SageDark)
                                    }
                                }

                                AnimatedContent(
                                    targetState = active,
                                    transitionSpec = { (fadeIn() + scaleIn(initialScale = 0.88f)) togetherWith fadeOut() },
                                    label = "abc_anim",
                                ) { item ->
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Surface(
                                            shape = RoundedCornerShape(28.dp),
                                            color = accent.copy(alpha = 0.14f),
                                            border = BorderStroke(1.5.dp, accent.copy(alpha = 0.4f)),
                                            modifier = Modifier.size(132.dp),
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text(
                                                    text = "${item.letter}${item.lowercase}",
                                                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 54.sp),
                                                    color = accent,
                                                    fontWeight = FontWeight.Bold,
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = "${item.letter} untuk ${item.word}",
                                            style = MaterialTheme.typography.headlineSmall,
                                            color = SageDark,
                                            textAlign = TextAlign.Center,
                                        )
                                        Text(
                                            text = item.islamicHint,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            textAlign = TextAlign.Center,
                                        )
                                    }
                                }

                                Surface(shape = CircleShape, color = Color.White, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
                                    IconButton(
                                        onClick = {
                                            selectedIdx = (selectedIdx + 1) % letters.size
                                            val item = letters[selectedIdx]
                                            onListen(item.letter, "${item.letter}. ${item.word}", SpeechLang.INDONESIAN)
                                        },
                                        modifier = Modifier.testTag("abc_next_button"),
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = "Berikutnya", tint = SageDark)
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                PulsingSpeakerRing(isSpeaking = isSpeaking, size = 54.dp, tint = accent) {
                                    Surface(
                                        onClick = { onListen(active.letter, "${active.letter}. ${active.word}. ${active.islamicHint}", SpeechLang.INDONESIAN) },
                                        shape = CircleShape,
                                        color = accent,
                                        modifier = Modifier
                                            .size(50.dp)
                                            .testTag("abc_listen_button"),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Dengarkan huruf", tint = Color.White)
                                        }
                                    }
                                }
                                MasteryChipButton(
                                    isMastered = isMastered,
                                    onClick = { onToggleMastered(active.letter, "Huruf ${active.letter}") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("abc_master_button"),
                                )
                            }
                        }
                    }
                }

                item(key = "abc_grid_title") {
                    Text(
                        text = "Pilih Huruf A–Z",
                        style = MaterialTheme.typography.titleMedium,
                        color = SageDark,
                        modifier = Modifier.padding(horizontal = 4.dp),
                    )
                }

                val rows = letters.chunked(5)
                items(rows.size, key = { "abc_row_$it" }) { rIdx ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        rows[rIdx].forEach { item ->
                            val idx = letters.indexOf(item)
                            val isSelected = idx == selectedIdx
                            val mastered = itemMasteryMap["alphabet:${item.letter}"]?.isMastered == true
                            Surface(
                                onClick = {
                                    selectedIdx = idx
                                    onListen(item.letter, "${item.letter}. ${item.word}", SpeechLang.INDONESIAN)
                                },
                                shape = RoundedCornerShape(18.dp),
                                color = when {
                                    isSelected -> SagePrimary
                                    mastered -> GoldContainer
                                    else -> MaterialTheme.colorScheme.surface
                                },
                                border = BorderStroke(
                                    if (isSelected || mastered) 1.5.dp else 1.dp,
                                    if (isSelected) SageDark else if (mastered) GoldAccent else MaterialTheme.colorScheme.outlineVariant,
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(60.dp)
                                    .testTag("abc_tile_${item.letter}"),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    if (mastered) {
                                        Icon(
                                            imageVector = Icons.Rounded.Star,
                                            contentDescription = null,
                                            tint = if (isSelected) GoldContainer else GoldAccent,
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .padding(4.dp)
                                                .size(12.dp),
                                        )
                                    }
                                    Text(
                                        text = "${item.letter}${item.lowercase}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = when {
                                            isSelected -> Color.White
                                            mastered -> GoldOnContainer
                                            else -> SageDark
                                        },
                                        fontWeight = FontWeight.Bold,
                                    )
                                }
                            }
                        }
                        repeat(5 - rows[rIdx].size) { Spacer(modifier = Modifier.weight(1f)) }
                    }
                }
            }
        }
    }
}
