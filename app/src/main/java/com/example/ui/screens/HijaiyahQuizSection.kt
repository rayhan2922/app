package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.AudioStatus
import com.example.data.local.ChildProfileEntity
import com.example.data.model.HijaiyahLetter
import com.example.ui.components.LocalArtworkImage
import com.example.ui.components.PulsingSpeakerRing
import com.example.ui.components.islamicPatternBackground
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.Terracotta
import com.example.ui.theme.TerracottaSoft
import com.example.ui.viewmodel.QuizFeedback
import com.example.ui.viewmodel.QuizState

@Composable
fun HijaiyahQuizSection(
    quizState: QuizState,
    childProfile: ChildProfileEntity,
    audioStatus: AudioStatus,
    isSpeaking: Boolean,
    onReplay: () -> Unit,
    onSelectOption: (HijaiyahLetter) -> Unit,
    onNext: () -> Unit,
    onToggleHint: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val avatarRes = if (childProfile.selectedAvatar == "girl") {
        R.drawable.img_character_girl
    } else {
        R.drawable.img_character_boy
    }
    val buddyName = if (childProfile.selectedAvatar == "girl") "Aisyah" else "Rayyan"
    val showAutoHint = audioStatus == AudioStatus.UNAVAILABLE || quizState.showNameHint

    Box(
        modifier = modifier,
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item(key = "quiz_prompt_card") {
                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.5.dp, GoldAccent.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .islamicPatternBackground(SagePrimary.copy(alpha = 0.06f), stepDp = 64.dp)
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = SageContainer,
                            ) {
                                Text(
                                    text = "Soal #${quizState.roundNumber}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SageDark,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = GoldContainer,
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Star,
                                        contentDescription = null,
                                        tint = GoldAccent,
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = "${quizState.sessionScore} benar",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = GoldOnContainer,
                                    )
                                }
                            }
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            LocalArtworkImage(
                                resId = avatarRes,
                                contentDescription = buddyName,
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape),
                            )
                            Column {
                                Text(
                                    text = stringResource(R.string.hijaiyah_quiz_title),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = SageDark,
                                )
                                Text(
                                    text = if (showAutoHint) {
                                        "Cari huruf: \"${quizState.targetLetter.name}\""
                                    } else {
                                        stringResource(R.string.hijaiyah_quiz_prompt)
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            PulsingSpeakerRing(isSpeaking = isSpeaking, size = 56.dp, tint = SagePrimary) {
                                Surface(
                                    onClick = onReplay,
                                    shape = CircleShape,
                                    color = SagePrimary,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .testTag("quiz_replay_button"),
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = stringResource(R.string.hijaiyah_quiz_replay),
                                            tint = Color.White,
                                            modifier = Modifier.size(24.dp),
                                        )
                                    }
                                }
                            }

                            OutlinedButton(
                                onClick = onToggleHint,
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, GoldAccent),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("quiz_hint_button"),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Lightbulb,
                                    contentDescription = null,
                                    tint = GoldOnContainer,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (quizState.showNameHint) "Tutup Petunjuk" else "Lihat Nama",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = GoldOnContainer,
                                )
                            }
                        }
                    }
                }
            }

            // 2x2 Option Grid
            val optionRows = quizState.options.chunked(2)
            items(optionRows.size, key = { "quiz_row_$it" }) { rowIdx ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    optionRows[rowIdx].forEach { option ->
                        val isChosen = quizState.selectedOptionId == option.id
                        val isCorrectAnswer = option.id == quizState.targetLetter.id
                        val showCorrect = quizState.feedback == QuizFeedback.CORRECT && isCorrectAnswer
                        val showWrong = quizState.feedback == QuizFeedback.WRONG && isChosen

                        val scale by animateFloatAsState(
                            targetValue = if (showCorrect) 1.04f else 1f,
                            animationSpec = spring(dampingRatio = 0.5f),
                            label = "quiz_opt_scale",
                        )

                        val bgColor = when {
                            showCorrect -> SageContainer
                            showWrong -> TerracottaSoft
                            else -> MaterialTheme.colorScheme.surface
                        }
                        val borderColor = when {
                            showCorrect -> SagePrimary
                            showWrong -> Terracotta
                            else -> MaterialTheme.colorScheme.outlineVariant
                        }

                        Card(
                            onClick = { onSelectOption(option) },
                            shape = RoundedCornerShape(26.dp),
                            colors = CardDefaults.cardColors(containerColor = bgColor),
                            border = BorderStroke(if (showCorrect || showWrong) 2.5.dp else 1.2.dp, borderColor),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(132.dp)
                                .scale(scale)
                                .testTag("quiz_option_${option.id}"),
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                if (showCorrect) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Benar",
                                        tint = SagePrimary,
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(10.dp)
                                            .size(22.dp),
                                    )
                                }
                                Column(
                                    modifier = Modifier.fillMaxSize(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center,
                                ) {
                                    Text(
                                        text = option.arabic,
                                        fontFamily = ArabicFontFamily,
                                        fontSize = 54.sp,
                                        lineHeight = 68.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (showWrong) Terracotta else SageDark,
                                        textAlign = TextAlign.Center,
                                    )
                                    if (showCorrect) {
                                        Text(
                                            text = option.name,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = SageDark,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Feedback Banner
            item(key = "quiz_feedback") {
                AnimatedVisibility(visible = quizState.feedback != QuizFeedback.NONE) {
                    val isCorrect = quizState.feedback == QuizFeedback.CORRECT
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
                                text = if (isCorrect) {
                                    stringResource(R.string.hijaiyah_quiz_correct)
                                } else {
                                    stringResource(R.string.hijaiyah_quiz_try_again)
                                },
                                style = MaterialTheme.typography.titleLarge,
                                color = if (isCorrect) GoldOnContainer else Terracotta,
                                textAlign = TextAlign.Center,
                            )
                            if (isCorrect) {
                                Text(
                                    text = "Huruf ${quizState.targetLetter.name} • +1 Bintang untuk $buddyName!",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = GoldOnContainer,
                                )
                                Button(
                                    onClick = onNext,
                                    shape = RoundedCornerShape(50),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = SagePrimary,
                                        contentColor = Color.White,
                                    ),
                                    modifier = Modifier
                                        .height(48.dp)
                                        .testTag("quiz_next_button"),
                                ) {
                                    Text(
                                        text = stringResource(R.string.hijaiyah_quiz_next),
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
