package com.example.data.models

data class TaskItem(
    val id: String,
    val title: String,
    val subject: String,
    val dueDate: String,
    val isCompleted: Boolean = false,
    val xpReward: Int = 50
)

data class BookItem(
    val id: String,
    val title: String,
    val author: String,
    val category: String,
    val coverUrl: String,
    val progressPercentage: Int,
    val isDownloaded: Boolean = false,
    val description: String = ""
)

data class StudentQueryItem(
    val id: String,
    val studentName: String,
    val subject: String,
    val question: String,
    val timestamp: String,
    val isAnswered: Boolean = false
)

data class ChildProgress(
    val id: String,
    val name: String,
    val avatarUrl: String,
    val grade: String,
    val weeklyXp: Int,
    val attendancePercentage: Int,
    val masteredSkillsCount: Int,
    val topSubject: String
)

data class FlashcardItem(
    val id: String,
    val question: String,
    val answer: String,
    val concept: String,
    val isKnown: Boolean? = null
)

data class QuizQuestionItem(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val aiExplanation: String
)

data class ChatMessageItem(
    val id: String,
    val sender: String, // "user" or "ai"
    val message: String,
    val timestamp: String = "Just now",
    val isThinking: Boolean = false
)
