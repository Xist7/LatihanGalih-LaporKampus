
package com.example.galih_laporkampus.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.galih_laporkampus.model.Laporan
import com.example.galih_laporkampus.model.StatusLaporan

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    bukaDetail: (Int) -> Unit = {},
    bukaForm: () -> Unit = {}
) {
    // Hitung laporanTampil dari semua di dalam fungsi,
    // lalu tampilkan tombol tambah dan LazyColumn berisi KartuLaporan.
}