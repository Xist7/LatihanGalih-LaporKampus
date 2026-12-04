package com.example.galih_laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun FormLaporan() {
    var judul = ""

    Column {
        OutlinedTextField(
            value = judul,
            onValueChange = { nilai ->
                judul = nilai
                println("Judul berubah: $nilai")
            },
            label = { Text("Judul laporan") }
        )
        Text("Nilai judul: $judul")
    }
}