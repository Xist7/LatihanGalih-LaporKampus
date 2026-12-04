package com.example.galih_laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory

@Composable
fun LayarDetail(
    id: Int,
    kembali: () -> Unit
) {
    val detailViewModel: DetailViewModel = viewModel(
        key = "detail-$id",
        factory = viewModelFactory {
            initializer { DetailViewModel(id) }
        }
    )
    val state by detailViewModel.uiState.collectAsState()

    Column {
        Button(onClick = kembali) { Text("Kembali") }

        when (val data = state) {
            DetailUiState.Memuat -> Text("Memuat laporan...")
            is DetailUiState.Ada -> {
                Text("Laporan #${data.laporan.id}")
                Text(data.laporan.judul)
                Text(data.laporan.lokasi)
                Text(data.laporan.status.label())
            }
            DetailUiState.TidakDitemukan -> {
                Text("Laporan tidak ditemukan")
            }
        }
    }
}