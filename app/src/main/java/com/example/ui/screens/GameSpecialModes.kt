package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.QuestionMark
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SpeechLang
import com.example.data.content.ColorsIslamData
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.Terracotta
import com.example.ui.theme.TerracottaSoft
import kotlinx.coroutines.delay

@Composable
fun WuduOrderGameBody(
    onSpeak: (String, SpeechLang) -> Unit,
    onFinish: (score: Int, stars: Int) -> Unit,
) {
    val orderedSteps = remember { ColorsIslamData.wuduSteps.take(5) }
    val shuffledSteps = remember { orderedSteps.shuffled() }
    val pickedIds = remember { mutableStateListOf<String>() }
    var feedback by remember { mutableStateOf("Ketuk langkah wudu nomor 1 terlebih dahulu!") }
    var isError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = if (isError) TerracottaSoft else GoldSoft,
            border = BorderStroke(1.dp, if (isError) Terracotta else GoldAccent.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = feedback,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isError) Terracotta else GoldOnContainer,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(14.dp),
            )
        }

        shuffledSteps.forEach { step ->
            val pickedOrder = pickedIds.indexOf(step.id)
            val alreadyPicked = pickedOrder >= 0
            Surface(
                onClick = {
                    if (!alreadyPicked) {
                        val expected = orderedSteps[pickedIds.size]
                        if (step.id == expected.id) {
                            pickedIds.add(step.id)
                            isError = false
                            val nextIdx = pickedIds.size
                            if (nextIdx >= orderedSteps.size) {
                                feedback = "MasyaAllah, urutan wudumu sempurna!"
                                onSpeak("MasyaAllah, urutan wudumu benar semua!", SpeechLang.INDONESIAN)
                                onFinish(5, 3)
                            } else {
                                feedback = "Benar! Sekarang pilih langkah nomor ${nextIdx + 1}."
                                onSpeak("Benar! ${step.title}", SpeechLang.INDONESIAN)
                            }
                        } else {
                            isError = true
                            feedback = "Belum tepat, yuk ingat urutan langkah nomor ${pickedIds.size + 1}!"
                            onSpeak("Belum tepat, coba lagi ya!", SpeechLang.INDONESIAN)
                        }
                    }
                },
                shape = RoundedCornerShape(20.dp),
                color = if (alreadyPicked) SageContainer else MaterialTheme.colorScheme.surface,
                border = BorderStroke(
                    if (alreadyPicked) 2.dp else 1.dp,
                    if (alreadyPicked) SagePrimary else MaterialTheme.colorScheme.outlineVariant,
                ),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (alreadyPicked) SagePrimary else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.size(40.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            if (alreadyPicked) {
                                Text(
                                    text = (pickedOrder + 1).toString(),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                )
                            } else {
                                Icon(Icons.Rounded.QuestionMark, contentDescription = null, tint = SageDark, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(step.title, style = MaterialTheme.typography.titleMedium, color = SageDark)
                        Text(step.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    if (alreadyPicked) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = "Benar", tint = SagePrimary)
                    }
                }
            }
        }
    }
}

private data class MemoryCardModel(
    val uid: Int,
    val pairKey: String,
    val displayArabic: String,
    val label: String,
)

@Composable
fun MemoryCardsGameBody(
    onSpeak: (String, SpeechLang) -> Unit,
    onFinish: (score: Int, stars: Int) -> Unit,
) {
    val cards = remember {
        val pairs = listOf(
            "alif" to ("ا" to "Alif"),
            "ba" to ("ب" to "Ba"),
            "ta" to ("ت" to "Ta"),
            "jim" to ("ج" to "Jim"),
            "mim" to ("م" to "Mim"),
            "nun" to ("ن" to "Nun"),
        )
        pairs.flatMapIndexed { idx, (key, content) ->
            listOf(
                MemoryCardModel(idx * 2, key, content.first, content.second),
                MemoryCardModel(idx * 2 + 1, key, content.first, content.second),
            )
        }.shuffled()
    }

    val matchedKeys = remember { mutableStateListOf<String>() }
    var firstIdx by remember { mutableStateOf<Int?>(null) }
    var secondIdx by remember { mutableStateOf<Int?>(null) }
    var moves by remember { mutableIntStateOf(0) }
    var locked by remember { mutableStateOf(false) }

    LaunchedEffect(firstIdx, secondIdx) {
        val i1 = firstIdx
        val i2 = secondIdx
        if (i1 != null && i2 != null) {
            locked = true
            moves += 1
            val c1 = cards[i1]
            val c2 = cards[i2]
            if (c1.pairKey == c2.pairKey) {
                matchedKeys.add(c1.pairKey)
                onSpeak("Cocok! Huruf ${c1.label}", SpeechLang.INDONESIAN)
                delay(350)
                firstIdx = null
                secondIdx = null
                locked = false
                if (matchedKeys.size == 6) {
                    val stars = if (moves <= 10) 3 else 2
                    onFinish(6, stars)
                }
            } else {
                delay(750)
                firstIdx = null
                secondIdx = null
                locked = false
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Surface(shape = RoundedCornerShape(50), color = SageContainer) {
                Text(
                    text = "Pasang cocok: ${matchedKeys.size} / 6",
                    style = MaterialTheme.typography.labelLarge,
                    color = SageDark,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                )
            }
            Surface(shape = RoundedCornerShape(50), color = GoldContainer) {
                Text(
                    text = "Langkah: $moves",
                    style = MaterialTheme.typography.labelLarge,
                    color = GoldOnContainer,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                )
            }
        }

        val rows = cards.chunked(3)
        rows.forEachIndexed { rIdx, rowCards ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                rowCards.forEachIndexed { cIdx, card ->
                    val globalIdx = rIdx * 3 + cIdx
                    val isMatched = matchedKeys.contains(card.pairKey)
                    val isFlipped = isMatched || globalIdx == firstIdx || globalIdx == secondIdx

                    Card(
                        onClick = {
                            if (!locked && !isFlipped) {
                                if (firstIdx == null) {
                                    firstIdx = globalIdx
                                    onSpeak(card.label, SpeechLang.INDONESIAN)
                                } else {
                                    secondIdx = globalIdx
                                }
                            }
                        },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = when {
                                isMatched -> SageContainer
                                isFlipped -> GoldSoft
                                else -> SagePrimary
                            },
                        ),
                        border = BorderStroke(
                            1.5.dp,
                            when {
                                isMatched -> SagePrimary
                                isFlipped -> GoldAccent
                                else -> SageDark
                            },
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(92.dp),
                    ) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            if (isFlipped) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = card.displayArabic,
                                        fontFamily = ArabicFontFamily,
                                        fontSize = 36.sp,
                                        lineHeight = 44.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SageDark,
                                    )
                                    Text(
                                        text = card.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SagePrimary,
                                    )
                                }
                            } else {
                                Icon(
                                    Icons.Rounded.AutoAwesome,
                                    contentDescription = "Kartu tertutup",
                                    tint = GoldContainer,
                                    modifier = Modifier.size(28.dp),
                                )
                            }
                        }
                    }
                }
                repeat(3 - rowCards.size) { Spacer(modifier = Modifier.weight(1f)) }
            }
        }
    }
}
