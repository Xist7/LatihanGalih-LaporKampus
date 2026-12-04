package com.example.galih_laporkampus.data

import com.example.galih_laporkampus.model.Laporan
import com.example.galih_laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.Flow

object PenyimpananLaporan {
    private val _semua = MutableStateFlow(daftarContoh)
    val semua = _semua.asStateFlow()

    fun idBaru(): Int =
        (_semua.value.maxOfOrNull { it.id } ?: 0) + 1

    fun simpan(laporan: Laporan) {
        _semua.update { lama ->
            lama.filterNot { it.id == laporan.id } + laporan
        }
    }

    fun cari(id: Int): Laporan? =
        _semua.value.firstOrNull { it.id == id }

    fun pantau(id: Int): Flow<Laporan?> =
        semua.map { daftar -> daftar.firstOrNull { it.id == id } }

    fun ubahStatus(id: Int, status: StatusLaporan) {
        _semua.update { daftar ->
            daftar.map { laporan ->
                if (laporan.id == id) laporan.copy(status = status) else laporan
            }
        }
    }
}