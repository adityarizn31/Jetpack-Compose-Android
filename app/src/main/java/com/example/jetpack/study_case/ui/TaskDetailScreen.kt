package com.example.jetpack.study_case.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val PrimaryBlue = Color(0xFF1565C0)
private val LightBlue = Color(0xFFEAF3FF)
private val TextDark = Color(0xFF263238)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailScreen(
    title: String,
    description: String,
    category: String,
    priority: String,
    isCompleted: Boolean,
    createdDate: String = "-",
    dueDate: String = "-",
    onBackClick: () -> Unit,
    onStatusChange: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "APPLICATION",
                            fontSize = 11.sp,
                            color = TextGray
                        )
                        Text(
                            text = "Task Detail",
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF5F7FA)
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Task Header
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(LightBlue, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Assignment,
                                contentDescription = null,
                                tint = PrimaryBlue
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "TASK INFORMATION",
                                fontSize = 11.sp,
                                color = TextGray,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Task Overview",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = TextDark
                            )
                        }
                    }

                    HorizontalDivider(color = Color(0xFFEEEEEE))

                    Text(
                        text = title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )

                    StatusBadge(isCompleted = isCompleted)
                }
            }

            // Description
            DetailSection(title = "Description") {
                Text(
                    text = description.ifBlank {
                        "No description available."
                    },
                    color = TextGray,
                    fontSize = 14.sp,
                    lineHeight = 22.sp
                )
            }

            // Task Information
            DetailSection(title = "Task Information") {

                DetailInfoRow(
                    icon = Icons.Default.Category,
                    label = "Category",
                    value = category
                )

                HorizontalDivider(color = Color(0xFFF0F0F0))

                DetailInfoRow(
                    icon = Icons.Default.Flag,
                    label = "Priority",
                    value = priority
                )

                HorizontalDivider(color = Color(0xFFF0F0F0))

                DetailInfoRow(
                    icon = Icons.Default.CalendarMonth,
                    label = "Created Date",
                    value = createdDate
                )

                HorizontalDivider(color = Color(0xFFF0F0F0))

                DetailInfoRow(
                    icon = Icons.Default.CalendarMonth,
                    label = "Due Date",
                    value = dueDate
                )
            }

            // Status Action
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = LightBlue
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = PrimaryBlue
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "Task Management",
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                    }

                    Text(
                        text = if (isCompleted) {
                            "This task has been completed."
                        } else {
                            "This task is still in progress."
                        },
                        color = TextGray,
                        fontSize = 13.sp
                    )

                    Button(
                        onClick = onStatusChange,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PrimaryBlue
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.TaskAlt,
                            contentDescription = null
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = if (isCompleted) {
                                "Mark as In Progress"
                            } else {
                                "Mark as Completed"
                            }
                        )
                    }
                }
            }
        }
    }
}

private val TextGray = Color(0xFF78909C)

@Composable
private fun StatusBadge(isCompleted: Boolean) {
    val backgroundColor = if (isCompleted) {
        Color(0xFFE8F5E9)
    } else {
        Color(0xFFFFF3E0)
    }

    val textColor = if (isCompleted) {
        Color(0xFF2E7D32)
    } else {
        Color(0xFFEF6C00)
    }

    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(50.dp)
    ) {
        Text(
            text = if (isCompleted) "COMPLETED" else "IN PROGRESS",
            modifier = Modifier.padding(
                horizontal = 12.dp,
                vertical = 6.dp
            ),
            color = textColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun DetailSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            content()
        }
    }
}

@Composable
private fun DetailInfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = PrimaryBlue,
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = label,
            color = TextGray,
            fontSize = 13.sp,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = value,
            color = TextDark,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TaskDetailScreenPreview() {

    MaterialTheme {
        TaskDetailScreen(
            title = "Implement Task Detail UI",
            description = "Design and build the task detail screen using Jetpack Compose components.",
            category = "Development",
            priority = "High",
            isCompleted = false,
            createdDate = "24 Dec 2026",
            dueDate = "28 Dec 2026",
            onBackClick = {},
            onStatusChange = {}
        )
    }
}