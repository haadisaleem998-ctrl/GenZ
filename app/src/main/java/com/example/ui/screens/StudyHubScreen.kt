package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.models.FlashcardItem
import com.example.data.models.QuizQuestionItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyHubScreen(
    onNavigateBack: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0: Flashcards, 1: AI Quiz

    // Flashcards state
    var currentCardIndex by remember { mutableIntStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    var knownCount by remember { mutableIntStateOf(12) }
    var learningCount by remember { mutableIntStateOf(3) }

    val flashcards = remember {
        listOf(
            FlashcardItem("1", "What is Heisenberg's Uncertainty Principle?", "Δx * Δp ≥ ℏ / 2. You cannot simultaneously measure both position and momentum with arbitrary precision.", "Quantum Physics"),
            FlashcardItem("2", "Define Wave-Particle Duality.", "All physical matter and light exhibits properties of both classical waves and particles.", "Quantum Physics"),
            FlashcardItem("3", "What is De Broglie's Wavelength formula?", "λ = h / p, where h is Planck's constant and p is momentum.", "Quantum Physics")
        )
    }

    // AI Quiz state
    var selectedOptionIndex by remember { mutableIntStateOf(-1) }
    var isAnswerSubmitted by remember { mutableStateOf(false) }
    var xpEarned by remember { mutableIntStateOf(120) }

    val sampleQuiz = QuizQuestionItem(
        id = "q1",
        question = "What occurs to a photon's wave function upon measurement in the double-slit experiment?",
        options = listOf(
            "It splits into multiple wavelengths",
            "It collapses into a single definite eigenstate",
            "It amplifies continuously",
            "It vanishes without trace"
        ),
        correctAnswerIndex = 1,
        aiExplanation = "Correct! Wave function collapse occurs when observation forces the quantum system from a superposition of states into a single eigenstate."
    )

    val rotationAngle by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 400),
        label = "cardFlip"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Study Hub & AI Flashcards") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack, modifier = Modifier.testTag("study_hub_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("3D Flashcards") },
                    icon = { Icon(Icons.Default.Style, contentDescription = null) },
                    modifier = Modifier.testTag("flashcards_tab")
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("AI Quiz Engine") },
                    icon = { Icon(Icons.Default.Quiz, contentDescription = null) },
                    modifier = Modifier.testTag("quiz_tab")
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (selectedTab == 0) {
                // Flashcards Mode
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AssistChip(
                        onClick = {},
                        label = { Text("Mastered: $knownCount", color = Color(0xFF1B6D3A), fontWeight = FontWeight.Bold) },
                        leadingIcon = { Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF1B6D3A)) }
                    )
                    AssistChip(
                        onClick = {},
                        label = { Text("Reviewing: $learningCount", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold) },
                        leadingIcon = { Icon(Icons.Default.HourglassTop, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                val currentCard = flashcards[currentCardIndex % flashcards.size]

                // Flippable Card Container
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isFlipped) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp)
                        .graphicsLayer {
                            rotationY = rotationAngle
                            cameraDistance = 12f * density
                        }
                        .clickable { isFlipped = !isFlipped }
                        .testTag("flippable_card")
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (rotationAngle <= 90f) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "QUESTION", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f))
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = currentCard.question,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Spacer(modifier = Modifier.height(24.dp))
                                Text(text = "Tap to Flip", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
                            }
                        } else {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.graphicsLayer { rotationY = 180f }
                            ) {
                                Text(text = "ANSWER & AI BREAKDOWN", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f))
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = currentCard.answer,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            learningCount++
                            isFlipped = false
                            currentCardIndex++
                        },
                        modifier = Modifier.weight(1f).height(50.dp).testTag("still_learning_btn")
                    ) {
                        Text("Still Learning")
                    }

                    Button(
                        onClick = {
                            knownCount++
                            isFlipped = false
                            currentCardIndex++
                        },
                        modifier = Modifier.weight(1f).height(50.dp).testTag("i_know_this_btn")
                    ) {
                        Text("I Know This!")
                    }
                }
            } else {
                // AI Quiz Mode
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Question 1 of 5", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            SuggestionChip(
                                onClick = {},
                                label = { Text("+$xpEarned XP", fontWeight = FontWeight.Bold) }
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = sampleQuiz.question,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        sampleQuiz.options.forEachIndexed { index, option ->
                            val isSelected = selectedOptionIndex == index
                            val isCorrect = index == sampleQuiz.correctAnswerIndex

                            OutlinedCard(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = when {
                                        isAnswerSubmitted && isCorrect -> Color(0xFFE8F5E9)
                                        isAnswerSubmitted && isSelected -> Color(0xFFFFEBEE)
                                        isSelected -> MaterialTheme.colorScheme.primaryContainer
                                        else -> MaterialTheme.colorScheme.surface
                                    }
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clickable {
                                        selectedOptionIndex = index
                                        isAnswerSubmitted = true
                                    }
                            ) {
                                Text(
                                    text = option,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }

                        if (isAnswerSubmitted) {
                            Spacer(modifier = Modifier.height(16.dp))
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(modifier = Modifier.padding(12.dp)) {
                                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.onTertiaryContainer)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = sampleQuiz.aiExplanation,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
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
