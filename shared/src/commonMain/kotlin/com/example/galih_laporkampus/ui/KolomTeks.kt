package com.example.galih_laporkampus.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.material3.OutlinedTextField

@Composable
fun KolomTeks(
    label: String,
    nilai: String,
    onNilaiBerubah: (String) -> Unit
) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onNilaiBerubah,
        label = { Text(label) }
    )
}