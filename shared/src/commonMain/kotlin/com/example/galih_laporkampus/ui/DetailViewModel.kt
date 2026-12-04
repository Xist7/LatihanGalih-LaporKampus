package com.example.galih_laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.galih_laporkampus.data.PenyimpananLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(id: Int) : ViewModel() {
    private val _uiState =
        MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            PenyimpananLaporan.pantau(id).collect { laporan ->
                _uiState.value = if (laporan == null) {
                    DetailUiState.TidakDitemukan
                } else {
                    DetailUiState.Ada(laporan)
                }
            }
        }
    }
}