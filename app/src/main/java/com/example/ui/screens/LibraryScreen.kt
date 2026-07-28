package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.models.BookItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    onNavigateBack: () -> Unit,
    onSelectBook: (BookItem) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val books = remember {
        listOf(
            BookItem("b1", "Quantum Mechanics II", "Dr. Vance", "Quantum Physics", "https://images.unsplash.com/photo-1532012197267-da84d127e765?w=300", 65, true, "Comprehensive guide to quantum wave functions."),
            BookItem("b2", "Principles of Macroeconomics", "Prof. Sterling", "Macroeconomics", "https://images.unsplash.com/photo-1589829085413-56de8ae18c73?w=300", 40, false, "Modern economic theory and market dynamics."),
            BookItem("b3", "Linear Algebra & AI", "Dr. Lin", "Mathematics", "https://images.unsplash.com/photo-1509228468518-180dd4864904?w=300", 90, true, "Vector spaces, matrices, and machine learning foundations."),
            BookItem("b4", "World Literature Analysis", "Prof. Sarah", "Literature", "https://images.unsplash.com/photo-1457369804613-52c61a468e7d?w=300", 20, false, "Critical breakdown of classic and modern literature.")
        )
    }

    val categories = listOf("All", "Quantum Physics", "Mathematics", "Macroeconomics", "Literature")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Interactive Learning Library", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack, modifier = Modifier.testTag("library_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search 10,000+ textbooks, papers & quizzes...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("library_search_input"),
                    shape = MaterialTheme.shapes.large
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat) },
                            modifier = Modifier.testTag("category_chip_$cat")
                        )
                    }
                }
            }

            item {
                Text(text = "Recommended for You (AI Picked)", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(books.filter { selectedCategory == "All" || it.category == selectedCategory }) { book ->
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier
                                .width(150.dp)
                                .clickable { onSelectBook(book) }
                                .testTag("book_card_${book.id}")
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                AsyncImage(
                                    model = book.coverUrl,
                                    contentDescription = book.title,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(160.dp)
                                        .clip(RoundedCornerShape(12.dp)),
                                    contentScale = ContentScale.Crop
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = book.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                                Text(text = book.author, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }

            item {
                Text(text = "Offline Downloads", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            items(books.filter { it.isDownloaded }) { book ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth().clickable { onSelectBook(book) }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AsyncImage(
                            model = book.coverUrl,
                            contentDescription = book.title,
                            modifier = Modifier.size(50.dp).clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = book.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text(text = "${book.category} • Downloaded", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Icon(Icons.Default.DownloadDone, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(32.dp)) }
        }
    }
}
