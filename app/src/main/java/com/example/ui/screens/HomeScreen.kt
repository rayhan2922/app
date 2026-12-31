package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.SpeechLang
import com.example.data.local.ChildProfileEntity
import com.example.data.local.GameScoreEntity
import com.example.data.local.ItemMasteryEntity
import com.example.data.model.HijaiyahData
import com.example.data.model.LearningModule
import com.example.data.model.LearningModulesCatalog
import com.example.ui.components.BuddyAvatarChip
import com.example.ui.components.LocalArtworkImage
import com.example.ui.components.StarCounterPill
import com.example.ui.components.TeacherGuideCard
import com.example.ui.components.islamicPatternBackground
import com.example.ui.theme.GoldAccent
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldOnContainer
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageDark
import com.example.ui.theme.SagePrimary

@Composable
fun HomeScreen(
    childProfile: ChildProfileEntity,
    masteredCount: Int,
    itemMasteryList: List<ItemMasteryEntity>,
    gameScoresMap: Map<String, GameScoreEntity>,
    onSelectAvatar: (String) -> Unit,
    onOpenModule: (LearningModule) -> Unit,
    onStartHijaiyah: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenParentArea: () -> Unit,
    onSpeakGreeting: (String, SpeechLang) -> Unit,
    isSalmaGreetingPlaying: Boolean = false,
    onReplayGreeting: (() -> Unit)? = null,
    isAudioMuted: Boolean = false,
    onOpenVolumeSettings: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val totalLetters = HijaiyahData.letters.size
    val progressFraction = if (totalLetters == 0) 0f else masteredCount.toFloat() / totalLetters
    val patternColor = SagePrimary.copy(alpha = 0.08f)

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        val maxW = maxWidth
        val columnCount = when {
            maxW >= 960.dp -> 4
            maxW >= 620.dp -> 3
            else -> 2
        }
        val horizontalPadding = if (maxW >= 720.dp) 28.dp else 16.dp

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 1080.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(
                start = horizontalPadding,
                end = horizontalPadding,
                top = 12.dp,
                bottom = 28.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item(key = "home_header") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .islamicPatternBackground(patternColor = patternColor, stepDp = 56.dp)
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = SagePrimary,
                            shadowElevation = 2.dp,
                            modifier = Modifier.size(44.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = GoldContainer, modifier = Modifier.size(22.dp))
                            }
                        }
                        Column {
                            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineSmall, color = SageDark)
                            Text("TK Usia 4–6 Tahun • Offline", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                        StarCounterPill(
                            stars = childProfile.totalQuizStars,
                            modifier = Modifier.testTag("home_star_counter"),
                        )
                        if (onOpenVolumeSettings != null) {
                            IconButton(
                                onClick = onOpenVolumeSettings,
                                modifier = Modifier.testTag("home_volume_button"),
                            ) {
                                Icon(
                                    imageVector = if (isAudioMuted) Icons.AutoMirrored.Rounded.VolumeOff else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = stringResource(R.string.cd_audio_volume),
                                    tint = SageDark,
                                )
                            }
                        }
                        IconButton(
                            onClick = onOpenParentArea,
                            modifier = Modifier.testTag("home_parent_lock_button"),
                        ) {
                            Icon(Icons.Rounded.Lock, contentDescription = "Area Orang Tua (PIN)", tint = SageDark)
                        }
                    }
                }
            }

            item(key = "hero_banner") {
                HeroWelcomeCard(
                    childName = childProfile.childName,
                    isWide = maxW >= 680.dp,
                    onStartHijaiyah = onStartHijaiyah,
                )
            }

            item(key = "teacher_welcome") {
                TeacherGuideCard(
                    message = "Assalamu’alaikum ${childProfile.childName}! Yuk pilih pelajaran seru atau main game edukasi hari ini.",
                    isPlaying = isSalmaGreetingPlaying,
                    onSpeak = {
                        onSpeakGreeting(
                            "Assalamu'alaikum ${childProfile.childName}! Yuk belajar ceria bersama Bu Guru Salma hari ini.",
                            SpeechLang.INDONESIAN,
                        )
                    },
                    onReplay = onReplayGreeting ?: {
                        onSpeakGreeting(
                            "Assalamu'alaikum ${childProfile.childName}! Yuk belajar ceria bersama Bu Guru Salma hari ini.",
                            SpeechLang.INDONESIAN,
                        )
                    },
                )
            }

            item(key = "buddy_and_profile") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        BuddyAvatarChip(
                            imageRes = R.drawable.img_character_boy,
                            name = stringResource(R.string.character_boy_name),
                            contentDescription = stringResource(R.string.cd_boy_avatar),
                            isSelected = childProfile.selectedAvatar == "boy",
                            onClick = { onSelectAvatar("boy") },
                            avatarSize = 36.dp,
                            modifier = Modifier.testTag("avatar_boy_chip"),
                        )
                        BuddyAvatarChip(
                            imageRes = R.drawable.img_character_girl,
                            name = stringResource(R.string.character_girl_name),
                            contentDescription = stringResource(R.string.cd_girl_avatar),
                            isSelected = childProfile.selectedAvatar == "girl",
                            onClick = { onSelectAvatar("girl") },
                            avatarSize = 36.dp,
                            modifier = Modifier.testTag("avatar_girl_chip"),
                        )
                    }

                    Surface(
                        onClick = onOpenProfile,
                        shape = RoundedCornerShape(50),
                        color = GoldContainer,
                        border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.6f)),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("home_profile_awards_button"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = GoldOnContainer, modifier = Modifier.size(18.dp))
                            Text("Lencana", style = MaterialTheme.typography.labelLarge, color = GoldOnContainer)
                        }
                    }
                }
            }

            item(key = "quick_progress") {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = SagePrimary, modifier = Modifier.size(18.dp))
                                Text(stringResource(R.string.home_quick_progress), style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
                            }
                            Text("$masteredCount / $totalLetters huruf lancar", style = MaterialTheme.typography.labelMedium, color = SageDark)
                        }
                        LinearProgressIndicator(
                            progress = { progressFraction },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(50)),
                            color = if (progressFraction >= 1f) GoldAccent else SagePrimary,
                            trackColor = SageContainer,
                            strokeCap = StrokeCap.Round,
                        )
                    }
                }
            }

            item(key = "modules_heading") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, start = 4.dp, end = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(stringResource(R.string.home_section_modules), style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onBackground)
                    Surface(shape = RoundedCornerShape(50), color = SageContainer) {
                        Text(
                            text = "Semua Aktif",
                            style = MaterialTheme.typography.labelMedium,
                            color = SageDark,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        )
                    }
                }
            }

            val rows = LearningModulesCatalog.all.chunked(columnCount)
            items(count = rows.size, key = { idx -> "module_row_$idx" }) { rowIndex ->
                val rowItems = rows[rowIndex]
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    rowItems.forEach { module ->
                        val completed = when (module.id) {
                            LearningModulesCatalog.ID_HIJAIYAH, LearningModulesCatalog.ID_RAPOR -> masteredCount
                            LearningModulesCatalog.ID_GAME -> gameScoresMap.values.count { it.timesPlayed > 0 }
                            else -> itemMasteryList.count { it.moduleId == module.id && it.isMastered }
                        }
                        LearningModuleCard(
                            module = module,
                            completedCount = completed,
                            onClick = { onOpenModule(module) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("menu_card_${module.id}"),
                        )
                    }
                    repeat(columnCount - rowItems.size) { Spacer(modifier = Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
private fun HeroWelcomeCard(
    childName: String,
    isWide: Boolean,
    onStartHijaiyah: () -> Unit,
) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, GoldAccent.copy(alpha = 0.45f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        if (isWide) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(Color(0xFFFAF6EE), Color(0xFFEAF2EA)))),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f).padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(stringResource(R.string.greeting_salam), style = MaterialTheme.typography.headlineMedium, color = SageDark)
                    Text("Hai $childName, ${stringResource(R.string.greeting_subtitle)}.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    StartHijaiyahButton(onClick = onStartHijaiyah)
                }
                LocalArtworkImage(
                    resId = R.drawable.img_hero_kids_islami,
                    contentDescription = stringResource(R.string.cd_hero_banner),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.weight(1.05f).aspectRatio(16f / 9f),
                )
            }
        } else {
            Column(modifier = Modifier.fillMaxWidth()) {
                LocalArtworkImage(
                    resId = R.drawable.img_hero_kids_islami,
                    contentDescription = stringResource(R.string.cd_hero_banner),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f),
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.verticalGradient(listOf(Color.White, Color(0xFFF3F7F3))))
                        .padding(horizontal = 18.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(stringResource(R.string.greeting_salam), style = MaterialTheme.typography.headlineSmall, color = SageDark)
                    Text("Hai $childName, ${stringResource(R.string.greeting_subtitle)}.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    StartHijaiyahButton(onClick = onStartHijaiyah, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Composable
private fun StartHijaiyahButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(containerColor = SagePrimary, contentColor = Color.White),
        modifier = modifier.height(48.dp).testTag("hero_start_hijaiyah_button"),
    ) {
        Text(stringResource(R.string.home_featured_cta), style = MaterialTheme.typography.labelLarge)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
    }
}

@Composable
private fun LearningModuleCard(
    module: LearningModule,
    completedCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(dampingRatio = 0.65f, stiffness = 450f),
        label = "card_scale",
    )

    Card(
        onClick = onClick,
        interactionSource = interactionSource,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = module.tileBackground),
        border = BorderStroke(
            if (completedCount > 0 || module.isReportModule) 1.5.dp else 1.dp,
            if (completedCount >= module.totalItems) GoldAccent else module.iconTint.copy(alpha = 0.25f),
        ),
        modifier = modifier.scale(scale),
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                Surface(shape = RoundedCornerShape(16.dp), color = Color.White.copy(alpha = 0.94f), modifier = Modifier.size(46.dp)) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(module.icon, contentDescription = module.title, tint = module.iconTint, modifier = Modifier.size(26.dp))
                    }
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (completedCount > 0) GoldContainer else Color.White.copy(alpha = 0.72f),
                ) {
                    Text(
                        text = "$completedCount/${module.totalItems}",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (completedCount > 0) GoldOnContainer else module.iconTint,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(module.title, style = MaterialTheme.typography.titleMedium, color = Color(0xFF1F2C22), maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text(module.subtitle, style = MaterialTheme.typography.bodySmall, color = Color(0xFF4A5B4E), maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}
