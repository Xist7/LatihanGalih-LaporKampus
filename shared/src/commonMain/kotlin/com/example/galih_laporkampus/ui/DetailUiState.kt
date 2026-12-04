package com.example.galih_laporkampus.ui

import com.example.galih_laporkampus.model.Laporan

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val laporan: Laporan) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
}