package com.example.jetpack.study_case.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val SettingsBlue = Color(0xFF1565C0)
private val SettingsBackground = Color(0xFFF5F7FA)
private val SettingsText = Color(0xFF263238)
private val SettingsSecondary = Color(0xFF78909C)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreenCase(
    onBackClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {

    var darkMode by remember { mutableStateOf(false) }
    var notifications by remember { mutableStateOf(true) }
    var soundEnabled by remember { mutableStateOf(true) }

    Scaffold(
        containerColor = SettingsBackground,

        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "APPLICATION",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = SettingsBlue
                        )

                        Text(
                            text = "Settings",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = SettingsText
                        )
                    }
                },

                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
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

            // SETTINGS HEADER
            item {
                SettingsHeader()
            }

            // PREFERENCES
            item {
                SettingsSectionTitle(
                    title = "Preferences",
                    subtitle = "Atur tampilan dan pengalaman aplikasi"
                )
            }

            item {
                SettingsCard {

                    SettingsSwitchRow(
                        icon = Icons.Default.DarkMode,
                        title = "Dark Mode",
                        subtitle = "Gunakan tampilan gelap",
                        checked = darkMode,
                        onCheckedChange = {
                            darkMode = it
                        }
                    )

                    SettingsDivider()

                    SettingsSwitchRow(
                        icon = Icons.Default.Palette,
                        title = "Appearance",
                        subtitle = "Pengaturan tema tampilan",
                        checked = !darkMode,
                        onCheckedChange = {
                            darkMode = !it
                        }
                    )
                }
            }

            // NOTIFICATION
            item {
                SettingsSectionTitle(
                    title = "Notifications",
                    subtitle = "Kelola pemberitahuan aplikasi"
                )
            }

            item {
                SettingsCard {

                    SettingsSwitchRow(
                        icon = Icons.Default.Notifications,
                        title = "Push Notifications",
                        subtitle = "Terima pemberitahuan aplikasi",
                        checked = notifications,
                        onCheckedChange = {
                            notifications = it
                        }
                    )

                    SettingsDivider()

                    SettingsSwitchRow(
                        icon = Icons.Default.Security,
                        title = "Notification Sound",
                        subtitle = "Aktifkan suara notifikasi",
                        checked = soundEnabled,
                        onCheckedChange = {
                            soundEnabled = it
                        }
                    )
                }
            }

            // APPLICATION INFORMATION
            item {
                SettingsSectionTitle(
                    title = "Application Information",
                    subtitle = "Informasi aplikasi dan sistem"
                )
            }

            item {
                SettingsCard {

                    SettingsInfoRow(
                        icon = Icons.Default.Info,
                        title = "Application Name",
                        value = "IT APPS TASKER"
                    )

                    SettingsDivider()

                    SettingsInfoRow(
                        icon = Icons.Default.Security,
                        title = "Application Version",
                        value = "1.0.0"
                    )
                }
            }

            // LOGOUT
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onLogoutClick()
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFF0F0)
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),

                        verticalAlignment = Alignment.CenterVertically,

                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = "Logout",
                            tint = Color(0xFFD32F2F)
                        )

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = "Logout",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = Color(0xFFD32F2F)
                            )

                            Text(
                                text = "Keluar dari akun aplikasi",
                                fontSize = 11.sp,
                                color = SettingsSecondary
                            )
                        }
                    }
                }
            }

            // FOOTER
            item {
                SettingsFooter()
            }
        }
    }
}

// SETTINGS HEADER
@Composable
fun SettingsHeader() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = SettingsBlue
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            verticalAlignment = Alignment.CenterVertically,

            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(54.dp)
                    .background(
                        color = Color.White.copy(alpha = 0.2f),
                        shape = CircleShape
                    ),

                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Security,
                    contentDescription = "Settings",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {

                Text(
                    text = "Application Settings",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "Customize your application experience.",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }
    }
}

// SECTION TITLE
@Composable
fun SettingsSectionTitle(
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
            color = SettingsText
        )

        Text(
            text = subtitle,
            fontSize = 12.sp,
            color = SettingsSecondary
        )
    }
}

// SETTINGS CARD
@Composable
fun SettingsCard(
    content: @Composable () -> Unit
) {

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
            modifier = Modifier.padding(12.dp)
        ) {

            content()
        }
    }
}

// SWITCH ROW
@Composable
fun SettingsSwitchRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onCheckedChange(!checked)
            }
            .padding(vertical = 10.dp),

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
                tint = SettingsBlue,
                modifier = Modifier
                    .padding(10.dp)
                    .size(21.dp)
            )
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = SettingsText
            )

            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = SettingsSecondary
            )
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

// SETTINGS DIVIDER
@Composable
fun SettingsDivider() {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(Color(0xFFEEEEEE))
    )
}

// INFORMATION ROW
@Composable
fun SettingsInfoRow(
    icon: ImageVector,
    title: String,
    value: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),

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
                tint = SettingsBlue,
                modifier = Modifier
                    .padding(10.dp)
                    .size(21.dp)
            )
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            Text(
                text = title,
                fontSize = 12.sp,
                color = SettingsSecondary
            )

            Text(
                text = value,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = SettingsText
            )
        }
    }
}

// SETTINGS FOOTER
@Composable
fun SettingsFooter() {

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
            color = SettingsBlue
        )

        Text(
            text = "Version 1.0.0",
            fontSize = 11.sp,
            color = SettingsSecondary
        )

        Text(
            text = "© 2026 IT Application Support",
            fontSize = 10.sp,
            color = SettingsSecondary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenCasePreview() {

    MaterialTheme {
        SettingsScreenCase()
    }
}