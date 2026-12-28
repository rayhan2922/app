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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.ChildProfileEntity
import com.example.data.local.GameScoreEntity
import com.example.data.local.ItemMasteryEntity
import com.example.data.local.StudySessionLogEntity
import com.example.data.model.LearningModulesCatalog
import com.example.ui.components.ModuleHeaderBar
import com.example.ui.components.ParentPinDialog
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary
import com.example.ui.theme.Terracotta
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ParentDashboardScreen(
    childProfile: ChildProfileEntity,
    hijaiyahMastered: Int,
    itemMasteryList: List<ItemMasteryEntity>,
    gameScoresMap: Map<String, GameScoreEntity>,
    recentLogs: List<StudySessionLogEntity>,
    onBack: () -> Unit,
    onUpdateDailyGoal: (Int) -> Unit,
    onUpdatePin: (String) -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var goalSlider by remember(childProfile.dailyGoalMinutes) { mutableFloatStateOf(childProfile.dailyGoalMinutes.toFloat()) }
    var showChangePin by remember { mutableStateOf(false) }
    var pinSavedMessage by remember { mutableStateOf<String?>(null) }
    var showResetConfirm by remember { mutableStateOf(false) }

    val moduleProgressSummary = remember(hijaiyahMastered, itemMasteryList, gameScoresMap) {
        LearningModulesCatalog.all.filterNot { it.isReportModule }.map { mod ->
            val done = when (mod.id) {
                LearningModulesCatalog.ID_HIJAIYAH -> hijaiyahMastered
                LearningModulesCatalog.ID_GAME -> gameScoresMap.values.count { it.timesPlayed > 0 }
                else -> itemMasteryList.count { it.moduleId == mod.id && it.isMastered }
            }
            Triple(mod.title, done, mod.totalItems)
        }
    }

    val dateFormatter = remember { SimpleDateFormat("dd MMM, HH:mm", Locale.forLanguageTag("id-ID")) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Dashboard Orang Tua",
            subtitle = "Terlindungi PIN • Pantau ${childProfile.childName}",
            stars = childProfile.totalQuizStars,
            onBack = onBack,
        )

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item(key = "parent_metrics") {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ParentStatTile(Icons.Rounded.LocalFireDepartment, "${childProfile.streakDays} hr", "Streak Belajar", SageContainer, SageDark, Modifier.weight(1f))
                        ParentStatTile(Icons.Rounded.Star, "${childProfile.totalQuizStars}", "Total Bintang", GoldContainer, GoldOnContainer, Modifier.weight(1f))
                        ParentStatTile(Icons.Rounded.Timer, "${childProfile.dailyGoalMinutes} mnt", "Target Harian", MaterialTheme.colorScheme.surface, SagePrimary, Modifier.weight(1f))
                    }
                }

                item(key = "daily_goal_card") {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Target Belajar Harian: ${goalSlider.toInt()} menit",
                                style = MaterialTheme.typography.titleMedium,
                                color = SageDark,
                            )
                            Slider(
                                value = goalSlider,
                                onValueChange = { goalSlider = it },
                                onValueChangeFinished = { onUpdateDailyGoal(goalSlider.toInt()) },
                                valueRange = 5f..45f,
                                steps = 7,
                                colors = SliderDefaults.colors(thumbColor = SagePrimary, activeTrackColor = SagePrimary),
                            )
                        }
                    }
                }

                item(key = "module_breakdown") {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Ringkasan Perkembangan per Modul", style = MaterialTheme.typography.titleMedium, color = SageDark)
                            moduleProgressSummary.forEach { (title, done, total) ->
                                val ratio = if (total == 0) 0f else (done.toFloat() / total).coerceIn(0f, 1f)
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text(title, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                        Text("$done / $total", style = MaterialTheme.typography.labelSmall, color = SageDark, fontWeight = FontWeight.Bold)
                                    }
                                    LinearProgressIndicator(
                                        progress = { ratio },
                                        color = if (ratio >= 1f) GoldAccent else SagePrimary,
                                        trackColor = SageContainer,
                                        strokeCap = StrokeCap.Round,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(7.dp)
                                            .clip(RoundedCornerShape(50)),
                                    )
                                }
                            }
                        }
                    }
                }

                item(key = "parent_security_controls") {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(
                            onClick = { showChangePin = true },
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("parent_change_pin_button"),
                        ) {
                            Icon(Icons.Rounded.Key, contentDescription = null, tint = SagePrimary, modifier = Modifier.size(18.dp))
                            Text("  Ubah PIN", color = SageDark)
                        }
                        OutlinedButton(
                            onClick = { showResetConfirm = true },
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, Terracotta.copy(alpha = 0.6f)),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("parent_reset_button"),
                        ) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = null, tint = Terracotta, modifier = Modifier.size(18.dp))
                            Text("  Reset Data", color = Terracotta)
                        }
                    }
                    if (pinSavedMessage != null) {
                        Text(
                            text = pinSavedMessage!!,
                            style = MaterialTheme.typography.bodySmall,
                            color = SagePrimary,
                            modifier = Modifier.padding(top = 6.dp, start = 8.dp),
                        )
                    }
                }

                item(key = "recent_logs_title") {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Rounded.History, contentDescription = null, tint = SageDark, modifier = Modifier.size(20.dp))
                        Text("Riwayat Belajar Terbaru", style = MaterialTheme.typography.titleMedium, color = SageDark)
                    }
                }

                if (recentLogs.isEmpty()) {
                    item(key = "empty_logs") {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = "Belum ada aktivitas tercatat. Ajak si kecil mulai belajar atau bermain game edukasi!",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(16.dp),
                            )
                        }
                    }
                } else {
                    items(recentLogs.take(12), key = { it.id }) { log ->
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(log.activityTitle, style = MaterialTheme.typography.bodyMedium, color = SageDark)
                                    Text(
                                        text = dateFormatter.format(Date(log.timestamp)),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                if (log.starsDelta > 0) {
                                    Surface(shape = RoundedCornerShape(50), color = GoldContainer) {
                                        Text(
                                            text = "+${log.starsDelta} ★",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = GoldOnContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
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

    if (showChangePin) {
        ParentPinDialog(
            title = "Buat PIN Baru",
            subtitle = "Pilih 4 angka baru untuk melindungi area orang tua",
            onDismiss = { showChangePin = false },
            onPinComplete = { newPin ->
                onUpdatePin(newPin)
                pinSavedMessage = "PIN orang tua berhasil diperbarui!"
                showChangePin = false
            },
        )
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text("Reset Semua Progres?") },
            text = { Text("Seluruh progres belajar, skor game, lencana, dan riwayat aktivitas akan dikembalikan ke nol.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetConfirm = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Terracotta),
                ) {
                    Text("Reset")
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { showResetConfirm = false }) { Text("Batal") }
            },
        )
    }
}

@Composable
private fun ParentStatTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    bgColor: Color,
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = bgColor,
        border = BorderStroke(1.dp, tint.copy(alpha = 0.2f)),
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
            Text(value, style = MaterialTheme.typography.titleMedium, color = tint, fontWeight = FontWeight.ExtraBold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = tint.copy(alpha = 0.85f))
        }
    }
}
