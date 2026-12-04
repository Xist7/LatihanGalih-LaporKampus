package com.example.galih_laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun TombolAksi() {
    Column {
        Button(onClick = {}) { Text("Kirim Laporan") }
        OutlinedButton(onClick = {}) { Text("Simpan Draf") }
        TextButton(onClick = {}) { Text("Batal") }
    }
}