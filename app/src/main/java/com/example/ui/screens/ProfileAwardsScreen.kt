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
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.GamesAndAwardsData
import com.example.data.local.ChildProfileEntity
import com.example.data.local.GameScoreEntity
import com.example.data.local.ItemMasteryEntity
import com.example.ui.components.BuddyAvatarChip
import com.example.ui.components.LocalArtworkImage
import com.example.ui.components.ModuleHeaderBar
import com.example.ui.components.TeacherGuideCard
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary

@Composable
fun ProfileAwardsScreen(
    childProfile: ChildProfileEntity,
    hijaiyahMastered: Int,
    itemMasteryList: List<ItemMasteryEntity>,
    gameScoresMap: Map<String, GameScoreEntity>,
    onBack: () -> Unit,
    onSelectAvatar: (String) -> Unit,
    onUpdateChildName: (String) -> Unit,
    onUpdateChildAge: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val badges = remember(hijaiyahMastered, itemMasteryList, gameScoresMap, childProfile.totalQuizStars) {
        GamesAndAwardsData.computeBadges(hijaiyahMastered, itemMasteryList, gameScoresMap, childProfile.totalQuizStars)
    }
    val unlockedCount = badges.count { it.isUnlocked }
    var showNameDialog by remember { mutableStateOf(false) }
    var nameInput by remember(childProfile.childName) { mutableStateOf(childProfile.childName) }

    val avatarRes = if (childProfile.selectedAvatar == "girl") R.drawable.img_character_girl else R.drawable.img_character_boy
    val levelTitle = when {
        childProfile.totalQuizStars >= 50 -> "Bintang Qur’ani"
        childProfile.totalQuizStars >= 25 -> "Sahabat Cerdas"
        childProfile.totalQuizStars >= 10 -> "Penjelajah Ceria"
        else -> "Pembelajar Hebat"
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        ModuleHeaderBar(
            title = "Profil & Lencana",
            subtitle = "$unlockedCount / ${badges.size} penghargaan terbuka",
            stars = childProfile.totalQuizStars,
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
                item(key = "profile_card") {
                    Card(
                        shape = RoundedCornerShape(28.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.5.dp, GoldAccent.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            LocalArtworkImage(
                                resId = avatarRes,
                                contentDescription = childProfile.childName,
                                modifier = Modifier
                                    .size(92.dp)
                                    .clip(CircleShape),
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = childProfile.childName,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = SageDark,
                                )
                                IconButton(
                                    onClick = {
                                        nameInput = childProfile.childName
                                        showNameDialog = true
                                    },
                                    modifier = Modifier.testTag("profile_edit_name_button"),
                                ) {
                                    Icon(Icons.Rounded.Edit, contentDescription = "Ubah nama", tint = SagePrimary, modifier = Modifier.size(20.dp))
                                }
                            }
                            Surface(shape = RoundedCornerShape(50), color = GoldContainer) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Icon(Icons.Rounded.Star, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(16.dp))
                                    Text(
                                        text = "$levelTitle • ${childProfile.childAge} Tahun",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = GoldOnContainer,
                                    )
                                }
                            }

                            // Avatar selector
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                BuddyAvatarChip(
                                    imageRes = R.drawable.img_character_boy,
                                    name = "Rayyan",
                                    contentDescription = "Maskot laki-laki Rayyan",
                                    isSelected = childProfile.selectedAvatar == "boy",
                                    onClick = { onSelectAvatar("boy") },
                                )
                                BuddyAvatarChip(
                                    imageRes = R.drawable.img_character_girl,
                                    name = "Aisyah",
                                    contentDescription = "Maskot perempuan Aisyah",
                                    isSelected = childProfile.selectedAvatar == "girl",
                                    onClick = { onSelectAvatar("girl") },
                                )
                            }

                            // Age selector (4, 5, 6)
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text("Usia:", style = MaterialTheme.typography.labelLarge, color = SageDark)
                                listOf(4, 5, 6).forEach { age ->
                                    val selected = childProfile.childAge == age
                                    Surface(
                                        onClick = { onUpdateChildAge(age) },
                                        shape = RoundedCornerShape(50),
                                        color = if (selected) SagePrimary else SageContainer.copy(alpha = 0.6f),
                                        modifier = Modifier.height(48.dp),
                                    ) {
                                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 16.dp)) {
                                            Text(
                                                text = "$age thn",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = if (selected) Color.White else SageDark,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item(key = "profile_teacher") {
                    TeacherGuideCard(
                        message = "Semakin rajin belajar dan bermain edukasi, semakin banyak lencana berkilau yang terbuka!",
                    )
                }

                item(key = "badges_title") {
                    Text(
                        text = "Koleksi Lencana Penghargaan",
                        style = MaterialTheme.typography.titleLarge,
                        color = SageDark,
                        modifier = Modifier.padding(horizontal = 4.dp),
                    )
                }

                val rows = badges.chunked(2)
                items(rows.size, key = { "badge_row_$it" }) { rIdx ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        rows[rIdx].forEach { badge ->
                            val accent = Color(badge.accentHex)
                            Card(
                                shape = RoundedCornerShape(22.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (badge.isUnlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant,
                                ),
                                border = BorderStroke(
                                    if (badge.isUnlocked) 1.5.dp else 1.dp,
                                    if (badge.isUnlocked) accent.copy(alpha = 0.7f) else MaterialTheme.colorScheme.outlineVariant,
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .alpha(if (badge.isUnlocked) 1f else 0.72f),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = if (badge.isUnlocked) accent.copy(alpha = 0.16f) else Color.White.copy(alpha = 0.6f),
                                        modifier = Modifier.size(52.dp),
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = if (badge.isUnlocked) badge.icon else Icons.Rounded.Lock,
                                                contentDescription = badge.title,
                                                tint = if (badge.isUnlocked) accent else MaterialTheme.colorScheme.outline,
                                                modifier = Modifier.size(26.dp),
                                            )
                                        }
                                    }
                                    Text(
                                        text = badge.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = SageDark,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center,
                                    )
                                    Text(
                                        text = badge.requirement,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Center,
                                    )
                                }
                            }
                        }
                        if (rows[rIdx].size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }

    if (showNameDialog) {
        AlertDialog(
            onDismissRequest = { showNameDialog = false },
            title = { Text("Ubah Nama Anak") },
            text = {
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it.take(24) },
                    singleLine = true,
                    label = { Text("Nama panggilan") },
                    modifier = Modifier.fillMaxWidth(),
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateChildName(nameInput)
                        showNameDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SagePrimary),
                ) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNameDialog = false }) { Text("Batal") }
            },
        )
    }
}
