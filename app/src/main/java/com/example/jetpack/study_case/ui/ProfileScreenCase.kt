package com.example.jetpack.study_case.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Announcement
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Rule
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ProfileBlue = Color(0xFF1565C0)
private val ProfileBackground = Color(0xFFF5F7FA)
private val ProfileText = Color(0xFF263238)
private val ProfileSecondary = Color(0xFF78909C)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreenCase(
    onBackClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    Scaffold(
        containerColor = ProfileBackground,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Profile",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                  IconButton(onClick = onSettingsClick) {
                      Icon(
                          imageVector = Icons.AutoMirrored.Filled.Announcement,
                          contentDescription = null
                      )
                  }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = ProfileText
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                horizontal = 16.dp,
                vertical = 20.dp
            ),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // PROFILE HEADER
            item {
                ProfileHeader()
            }

            // PERSONAL INFORMATION
            item {
                ProfileSectionTitle(
                    title = "Personal Information",
                    subtitle = "Basic user profile details"
                )
            }

            item {
                ProfileInformationCard()
            }

            // PROFESSIONAL INFORMATION
            item {
                ProfileSectionTitle(
                    title = "Professional Information",
                    subtitle = "Work and specialization details"
                )
            }

            item {
                ProfessionalInformationCard()
            }

            // SKILLS SECTION
            item {
                ProfileSectionTitle(
                    title = "Skills & Expertise",
                    subtitle = "Areas of technical proficiency"
                )
            }

            item {
                SkillsSection()
            }

            // FOOTER
            item {
                ProfileFooter()
            }
        }
    }
}

// PROFILE HEADER
@Composable
fun ProfileHeader() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = ProfileBlue
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(
                        color = Color.White,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "AN",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfileBlue
                )
            }

            Text(
                text = "Aditya Rizkiawan Nugraha",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Text(
                text = "IT Support & Android Developer",
                fontSize = 13.sp,
                color = Color.White.copy(alpha = 0.85f),
                textAlign = TextAlign.Center
            )

            Surface(
                color = Color.White.copy(alpha = 0.2f),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(
                    text = "IT APPLICATION SUPPORT",
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 6.dp
                    ),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

// SECTION TITLE
@Composable
fun ProfileSectionTitle(
    title: String,
    subtitle: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = title,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = ProfileText
        )

        Text(
            text = subtitle,
            fontSize = 12.sp,
            color = ProfileSecondary
        )
    }
}

// PERSONAL INFORMATION CARD
@Composable
fun ProfileInformationCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ProfileInfoRow(
                icon = Icons.Default.Person,
                title = "Full Name",
                value = "Aditya Rizkiawan Nugraha"
            )

            ProfileInfoRow(
                icon = Icons.Default.Work,
                title = "Position",
                value = "IT Support & Android Developer"
            )
        }
    }
}

// PROFESSIONAL INFORMATION CARD
@Composable
fun ProfessionalInformationCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ProfileInfoRow(
                icon = Icons.Default.Work,
                title = "Department",
                value = "IT Application Support"
            )

            ProfileInfoRow(
                icon = Icons.Default.Code,
                title = "Specialization",
                value = "IT Support & Mobile Development"
            )
        }
    }
}

// PROFILE INFORMATION ROW
@Composable
fun ProfileInfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = Color(0xFFE3F2FD)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = ProfileBlue,
                modifier = Modifier
                    .padding(10.dp)
                    .size(20.dp)
            )
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                fontSize = 12.sp,
                color = ProfileSecondary
            )

            Text(
                text = value,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = ProfileText
            )
        }
    }
}

// SKILLS SECTION
@Composable
fun SkillsSection() {
    val skills = listOf(
        "IT Support",
        "Oracle Database",
        "SMMSQL Dev",
        "Android Development",
        "Jetpack Compose",
        "Networking",
        "Troubleshooting"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        LazyRow(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(skills.size) { index ->
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFE3F2FD)
                ) {
                    Text(
                        text = skills[index],
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 8.dp
                        ),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = ProfileBlue
                    )
                }
            }
        }
    }
}

// PROFILE FOOTER
@Composable
fun ProfileFooter() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = "IT APPS TASKER",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = ProfileBlue
        )

        Text(
            text = "Version 1.0.0",
            fontSize = 11.sp,
            color = ProfileSecondary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenCasePreview() {
    MaterialTheme {
        ProfileScreenCase()
    }
}