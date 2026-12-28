package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.example.ui.components.CountingObjectsGroup
import com.example.ui.components.ModuleHeaderBar
import com.example.ui.components.TeacherGuideCard
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.Terracotta
import com.example.ui.theme.TerracottaSoft

@Composable
fun CountingScreen(
    stars: Int,
    itemMasteryMap: Map<String, ItemMasteryEntity>,
    onBack: () -> Unit,
    onSpeak: (String, SpeechLang) -> Unit,
    onMarkSolved: (String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val problems = AlphabetNumbersData.countingProblems
    var currentIdx by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var isCorrect by remember { mutableStateOf(false) }

    val problem = problems[currentIdx]
    val solvedCount = problems.count { itemMasteryMap["berhitung:${it.id}"]?.isMastered == true }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Berhitung Gambar",
            subtitle = "$solvedCount / ${problems.size} soal selesai",
            stars = stars,
            onBack = onBack,
        )

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item(key = "count_teacher") {
                    TeacherGuideCard(
                        message = "Hitung gambar di kotak kiri dan kanan perlahan ya! Kamu pasti bisa.",
                        onSpeak = { onSpeak(problem.questionText, SpeechLang.INDONESIAN) },
                    )
                }

                item(key = "count_card") {
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.5.dp, GoldAccent.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            Surface(shape = RoundedCornerShape(50), color = SageContainer) {
                                Text(
                                    text = "Soal ${currentIdx + 1} / ${problems.size}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SageDark,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                )
                            }

                            Text(
                                text = problem.questionText,
                                style = MaterialTheme.typography.titleLarge,
                                color = SageDark,
                                textAlign = TextAlign.Center,
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(20.dp),
                                    color = Color(problem.objectKind.accentHex).copy(alpha = 0.1f),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        CountingObjectsGroup(kind = problem.objectKind, count = problem.firstCount, iconSize = 26.dp)
                                        Text(
                                            text = problem.firstCount.toString(),
                                            style = MaterialTheme.typography.titleMedium,
                                            color = SageDark,
                                            fontWeight = FontWeight.ExtraBold,
                                        )
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = GoldContainer,
                                    modifier = Modifier.size(44.dp),
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = problem.op.symbol,
                                            style = MaterialTheme.typography.headlineSmall,
                                            color = GoldOnContainer,
                                            fontWeight = FontWeight.Bold,
                                        )
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(20.dp),
                                    color = Color(problem.objectKind.accentHex).copy(alpha = 0.1f),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        CountingObjectsGroup(kind = problem.objectKind, count = problem.secondCount, iconSize = 26.dp)
                                        Text(
                                            text = problem.secondCount.toString(),
                                            style = MaterialTheme.typography.titleMedium,
                                            color = SageDark,
                                            fontWeight = FontWeight.ExtraBold,
                                        )
                                    }
                                }
                            }

                            // 4 Choices
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                problem.choices.forEach { choice ->
                                    val chosen = selectedAnswer == choice
                                    val showRight = isCorrect && choice == problem.answer
                                    val showWrong = chosen && !isCorrect
                                    Surface(
                                        onClick = {
                                            if (!isCorrect) {
                                                selectedAnswer = choice
                                                if (choice == problem.answer) {
                                                    isCorrect = true
                                                    onSpeak("MasyaAllah benar! Jawabannya $choice", SpeechLang.INDONESIAN)
                                                    onMarkSolved(problem.id, "Berhitung ${problem.firstCount}${problem.op.symbol}${problem.secondCount}")
                                                } else {
                                                    onSpeak("Coba hitung sekali lagi ya!", SpeechLang.INDONESIAN)
                                                }
                                            }
                                        },
                                        shape = RoundedCornerShape(22.dp),
                                        color = when {
                                            showRight -> SageContainer
                                            showWrong -> TerracottaSoft
                                            else -> MaterialTheme.colorScheme.background
                                        },
                                        border = BorderStroke(
                                            if (showRight || showWrong) 2.dp else 1.2.dp,
                                            when {
                                                showRight -> SagePrimary
                                                showWrong -> Terracotta
                                                else -> MaterialTheme.colorScheme.outlineVariant
                                            },
                                        ),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(74.dp)
                                            .testTag("count_choice_$choice"),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            if (showRight) {
                                                Icon(
                                                    Icons.Rounded.CheckCircle,
                                                    contentDescription = "Benar",
                                                    tint = SagePrimary,
                                                    modifier = Modifier
                                                        .align(Alignment.TopEnd)
                                                        .padding(6.dp)
                                                        .size(16.dp),
                                                )
                                            }
                                            Text(
                                                text = choice.toString(),
                                                fontSize = 28.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = if (showWrong) Terracotta else SageDark,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item(key = "count_feedback") {
                    androidx.compose.animation.AnimatedVisibility(visible = selectedAnswer != null) {
                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = if (isCorrect) GoldContainer else TerracottaSoft,
                            border = BorderStroke(1.dp, if (isCorrect) GoldAccent else Terracotta.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Text(
                                    text = if (isCorrect) "MasyaAllah, Benar! +1 Bintang" else "Hampir tepat! Yuk hitung ulang bersama.",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (isCorrect) GoldOnContainer else Terracotta,
                                    textAlign = TextAlign.Center,
                                )
                                if (isCorrect) {
                                    Button(
                                        onClick = {
                                            currentIdx = (currentIdx + 1) % problems.size
                                            selectedAnswer = null
                                            isCorrect = false
                                        },
                                        shape = RoundedCornerShape(50),
                                        colors = ButtonDefaults.buttonColors(containerColor = SagePrimary),
                                        modifier = Modifier
                                            .height(48.dp)
                                            .testTag("count_next_button"),
                                    ) {
                                        Text("Soal Berikutnya", style = MaterialTheme.typography.labelLarge)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
