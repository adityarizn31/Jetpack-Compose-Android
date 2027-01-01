package com.example.jetpack.study_case.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AnalyticsBackground = Color(0xFFF8F9FA)
private val AnalyticsBlue = Color(0xFF1565C0)
private val AnalyticsGray = Color(0xFF78909C)
private val AnalyticsText = Color(0xFF263238)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsDashboardScreen(
    onBackClick: () -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(AnalyticsBackground),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // TOP BAR
        item {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "LEARNING TRACKER",
                            fontSize = 11.sp,
                            color = AnalyticsGray
                        )
                        Text(
                            text = "Analytics Dashboard",
                            fontWeight = FontWeight.Bold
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
        }

        // HEADER
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = "Your Learning Journey",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = AnalyticsText
                )

                Text(
                    text = "Track your progress and build better learning habits.",
                    fontSize = 13.sp,
                    color = AnalyticsGray
                )
            }
        }

        // OVERVIEW
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnalyticsSectionTitle(
                    title = "Learning Overview",
                    subtitle = "Your weekly summary"
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AnalyticsMetricCard(
                        title = "Study Time",
                        value = "8.5h",
                        icon = Icons.Default.AccessTime,
                        modifier = Modifier.weight(1f)
                    )

                    AnalyticsMetricCard(
                        title = "Sessions",
                        value = "12",
                        icon = Icons.Default.Book,
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AnalyticsMetricCard(
                        title = "Study Days",
                        value = "4/5",
                        icon = Icons.Default.CalendarMonth,
                        modifier = Modifier.weight(1f)
                    )

                    AnalyticsMetricCard(
                        title = "Completion",
                        value = "85%",
                        icon = Icons.Default.CheckCircle,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // WEEKLY CHART
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnalyticsSectionTitle(
                    title = "Weekly Study Activity",
                    subtitle = "Daily learning duration"
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Study Hours",
                            fontWeight = FontWeight.SemiBold,
                            color = AnalyticsText
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            WeeklyBar("Mon", 1f)
                            WeeklyBar("Tue", 1.5f)
                            WeeklyBar("Wed", 0.5f)
                            WeeklyBar("Thu", 2f)
                            WeeklyBar("Fri", 1.5f)
                            WeeklyBar("Sat", 1.5f)
                            WeeklyBar("Sun", 0.5f)
                        }

                        Text(
                            text = "Total: 8.5 hours this week",
                            color = AnalyticsGray,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        // CONSISTENCY
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnalyticsSectionTitle(
                    title = "Learning Consistency",
                    subtitle = "Your study habit"
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .background(
                                    Color(0xFFFFF3E0),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = null,
                                tint = Color(0xFFEF6C00),
                                modifier = Modifier.size(30.dp)
                            )
                        }

                        Column {
                            Text(
                                text = "4 Day Streak",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = AnalyticsText
                            )

                            Text(
                                text = "Keep building your learning habit!",
                                fontSize = 12.sp,
                                color = AnalyticsGray
                            )
                        }
                    }
                }
            }
        }

        // LEARNING PROGRESS
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnalyticsSectionTitle(
                    title = "Learning Progress",
                    subtitle = "Your development journey"
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        LearningProgressItem(
                            title = "Kotlin Fundamentals",
                            progress = 0.80f
                        )

                        LearningProgressItem(
                            title = "Jetpack Compose",
                            progress = 0.65f
                        )

                        LearningProgressItem(
                            title = "Navigation",
                            progress = 0.40f
                        )

                        LearningProgressItem(
                            title = "Room Database",
                            progress = 0.15f
                        )
                    }
                }
            }
        }

        // REFLECTION
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnalyticsSectionTitle(
                    title = "Learning Reflection",
                    subtitle = "Understand your progress"
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Weekly Review",
                            fontWeight = FontWeight.Bold,
                            color = AnalyticsText
                        )

                        Text(
                            text = "You completed 4 study days this week. Keep your sessions consistent and focus on understanding one Android topic at a time.",
                            fontSize = 13.sp,
                            color = AnalyticsGray,
                            lineHeight = 20.sp
                        )
                    }
                }
            }
        }
    }
}

// REUSABLE SECTION TITLE
@Composable
private fun AnalyticsSectionTitle(
    title: String,
    subtitle: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Text(
            text = title,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = AnalyticsText
        )

        Text(
            text = subtitle,
            fontSize = 12.sp,
            color = AnalyticsGray
        )
    }
}

// REUSABLE METRIC CARD
@Composable
private fun AnalyticsMetricCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = AnalyticsBlue
            )

            Text(
                text = value,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = AnalyticsText
            )

            Text(
                text = title,
                fontSize = 12.sp,
                color = AnalyticsGray
            )
        }
    }
}

// REUSABLE WEEKLY BAR
@Composable
private fun WeeklyBar(
    day: String,
    hours: Float
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = "${hours}h",
            fontSize = 10.sp,
            color = AnalyticsGray
        )

        Box(
            modifier = Modifier
                .width(20.dp)
                .height((hours / 2f * 85f).dp)
                .background(
                    AnalyticsBlue,
                    RoundedCornerShape(
                        topStart = 5.dp,
                        topEnd = 5.dp
                    )
                )
        )

        Text(
            text = day,
            fontSize = 10.sp,
            color = AnalyticsGray
        )
    }
}

// REUSABLE LEARNING PROGRESS
@Composable
private fun LearningProgressItem(
    title: String,
    progress: Float
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "${(progress * 100).toInt()}%",
                fontSize = 12.sp,
                color = AnalyticsBlue,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .background(
                    Color(0xFFE3EAF2),
                    RoundedCornerShape(50.dp)
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .fillMaxHeight()
                    .background(
                        AnalyticsBlue,
                        RoundedCornerShape(50.dp)
                    )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AnalyticsDashboardScreenPreview() {
    MaterialTheme {
        AnalyticsDashboardScreen()
    }
}