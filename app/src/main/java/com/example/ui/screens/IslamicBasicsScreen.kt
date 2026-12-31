package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SpeechLang
import com.example.data.content.ColorsIslamData
import com.example.data.local.ItemMasteryEntity
import com.example.ui.components.ModuleHeaderBar
import com.example.ui.components.TeacherGuideCard
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary

@Composable
fun IslamicBasicsScreen(
    stars: Int,
    itemMasteryMap: Map<String, ItemMasteryEntity>,
    onBack: () -> Unit,
    onListen: (String, String, SpeechLang) -> Unit,
    onToggleMastered: (String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val categories = ColorsIslamData.islamicCategories
    var selectedCategory by rememberSaveable { mutableStateOf(categories.first()) }
    val allItems = ColorsIslamData.islamicFacts
    val filtered = allItems.filter { it.category == selectedCategory }
    val masteredCount = allItems.count { itemMasteryMap["pendidikan_islam:${it.id}"]?.isMastered == true }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Pendidikan Islam",
            subtitle = "$masteredCount / ${allItems.size} materi dipahami",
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
                val selected = cat == selectedCategory
                Surface(
                    onClick = { selectedCategory = cat },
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
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item(key = "islam_teacher") {
                    val guideMsg = "Mari mengenal $selectedCategory dengan penuh cinta dan rasa syukur kepada Allah!"
                    TeacherGuideCard(
                        message = guideMsg,
                        onSpeak = { onListen("islam_guide_${selectedCategory.lowercase().replace(" ", "_")}", guideMsg, SpeechLang.INDONESIAN) },
                    )
                }

                items(filtered, key = { it.id }) { item ->
                    val mastered = itemMasteryMap["pendidikan_islam:${item.id}"]?.isMastered == true
                    Card(
                        onClick = { onListen(item.id, "${item.title}. ${item.description}", SpeechLang.INDONESIAN) },
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(if (mastered) 2.dp else 1.dp, if (mastered) GoldAccent else MaterialTheme.colorScheme.outlineVariant),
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
                                color = if (mastered) GoldContainer else SageContainer,
                                modifier = Modifier.size(46.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = item.order.toString(),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = SageDark,
                                        fontWeight = FontWeight.ExtraBold,
                                    )
                                }
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(item.title, style = MaterialTheme.typography.titleMedium, color = SageDark)
                                if (item.arabic != null) {
                                    Text(
                                        text = item.arabic,
                                        fontFamily = ArabicFontFamily,
                                        fontSize = 22.sp,
                                        lineHeight = 32.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SagePrimary,
                                    )
                                }
                                Text(
                                    text = item.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                IconButton(onClick = { onToggleMastered(item.id, item.title) }) {
                                    Icon(
                                        Icons.Rounded.CheckCircle,
                                        contentDescription = "Tandai paham",
                                        tint = if (mastered) GoldAccent else MaterialTheme.colorScheme.outline,
                                    )
                                }
                                IconButton(onClick = { onListen(item.id, "${item.title}. ${item.description}", SpeechLang.INDONESIAN) }) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Dengarkan", tint = SagePrimary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
