package com.example.jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.jetpack.study_case.nav.AppNavigationCase

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            // Menjalankan Navigasi Lengkap Study Case (Login -> Home Dashboard -> Task Manager)
            AppNavigationCase()
        }
    }
}