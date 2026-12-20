package com.example.jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.jetpack.navigation_compose.AppNavigation
import com.example.jetpack.study_case.ui.TaskHomeScreen
import com.example.jetpack.viewmodel_concept.CounterScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            // ============================================================
            // PILIH MATERI / STUDY CASE YANG INGIN DI-RUN DI HP/EMULATOR:
            // ============================================================

            // 1. Study Case Lengkap (IT Support Task Manager):
            TaskHomeScreen()

            // 2. Latihan Navigation Compose (Login -> Home -> Profile -> Settings):
            // AppNavigation()

            // 3. Latihan ViewModel & StateFlow (Counter App):
            // CounterScreen()
        }
    }
}