# CATATAN PROYEK LAPORKAMPUS

## Informasi Proyek
- Nama: LaporKampus
- Package: com.example.galih_laporkampus
- Framework: Kotlin Multiplatform
- Platform: Android, iOS, Desktop

## Log Pengerjaan

### Tanggal:
4 Desember 2026
Fitur atau pekerjaan:

Modul 1 Bagian 1.1
Deskripsi:
Membuat Laporan kt
Hasil:
Berhasil

Modul 1 Bagian 1.2


## Log Error

### Tanggal:
4 Desember 2026
Error:
Modul 1 Bagian 1.2
e: file:///C:/Users/Lenovo/AndroidStudioProjects/GalihLaporKampus/shared/src/commonMain/kotlin/com/example/galih_laporkampus/model/LaporanExt.kt:3:39 'when' expression must be exhaustive. Add the 'is Ditolak' branch or an 'else' branch.
<a href="open.plugin.studio.bot">Fix with AI</a>

Dugaan Penyebab:
Tidak ada When

Solusi:
Tambahkan di Laporan.kt
/ di warna()
is StatusLaporan.Ditolak -> "merah"

// di label()
is StatusLaporan.Ditolak -> "Ditolak: $alasan"

Hasil Setelah Perbaikan:
Error hilang

## Pembelajaran

(Tuliskan hal baru yang dipahami selama pengerjaan)
