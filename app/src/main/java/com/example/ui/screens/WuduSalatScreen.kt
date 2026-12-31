package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.GoldSoft
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary

@Composable
fun WuduSalatScreen(
    stars: Int,
    itemMasteryMap: Map<String, ItemMasteryEntity>,
    onBack: () -> Unit,
    onListen: (String, String, SpeechLang) -> Unit,
    onToggleMastered: (String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    val wuduSteps = ColorsIslamData.wuduSteps
    val salatSteps = ColorsIslamData.salatSteps
    val totalSteps = wuduSteps.size + salatSteps.size
    val doneSteps = (wuduSteps + salatSteps).count { itemMasteryMap["wudu_salat:${it.id}"]?.isMastered == true }
    val currentList = if (tab == 0) wuduSteps else salatSteps

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Wudu dan Salat",
            subtitle = "$doneSteps / $totalSteps langkah dipelajari",
            stars = stars,
            onBack = onBack,
        )

        Surface(
            shape = RoundedCornerShape(50),
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 420.dp)
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 16.dp, vertical = 4.dp),
        ) {
            Row(modifier = Modifier.padding(4.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf("Urutan Wudu (9)", "Gerakan Salat (8)").forEachIndexed { idx, label ->
                    val selected = tab == idx
                    Surface(
                        onClick = { tab = idx },
                        shape = RoundedCornerShape(50),
                        color = if (selected) SagePrimary else Color.Transparent,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item(key = "ws_guide") {
                    val guideMsg = if (tab == 0) {
                        "Sebelum salat, kita berwudu dulu dengan tertib dari langkah 1 sampai 9 ya!"
                    } else {
                        "Ayo ikuti gerakan salat satu per satu dengan tenang dan penuh kekhusyukan."
                    }
                    val guideId = if (tab == 0) "guide_wudu" else "guide_salat"
                    TeacherGuideCard(
                        message = guideMsg,
                        onSpeak = { onListen(guideId, guideMsg, SpeechLang.INDONESIAN) },
                    )
                }

                items(currentList, key = { it.id }) { step ->
                    val done = itemMasteryMap["wudu_salat:${step.id}"]?.isMastered == true
                    Card(
                        onClick = {
                            val speech = buildString {
                                append("Langkah ${step.order}, ${step.title}. ${step.subtitle}.")
                                if (step.readingLatin != null) append(" Bacaan: ${step.readingLatin}")
                            }
                            onListen(step.id, speech, SpeechLang.INDONESIAN)
                        },
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(if (done) 2.dp else 1.dp, if (done) GoldAccent else MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (done) GoldContainer else SagePrimary,
                                modifier = Modifier.size(44.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = step.order.toString(),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = if (done) GoldOnContainer else Color.White,
                                        fontWeight = FontWeight.ExtraBold,
                                    )
                                }
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(step.title, style = MaterialTheme.typography.titleMedium, color = SageDark)
                                Text(step.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                if (step.readingLatin != null) {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = GoldSoft,
                                        modifier = Modifier.padding(top = 4.dp),
                                    ) {
                                        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                            Text(
                                                text = step.readingLatin,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontStyle = FontStyle.Italic,
                                                color = GoldOnContainer,
                                            )
                                            if (step.readingMeaning != null) {
                                                Text(
                                                    text = step.readingMeaning,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                IconButton(onClick = { onToggleMastered(step.id, step.title) }) {
                                    Icon(
                                        Icons.Rounded.CheckCircle,
                                        contentDescription = "Tandai selesai",
                                        tint = if (done) GoldAccent else MaterialTheme.colorScheme.outline,
                                    )
                                }
                                IconButton(onClick = { onListen(step.id, "${step.title}. ${step.subtitle}", SpeechLang.INDONESIAN) }) {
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
