package com.example.jetpack.study_case.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jetpack.state_management.UiState
import com.example.jetpack.study_case.model.TaskItem
import com.example.jetpack.study_case.model.TaskPriority
import com.example.jetpack.study_case.viewmodel.TaskViewModel

private val PrimaryBlue = Color(0xFF1565C0)
private val ScreenBackground = Color(0xFFF5F7FA)
private val TextPrimary = Color(0xFF263238)
private val TextSecondary = Color(0xFF78909C)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskHomeScreen(
    viewModel: TaskViewModel = viewModel(),
    onBackClick: () -> Unit = {}
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = ScreenBackground,

        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "TASK MANAGEMENT",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )

                        Text(
                            text = "IT Support Tasks",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }
                },

                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true },
                containerColor = PrimaryBlue,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Create Tasks"
                )
            }
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            // WELCOME SECTION
            WelcomeSection()

            Spacer(modifier = Modifier.height(20.dp))

            // SEARCH SECTION
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    viewModel.onSearchQueryChanged(it)
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Search...")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = TextSecondary
                    )
                },
                shape = RoundedCornerShape(14.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // CATEGORY FILTER
            Text(
                text = "Category Filter",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(viewModel.categories) { category ->

                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            viewModel.onCategorySelected(category)
                        },
                        label = {
                            Text(category)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // TASK LIST HEADER
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Daftar Tugas",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFE3F2FD)
                ) {
                    Text(
                        text = "IT Support",
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 5.dp
                        ),
                        color = PrimaryBlue,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // MAIN CONTENT
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {

                when (val state = uiState) {

                    // LOADING STATE
                    is UiState.Loading -> {

                        LoadingContent()
                    }

                    // EMPTY STATE
                    is UiState.Empty -> {

                        EmptyContent()
                    }

                    // SUCCESS STATE
                    is UiState.Success -> {

                        if (state.data.isEmpty()) {

                            EmptyContent()

                        } else {

                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {

                                items(
                                    items = state.data,
                                    key = { it.id }
                                ) { task ->

                                    TaskCardItem(
                                        task = task,
                                        onToggleComplete = {
                                            viewModel.toggleTaskCompletion(
                                                task.id
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // ERROR STATE
                    is UiState.Error -> {

                        ErrorContent(
                            message = state.message
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // ADD TASK DIALOG
        if (showDialog) {

            AddTaskDialog(
                onDismiss = {
                    showDialog = false
                },

                onTaskAdded = { title, desc, cat, prio ->

                    viewModel.addTask(
                        title,
                        desc,
                        cat,
                        prio
                    )

                    showDialog = false
                }
            )
        }
    }
}

// WELCOME SECTION
@Composable
fun WelcomeSection() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = PrimaryBlue
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "Welcome Back!",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "Manage your IT tasks and keep everything under control.",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }

            Icon(
                imageVector = Icons.Default.List,
                contentDescription = "Task Management",
                modifier = Modifier.size(42.dp),
                tint = Color.White.copy(alpha = 0.9f)
            )
        }
    }
}

// TASK CARD
@Composable
fun TaskCardItem(
    task: TaskItem,
    onToggleComplete: () -> Unit
) {

    val priorityColor = when (task.priority) {
        TaskPriority.HIGH -> Color(0xFFD32F2F)
        TaskPriority.MEDIUM -> Color(0xFFF57C00)
        TaskPriority.LOW -> Color(0xFF388E3C)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(16.dp),

        colors = CardDefaults.cardColors(
            containerColor = if (task.isCompleted) {
                Color(0xFFF0F7F1)
            } else {
                Color.White
            }
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = {
                    onToggleComplete()
                }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {

                Text(
                    text = task.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    textDecoration = if (task.isCompleted) {
                        TextDecoration.LineThrough
                    } else {
                        TextDecoration.None
                    }
                )

                Text(
                    text = task.description,
                    fontSize = 12.sp,
                    color = TextSecondary
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Surface(
                        color = Color(0xFFE3F2FD),
                        shape = RoundedCornerShape(6.dp)
                    ) {

                        Text(
                            text = task.category,
                            modifier = Modifier.padding(
                                horizontal = 8.dp,
                                vertical = 4.dp
                            ),
                            fontSize = 10.sp,
                            color = PrimaryBlue,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Surface(
                        color = priorityColor.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(6.dp)
                    ) {

                        Text(
                            text = task.priority.name,
                            modifier = Modifier.padding(
                                horizontal = 8.dp,
                                vertical = 4.dp
                            ),
                            fontSize = 10.sp,
                            color = priorityColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (task.isCompleted) {

                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Completed",
                    tint = Color(0xFF2E7D32)
                )
            }
        }
    }
}

// LOADING CONTENT
@Composable
fun LoadingContent() {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            CircularProgressIndicator(
                color = PrimaryBlue
            )

            Text(
                text = "Memuat data tugas...",
                color = TextSecondary,
                fontSize = 13.sp
            )
        }
    }
}

// EMPTY CONTENT
@Composable
fun EmptyContent() {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Icon(
                imageVector = Icons.Default.List,
                contentDescription = "Empty Task",
                modifier = Modifier.size(48.dp),
                tint = Color.LightGray
            )

            Text(
                text = "Belum ada tugas",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = TextPrimary
            )

            Text(
                text = "Tugas yang tersedia akan muncul di sini.",
                fontSize = 12.sp,
                color = TextSecondary
            )
        }
    }
}

// ERROR CONTENT
@Composable
fun ErrorContent(
    message: String
) {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = "Error",
                tint = Color(0xFFD32F2F),
                modifier = Modifier.size(40.dp)
            )

            Text(
                text = "Terjadi Kesalahan",
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Text(
                text = message,
                color = Color(0xFFD32F2F),
                fontSize = 12.sp
            )
        }
    }
}

// ADD TASK DIALOG
@Composable
fun AddTaskDialog(
    onDismiss: () -> Unit,
    onTaskAdded: (String, String, String, TaskPriority) -> Unit
) {

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Server") }

    AlertDialog(
        onDismissRequest = onDismiss,

        shape = RoundedCornerShape(20.dp),

        title = {
            Text(
                text = "Tambah Tugas Baru",
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp
            )
        },

        text = {

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                    },
                    label = {
                        Text("Judul Tugas")
                    },
                    placeholder = {
                        Text("Contoh: Monitoring Server")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = {
                        description = it
                    },
                    label = {
                        Text("Deskripsi")
                    },
                    placeholder = {
                        Text("Masukkan detail tugas...")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    maxLines = 4
                )
            }
        },

        confirmButton = {

            Button(
                onClick = {

                    if (title.isNotBlank()) {

                        onTaskAdded(
                            title.trim(),
                            description.trim(),
                            category,
                            TaskPriority.MEDIUM
                        )
                    }
                },
                enabled = title.isNotBlank()
            ) {

                Text("Simpan Tugas")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {

                Text("Batal")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun TaskHomeScreenPreview() {
    MaterialTheme {
        TaskHomeScreen()
    }
}