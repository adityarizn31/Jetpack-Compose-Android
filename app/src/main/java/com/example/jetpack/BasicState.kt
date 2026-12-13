package com.example.jetpack

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun basicState() {

    var count by remember() {
        mutableStateOf(0)
    }

    Button(
        onClick = {
            count++
        }
    ) {
        Text(
            "Jumlah : $count"
        )
    }

}

@Composable
fun Introduce() {
    val name = remember { mutableStateOf("Aditya") }

    Column(
        modifier = Modifier
    ) {
        Text(
            "Name: ${name.value}"
        )

        Button(
            onClick = {
                name.value = "Nugraha"
            }
        ) {
            Text("Ubah Nama")
        }
    }
}

@Composable
@Preview(showBackground = true)
fun myStatePrev() {
    basicState()
}