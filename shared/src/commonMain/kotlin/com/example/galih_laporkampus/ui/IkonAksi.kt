package com.example.galih_laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun IkonAksi() {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Icon(Icons.Default.Add, contentDescription = "Buat laporan baru")
        Icon(Icons.Default.Place, contentDescription = "Lokasi kerusakan")
        Icon(Icons.Default.Warning, contentDescription = "Prioritas tinggi")
    }
}