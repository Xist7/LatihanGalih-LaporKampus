package com.example.galih_laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun FormLaporanHoisting() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column {
        KolomTeks(
            label = "Judul",
            nilai = judul,
            onNilaiBerubah = { judul = it }
        )
        KolomTeks(
            label = "Lokasi",
            nilai = lokasi,
            onNilaiBerubah = { lokasi = it }
        )
        KolomTeks(
            label = "Deskripsi",
            nilai = deskripsi,
            onNilaiBerubah = { deskripsi = it }
        )
        Text("Judul: $judul")
        Text("Lokasi: $lokasi")
        Text("Deskripsi: $deskripsi")
    }
}