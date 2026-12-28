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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Refresh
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SpeechLang
import com.example.data.content.AlphabetNumbersData
import com.example.data.content.ColorsIslamData
import com.example.data.content.CountingObjectKind
import com.example.data.content.EduGameDefinition
import com.example.data.content.GameKind
import com.example.data.content.ShapeKind
import com.example.data.model.HijaiyahData
import com.example.ui.components.CountingObjectsGroup
import com.example.ui.components.ModuleHeaderBar
import com.example.ui.components.ShapeCanvasView
import com.example.ui.components.TeacherSalmaAvatar
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.Terracotta
import com.example.ui.theme.TerracottaSoft

private data class GameOption(
    val id: String,
    val label: String,
    val isArabic: Boolean = false,
    val swatchColor: Color? = null,
    val shapeKind: ShapeKind? = null,
)

private data class GameQuestion(
    val prompt: String,
    val speakPrompt: String,
    val bigDisplayText: String? = null,
    val isArabicDisplay: Boolean = false,
    val shapePreview: Pair<ShapeKind, Color>? = null,
    val countingPreview: Pair<CountingObjectKind, Int>? = null,
    val options: List<GameOption>,
    val correctId: String,
)

@Composable
fun GamePlayScreen(
    game: EduGameDefinition,
    stars: Int,
    onBack: () -> Unit,
    onSpeak: (String, SpeechLang) -> Unit,
    onRecordResult: (gameId: String, gameTitle: String, score: Int, starsEarned: Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    var sessionKey by remember { mutableIntStateOf(0) }
    var finishedScore by remember { mutableStateOf<Pair<Int, Int>?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = game.title,
            subtitle = game.subtitle,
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
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                item(key = "game_session_$sessionKey") {
                    val result = finishedScore
                    if (result != null) {
                        GameFinishedCard(
                            gameTitle = game.title,
                            score = result.first,
                            starsEarned = result.second,
                            onReplay = {
                                finishedScore = null
                                sessionKey += 1
                            },
                            onBackToHub = onBack,
                        )
                    } else {
                        when (game.kind) {
                            GameKind.WUDU_ORDER -> WuduOrderGameBody(
                                onSpeak = onSpeak,
                                onFinish = { score, earned ->
                                    onRecordResult(game.id, game.title, score, earned)
                                    finishedScore = score to earned
                                },
                            )
                            GameKind.MEMORY_CARDS -> MemoryCardsGameBody(
                                onSpeak = onSpeak,
                                onFinish = { score, earned ->
                                    onRecordResult(game.id, game.title, score, earned)
                                    finishedScore = score to earned
                                },
                            )
                            else -> QuizGameEngineBody(
                                game = game,
                                onSpeak = onSpeak,
                                onFinish = { score, earned ->
                                    onRecordResult(game.id, game.title, score, earned)
                                    finishedScore = score to earned
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizGameEngineBody(
    game: EduGameDefinition,
    onSpeak: (String, SpeechLang) -> Unit,
    onFinish: (score: Int, stars: Int) -> Unit,
) {
    val questions = remember(game.id) { generateQuestionsFor(game.kind, game.maxRounds) }
    var currentIdx by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var selectedId by remember { mutableStateOf<String?>(null) }
    var answeredCorrectly by remember { mutableStateOf(false) }

    val q = questions[currentIdx]

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Surface(shape = RoundedCornerShape(50), color = SageContainer) {
                Text(
                    text = "Soal ${currentIdx + 1} / ${questions.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = SageDark,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                )
            }
            Surface(shape = RoundedCornerShape(50), color = GoldContainer) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(Icons.Rounded.Star, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(16.dp))
                    Text(text = "Benar: $score", style = MaterialTheme.typography.labelLarge, color = GoldOnContainer)
                }
            }
        }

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
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = q.prompt,
                    style = MaterialTheme.typography.titleLarge,
                    color = SageDark,
                    textAlign = TextAlign.Center,
                )

                if (q.bigDisplayText != null) {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = SageContainer.copy(alpha = 0.45f),
                        modifier = Modifier.padding(vertical = 4.dp),
                    ) {
                        Text(
                            text = q.bigDisplayText,
                            fontFamily = if (q.isArabicDisplay) ArabicFontFamily else MaterialTheme.typography.displayLarge.fontFamily,
                            fontSize = if (q.isArabicDisplay) 46.sp else 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = SageDark,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 14.dp),
                        )
                    }
                }

                if (q.shapePreview != null) {
                    ShapeCanvasView(
                        kind = q.shapePreview.first,
                        color = q.shapePreview.second,
                        modifier = Modifier.size(110.dp),
                    )
                }

                if (q.countingPreview != null) {
                    CountingObjectsGroup(
                        kind = q.countingPreview.first,
                        count = q.countingPreview.second,
                        iconSize = 32.dp,
                        modifier = Modifier.padding(vertical = 6.dp),
                    )
                }

                OutlinedButton(
                    onClick = { onSpeak(q.speakPrompt, SpeechLang.INDONESIAN) },
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.height(48.dp),
                ) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, tint = SagePrimary)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Dengarkan Soal", color = SageDark)
                }
            }
        }

        val optRows = q.options.chunked(2)
        optRows.forEach { rowOpts ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                rowOpts.forEach { opt ->
                    val chosen = selectedId == opt.id
                    val showRight = answeredCorrectly && opt.id == q.correctId
                    val showWrong = chosen && !answeredCorrectly
                    Card(
                        onClick = {
                            if (!answeredCorrectly) {
                                selectedId = opt.id
                                if (opt.id == q.correctId) {
                                    answeredCorrectly = true
                                    score += 1
                                    onSpeak("MasyaAllah benar!", SpeechLang.INDONESIAN)
                                } else {
                                    onSpeak("Yuk coba lagi!", SpeechLang.INDONESIAN)
                                }
                            }
                        },
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = when {
                                showRight -> SageContainer
                                showWrong -> TerracottaSoft
                                else -> MaterialTheme.colorScheme.surface
                            },
                        ),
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
                            .height(if (opt.swatchColor != null || opt.shapeKind != null) 110.dp else 88.dp),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                        ) {
                            if (opt.swatchColor != null) {
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(CircleShape)
                                        .background(opt.swatchColor),
                                )
                            } else if (opt.shapeKind != null) {
                                ShapeCanvasView(
                                    kind = opt.shapeKind,
                                    color = SagePrimary,
                                    modifier = Modifier.size(56.dp),
                                )
                            } else {
                                Text(
                                    text = opt.label,
                                    fontFamily = if (opt.isArabic) ArabicFontFamily else MaterialTheme.typography.titleMedium.fontFamily,
                                    fontSize = if (opt.isArabic) 36.sp else 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (showWrong) Terracotta else SageDark,
                                    textAlign = TextAlign.Center,
                                )
                            }
                        }
                    }
                }
            }
        }

        AnimatedVisibility(visible = selectedId != null) {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = if (answeredCorrectly) GoldContainer else TerracottaSoft,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = if (answeredCorrectly) "Hebat sekali, jawabanmu benar!" else "Belum tepat, coba pilih yang lain ya!",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (answeredCorrectly) GoldOnContainer else Terracotta,
                    )
                    if (answeredCorrectly) {
                        Button(
                            onClick = {
                                if (currentIdx + 1 >= questions.size) {
                                    onFinish(score, maxOf(1, score))
                                } else {
                                    currentIdx += 1
                                    selectedId = null
                                    answeredCorrectly = false
                                }
                            },
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(containerColor = SagePrimary),
                            modifier = Modifier.height(48.dp),
                        ) {
                            Text(if (currentIdx + 1 >= questions.size) "Lihat Hasil" else "Soal Berikutnya")
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GameFinishedCard(
    gameTitle: String,
    score: Int,
    starsEarned: Int,
    onReplay: () -> Unit,
    onBackToHub: () -> Unit,
) {
    Card(
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = GoldContainer),
        border = BorderStroke(2.dp, GoldAccent),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            TeacherSalmaAvatar(size = 84.dp)
            Text(
                text = "MasyaAllah, Hebat!",
                style = MaterialTheme.typography.headlineMedium,
                color = GoldOnContainer,
            )
            Text(
                text = "Kamu selesai bermain $gameTitle\nSkor: $score • Hadiah: +$starsEarned Bintang",
                style = MaterialTheme.typography.bodyLarge,
                color = GoldOnContainer,
                textAlign = TextAlign.Center,
            )
            Button(
                onClick = onReplay,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = SagePrimary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Main Lagi")
            }
            OutlinedButton(
                onClick = onBackToHub,
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
            ) {
                Text("Pilih Game Lain", color = SageDark)
            }
        }
    }
}

private fun generateQuestionsFor(kind: GameKind, count: Int): List<GameQuestion> {
    return when (kind) {
        GameKind.HIJAIYAH_QUIZ -> HijaiyahData.letters.shuffled().take(count).map { target ->
            val distractors = HijaiyahData.letters.filterNot { it.id == target.id }.shuffled().take(3)
            GameQuestion(
                prompt = "Manakah huruf \"${target.name}\"?",
                speakPrompt = "Manakah huruf ${target.name}?",
                options = (distractors + target).shuffled().map { GameOption(it.id, it.arabic, isArabic = true) },
                correctId = target.id,
            )
        }
        GameKind.ABC_QUIZ -> AlphabetNumbersData.alphabet.shuffled().take(count).map { target ->
            val distractors = AlphabetNumbersData.alphabet.filterNot { it.letter == target.letter }.shuffled().take(3)
            GameQuestion(
                prompt = "Huruf awal kata \"${target.word}\" adalah?",
                speakPrompt = "Huruf awal kata ${target.word} adalah?",
                options = (distractors + target).shuffled().map { GameOption(it.letter, "${it.letter}${it.lowercase}") },
                correctId = target.letter,
            )
        }
        GameKind.NUMBER_QUIZ -> AlphabetNumbersData.numbers.shuffled().take(count).map { target ->
            val distractors = AlphabetNumbersData.numbers.filterNot { it.value == target.value }.shuffled().take(3)
            GameQuestion(
                prompt = "Manakah angka \"${target.wordId}\" (${target.wordAr})?",
                speakPrompt = "Manakah angka ${target.wordId}?",
                options = (distractors + target).shuffled().map { GameOption(it.value.toString(), "${it.value}  (${it.arabicNumeral})") },
                correctId = target.value.toString(),
            )
        }
        GameKind.COUNT_OBJECTS -> {
            val kinds = CountingObjectKind.entries
            (0 until count).map {
                val n = (2..8).random()
                val k = kinds.random()
                val choices = (mutableSetOf(n).apply {
                    listOf(n - 1, n + 1, n + 2, n - 2).forEach { if (it in 1..12 && size < 4) add(it) }
                }).sorted()
                GameQuestion(
                    prompt = "Ada berapa ${k.label} di bawah ini?",
                    speakPrompt = "Ayo hitung ada berapa ${k.label}!",
                    countingPreview = k to n,
                    options = choices.map { GameOption(it.toString(), it.toString()) },
                    correctId = n.toString(),
                )
            }
        }
        GameKind.SIMPLE_MATH -> AlphabetNumbersData.countingProblems.shuffled().take(count).map { p ->
            GameQuestion(
                prompt = p.questionText,
                speakPrompt = p.questionText,
                bigDisplayText = "${p.firstCount} ${p.op.symbol} ${p.secondCount} = ?",
                options = p.choices.map { GameOption(it.toString(), it.toString()) },
                correctId = p.answer.toString(),
            )
        }
        GameKind.COLOR_MATCH -> ColorsIslamData.colors.filterNot { it.isLightColor }.shuffled().take(count).map { target ->
            val distractors = ColorsIslamData.colors.filterNot { it.id == target.id || it.isLightColor }.shuffled().take(3)
            GameQuestion(
                prompt = "Manakah warna \"${target.nameId}\"?",
                speakPrompt = "Pilih warna ${target.nameId}",
                options = (distractors + target).shuffled().map { GameOption(it.id, it.nameId, swatchColor = Color(it.colorHex)) },
                correctId = target.id,
            )
        }
        GameKind.SHAPE_MATCH -> ColorsIslamData.shapes.shuffled().take(count).map { target ->
            val distractors = ColorsIslamData.shapes.filterNot { it.id == target.id }.shuffled().take(3)
            GameQuestion(
                prompt = "Apa nama bentuk di bawah ini?",
                speakPrompt = "Apa nama bentuk ini?",
                shapePreview = target.kind to Color(target.colorHex),
                options = (distractors + target).shuffled().map { GameOption(it.id, it.nameId) },
                correctId = target.id,
            )
        }
        GameKind.PRAYER_QUIZ -> ColorsIslamData.dailyPrayers.shuffled().take(count).map { target ->
            val distractors = ColorsIslamData.dailyPrayers.filterNot { it.id == target.id }.shuffled().take(3)
            GameQuestion(
                prompt = "Doa ini dibaca ${target.occasion.lowercase()}?",
                speakPrompt = "Doa apakah yang dibaca ${target.occasion}?",
                bigDisplayText = target.arabic,
                isArabicDisplay = true,
                options = (distractors + target).shuffled().map { GameOption(it.id, it.title.removePrefix("Doa ")) },
                correctId = target.id,
            )
        }
        GameKind.AKHLAK_CHOICE -> ColorsIslamData.akhlakItems.shuffled().take(count).map { item ->
            GameQuestion(
                prompt = item.scenarioQuestion,
                speakPrompt = item.scenarioQuestion,
                options = listOf(
                    GameOption("good", item.goodChoice),
                    GameOption("bad", item.badChoice),
                ).shuffled(),
                correctId = "good",
            )
        }
        else -> emptyList()
    }
}
