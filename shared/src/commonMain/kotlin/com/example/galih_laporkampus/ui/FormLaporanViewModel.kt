package com.example.galih_laporkampus.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.example.galih_laporkampus.data.PenyimpananLaporan
import com.example.galih_laporkampus.model.Laporan

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(nilai: String) {
        _uiState.update { it.copy(judul = nilai) }
    }

    fun ubahLokasi(nilai: String) {
        _uiState.update { it.copy(lokasi = nilai) }
    }

    fun ubahDeskripsi(nilai: String) {
        _uiState.update { it.copy(deskripsi = nilai) }
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }

    fun mencobaKirim() {
        _uiState.update { it.copy(sudahMencobaKirim = true) }
    }

    fun simpanLaporan(): Boolean {
        mencobaKirim()
        val data = _uiState.value
        if (!data.bisaKirim) return false

        PenyimpananLaporan.simpan(
            Laporan(
                id = PenyimpananLaporan.idBaru(),
                judul = data.judul.trim(),
                lokasi = data.lokasi.trim(),
                fotoUrl = null
            )
        )
        _uiState.value = FormLaporanUiState()
        return true
    }
}