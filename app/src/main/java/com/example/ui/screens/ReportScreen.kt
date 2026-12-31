package com.example.ui.screens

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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.content.GamesAndAwardsData
import com.example.data.local.ChildProfileEntity
import com.example.data.local.GameScoreEntity
import com.example.data.local.HijaiyahProgressEntity
import com.example.data.local.ItemMasteryEntity
import com.example.data.model.HijaiyahData
import com.example.data.model.LearningModulesCatalog
import com.example.ui.components.CircularMasteryRing
import com.example.ui.components.LocalArtworkImage
import com.example.ui.components.TeacherGuideCard
import com.example.ui.components.islamicPatternBackground
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary

@Composable
fun ReportScreen(
    childProfile: ChildProfileEntity,
    progressMap: Map<String, HijaiyahProgressEntity>,
    itemMasteryList: List<ItemMasteryEntity>,
    gameScoresMap: Map<String, GameScoreEntity>,
    onBack: () -> Unit,
    onOpenProfileAwards: () -> Unit,
    onOpenParentDashboard: () -> Unit,
    onGoToHijaiyah: () -> Unit,
    isSummaryPlaying: Boolean = false,
    onSpeakSummary: ((String) -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val totalLetters = HijaiyahData.letters.size
    val masteredHijaiyah = progressMap.values.count { it.isMastered }
    val totalListens = progressMap.values.sumOf { it.listenCount } + itemMasteryList.sumOf { it.listenCount }
    val totalModuleItems = LearningModulesCatalog.all.filterNot { it.isReportModule }.sumOf { it.totalItems }
    val totalCompletedAll = masteredHijaiyah +
        itemMasteryList.count { it.isMastered } +
        gameScoresMap.values.count { it.timesPlayed > 0 }
    val overallFraction = if (totalModuleItems == 0) 0f else (totalCompletedAll.toFloat() / totalModuleItems).coerceIn(0f, 1f)
    val badges = remember(masteredHijaiyah, itemMasteryList, gameScoresMap, childProfile.totalQuizStars) {
        GamesAndAwardsData.computeBadges(masteredHijaiyah, itemMasteryList, gameScoresMap, childProfile.totalQuizStars)
    }
    val unlockedBadges = badges.count { it.isUnlocked }

    val avatarRes = if (childProfile.selectedAvatar == "girl") R.drawable.img_character_girl else R.drawable.img_character_boy

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item(key = "report_header") {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("report_back_button")) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back), tint = SageDark)
                        }
                        Column {
                            Text(stringResource(R.string.report_title), style = MaterialTheme.typography.headlineSmall, color = SageDark)
                            Text(stringResource(R.string.report_subtitle), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    IconButton(onClick = onOpenParentDashboard, modifier = Modifier.testTag("report_parent_button")) {
                        Icon(Icons.Rounded.Lock, contentDescription = "Dashboard Orang Tua", tint = SageDark)
                    }
                }
            }

            item(key = "profile_summary") {
                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.5.dp, GoldAccent.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .islamicPatternBackground(SagePrimary.copy(alpha = 0.06f), stepDp = 64.dp)
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                            LocalArtworkImage(resId = avatarRes, contentDescription = childProfile.childName, modifier = Modifier.size(64.dp).clip(CircleShape))
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(childProfile.childName, style = MaterialTheme.typography.titleLarge, color = SageDark)
                                Text("Usia ${childProfile.childAge} tahun • $unlockedBadges/${badges.size} lencana", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("$totalCompletedAll / $totalModuleItems materi selesai", style = MaterialTheme.typography.labelSmall, color = SagePrimary)
                            }
                        }
                        CircularMasteryRing(progress = overallFraction, modifier = Modifier.size(82.dp), strokeWidth = 9.dp) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("${(overallFraction * 100).toInt()}%", style = MaterialTheme.typography.titleMedium, color = SageDark, fontWeight = FontWeight.ExtraBold)
                                Text("Total", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }

            item(key = "stat_cards") {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ReportStatCard(Icons.Rounded.CheckCircle, "$masteredHijaiyah/$totalLetters", "Hijaiyah", SageContainer, SageDark, Modifier.weight(1f))
                    ReportStatCard(Icons.Rounded.Star, childProfile.totalQuizStars.toString(), "Bintang", GoldContainer, GoldOnContainer, Modifier.weight(1f))
                    ReportStatCard(Icons.Rounded.GraphicEq, "${totalListens}x", "Latihan", MaterialTheme.colorScheme.surface, SagePrimary, Modifier.weight(1f))
                }
            }

            item(key = "report_teacher_summary") {
                val pct = (overallFraction * 100).toInt()
                val summaryMsg = "MasyaAllah ${childProfile.childName}! Kamu sudah mengumpulkan ${childProfile.totalQuizStars} bintang, " +
                    "membuka $unlockedBadges lencana, dan menguasai $masteredHijaiyah huruf Hijaiyah. Progres belajarmu $pct persen. Tetap semangat ya!"
                TeacherGuideCard(
                    message = summaryMsg,
                    isPlaying = isSummaryPlaying,
                    onSpeak = onSpeakSummary?.let { speak -> { speak(summaryMsg) } },
                )
            }

            item(key = "quick_actions") {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onOpenProfileAwards,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = GoldContainer, contentColor = GoldOnContainer),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("report_awards_button"),
                    ) {
                        Icon(Icons.Rounded.EmojiEvents, contentDescription = null, modifier = Modifier.size(18.dp))
                        Text("  Profil & Lencana", style = MaterialTheme.typography.labelLarge)
                    }
                    OutlinedButton(
                        onClick = onOpenParentDashboard,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("report_open_parent_button"),
                    ) {
                        Icon(Icons.Rounded.Lock, contentDescription = null, tint = SageDark, modifier = Modifier.size(18.dp))
                        Text("  Orang Tua", color = SageDark, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            item(key = "all_modules_card") {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Progres Seluruh Pelajaran", style = MaterialTheme.typography.titleMedium, color = SageDark)
                        LearningModulesCatalog.all.filterNot { it.isReportModule }.forEach { mod ->
                            val done = when (mod.id) {
                                LearningModulesCatalog.ID_HIJAIYAH -> masteredHijaiyah
                                LearningModulesCatalog.ID_GAME -> gameScoresMap.values.count { it.timesPlayed > 0 }
                                else -> itemMasteryList.count { it.moduleId == mod.id && it.isMastered }
                            }
                            val ratio = if (mod.totalItems == 0) 0f else (done.toFloat() / mod.totalItems).coerceIn(0f, 1f)
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(mod.title, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                    Text("$done / ${mod.totalItems}", style = MaterialTheme.typography.labelSmall, color = SageDark, fontWeight = FontWeight.Bold)
                                }
                                LinearProgressIndicator(
                                    progress = { ratio },
                                    color = if (ratio >= 1f) GoldAccent else SagePrimary,
                                    trackColor = SageContainer,
                                    strokeCap = StrokeCap.Round,
                                    modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(50)),
                                )
                            }
                        }
                    }
                }
            }

            item(key = "letters_section_header") {
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Peta Huruf Hijaiyah", style = MaterialTheme.typography.titleLarge, color = SageDark)
                    if (masteredHijaiyah == 0) {
                        OutlinedButton(onClick = onGoToHijaiyah, shape = RoundedCornerShape(50), modifier = Modifier.height(48.dp)) {
                            Text("Mulai Mengaji", color = SagePrimary)
                        }
                    }
                }
            }

            val letterRows = HijaiyahData.letters.chunked(5)
            items(letterRows.size, key = { "report_row_$it" }) { rowIndex ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    letterRows[rowIndex].forEach { letter ->
                        val p = progressMap[letter.id]
                        val isMastered = p?.isMastered == true
                        val isPracticed = (p?.listenCount ?: 0) > 0 || (p?.quizCorrectCount ?: 0) > 0
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = when {
                                isMastered -> SageContainer
                                isPracticed -> GoldSoft
                                else -> MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                1.dp,
                                when {
                                    isMastered -> SagePrimary
                                    isPracticed -> GoldAccent.copy(alpha = 0.6f)
                                    else -> MaterialTheme.colorScheme.outlineVariant
                                },
                            ),
                            modifier = Modifier.weight(1f).height(64.dp),
                        ) {
                            Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                Text(letter.arabic, fontFamily = ArabicFontFamily, fontSize = 22.sp, lineHeight = 28.sp, fontWeight = FontWeight.Bold, color = SageDark)
                                Text(letter.name, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                            }
                        }
                    }
                    repeat(5 - letterRows[rowIndex].size) { Spacer(modifier = Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun ReportStatCard(icon: ImageVector, value: String, label: String, bgColor: Color, tint: Color, modifier: Modifier = Modifier) {
    Surface(shape = RoundedCornerShape(22.dp), color = bgColor, border = BorderStroke(1.dp, tint.copy(alpha = 0.2f)), modifier = modifier) {
        Column(modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
            Text(value, style = MaterialTheme.typography.titleLarge, color = tint, fontWeight = FontWeight.ExtraBold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = tint.copy(alpha = 0.85f), textAlign = TextAlign.Center)
        }
    }
}
