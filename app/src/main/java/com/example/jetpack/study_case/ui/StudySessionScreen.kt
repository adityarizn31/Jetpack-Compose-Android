package com.example.jetpack.study_case.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jetpack.study_case.viewmodel.StudySessionViewModel

private val PrimaryBlue = Color(0xFF1565C0)
private val BluePrimary = Color(0xFF1565C0)
private val BackgroundColor = Color(0xFFF5F7FA)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudySessionsScreen(
    viewModel: StudySessionViewModel = viewModel(),
    onBackClick: () -> Unit = {}
) {
    var selectedMode by remember { mutableStateOf("Timer") }
    var selectedTopic by remember { mutableStateOf("Jetpack Compose") }

    var startTime by remember { mutableStateOf("19:30") }
    var endTime by remember { mutableStateOf("22:30") }
    var studyNotes by remember { mutableStateOf("") }

    // Timer State from ViewModel
    val elapsedSeconds by viewModel.elapsedSeconds.collectAsStateWithLifecycle()
    val isRunning by viewModel.isRunning.collectAsStateWithLifecycle()
    val isFinished by viewModel.isFinished.collectAsStateWithLifecycle()

    var errorMessage by remember { mutableStateOf("") }
    var successMessage by remember { mutableStateOf("") }

    val formattedTime by remember {
        derivedStateOf {
            val hours = elapsedSeconds / 3600
            val minutes = (elapsedSeconds % 3600) / 60
            val seconds = elapsedSeconds % 60

            String.format(
                "%02d:%02d:%02d",
                hours,
                minutes,
                seconds
            )
        }
    }

    fun validateMode(): Boolean {
        if (startTime.isBlank() || endTime.isBlank()) {
            return false
        }
        if (endTime <= startTime) {
            return false
        }
        return true
    }

    Scaffold(
        containerColor = BackgroundColor,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "Learning Tracker",
                            fontSize = 11.sp,
                            color = Color.Gray
                        )
                        Text(
                            "Study Session",
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text(
                "Make time for your growth",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF263238)
            )

            Text(
                "Choose how you want to record your learning session.",
                fontSize = 13.sp,
                color = Color.Gray
            )

            // Mode Selector
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                listOf("Timer", "Manual").forEach { mode ->
                    FilterChip(
                        selected = selectedMode == mode,
                        onClick = { selectedMode = mode },
                        label = { Text(mode) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Study Topic Input
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(16.dp),
                border = CardDefaults.outlinedCardBorder()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        "Learning Topic",
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = selectedTopic,
                        onValueChange = { selectedTopic = it },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = {
                            Icon(
                                Icons.Default.MenuBook,
                                contentDescription = null
                            )
                        },
                        label = {
                            Text("What are you learning?")
                        },
                        singleLine = true
                    )
                }
            }

            // Mode 1: Timer Mode
            if (selectedMode == "Timer") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = if (isFinished) {
                                "Session Completed 🎉"
                            } else if (isRunning) {
                                "Focus in Progress ⏱️"
                            } else if (elapsedSeconds > 0) {
                                "Session Paused ⏸️"
                            } else {
                                "Ready to Start 🚀"
                            },
                            color = PrimaryBlue,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )

                        Text(
                            text = formattedTime,
                            fontSize = 44.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryBlue
                        )

                        Text(
                            text = "Elapsed Study Time",
                            color = Color.Gray,
                            fontSize = 13.sp
                        )

                        HorizontalDivider()

                        // ============================================================
                        // KONTROL TIMER (START, PAUSE, RESUME, STOP / FINISH)
                        // ============================================================

                        // 🟢 1. TOMBOL START (Kondisi Awal / Belum Mulai)
                        if (!isRunning && elapsedSeconds == 0 && !isFinished) {
                            Button(
                                onClick = { viewModel.startTimer() }, // <- START TIMER
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Default.PlayArrow, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Start Learning")
                            }
                        } 
                        // 🟡 2. TOMBOL PAUSE & STOP (Kondisi Timer Sedang Berjalan)
                        else if (isRunning) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                // TOMBOL PAUSE
                                OutlinedButton(
                                    onClick = { viewModel.pauseTimer() }, // <- PAUSE TIMER
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Default.Pause, contentDescription = null)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Pause")
                                }

                                // TOMBOL STOP / FINISH
                                Button(
                                    onClick = { viewModel.finishTimer() }, // <- STOP / FINISH TIMER
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFFD32F2F)
                                    )
                                ) {
                                    Icon(Icons.Default.Stop, contentDescription = null)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Finish")
                                }
                            }
                        } 
                        // 🟠 3. TOMBOL RESUME & STOP (Kondisi Timer Sedang Di-pause)
                        else if (elapsedSeconds > 0 && !isFinished) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                // TOMBOL RESUME (LANJUTKAN)
                                Button(
                                    onClick = { viewModel.resumeTimer() }, // <- RESUME TIMER
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Default.PlayArrow, contentDescription = null)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Resume")
                                }

                                // TOMBOL STOP / FINISH
                                Button(
                                    onClick = { viewModel.finishTimer() }, // <- STOP / FINISH TIMER
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFFD32F2F)
                                    )
                                ) {
                                    Icon(Icons.Default.Stop, contentDescription = null)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Finish")
                                }
                            }
                        } 
                        // 🔵 4. TOMBOL RESET / START NEW SESSION (Kondisi Timer Selesai)
                        else {
                            Button(
                                onClick = { viewModel.resetTimer() }, // <- RESET TIMER
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Start New Session")
                            }
                        }
                    }
                }
            } else {
                // Mode 2: Manual Mode
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            "Session Time & Summary",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        OutlinedTextField(
                            value = startTime,
                            onValueChange = { startTime = it },
                            label = { Text("Start Time") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = endTime,
                            onValueChange = { endTime = it },
                            label = { Text("End Time") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = studyNotes,
                            onValueChange = { studyNotes = it },
                            label = { Text("What did you learn?") },
                            placeholder = {
                                Text("Write your learning summary...")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 3
                        )

                        Button(
                            onClick = {
                                if (validateMode()) {
                                    errorMessage = ""
                                    successMessage = "Study Session saved successfully!"
                                } else {
                                    successMessage = ""
                                    errorMessage = "Please enter valid Start Time and End Time!"
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BluePrimary
                            )
                        ) {
                            Text("Save Session")
                        }

                        if (errorMessage.isNotEmpty()) {
                            Text(
                                text = errorMessage,
                                color = Color.Red,
                                fontSize = 13.sp
                            )
                        }

                        if (successMessage.isNotEmpty()) {
                            Text(
                                text = successMessage,
                                color = Color(0xFF2E7D32),
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewStudySession() {
    MaterialTheme {
        StudySessionsScreen()
    }
}