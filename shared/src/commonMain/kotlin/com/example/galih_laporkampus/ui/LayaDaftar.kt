package com.example.galih_laporkampus.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.galih_laporkampus.model.Laporan
import com.example.galih_laporkampus.model.StatusLaporan

@Composable
fun LayarDaftar(semua: List<Laporan>) {
    val laporanTampil = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${laporanTampil.size} laporan aktif", color = Color.Gray)
        laporanTampil.forEach { laporan ->
            KartuLaporan(
                ringkas = laporan,
                onKlik = { println("Laporan ${laporan.id} dipilih") }
            )
        }
    }
}