package com.example.jetpack

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun myBasicRowStart() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start
    ) {
        Box(
            Modifier.size(50.dp).background(Color.Red)
        )
        Box(
            Modifier.size(50.dp).background(Color.Yellow)
        )
    }
}

@Composable
fun myBasicRowCenter() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            Modifier.size(50.dp).background(Color.Blue)
        )
        Box(
            Modifier.size(50.dp).background(Color.Green),
        )
        Text(
            text = "Aditya Rizkiawan N",
            modifier = Modifier.size(100.dp).padding(10.dp)
        )
    }
}

@Composable
fun myBasicRowEnd() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Box(
            Modifier.size(50.dp).background(Color.Gray)
        )
        Box(
            Modifier.size(50.dp).background(Color.Green)
        )
    }
}

@Composable
fun myBasicRowSpaceBetween() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            Modifier.size(50.dp).background(Color.Black)
        )
        Box(
            Modifier.size(50.dp).background(Color.LightGray)
        )
    }
}

@Composable
fun myBasicRowSpaceAround() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        Box(
            Modifier.size(50.dp).background(Color.Yellow)
        )
        Box(
            Modifier.size(50.dp).background(Color.Cyan)
        )
    }
}

@Composable
fun myBasicRowSpaceEvenly() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Box(
            Modifier.size(50.dp).background(Color.Yellow)
        )
        Box(
            Modifier.size(50.dp).background(Color.Cyan)
        )
    }
}

@Composable
@Preview (showBackground = true)
fun myPreviewRow() {
    Column {
        myBasicRowStart()
        myBasicRowCenter()
        myBasicRowEnd()
        myBasicRowSpaceBetween()
        myBasicRowSpaceAround()
        myBasicRowSpaceEvenly()
    }
}