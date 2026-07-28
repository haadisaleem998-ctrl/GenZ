package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

enum class ReaderTheme(val bgColor: Color, val textColor: Color) {
    LIGHT(Color(0xFFFFFFFF), Color(0xFF1C1B1F)),
    SEPIA(Color(0xFFFBF0D9), Color(0xFF5F4B32)),
    DARK(Color(0xFF121212), Color(0xFFE0E0E0))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImmersiveReaderScreen(
    onNavigateBack: () -> Unit,
    onNavigateToAiTutor: () -> Unit
) {
    var fontSizeSp by remember { mutableIntStateOf(16) }
    var currentTheme by remember { mutableStateOf(ReaderTheme.LIGHT) }
    var showAiMentorPopover by remember { mutableStateOf(false) }
    var isTtsPlaying by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Quantum Physics Basics",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = currentTheme.textColor
                        )
                        Text(
                            text = "Chapter 4: Wave-Particle Duality",
                            fontSize = 12.sp,
                            color = currentTheme.textColor.copy(alpha = 0.7f)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.testTag("reader_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = currentTheme.textColor
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { showAiMentorPopover = !showAiMentorPopover }) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = "AI Mentor", tint = Color(0xFFFFD700))
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.BookmarkBorder, contentDescription = "Bookmark", tint = currentTheme.textColor)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = currentTheme.bgColor)
            )
        },
        bottomBar = {
            Surface(
                color = currentTheme.bgColor,
                tonalElevation = 8.dp,
                shadowElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    // Reading Progress Bar
                    LinearProgressIndicator(
                        progress = {
                            if (scrollState.maxValue > 0) scrollState.value.toFloat() / scrollState.maxValue.toFloat() else 0f
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Theme Switchers
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ReaderTheme.values().forEach { theme ->
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(theme.bgColor)
                                        .border(
                                            width = if (currentTheme == theme) 2.dp else 1.dp,
                                            color = if (currentTheme == theme) MaterialTheme.colorScheme.primary else Color.Gray,
                                            shape = CircleShape
                                        )
                                        .clickable { currentTheme = theme }
                                        .testTag("theme_btn_${theme.name.lowercase()}")
                                )
                            }
                        }

                        // Font Sizing
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { if (fontSizeSp > 12) fontSizeSp -= 2 }) {
                                Text("A-", fontWeight = FontWeight.Bold, color = currentTheme.textColor)
                            }
                            Text(text = "${fontSizeSp}sp", fontSize = 12.sp, color = currentTheme.textColor)
                            IconButton(onClick = { if (fontSizeSp < 24) fontSizeSp += 2 }) {
                                Text("A+", fontWeight = FontWeight.Bold, color = currentTheme.textColor)
                            }
                        }

                        // TTS Voice Button
                        IconButton(
                            onClick = { isTtsPlaying = !isTtsPlaying },
                            modifier = Modifier.testTag("tts_button")
                        ) {
                            Icon(
                                imageVector = if (isTtsPlaying) Icons.Default.VolumeUp else Icons.Default.VolumeMute,
                                contentDescription = "Read Aloud",
                                tint = if (isTtsPlaying) MaterialTheme.colorScheme.primary else currentTheme.textColor
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(currentTheme.bgColor)
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
                    .verticalScroll(scrollState)
            ) {
                Text(
                    text = "Section 4.2: The Double-Slit Phenomenon",
                    fontSize = (fontSizeSp + 6).sp,
                    fontWeight = FontWeight.Bold,
                    color = currentTheme.textColor
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Light exhibits both wave-like and particle-like properties depending on the measurement apparatus employed. When individual photons pass through two parallel slits, they generate an interference pattern characteristic of waves, even if released one at a time.",
                    fontSize = fontSizeSp.sp,
                    color = currentTheme.textColor,
                    lineHeight = (fontSizeSp * 1.5).sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Figure Illustration
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        AsyncImage(
                            model = "https://images.unsplash.com/photo-1635070041078-e363dbe005cb?w=600",
                            contentDescription = "Double Slit Experiment",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Figure 4.2: Interference fringes produced on the detector screen.",
                            fontSize = 12.sp,
                            fontStyle = FontStyle.Italic,
                            color = currentTheme.textColor.copy(alpha = 0.8f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Quote Callout
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "\"If quantum mechanics hasn't profoundly shocked you, you haven't understood it yet.\" — Niels Bohr",
                        fontSize = (fontSizeSp - 1).sp,
                        fontWeight = FontWeight.Medium,
                        fontStyle = FontStyle.Italic,
                        modifier = Modifier.padding(14.dp),
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "This duality is fundamental to quantum mechanics and led directly to Louis de Broglie's hypothesis that all matter possesses a characteristic wavelength λ = h / p.",
                    fontSize = fontSizeSp.sp,
                    color = currentTheme.textColor,
                    lineHeight = (fontSizeSp * 1.5).sp
                )

                Spacer(modifier = Modifier.height(80.dp))
            }

            // AI Mentor Popover Card
            if (showAiMentorPopover) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 16.dp, end = 16.dp)
                        .width(280.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color(0xFFFFD700))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("AI Reading Assistant", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        TextButton(
                            onClick = {
                                showAiMentorPopover = false
                                onNavigateToAiTutor()
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Help, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Explain Wave-Particle Duality", fontSize = 13.sp)
                            }
                        }
                        TextButton(
                            onClick = {
                                showAiMentorPopover = false
                                onNavigateToAiTutor()
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Summarize, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Summarize Section 4.2", fontSize = 13.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}
