package com.example.galih_laporkampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.galih_laporkampus.model.Laporan
import com.example.galih_laporkampus.model.label

@Composable
fun KartuLaporan(
    ringkas: Laporan,
    onKlik: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onKlik)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(ringkas.judul)
            Text(ringkas.lokasi)
            Text(ringkas.status.label())
        }
    }
}