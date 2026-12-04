package com.example.galih_laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(Modifier.fillMaxWidth().padding(16.dp)) {
        Text(
            lokasi,
            modifier = Modifier.weight(2f).background(Color(0xFFE6E2D6))
        )
        Text(
            waktu,
            modifier = Modifier.weight(1f).background(Color(0xFFDCEFD6))
        )
    }
}