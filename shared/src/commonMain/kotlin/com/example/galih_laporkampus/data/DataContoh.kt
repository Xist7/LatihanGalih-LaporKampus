package com.example.galih_laporkampus.data

import com.example.galih_laporkampus.model.Laporan
import com.example.galih_laporkampus.model.StatusLaporan

val daftarContoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC bocor", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Lampu koridor padam", "Gedung F lantai 2", null, StatusLaporan.Selesai("Lampu diganti")),
    Laporan(4, "Kursi patah", "GKU 1 R110", null, StatusLaporan.Ditolak("Bukan aset kampus")),
    Laporan(5, "Wi-Fi lambat", "Perpustakaan", null)
)

fun buatDaftarUji200(): List<Laporan> = List(200) { index ->
    val status = when (index % 3) {
        0 -> StatusLaporan.Baru
        1 -> StatusLaporan.Diproses("Petugas ${index + 1}")
        else -> StatusLaporan.Ditolak("Contoh penolakan ${index + 1}")
    }

    Laporan(
        id = index + 1,
        judul = "Laporan uji ${index + 1}",
        lokasi = "Gedung ${index % 10 + 1}",
        fotoUrl = null,
        status = status
    )
}