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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SpeechLang
import com.example.data.content.AlphabetNumbersData
import com.example.data.local.ItemMasteryEntity
import com.example.ui.components.MasteryChipButton
import com.example.ui.components.ModuleHeaderBar
import com.example.ui.components.PulsingSpeakerRing
import com.example.ui.components.TeacherGuideCard
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NumbersScreen(
    stars: Int,
    isSpeaking: Boolean,
    itemMasteryMap: Map<String, ItemMasteryEntity>,
    onBack: () -> Unit,
    onListen: (String, String, SpeechLang) -> Unit,
    onToggleMastered: (String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val numbers = AlphabetNumbersData.numbers
    var selectedIdx by rememberSaveable { mutableIntStateOf(0) }
    val active = numbers[selectedIdx]
    val key = active.value.toString()
    val isMastered = itemMasteryMap["angka:$key"]?.isMastered == true
    val masteredTotal = numbers.count { itemMasteryMap["angka:${it.value}"]?.isMastered == true }
    val accent = Color(active.accentHex)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Angka 1–20",
            subtitle = "$masteredTotal / ${numbers.size} angka dikuasai",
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
                item(key = "angka_teacher") {
                    TeacherGuideCard(
                        message = "Ayo hitung titik-titik berwarna bersama! Setiap angka juga ada bahasa Arab dan Inggrisnya.",
                        onSpeak = { onListen("angka_guide", "Ayo belajar angka satu sampai dua puluh bersama!", SpeechLang.INDONESIAN) },
                    )
                }

                item(key = "angka_featured") {
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(if (isMastered) 2.dp else 1.5.dp, if (isMastered) GoldAccent else accent.copy(alpha = 0.4f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            AnimatedContent(
                                targetState = active,
                                transitionSpec = { (fadeIn() + scaleIn(initialScale = 0.9f)) togetherWith fadeOut() },
                                label = "angka_anim",
                            ) { item ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceEvenly,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(24.dp),
                                        color = accent.copy(alpha = 0.14f),
                                        modifier = Modifier.size(110.dp),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = item.value.toString(),
                                                style = MaterialTheme.typography.displayLarge.copy(fontSize = 52.sp),
                                                color = accent,
                                                fontWeight = FontWeight.Bold,
                                            )
                                        }
                                    }
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            text = item.wordId,
                                            style = MaterialTheme.typography.headlineMedium,
                                            color = SageDark,
                                        )
                                        Text(
                                            text = "Arab: ${item.arabicNumeral} (${item.wordAr})",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                        Text(
                                            text = "Inggris: ${item.wordEn}",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = accent,
                                            fontWeight = FontWeight.Bold,
                                        )
                                    }
                                }
                            }

                            // Visual dots for counting
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = accent.copy(alpha = 0.08f),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                FlowRow(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    repeat(active.value) {
                                        Box(
                                            modifier = Modifier
                                                .size(20.dp)
                                                .clip(CircleShape)
                                                .background(accent),
                                        )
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
                                        onClick = { onListen(key, "${active.wordId}. Dalam bahasa Arab, ${active.wordAr}", SpeechLang.INDONESIAN) },
                                        shape = CircleShape,
                                        color = accent,
                                        modifier = Modifier
                                            .size(50.dp)
                                            .testTag("angka_listen_button"),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Dengarkan angka", tint = Color.White)
                                        }
                                    }
                                }
                                MasteryChipButton(
                                    isMastered = isMastered,
                                    onClick = { onToggleMastered(key, "Angka ${active.value}") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("angka_master_button"),
                                )
                            }
                        }
                    }
                }

                val rows = numbers.chunked(5)
                items(rows.size, key = { "angka_row_$it" }) { rIdx ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        rows[rIdx].forEach { item ->
                            val idx = item.value - 1
                            val isSelected = idx == selectedIdx
                            val mastered = itemMasteryMap["angka:${item.value}"]?.isMastered == true
                            Surface(
                                onClick = {
                                    selectedIdx = idx
                                    onListen(item.value.toString(), item.wordId, SpeechLang.INDONESIAN)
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
                                    .height(68.dp)
                                    .testTag("angka_tile_${item.value}"),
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
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = item.value.toString(),
                                            style = MaterialTheme.typography.titleLarge,
                                            color = if (isSelected) Color.White else if (mastered) GoldOnContainer else SageDark,
                                            fontWeight = FontWeight.ExtraBold,
                                        )
                                        Text(
                                            text = item.arabicNumeral,
                                            fontFamily = ArabicFontFamily,
                                            fontSize = 14.sp,
                                            color = if (isSelected) Color.White.copy(alpha = 0.9f) else MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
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
