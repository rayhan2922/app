package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.audio.SpeechLang
import com.example.data.content.ColorsIslamData
import com.example.data.local.ItemMasteryEntity
import com.example.ui.components.ModuleHeaderBar
import com.example.ui.components.TeacherGuideCard
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary

@Composable
fun EnglishScreen(
    stars: Int,
    itemMasteryMap: Map<String, ItemMasteryEntity>,
    onBack: () -> Unit,
    onListen: (String, String, SpeechLang) -> Unit,
    onToggleMastered: (String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val categories = ColorsIslamData.englishCategories
    var selectedCat by rememberSaveable { mutableStateOf(categories.first()) }
    val allWords = ColorsIslamData.englishVocab
    val filtered = allWords.filter { it.category == selectedCat }
    val masteredTotal = allWords.count { itemMasteryMap["bahasa_inggris:${it.id}"]?.isMastered == true }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Bahasa Inggris",
            subtitle = "$masteredTotal / ${allWords.size} kosakata dikuasai",
            stars = stars,
            onBack = onBack,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            categories.forEach { cat ->
                val selected = cat == selectedCat
                Surface(
                    onClick = { selectedCat = cat },
                    shape = RoundedCornerShape(50),
                    color = if (selected) SagePrimary else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, if (selected) SageDark else MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.height(48.dp),
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 16.dp)) {
                        Text(
                            text = cat,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) Color.White else SageDark,
                        )
                    }
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item(key = "en_teacher") {
                    val guideMsg = "Let’s learn English! Ketuk kartu untuk mendengar pengucapan Bahasa Inggris yang jelas."
                    TeacherGuideCard(
                        message = guideMsg,
                        onSpeak = { onListen("guide_english", guideMsg, SpeechLang.INDONESIAN) },
                    )
                }

                val rows = filtered.chunked(2)
                items(rows.size, key = { "en_row_$it" }) { rIdx ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        rows[rIdx].forEach { word ->
                            val mastered = itemMasteryMap["bahasa_inggris:${word.id}"]?.isMastered == true
                            val accent = Color(word.accentHex)
                            Card(
                                onClick = { onListen(word.id, word.english, SpeechLang.ENGLISH) },
                                shape = RoundedCornerShape(22.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(if (mastered) 2.dp else 1.dp, if (mastered) GoldAccent else accent.copy(alpha = 0.28f)),
                                modifier = Modifier.weight(1f),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Text(
                                        text = word.english,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = accent,
                                        fontWeight = FontWeight.Bold,
                                    )
                                    Text(
                                        text = "dibaca: ${word.phoneticHint}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontStyle = FontStyle.Italic,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    Text(
                                        text = word.indonesian,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = SageDark,
                                    )
                                    Text(
                                        text = word.exampleSentence,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        IconButton(onClick = { onToggleMastered(word.id, word.english) }) {
                                            Icon(
                                                Icons.Rounded.CheckCircle,
                                                contentDescription = "Tandai dikuasai",
                                                tint = if (mastered) GoldAccent else MaterialTheme.colorScheme.outline,
                                            )
                                        }
                                        IconButton(onClick = { onListen(word.id, word.english, SpeechLang.ENGLISH) }) {
                                            Icon(
                                                Icons.AutoMirrored.Rounded.VolumeUp,
                                                contentDescription = "Dengarkan",
                                                tint = accent,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        if (rows[rIdx].size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
