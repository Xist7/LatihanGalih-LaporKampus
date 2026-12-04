package com.example.galih_laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun UjiPadding() {
    Box(
        modifier = Modifier
            .padding(16.dp)
            .background(Color(0xFFB3D4FF))
            .padding(8.dp)
    ) {
        Text("Teks di dalam")
    }
}