package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.audio.SpeechLang
import com.example.data.content.ColorsIslamData
import com.example.data.local.ItemMasteryEntity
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
fun AkhlakScreen(
    stars: Int,
    itemMasteryMap: Map<String, ItemMasteryEntity>,
    onBack: () -> Unit,
    onSpeak: (String, SpeechLang) -> Unit,
    onMarkMastered: (String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val items = ColorsIslamData.akhlakItems
    val answeredMap = remember { mutableStateMapOf<String, Boolean>() }
    val doneCount = items.count { itemMasteryMap["akhlak_islami:${it.id}"]?.isMastered == true }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Akhlak Islami",
            subtitle = "$doneCount / ${items.size} sikap mulia dipahami",
            stars = stars,
            onBack = onBack,
        )

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item(key = "akhlak_teacher") {
                    val guideMsg = "Pilih sikap terbaik di setiap cerita agar menjadi anak Muslim yang disayang Allah dan orang tua!"
                    TeacherGuideCard(
                        message = guideMsg,
                        onSpeak = { onSpeak(guideMsg, SpeechLang.INDONESIAN) },
                    )
                }

                itemsIndexed(items, key = { _, item -> item.id }) { idx, item ->
                    val mastered = itemMasteryMap["akhlak_islami:${item.id}"]?.isMastered == true
                    val lastResult = answeredMap[item.id]
                    val swapOrder = idx % 2 == 1
                    val choices = if (swapOrder) {
                        listOf(item.badChoice to false, item.goodChoice to true)
                    } else {
                        listOf(item.goodChoice to true, item.badChoice to false)
                    }

                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(if (mastered) 2.dp else 1.dp, if (mastered) GoldAccent else MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Surface(shape = RoundedCornerShape(12.dp), color = if (mastered) GoldContainer else SageContainer) {
                                        Icon(
                                            if (mastered) Icons.Rounded.CheckCircle else Icons.Rounded.VolunteerActivism,
                                            contentDescription = null,
                                            tint = if (mastered) GoldAccent else SagePrimary,
                                            modifier = Modifier
                                                .padding(6.dp)
                                                .size(18.dp),
                                        )
                                    }
                                    Column {
                                        Text(item.title, style = MaterialTheme.typography.titleMedium, color = SageDark)
                                        Text(item.virtue, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }

                            Text(
                                text = item.scenarioQuestion,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                            )

                            choices.forEach { (text, isGood) ->
                                Surface(
                                    onClick = {
                                        answeredMap[item.id] = isGood
                                        if (isGood) {
                                            onSpeak(item.encouragement, SpeechLang.INDONESIAN)
                                            if (!mastered) onMarkMastered(item.id, item.title)
                                        } else {
                                            onSpeak("Hmm, yuk pilih sikap yang lebih baik ya!", SpeechLang.INDONESIAN)
                                        }
                                    },
                                    shape = RoundedCornerShape(16.dp),
                                    color = when {
                                        lastResult == true && isGood -> SageContainer
                                        lastResult == false && !isGood -> TerracottaSoft
                                        else -> MaterialTheme.colorScheme.background
                                    },
                                    border = BorderStroke(
                                        1.dp,
                                        when {
                                            lastResult == true && isGood -> SagePrimary
                                            lastResult == false && !isGood -> Terracotta
                                            else -> MaterialTheme.colorScheme.outlineVariant
                                        },
                                    ),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Text(
                                        text = text,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = when {
                                            lastResult == true && isGood -> SageDark
                                            lastResult == false && !isGood -> Terracotta
                                            else -> MaterialTheme.colorScheme.onSurface
                                        },
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                    )
                                }
                            }

                            AnimatedVisibility(visible = lastResult != null) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (lastResult == true) GoldContainer else TerracottaSoft,
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Text(
                                        text = if (lastResult == true) item.encouragement else "Coba pilih jawaban yang menunjukkan sikap ramah dan baik ya!",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (lastResult == true) GoldOnContainer else Terracotta,
                                        modifier = Modifier.padding(10.dp),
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
