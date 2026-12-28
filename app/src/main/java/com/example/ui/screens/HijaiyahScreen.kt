package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.AudioStatus
import com.example.data.local.ChildProfileEntity
import com.example.data.local.HijaiyahProgressEntity
import com.example.data.model.HarakatType
import com.example.data.model.HijaiyahData
import com.example.data.model.HijaiyahLetter
import com.example.ui.components.LocalArtworkImage
import com.example.ui.components.PulsingSpeakerRing
import com.example.ui.components.StarCounterPill
import com.example.ui.components.islamicPatternBackground
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary
import com.example.ui.viewmodel.HijaiyahTab
import com.example.ui.viewmodel.QuizState

@Composable
fun HijaiyahScreen(
    selectedTab: HijaiyahTab,
    selectedIndex: Int,
    selectedHarakat: HarakatType,
    progressMap: Map<String, HijaiyahProgressEntity>,
    childProfile: ChildProfileEntity,
    audioStatus: AudioStatus,
    isSpeaking: Boolean,
    quizState: QuizState,
    onBack: () -> Unit,
    onSelectTab: (HijaiyahTab) -> Unit,
    onSelectLetter: (Int) -> Unit,
    onPreviousLetter: () -> Unit,
    onNextLetter: () -> Unit,
    onSelectHarakat: (HarakatType) -> Unit,
    onPlayCurrentAudio: () -> Unit,
    onPlayExampleAudio: (HijaiyahLetter) -> Unit,
    onToggleMastered: (String) -> Unit,
    onQuizReplay: () -> Unit,
    onQuizSelectOption: (HijaiyahLetter) -> Unit,
    onQuizNext: () -> Unit,
    onQuizToggleHint: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val activeLetter = HijaiyahData.letters[selectedIndex.coerceIn(0, HijaiyahData.letters.lastIndex)]
    val activeProgress = progressMap[activeLetter.id]

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        // Top Header Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("hijaiyah_back_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = SageDark,
                    )
                }
                Column {
                    Text(
                        text = stringResource(R.string.home_featured_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = SageDark,
                    )
                    AudioStatusCaption(audioStatus = audioStatus)
                }
            }
            StarCounterPill(
                stars = childProfile.totalQuizStars,
                modifier = Modifier
                    .padding(end = 8.dp)
                    .testTag("hijaiyah_star_counter"),
            )
        }

        // Mode Switcher (Belajar | Kuis)
        Surface(
            shape = RoundedCornerShape(50),
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 420.dp)
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 16.dp, vertical = 4.dp),
        ) {
            Row(
                modifier = Modifier.padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                ModePillButton(
                    label = stringResource(R.string.hijaiyah_tab_learn),
                    icon = Icons.Rounded.MenuBook,
                    selected = selectedTab == HijaiyahTab.LEARN,
                    onClick = { onSelectTab(HijaiyahTab.LEARN) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("hijaiyah_tab_learn"),
                )
                ModePillButton(
                    label = stringResource(R.string.hijaiyah_tab_quiz),
                    icon = Icons.Rounded.Quiz,
                    selected = selectedTab == HijaiyahTab.QUIZ,
                    onClick = { onSelectTab(HijaiyahTab.QUIZ) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("hijaiyah_tab_quiz"),
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        if (selectedTab == HijaiyahTab.LEARN) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val isWide = maxWidth >= 740.dp
                val gridColumns = if (isWide || maxWidth >= 560.dp) 5 else 4

                if (isWide) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 24.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(20.dp),
                    ) {
                        LazyColumn(
                            modifier = Modifier.weight(0.48f),
                            contentPadding = PaddingValues(bottom = 24.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            item {
                                FeaturedLetterCard(
                                    letter = activeLetter,
                                    harakat = selectedHarakat,
                                    isMastered = activeProgress?.isMastered == true,
                                    listenCount = activeProgress?.listenCount ?: 0,
                                    isSpeaking = isSpeaking,
                                    onPrevious = onPreviousLetter,
                                    onNext = onNextLetter,
                                    onSelectHarakat = onSelectHarakat,
                                    onPlayAudio = onPlayCurrentAudio,
                                    onPlayExample = { onPlayExampleAudio(activeLetter) },
                                    onToggleMastered = { onToggleMastered(activeLetter.id) },
                                )
                            }
                        }

                        LazyColumn(
                            modifier = Modifier.weight(0.52f),
                            contentPadding = PaddingValues(bottom = 24.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            item {
                                Text(
                                    text = "Pilih Huruf (1–30)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = SageDark,
                                    modifier = Modifier.padding(horizontal = 4.dp),
                                )
                            }
                            val rows = HijaiyahData.letters.chunked(gridColumns)
                            items(rows.size, key = { "wide_row_$it" }) { rowIdx ->
                                HijaiyahGridRow(
                                    rowLetters = rows[rowIdx],
                                    selectedId = activeLetter.id,
                                    selectedHarakat = selectedHarakat,
                                    progressMap = progressMap,
                                    columns = gridColumns,
                                    onClickLetter = onSelectLetter,
                                )
                            }
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 28.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        item(key = "featured_flashcard") {
                            FeaturedLetterCard(
                                letter = activeLetter,
                                harakat = selectedHarakat,
                                isMastered = activeProgress?.isMastered == true,
                                listenCount = activeProgress?.listenCount ?: 0,
                                isSpeaking = isSpeaking,
                                onPrevious = onPreviousLetter,
                                onNext = onNextLetter,
                                onSelectHarakat = onSelectHarakat,
                                onPlayAudio = onPlayCurrentAudio,
                                onPlayExample = { onPlayExampleAudio(activeLetter) },
                                onToggleMastered = { onToggleMastered(activeLetter.id) },
                            )
                        }

                        item(key = "grid_title") {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 4.dp, vertical = 2.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "Semua Huruf Hijaiyah (30)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = SageDark,
                                )
                                val done = progressMap.values.count { it.isMastered }
                                Text(
                                    text = "$done lancar",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = GoldOnContainer,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .background(GoldContainer)
                                        .padding(horizontal = 10.dp, vertical = 3.dp),
                                )
                            }
                        }

                        val rows = HijaiyahData.letters.chunked(gridColumns)
                        items(rows.size, key = { "compact_row_$it" }) { rowIdx ->
                            HijaiyahGridRow(
                                rowLetters = rows[rowIdx],
                                selectedId = activeLetter.id,
                                selectedHarakat = selectedHarakat,
                                progressMap = progressMap,
                                columns = gridColumns,
                                onClickLetter = onSelectLetter,
                            )
                        }

                        item(key = "decorative_footer_banner") {
                            Card(
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 6.dp),
                            ) {
                                LocalArtworkImage(
                                    resId = R.drawable.img_hijaiyah_banner,
                                    contentDescription = stringResource(R.string.cd_hijaiyah_banner),
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(16f / 9f),
                                )
                            }
                        }
                    }
                }
            }
        } else {
            HijaiyahQuizSection(
                quizState = quizState,
                childProfile = childProfile,
                audioStatus = audioStatus,
                isSpeaking = isSpeaking,
                onReplay = onQuizReplay,
                onSelectOption = onQuizSelectOption,
                onNext = onQuizNext,
                onToggleHint = onQuizToggleHint,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}

@Composable
private fun AudioStatusCaption(audioStatus: AudioStatus) {
    val (label, dotColor) = when (audioStatus) {
        AudioStatus.READY_ARABIC -> "Audio Arab aktif" to SagePrimary
        AudioStatus.READY_INDONESIAN -> "Audio pelafalan Indonesia aktif" to GoldAccent
        AudioStatus.INITIALIZING -> "Menyiapkan suara..." to MaterialTheme.colorScheme.outline
        AudioStatus.UNAVAILABLE -> "Mode visual & cara baca" to MaterialTheme.colorScheme.outline
    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Box(
            modifier = Modifier
                .size(7.dp)
                .clip(CircleShape)
                .background(dotColor),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun ModePillButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (selected) SagePrimary else Color.Transparent,
        modifier = modifier.height(48.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FeaturedLetterCard(
    letter: HijaiyahLetter,
    harakat: HarakatType,
    isMastered: Boolean,
    listenCount: Int,
    isSpeaking: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSelectHarakat: (HarakatType) -> Unit,
    onPlayAudio: () -> Unit,
    onPlayExample: () -> Unit,
    onToggleMastered: () -> Unit,
) {
    val patternColor = GoldAccent.copy(alpha = 0.08f)

    Card(
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isMastered) 2.dp else 1.5.dp,
            color = if (isMastered) GoldAccent else SagePrimary.copy(alpha = 0.35f),
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFFFFFFFF), Color(0xFFF6F2E8)),
                    ),
                )
                .islamicPatternBackground(patternColor = patternColor, stepDp = 68.dp)
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Top badge row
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
                        text = "Huruf ${letter.order} / ${HijaiyahData.letters.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = SageDark,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (isMastered) GoldContainer else MaterialTheme.colorScheme.surfaceVariant,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = if (isMastered) Icons.Rounded.Star else Icons.Rounded.GraphicEq,
                            contentDescription = null,
                            tint = if (isMastered) GoldAccent else SagePrimary,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = if (isMastered) "Sudah Lancar" else "${listenCount}x didengar",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isMastered) GoldOnContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            // Huge Arabic Letter with Prev / Next Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.White,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    IconButton(
                        onClick = onPrevious,
                        modifier = Modifier.testTag("hijaiyah_prev_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                            contentDescription = "Huruf sebelumnya",
                            tint = SageDark,
                            modifier = Modifier.size(28.dp),
                        )
                    }
                }

                AnimatedContent(
                    targetState = Triple(letter.id, harakat, letter.displayGlyph(harakat)),
                    transitionSpec = {
                        (fadeIn() + scaleIn(initialScale = 0.85f, animationSpec = spring())) togetherWith fadeOut()
                    },
                    label = "hijaiyah_glyph_anim",
                ) { (_, currentHarakat, glyph) ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Surface(
                            shape = RoundedCornerShape(28.dp),
                            color = Color.White.copy(alpha = 0.94f),
                            border = BorderStroke(1.5.dp, GoldAccent.copy(alpha = 0.35f)),
                            shadowElevation = 2.dp,
                            modifier = Modifier
                                .size(136.dp)
                                .clickable(onClick = onPlayAudio)
                                .testTag("hijaiyah_featured_glyph"),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = glyph,
                                    fontFamily = ArabicFontFamily,
                                    fontSize = 72.sp,
                                    lineHeight = 96.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SageDark,
                                    textAlign = TextAlign.Center,
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (currentHarakat == HarakatType.BASE) {
                                letter.name
                            } else {
                                "${letter.name} • \"${letter.readingLabel(currentHarakat)}\""
                            },
                            style = MaterialTheme.typography.headlineMedium,
                            color = SageDark,
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = Color.White,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    IconButton(
                        onClick = onNext,
                        modifier = Modifier.testTag("hijaiyah_next_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = "Huruf berikutnya",
                            tint = SageDark,
                            modifier = Modifier.size(28.dp),
                        )
                    }
                }
            }

            // Makhraj Tip
            Text(
                text = "${letter.groupLabel}: ${letter.makhrajTip}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 12.dp),
            )

            // Harakat Selector Row
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                HarakatType.entries.forEach { type ->
                    val isSelected = harakat == type
                    Surface(
                        onClick = { onSelectHarakat(type) },
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelected) GoldContainer else Color.White,
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) GoldAccent else MaterialTheme.colorScheme.outlineVariant,
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("harakat_${type.name.lowercase()}"),
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = when (type) {
                                    HarakatType.BASE -> "Asli"
                                    HarakatType.FATHAH -> "A (${letter.fathahSound})"
                                    HarakatType.KASRAH -> "I (${letter.kasrahSound})"
                                    HarakatType.DHAMMAH -> "U (${letter.dhammaSound})"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isSelected) GoldOnContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            // Example Word Pill
            Surface(
                onClick = onPlayExample,
                shape = RoundedCornerShape(18.dp),
                color = GoldSoft,
                border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.35f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("hijaiyah_example_card"),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column {
                        Text(
                            text = "Contoh kata: ${letter.exampleReading}",
                            style = MaterialTheme.typography.labelLarge,
                            color = GoldOnContainer,
                        )
                        Text(
                            text = "Artinya: ${letter.exampleMeaning}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = letter.exampleArabic,
                            fontFamily = ArabicFontFamily,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = SageDark,
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "Dengarkan contoh kata",
                            tint = GoldOnContainer,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }

            // Primary Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                PulsingSpeakerRing(isSpeaking = isSpeaking, size = 56.dp, tint = SagePrimary) {
                    Surface(
                        onClick = onPlayAudio,
                        shape = CircleShape,
                        color = SagePrimary,
                        shadowElevation = 3.dp,
                        modifier = Modifier
                            .size(52.dp)
                            .testTag("hijaiyah_listen_button"),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = stringResource(R.string.cd_play_sound),
                                tint = Color.White,
                                modifier = Modifier.size(26.dp),
                            )
                        }
                    }
                }

                if (isMastered) {
                    FilledTonalButton(
                        onClick = onToggleMastered,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = GoldContainer,
                            contentColor = GoldOnContainer,
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("hijaiyah_mastered_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.hijaiyah_mastered_badge),
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                } else {
                    Button(
                        onClick = onToggleMastered,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SagePrimary,
                            contentColor = Color.White,
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("hijaiyah_mastered_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.StarOutline,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.hijaiyah_mark_mastered),
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HijaiyahGridRow(
    rowLetters: List<HijaiyahLetter>,
    selectedId: String,
    selectedHarakat: HarakatType,
    progressMap: Map<String, HijaiyahProgressEntity>,
    columns: Int,
    onClickLetter: (Int) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        rowLetters.forEach { letter ->
            val isSelected = letter.id == selectedId
            val isMastered = progressMap[letter.id]?.isMastered == true
            val index = letter.order - 1

            Surface(
                onClick = { onClickLetter(index) },
                shape = RoundedCornerShape(20.dp),
                color = when {
                    isSelected -> SagePrimary
                    isMastered -> GoldSoft
                    else -> MaterialTheme.colorScheme.surface
                },
                border = BorderStroke(
                    width = if (isSelected || isMastered) 1.5.dp else 1.dp,
                    color = when {
                        isSelected -> SageDark
                        isMastered -> GoldAccent.copy(alpha = 0.7f)
                        else -> MaterialTheme.colorScheme.outlineVariant
                    },
                ),
                shadowElevation = if (isSelected) 3.dp else 0.5.dp,
                modifier = Modifier
                    .weight(1f)
                    .height(86.dp)
                    .testTag("hijaiyah_tile_${letter.id}"),
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    if (isMastered) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = "Sudah lancar",
                            tint = if (isSelected) GoldContainer else GoldAccent,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(6.dp)
                                .size(14.dp),
                        )
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 4.dp, vertical = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Text(
                            text = letter.displayGlyph(selectedHarakat),
                            fontFamily = ArabicFontFamily,
                            fontSize = 30.sp,
                            lineHeight = 40.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else SageDark,
                        )
                        Text(
                            text = letter.readingLabel(selectedHarakat),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isSelected) Color.White.copy(alpha = 0.92f) else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
        repeat(columns - rowLetters.size) {
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}
