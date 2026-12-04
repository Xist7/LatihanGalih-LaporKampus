package com.example.galih_laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.galih_laporkampus.model.Laporan

@Composable
fun FotoAtauKosong(url: String?) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF1EDE1)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            if (url == null) "Belum ada foto" else "Foto tersedia",
            color = Color.Gray
        )
    }
}

@Composable
fun FotoLaporan(laporan: Laporan) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        FotoAtauKosong(laporan.fotoUrl)
        LabelStatus(laporan.status)
    }
}