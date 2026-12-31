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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SpeechLang
import com.example.data.content.ColorsIslamData
import com.example.data.local.ItemMasteryEntity
import com.example.ui.components.MasteryChipButton
import com.example.ui.components.ModuleHeaderBar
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
fun DailyPrayersScreen(
    stars: Int,
    itemMasteryMap: Map<String, ItemMasteryEntity>,
    onBack: () -> Unit,
    onListen: (String, String, SpeechLang) -> Unit,
    onToggleMastered: (String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val prayers = ColorsIslamData.dailyPrayers
    val memorizedCount = prayers.count { itemMasteryMap["doa_harian:${it.id}"]?.isMastered == true }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Doa Harian",
            subtitle = "$memorizedCount / ${prayers.size} doa sudah hafal",
            stars = stars,
            onBack = onBack,
        )

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item(key = "doa_teacher") {
                    val guideMsg = "Jangan lupa membaca doa setiap hari ya! Ketuk tombol Dengar Arab atau Latin & Arti."
                    TeacherGuideCard(
                        message = guideMsg,
                        onSpeak = { onListen("guide_doa", guideMsg, SpeechLang.INDONESIAN) },
                    )
                }

                items(prayers, key = { it.id }) { prayer ->
                    val memorized = itemMasteryMap["doa_harian:${prayer.id}"]?.isMastered == true
                    Card(
                        shape = RoundedCornerShape(26.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(if (memorized) 2.dp else 1.2.dp, if (memorized) GoldAccent else SagePrimary.copy(alpha = 0.25f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("doa_card_${prayer.id}"),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .islamicPatternBackground(GoldAccent.copy(alpha = 0.05f), stepDp = 64.dp)
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Surface(shape = RoundedCornerShape(12.dp), color = if (memorized) GoldContainer else SageContainer) {
                                        Icon(
                                            Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            tint = if (memorized) GoldAccent else SageDark,
                                            modifier = Modifier
                                                .padding(6.dp)
                                                .size(18.dp),
                                        )
                                    }
                                    Column {
                                        Text(prayer.title, style = MaterialTheme.typography.titleMedium, color = SageDark)
                                        Text(prayer.occasion, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = GoldSoft,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text(
                                    text = prayer.arabic,
                                    fontFamily = ArabicFontFamily,
                                    fontSize = 24.sp,
                                    lineHeight = 40.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SageDark,
                                    textAlign = TextAlign.End,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                )
                            }

                            Text(
                                text = prayer.latin,
                                style = MaterialTheme.typography.bodyMedium,
                                fontStyle = FontStyle.Italic,
                                fontWeight = FontWeight.SemiBold,
                                color = GoldOnContainer,
                            )

                            Text(
                                text = "Artinya: ${prayer.meaning}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                FilledTonalButton(
                                    onClick = { onListen(prayer.id, prayer.arabic, SpeechLang.ARABIC) },
                                    shape = RoundedCornerShape(50),
                                    colors = ButtonDefaults.filledTonalButtonColors(containerColor = SageContainer, contentColor = SageDark),
                                    modifier = Modifier.height(48.dp),
                                ) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Arab", style = MaterialTheme.typography.labelLarge)
                                }

                                FilledTonalButton(
                                    onClick = { onListen(prayer.id, "${prayer.title}. ${prayer.latin}. Artinya: ${prayer.meaning}", SpeechLang.INDONESIAN) },
                                    shape = RoundedCornerShape(50),
                                    colors = ButtonDefaults.filledTonalButtonColors(containerColor = GoldContainer, contentColor = GoldOnContainer),
                                    modifier = Modifier.height(48.dp),
                                ) {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Arti", style = MaterialTheme.typography.labelLarge)
                                }

                                Spacer(modifier = Modifier.weight(1f))

                                MasteryChipButton(
                                    isMastered = memorized,
                                    labelActive = "Hafal!",
                                    labelInactive = "Hafalkan",
                                    onClick = { onToggleMastered(prayer.id, prayer.title) },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
