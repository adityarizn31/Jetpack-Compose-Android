package com.example.jetpack.study_case.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudySessionsScreen(
    onBackClick: () -> Unit = {}
) {
    var selectedMode by remember {
        mutableStateOf("Timer")
    }

    var selectedTopic by remember {
        mutableStateOf("Jetpack Compose")
    }

    var startTime by remember {
        mutableStateOf("19:30")
    }

    var endTime by remember {
        mutableStateOf("22:30")
    }

    var studyNotes by remember {
        mutableStateOf("")
    }

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Column() {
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
                    IconButton(
                        onClick = onBackClick
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )

            )
        },

//        containerColor = SessionBackground

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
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
                        onClick = {
                            selectedMode = mode
                        },
                        label = {
                            Text(mode)
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Study Topic
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(16.dp)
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
                        onValueChange = {selectedTopic = it},
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = {
                            Icon(
                                Icons.Default.MenuBook,
                                contentDescription = null
                            )
                        },
                        label = {
                            Text("What are you learning ?")
                        },
                        singleLine = true
                    )
                }
            }

            if (selectedMode == "Timer") {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {

                        Text(
                            "Focus Time",
                            color = Color.Gray,
                            fontSize = 42.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "00:00:00",
                            fontSize = 42.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Blue
                        )

                        Text(
                            "Ready to start Learning ?",
                            color = Color.Gray,
                            fontSize = 13.sp
                        )

                        Button(
                            onClick = {},
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                "Start Learning"
                            )
                        }
                    }
                }
            } else {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "Session Timw",
                            fontWeight = FontWeight.Bold
                        )

                        OutlinedTextField(
                            value = startTime,
                            onValueChange = {startTime = it},
                            label = { Text("Start Time") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = endTime,
                            onValueChange = {endTime = it},
                            label = { Text("End Time") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = studyNotes,
                            onValueChange = {studyNotes = it},
                            label = { Text("What did you learn ?") },
                            placeholder = {
                                Text("Write your learning Summary ... ")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 3
                        )

                        Button(
                            onClick = {},
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Save Session")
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
    MaterialTheme{
        StudySessionsScreen {  }
    }
}