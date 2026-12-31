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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.audio.SpeechLang
import com.example.data.content.ColorsIslamData
import com.example.data.local.ItemMasteryEntity
import com.example.ui.components.ModuleHeaderBar
import com.example.ui.components.ShapeCanvasView
import com.example.ui.components.TeacherGuideCard
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary

@Composable
fun ColorsShapesScreen(
    stars: Int,
    itemMasteryMap: Map<String, ItemMasteryEntity>,
    onBack: () -> Unit,
    onListen: (String, String, SpeechLang) -> Unit,
    onToggleMastered: (String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    val colorItems = ColorsIslamData.colors
    val shapeItems = ColorsIslamData.shapes
    val doneCount = colorItems.count { itemMasteryMap["warna_bentuk:c_${it.id}"]?.isMastered == true } +
        shapeItems.count { itemMasteryMap["warna_bentuk:s_${it.id}"]?.isMastered == true }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Warna dan Bentuk",
            subtitle = "$doneCount / ${colorItems.size + shapeItems.size} dikuasai",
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
                listOf("Warna (10)", "Bentuk (8)").forEachIndexed { idx, label ->
                    val selected = tab == idx
                    Surface(
                        onClick = { tab = idx },
                        shape = RoundedCornerShape(50),
                        color = if (selected) SagePrimary else Color.Transparent,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("warna_tab_$idx"),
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
                    .widthIn(max = 760.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item(key = "ws_teacher") {
                    val guideText = if (tab == 0) {
                        "Lihat warna-warna indah ciptaan Allah! Ketuk kartu untuk mendengar namanya dan tandai bila sudah hafal."
                    } else {
                        "Kenali bentuk lingkaran, bintang, hingga bulan sabit di sekitarmu!"
                    }
                    val guideId = if (tab == 0) "guide_warna" else "guide_bentuk"
                    TeacherGuideCard(
                        message = guideText,
                        onSpeak = { onListen(guideId, guideText, SpeechLang.INDONESIAN) },
                    )
                }

                if (tab == 0) {
                    val rows = colorItems.chunked(2)
                    items(rows.size, key = { "color_row_$it" }) { rIdx ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            rows[rIdx].forEach { item ->
                                val idKey = "c_${item.id}"
                                val mastered = itemMasteryMap["warna_bentuk:$idKey"]?.isMastered == true
                                val swatchColor = Color(item.colorHex)
                                Card(
                                    onClick = { onListen(idKey, "${item.nameId}. Dalam bahasa Inggris, ${item.nameEn}. ${item.example}", SpeechLang.INDONESIAN) },
                                    shape = RoundedCornerShape(24.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    border = BorderStroke(if (mastered) 2.dp else 1.dp, if (mastered) GoldAccent else MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(64.dp)
                                                .clip(CircleShape)
                                                .background(swatchColor),
                                        ) {
                                            if (item.isLightColor) {
                                                Box(
                                                    modifier = Modifier
                                                        .fillMaxSize()
                                                        .clip(CircleShape)
                                                        .background(Color.Transparent),
                                                )
                                                Surface(
                                                    modifier = Modifier.fillMaxSize(),
                                                    shape = CircleShape,
                                                    color = swatchColor,
                                                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
                                                ) {}
                                            }
                                        }
                                        Text(item.nameId, style = MaterialTheme.typography.titleMedium, color = SageDark, fontWeight = FontWeight.Bold)
                                        Text(item.nameEn, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text(item.example, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                            IconButton(onClick = { onToggleMastered(idKey, "Warna ${item.nameId}") }) {
                                                Icon(
                                                    Icons.Rounded.CheckCircle,
                                                    contentDescription = "Tandai bisa",
                                                    tint = if (mastered) GoldAccent else MaterialTheme.colorScheme.outline,
                                                )
                                            }
                                            IconButton(onClick = { onListen(idKey, item.nameId, SpeechLang.INDONESIAN) }) {
                                                Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Dengarkan", tint = SagePrimary)
                                            }
                                        }
                                    }
                                }
                            }
                            if (rows[rIdx].size == 1) Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                } else {
                    val rows = shapeItems.chunked(2)
                    items(rows.size, key = { "shape_row_$it" }) { rIdx ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            rows[rIdx].forEach { item ->
                                val idKey = "s_${item.id}"
                                val mastered = itemMasteryMap["warna_bentuk:$idKey"]?.isMastered == true
                                val tint = Color(item.colorHex)
                                Card(
                                    onClick = { onListen(idKey, "${item.nameId}. ${item.example}", SpeechLang.INDONESIAN) },
                                    shape = RoundedCornerShape(24.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    border = BorderStroke(if (mastered) 2.dp else 1.dp, if (mastered) GoldAccent else MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(20.dp),
                                            color = if (mastered) GoldContainer.copy(alpha = 0.5f) else SageContainer.copy(alpha = 0.35f),
                                            modifier = Modifier.size(76.dp),
                                        ) {
                                            ShapeCanvasView(
                                                kind = item.kind,
                                                color = tint,
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .padding(10.dp),
                                            )
                                        }
                                        Text(item.nameId, style = MaterialTheme.typography.titleMedium, color = SageDark, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                                        Text(item.nameEn, style = MaterialTheme.typography.labelSmall, color = tint)
                                        Text(item.example, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                            IconButton(onClick = { onToggleMastered(idKey, "Bentuk ${item.nameId}") }) {
                                                Icon(
                                                    Icons.Rounded.CheckCircle,
                                                    contentDescription = "Tandai bisa",
                                                    tint = if (mastered) GoldAccent else MaterialTheme.colorScheme.outline,
                                                )
                                            }
                                            IconButton(onClick = { onListen(idKey, item.nameId, SpeechLang.INDONESIAN) }) {
                                                Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Dengarkan", tint = SagePrimary)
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
}
