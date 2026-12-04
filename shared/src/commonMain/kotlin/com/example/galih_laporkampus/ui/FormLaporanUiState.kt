package com.example.galih_laporkampus.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sudahMencobaKirim: Boolean = false
) {
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3

    val pesanGalat: String
        get() = if (sudahMencobaKirim && !bisaKirim) {
            "Judul minimal 3 karakter."
        } else {
            ""
        }
}