package com.example.galih_laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun FormLaporan() {
    var judul by remember { mutableStateOf("") }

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
