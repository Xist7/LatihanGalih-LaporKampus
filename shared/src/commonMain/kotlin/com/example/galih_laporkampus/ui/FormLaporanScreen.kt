package com.example.galih_laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.LaunchedEffect

@Composable
fun FormLaporanScreen(
    selesai: () -> Unit = {},
    viewModel: FormLaporanViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Column {
        OutlinedTextField(
            value = state.judul,
            onValueChange = viewModel::ubahJudul,
            label = { Text("Judul laporan") }
        )
        OutlinedTextField(
            value = state.lokasi,
            onValueChange = viewModel::ubahLokasi,
            label = { Text("Lokasi") }
        )
        OutlinedTextField(
            value = state.deskripsi,
            onValueChange = viewModel::ubahDeskripsi,
            label = { Text("Deskripsi") }
        )

        if (state.pesanGalat.isNotEmpty()) {
            Text(state.pesanGalat)
        }

        LaunchedEffect(Unit) {
            println("FormLaporanScreen dibuka")
        }

        Button(onClick = {
            if (viewModel.simpanLaporan()) selesai()
        }) {
            Text("Kirim")
        }
        Button(onClick = viewModel::kosongkan) {
            Text("Kosongkan")
        }
    }
}