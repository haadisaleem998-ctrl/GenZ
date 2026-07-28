package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.models.ChatMessageItem
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiTutorChatScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDeepDive: () -> Unit
) {
    var inputText by remember { mutableStateOf("") }
    var isRecordingVoice by remember { mutableStateOf(false) }

    val messages = remember {
        mutableStateListOf(
            ChatMessageItem("1", "ai", "Hello Alex! I'm your AI Quantum Tutor. How can I help you understand Wave-Particle Duality today?"),
            ChatMessageItem("2", "user", "Can you explain quantum superposition using a coin analogy?"),
            ChatMessageItem("3", "ai", "Imagine a spinning coin. While it's spinning in the air, it isn't strictly 'Heads' or 'Tails'—it exists in a combination (superposition) of both states. Only when it lands (is observed) does it collapse into a definite outcome!")
        )
    }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val promptSuggestions = listOf(
        "Show me an analogy",
        "What is quantum entanglement?",
        "Explain Schrödinger's Cat",
        "Create a 5-question quiz"
    )

    fun sendMessage(text: String) {
        if (text.isBlank()) return
        messages.add(ChatMessageItem(id = System.currentTimeMillis().toString(), sender = "user", message = text))
        inputText = ""

        scope.launch {
            listState.animateScrollToItem(messages.size - 1)
        }

        // Simulate AI response
        scope.launch {
            messages.add(ChatMessageItem(id = "thinking", sender = "ai", message = "Analyzing quantum equations...", isThinking = true))
            kotlinx.coroutines.delay(1200)
            messages.removeIf { it.isThinking }
            messages.add(
                ChatMessageItem(
                    id = (System.currentTimeMillis() + 1).toString(),
                    sender = "ai",
                    message = "Great question! That connects directly to the De Broglie wavelength equations (λ = h / p). Would you like to explore an interactive simulation?"
                )
            )
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = CircleShape,
                            color = Color(0xFFFFD700).copy(alpha = 0.2f),
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(20.dp))
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text("GENZ AI Tutor", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text("Context: Quantum Physics Chapter 4", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack, modifier = Modifier.testTag("ai_chat_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToDeepDive) {
                        Icon(Icons.Default.Science, contentDescription = "Interactive Simulation")
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 6.dp,
                shadowElevation = 8.dp
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    // Suggested Prompt Chips
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) {
                        items(promptSuggestions) { prompt ->
                            SuggestionChip(
                                onClick = { sendMessage(prompt) },
                                label = { Text(prompt, fontSize = 12.sp) }
                            )
                        }
                    }

                    // Input Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.AttachFile, contentDescription = "Attach File")
                        }

                        IconButton(
                            onClick = { isRecordingVoice = !isRecordingVoice },
                            modifier = Modifier.testTag("voice_mic_button")
                        ) {
                            Icon(
                                imageVector = if (isRecordingVoice) Icons.Default.GraphicEq else Icons.Default.Mic,
                                contentDescription = "Voice Input",
                                tint = if (isRecordingVoice) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                            )
                        }

                        OutlinedTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            placeholder = { Text("Ask your AI tutor anything...") },
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("chat_input_field"),
                            shape = MaterialTheme.shapes.large
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        FloatingActionButton(
                            onClick = { sendMessage(inputText) },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("send_message_button"),
                            containerColor = MaterialTheme.colorScheme.primary
                        ) {
                            Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = MaterialTheme.colorScheme.onPrimary)
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }

            items(messages) { msg ->
                val isAi = msg.sender == "ai"
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (isAi) Arrangement.Start else Arrangement.End
                ) {
                    if (isAi) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(32.dp).padding(top = 4.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            }
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }

                    Surface(
                        shape = RoundedCornerShape(
                            topStart = 18.dp,
                            topEnd = 18.dp,
                            bottomStart = if (isAi) 4.dp else 18.dp,
                            bottomEnd = if (isAi) 18.dp else 4.dp
                        ),
                        color = if (isAi) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.widthIn(max = 280.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            if (msg.isThinking) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(text = msg.message, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                                }
                            } else {
                                Text(
                                    text = msg.message,
                                    fontSize = 14.sp,
                                    color = if (isAi) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onPrimary,
                                    lineHeight = 20.sp
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
