CATATAN PROYEK LAPORKAMPUS

Nama: Galih Sigit Satrio
Repository: Xist7/LatihanGalih-LaporKampus
Framework: Kotlin Multiplatform
Package: com.example.galih_laporkampus
Platform: Android, iOS, Desktop

PERSIAPAN PROYEK

COMMIT 0 — Bersihkan proyek, tambah kotlinx-coroutines, rapikan CATATAN

Tebakan:
Saya memperkirakan proyek dapat dijalankan kembali menggunakan template bawaan setelah kode percobaan sebelumnya dibersihkan. Penambahan dependency coroutines diperlukan agar fungsi seperti delay, async, await, dan runBlocking dapat digunakan.

Hasil:

File main.kt Desktop berhasil dikembalikan ke kode bawaan template.

Tiga file model lama berhasil dibersihkan.

Dependency kotlinx-coroutines-core berhasil ditambahkan.

Proyek berhasil dijalankan kembali di Android dan Desktop.

Error:
[Tuliskan pesan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
Saya memahami bahwa kode main.kt bawaan berfungsi sebagai titik masuk aplikasi Desktop. Sementara itu, dependency coroutines diperlukan agar proyek dapat menggunakan fitur pemrograman asynchronous Kotlin. Membersihkan file percobaan juga membuat pengerjaan dimulai kembali dari kondisi template yang konsisten.

Yang saya ubah:

Mengembalikan desktopApp/.../main.kt ke kode bawaan.

Menghapus tiga file model lama.

Mengubah package pada CATATAN.md menjadi com.example.galih_laporkampus.

Menambahkan dependency kotlinx-coroutines-core pada gradle/libs.versions.toml.

Menambahkan dependency coroutines pada shared/build.gradle.kts.

MINGGU 2 — BAGIAN 1: MODEL DATA LAPORAN

COMMIT 1 — M2-B1-S1: data class Laporan, StatusLaporan, label, ringkas

Tebakan:
Saya memperkirakan a.judul akan menampilkan judul awal, sedangkan b.judul menampilkan judul baru karena fungsi copy() menghasilkan objek baru. Saya juga memperkirakan perbandingan dua objek Laporan dengan seluruh properti yang sama akan menghasilkan true.

Hasil:

Keluaran program:

Proyektor mati
Proyektor mati total
true
#7 Proyektor mati, GKU 1 R201
Menunggu petugas

Error:
Tidak ditemukan error setelah ketiga file model berhasil dibuat.

Penjelasan:
Fungsi copy() pada data class menghasilkan objek baru dengan perubahan pada properti yang ditentukan tanpa mengubah objek aslinya. Oleh karena itu, a.judul tetap bernilai "Proyektor mati", sedangkan b.judul menjadi "Proyektor mati total".

Perbandingan a == Laporan(...) menghasilkan true karena Kotlin membandingkan isi properti pada data class, bukan hanya alamat objeknya. Kedua objek memiliki nilai properti yang sama.

Yang saya ubah:

Membuat model/Laporan.kt untuk menyimpan data laporan.

Membuat model/StatusLaporan.kt menggunakan sealed class untuk mendefinisikan status laporan.

Membuat model/LaporanExt.kt yang berisi fungsi warna(), label(), dan ringkas().

Membuat program pengujian pada latihan/dasar/Main.kt.

COMMIT 2 — M2-B1-S2: tambah StatusLaporan.Ditolak dan lengkapi when

Tebakan:
Saya memperkirakan penambahan status Ditolak pada sealed class akan menyebabkan error pada fungsi warna() dan label() karena kedua fungsi tersebut belum menangani status baru.

Hasil:
Setelah menambahkan Ditolak, muncul error pada dua ekspresi when. Setelah masing-masing ditambahkan cabang is StatusLaporan.Ditolak, program berhasil dikompilasi kembali.

Error:

Salin pesan error lengkap dari Build Output sebelum memperbaikinya.

[TEMPEL ERROR LENGKAP DARI ANDROID STUDIO]

Error pertama:
[Error pada fungsi warna()]

Error kedua:
[Error pada fungsi label()]

Penjelasan:
Sealed class memungkinkan Kotlin mengetahui seluruh kemungkinan turunan dari suatu kelas. Ketika status baru ditambahkan, setiap ekspresi when yang menangani sealed class harus mencakup status tersebut.

Saya tidak menggunakan else karena dengan mencantumkan setiap status secara langsung, compiler dapat membantu menemukan bagian yang belum diperbarui jika status baru ditambahkan lagi.

Yang saya ubah:

Menambahkan data class Ditolak(val alasan: String) pada StatusLaporan.kt.

Menambahkan cabang is StatusLaporan.Ditolak -> "merah" pada warna().

Menambahkan cabang is StatusLaporan.Ditolak -> "Ditolak: $alasan" pada label().

Melakukan Build ulang untuk memastikan error sudah diperbaiki.

COMMIT 3 — M2-B1-S3: Laporan.adaFoto tanpa !!

Tebakan:
Saya memperkirakan fungsi adaFoto() akan menghasilkan false jika fotoUrl bernilai null dan true jika terdapat alamat foto.

Hasil:

Keluaran pengujian:

false
true

Objek pertama tidak memiliki foto karena fotoUrl bernilai null. Objek kedua memiliki foto karena fotoUrl diisi dengan "foto.jpg".

Error:
Tidak ditemukan error.

Penjelasan:
Saya menggunakan pemeriksaan fotoUrl != null untuk mengetahui apakah laporan memiliki foto. Pemeriksaan ini lebih aman daripada menggunakan operator !! karena operator !! dapat menyebabkan NullPointerException apabila nilainya ternyata null.

Saya memilih memeriksa null secara langsung karena pada soal ini kondisi utama yang ingin diperiksa adalah apakah nilai fotoUrl tersedia.

Yang saya ubah:

Menambahkan fungsi ekstensi Laporan.adaFoto() pada LaporanExt.kt.

Menambahkan dua pengujian pada latihan/dasar/Main.kt, yaitu laporan tanpa foto dan laporan dengan foto.

MINGGU 2 — BAGIAN 2: COROUTINES

COMMIT 4 — M2-B2-S1: ukur async vs berurutan dengan delay 1500

Tebakan:
Saya memperkirakan proses yang dijalankan menggunakan async secara bersamaan akan membutuhkan waktu sekitar 1500 ms karena kedua proses berjalan bersamaan dan waktu yang dibutuhkan mengikuti proses yang paling lama.

Sementara itu, proses berurutan diperkirakan membutuhkan waktu sekitar 2500 ms karena waktu kedua proses dijumlahkan, yaitu 1000 ms ditambah 1500 ms.

Hasil:

Hasil pengujian setelah delay(800) pada ambilRiwayat() diubah menjadi delay(1500):

Bersamaan: [ISI HASIL PENGUKURAN] ms
Berurutan: [ISI HASIL PENGUKURAN] ms

Perbandingan:

Waktu bersamaan: [hasil aktual] ms.

Waktu berurutan: [hasil aktual] ms.

Error:
[Tuliskan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
async memungkinkan beberapa proses asynchronous dimulai tanpa harus menunggu proses sebelumnya selesai. Pada pengujian ini, ambilLaporan() dan ambilRiwayat() dimulai bersamaan, kemudian hasil keduanya ditunggu menggunakan await().

Ketika dijalankan secara bersamaan, waktu total mendekati proses yang paling lama. Sebaliknya, ketika dijalankan berurutan, waktu kedua proses dijumlahkan karena proses kedua baru dimulai setelah proses pertama selesai.

Yang saya ubah:

Membuat data/LaporanSumber.kt.

Membuat fungsi suspend ambilLaporan() dan ambilRiwayat().

Mengubah delay ambilRiwayat() dari 800 ms menjadi 1500 ms.

Membuat program pengujian pada latihan/ukurwaktu/Main.kt.

Membandingkan waktu eksekusi menggunakan async, await, dan measureTimeMi

COMMIT 5 — M2-B2-S2: async await satu baris, waktu kembali 1800 ms

Tebakan:
Saya memperkirakan penggunaan async { }.await() secara langsung dalam satu baris akan menghasilkan waktu sekitar 1800 ms. Hal ini karena program akan menunggu proses pertama selesai sebelum memulai proses kedua.

Hasil:

Keluaran program:

Proyektor mati
[DENGAN HASIL RIWAYAT]
Satu baris: [ISI HASIL PENGUKURAN] ms

Waktu yang diperoleh: [hasil aktual] ms.

Error:
Tidak ditemukan error.

Penjelasan:
Walaupun menggunakan async, pemanggilan await() langsung setelah proses pertama membuat coroutine menunggu hasilnya terlebih dahulu. Akibatnya, proses kedua belum dimulai ketika proses pertama masih berjalan.

Hal tersebut membuat kedua proses berjalan secara berurutan, sehingga waktu total mendekati 1000 ms ditambah 800 ms atau sekitar 1800 ms.

Berbeda dengan soal sebelumnya, kedua proses harus dimulai terlebih dahulu menggunakan async, kemudian hasilnya ditunggu menggunakan await() agar dapat berjalan bersamaan.

Yang saya ubah:

Mengembalikan delay ambilRiwayat() menjadi 800 ms.

Membuat program pengujian pada latihan/awaitsatubaris/Main.kt.

Menggunakan async { ambilLaporan(7) }.await() dan async { ambilRiwayat(7) }.await().

Mengukur waktu eksekusi menggunakan measureTimeMillis.

COMMIT 6 — M2-B2-S3: muatDetail dengan withContext Dispatchers.IO

Tebakan:
Saya memperkirakan withContext(Dispatchers.IO) dapat digunakan untuk menjalankan pekerjaan pada dispatcher IO dan mengembalikan hasilnya setelah proses selesai.

Saya juga memperkirakan import kotlinx.coroutines.IO diperlukan agar Dispatchers.IO dapat dikenali pada Kotlin Multiplatform.

Hasil:

Keluaran program:

#7 Proyektor mati, GKU 1 R201

Program berhasil dijalankan setelah import yang diperlukan ditambahkan.

Error:

Salin pesan error sebenarnya sebelum memperbaikinya.

[TEMPEL ERROR LENGKAP]

Unresolved reference: IO

Penjelasan:
withContext() digunakan untuk menjalankan suatu pekerjaan menggunakan coroutine context atau dispatcher yang ditentukan. Dalam soal ini, Dispatchers.IO digunakan untuk pekerjaan yang berkaitan dengan operasi input/output. Setelah pekerjaan selesai, hasilnya dikembalikan kepada pemanggil.

Yang saya ubah:

Menambahkan import Dispatchers, IO, dan withContext.

Membuat fungsi suspend muatDetail() pada LaporanSumber.kt.

Menggunakan withContext(Dispatchers.IO) untuk memanggil ambilLaporan().

Membuat program pengujian pada latihan/muatdetail/Main.kt.

MINGGU 2 — BAGIAN 3: FLOW

COMMIT 7 — M2-B3-S1: collect dua kali, Flow cold

Tebakan:
Saya memperkirakan setiap pemanggilan collect akan menjalankan kembali seluruh isi Flow dari awal. Karena terdapat tiga status dan dua kali pengumpulan, saya memperkirakan keenam status akan ditampilkan dengan waktu total sekitar 7000 ms.

Hasil:

Keluaran program:

Collect pertama:
Menunggu petugas
Ditangani Pak Joko
Selesai: Lampu proyektor diganti

Collect kedua:
Menunggu petugas
Ditangani Pak Joko
Selesai: Lampu proyektor diganti

Total: [ISI HASIL PENGUKURAN] ms

Waktu yang diperoleh: [hasil aktual] ms.

Error:
Tidak ditemukan error.

Penjelasan:
Flow pada contoh ini bersifat cold stream. Artinya, proses di dalam flow { } baru dijalankan ketika ada pemanggilan collect.

Setiap kali collect dipanggil, Flow akan memulai kembali proses dari awal. Oleh karena itu, ketiga status dipancarkan sebanyak dua kali.

Total waktu mendekati 7000 ms karena setiap pengumpulan membutuhkan waktu sekitar 3500 ms, yaitu 1500 ms ditambah 2000 ms.

Yang saya ubah:

Menambahkan fungsi pantauStatus() pada LaporanSumber.kt.

Menggunakan flow { } dan emit() untuk memancarkan tiga status laporan.

Membuat program pengujian pada latihan/collectdua/Main.kt.

Melakukan collect sebanyak dua kali dan mengukur waktu eksekusinya.

COMMIT 8 — M2-B3-S2: tukar urutan filter dan map, perbaiki tipe

Tebakan:
Saya memperkirakan program akan tetap menampilkan status yang sama jika urutan filter dan map diubah. Namun, saya menduga akan terjadi error karena tipe data yang diterima oleh filter berubah setelah proses map.

Hasil:

Urutan awal:

.filter { it !is StatusLaporan.Baru }
.map { it.label() }

Hasilnya adalah dua status selain Baru.

Setelah urutan ditukar, muncul error. Setelah kondisi filter diperbaiki menjadi perbandingan String, program kembali berjalan dengan hasil yang sama.

Error:

[TEMPEL ERROR LENGKAP DARI ANDROID STUDIO]

Contoh jenis error yang diharapkan:

Incompatible types: StatusLaporan.Baru and String

Penjelasan:
Operator filter digunakan untuk menyaring elemen berdasarkan kondisi tertentu, sedangkan map digunakan untuk mengubah setiap elemen menjadi nilai baru.

Pada urutan awal, filter menerima objek StatusLaporan, sehingga bisa memeriksa apakah status merupakan StatusLaporan.Baru.

Setelah map dijalankan terlebih dahulu, tipe elemen berubah menjadi String karena fungsi label() menghasilkan teks. Oleh karena itu, pemeriksaan menggunakan is StatusLaporan.Baru tidak lagi sesuai.

Menurut saya, urutan filter terlebih dahulu lebih aman karena penyaringan dilakukan berdasarkan objek status aslinya, bukan berdasarkan teks label yang dapat berubah.

Yang saya ubah:

Membuat program pengujian pada latihan/urutanoperator/Main.kt.

Menguji urutan filter kemudian map.

Menukar urutan menjadi map kemudian filter.

Memperbaiki kondisi filter menjadi it != "Menunggu petugas".

Menjalankan kembali program untuk memastikan hasilnya sesuai.

COMMIT 9 — M2-B3-S3: SumberLaporanPalsu.pantau memancarkan tiga status

Tebakan:
Saya memperkirakan fungsi pantau() yang awalnya hanya memancarkan satu laporan akan menghasilkan satu keluaran. Setelah ditambahkan tiga pemanggilan emit(), saya memperkirakan tiga perubahan status akan ditampilkan secara bertahap.

Hasil:

Keluaran program:

#7 Proyektor mati, GKU 1 R201 -> Menunggu petugas
#7 Proyektor mati, GKU 1 R201 -> Ditangani Pak Joko
#7 Proyektor mati, GKU 1 R201 -> Selesai: Lampu proyektor diganti

Ketiga status muncul secara bertahap mengikuti delay yang diberikan.

Error:
[Tuliskan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
Interface Sumber<T> digunakan untuk mendefinisikan sumber data yang memiliki fungsi mengambil data dan memantau data.

Kelas SumberLaporanPalsu mengimplementasikan interface tersebut untuk menghasilkan data laporan contoh. Fungsi pantau() mengembalikan Flow yang memancarkan laporan dengan status berbeda menggunakan emit().

Dengan demikian, satu laporan dapat mengalami beberapa perubahan status yang dapat diamati secara bertahap.

Yang saya ubah:

Membuat interface generik Sumber<T> pada data/Sumber.kt.

Membuat fungsi contohLaporan().

Membuat kelas SumberLaporanPalsu.

Mengimplementasikan fungsi ambil() dan pantau().

Membuat tiga emisi laporan dengan status Baru, Diproses, dan Selesai.

Membuat pengujian pada latihan/sumberpalsu/Main.kt.

MINGGU 3 — BAGIAN 1: COMPOSABLE

COMMIT 10 — M3-B1-S1: SapaanPelapor di commonMain/ui

Tebakan:
Saya memperkirakan fungsi SapaanPelapor() dapat digunakan di berbagai platform karena dibuat di dalam commonMain. Ketika diberikan nama "Rina", aplikasi akan menampilkan tulisan "Halo, Rina".

Hasil:

Aplikasi Desktop berhasil menampilkan sapaan.

Aplikasi Android berhasil menampilkan sapaan.

Ukuran teks ditampilkan sebesar 24 sp.

Error:
Tidak ditemukan error.

Penjelasan:
@Composable digunakan untuk menandai fungsi yang dapat membangun tampilan menggunakan Jetpack Compose atau Compose Multiplatform.

Dengan meletakkan fungsi pada commonMain, komponen tersebut dapat digunakan bersama oleh platform yang didukung tanpa perlu membuat implementasi tampilan yang terpisah.

Bukti screenshot:

docs/screenshots/m3-b1-s1-desktop.png

docs/screenshots/m3-b1-s1-android.png

Yang saya ubah:

Membuat package ui pada shared/src/commonMain/kotlin/com/example/galih_laporkampus/.

Membuat ui/SapaanPelapor.kt.

Membuat fungsi composable SapaanPelapor(nama: String).

Menguji tampilan pada Desktop dan Android.

COMMIT 11 — M3-B1-S2: HalamanSapa, error composable dan perbaikannya

Tebakan:
Saya memperkirakan pemanggilan SapaanPelapor() dari fungsi Kotlin biasa akan menghasilkan error karena fungsi tersebut merupakan fungsi composable.

Hasil:
Sebelum diperbaiki, pemanggilan SapaanPelapor() dari fungsi biasa menghasilkan error. Setelah fungsi HalamanSapa() diberi anotasi @Composable, program berhasil dikompilasi dan dijalankan.

Error:

[TEMPEL PESAN ERROR LENGKAP DARI ANDROID STUDIO]

Contoh pesan error yang diharapkan:

@Composable invocations can only happen from the context of a @Composable function

Penjelasan:
Fungsi composable hanya dapat dipanggil dari fungsi composable lainnya karena pemanggilan tersebut membutuhkan lingkungan Compose untuk mengatur dan membangun tampilan.

Fungsi biasa tidak memiliki konteks tersebut. Oleh karena itu, HalamanSapa() harus diberi anotasi @Composable agar dapat memanggil SapaanPelapor().

Yang saya ubah:

Membuat ui/HalamanSapa.kt.

Awalnya membuat fungsi HalamanSapa() tanpa anotasi @Composable untuk mengamati error.

Menambahkan import androidx.compose.runtime.Composable.

Menambahkan anotasi @Composable pada HalamanSapa().

Memanggil HalamanSapa() dari App().

COMMIT 12 — M3-B1-S3: TombolAksi dengan tiga jenis tombol

Tebakan:
Saya memperkirakan ketiga jenis tombol akan memiliki tampilan yang berbeda sesuai fungsi masing-masing, meskipun belum diberikan aksi ketika ditekan.

Hasil:
Aplikasi berhasil menampilkan tiga tombol:

Button dengan tulisan "Kirim Laporan".

OutlinedButton dengan tulisan "Simpan Draf".

TextButton dengan tulisan "Batal".

Ketiganya berhasil ditampilkan dalam susunan Column.

Error:
Tidak ditemukan error.

Penjelasan:
Compose menyediakan beberapa jenis tombol dengan tampilan yang berbeda. Button memiliki tampilan utama yang lebih menonjol, OutlinedButton memiliki garis tepi, sedangkan TextButton ditampilkan dengan gaya teks sederhana.

Ketiganya menggunakan parameter onClick untuk menentukan tindakan yang dilakukan ketika tombol ditekan.

Yang saya ubah:

Membuat ui/TombolAksi.kt.

Menggunakan Column untuk menyusun tombol secara vertikal.

Menambahkan Button, OutlinedButton, dan TextButton.

Menambahkan teks pada setiap tombol.

Menguji tampilan melalui App().

COMMIT 13 — M3-B1-S4: contentDescription pada tiga ikon

Tebakan:
Saya memperkirakan ketiga ikon akan dapat ditampilkan setelah library Material Icons ditambahkan. Setiap ikon juga akan memiliki deskripsi yang menjelaskan fungsi atau maknanya.

Hasil:
Ketiga ikon berhasil ditampilkan:

Add: Buat laporan baru.

Place: Lokasi kerusakan.

Warning: Prioritas tinggi.

Error:
[Tuliskan error Gradle atau import jika ditemukan. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
contentDescription digunakan untuk memberikan informasi mengenai fungsi atau makna ikon kepada teknologi bantu seperti screen reader.

Deskripsi sebaiknya menjelaskan tujuan ikon, bukan hanya bentuk visualnya. Contohnya, "Buat laporan baru" lebih informatif daripada "Ikon plus".

contentDescription dapat bernilai null jika ikon hanya bersifat dekoratif dan informasi yang sama sudah tersedia melalui teks lain di dekatnya.

Yang saya ubah:

Menambahkan library material-icons-core pada gradle/libs.versions.toml.

Menambahkan dependency ikon pada shared/build.gradle.kts.

Membuat ui/IkonAksi.kt.

Menggunakan ikon Add, Place, dan Warning.

Memberikan contentDescription pada setiap ikon.

MINGGU 3 — BAGIAN 2: COLUMN, ROW, BOX, DAN MODIFIER

COMMIT 14 — M3-B2-S1: LayarDaftar, uji spacedBy SpaceBetween Center

Tebakan:
Saya memperkirakan perubahan nilai verticalArrangement akan memengaruhi posisi dan jarak komponen di dalam Column.

Saya memperkirakan:

spacedBy(12.dp) memberikan jarak tetap antar komponen.

SpaceBetween menempatkan komponen pertama di atas dan komponen terakhir di bawah.

Center mengumpulkan seluruh komponen di bagian tengah layar.

Hasil:

Percobaan 1 — Arrangement.spacedBy(12.dp):

[Deskripsikan hasil tampilan yang sebenarnya.]

Percobaan 2 — Arrangement.SpaceBetween:

[Deskripsikan hasil tampilan yang sebenarnya.]

Percobaan 3 — Arrangement.Center:

[Deskripsikan hasil tampilan yang sebenarnya.]

Error:
[Tuliskan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
Column menyusun komponen secara vertikal. Properti verticalArrangement mengatur bagaimana komponen tersebut ditempatkan sepanjang tinggi Column.

spacedBy(12.dp) memberikan jarak tetap sebesar 12 dp antar komponen. SpaceBetween membagi ruang kosong di antara komponen, sedangkan Center menempatkan seluruh kelompok komponen di tengah area yang tersedia.

Bukti screenshot:

docs/screenshots/m3-b2-s1-spacedby.png

docs/screenshots/m3-b2-s1-spacebetween.png

docs/screenshots/m3-b2-s1-center.png

Yang saya ubah:

Membuat data/DataContoh.kt berisi lima data laporan.

Membuat ui/LayarDaftar.kt.

Menampilkan judul aplikasi, jumlah laporan, dan tiga laporan pertama.

Menguji tiga variasi verticalArrangement.

Mengembalikan susunan akhir ke Arrangement.spacedBy(12.dp).

COMMIT 15 — M3-B2-S2: BarisLokasi weight 2 banding 1

Tebakan:
Saya memperkirakan penggunaan weight(2f) dan weight(1f) akan membagi lebar Row dengan perbandingan 2:1. Dengan demikian, bagian lokasi akan memperoleh ruang lebih besar daripada bagian waktu.

Hasil:
Komponen lokasi mendapatkan sekitar dua pertiga dari lebar yang tersedia, sedangkan komponen waktu mendapatkan sekitar sepertiganya.

Ketika teks lokasi dibuat lebih panjang, pembagian lebar tetap mengikuti perbandingan weight yang telah ditentukan.

Error:
Tidak ditemukan error.

Penjelasan:
weight digunakan untuk membagi sisa ruang yang tersedia di dalam Row berdasarkan perbandingan nilai weight masing-masing komponen.

Pada pengujian ini, lokasi menggunakan weight(2f) dan waktu menggunakan weight(1f). Total weight adalah 3, sehingga lokasi memperoleh 2/3 lebar dan waktu memperoleh 1/3 lebar yang tersedia.

Pembagian tersebut tidak ditentukan oleh panjang teks, melainkan oleh nilai weight.

Yang saya ubah:

Membuat ui/BarisLokasi.kt.

Menggunakan Row untuk menyusun lokasi dan waktu secara horizontal.

Memberikan Modifier.weight(2f) pada teks lokasi.

Memberikan Modifier.weight(1f) pada teks waktu.

Menambahkan background berbeda agar pembagian ruang terlihat.

Menguji menggunakan lokasi pendek dan lokasi panjang.

COMMIT 16 — M3-B2-S3: LabelStatus, FotoLaporan, uji urutan anak Box

Tebakan:
Saya memperkirakan label status akan terlihat di bagian kanan atas ketika LabelStatus() diletakkan setelah FotoAtauKosong() di dalam Box.

Jika urutannya ditukar, saya memperkirakan label akan tertutup oleh komponen foto karena komponen yang ditulis belakangan akan digambar di atas komponen sebelumnya.

Hasil:

Percobaan 1 — Urutan awal:

FotoAtauKosong() kemudian LabelStatus().

Hasil: Label status terlihat di pojok kanan atas.

Percobaan 2 — Urutan ditukar:

LabelStatus() kemudian FotoAtauKosong().

Hasil: Label status tertutup oleh komponen foto.

Setelah urutan dikembalikan, label terlihat kembali.

Error:
Tidak ditemukan error.

Penjelasan:
Box memungkinkan beberapa komponen ditempatkan pada area yang sama. Komponen di dalam Box digambar berdasarkan urutan penulisannya.

Komponen yang ditulis belakangan akan berada di lapisan atas. Oleh karena itu, ketika FotoAtauKosong() diletakkan setelah LabelStatus(), area foto yang memenuhi kotak akan menutupi label.

Bukti screenshot:

docs/screenshots/m3-b2-s3-label-terlihat.png

docs/screenshots/m3-b2-s3-label-tertutup.png

Yang saya ubah:

Membuat ui/LabelStatus.kt untuk menampilkan label status laporan.

Membuat ui/FotoLaporan.kt untuk menampilkan area foto atau informasi ketika foto belum tersedia.

Menambahkan dukungan untuk status Baru, Diproses, Selesai, dan Ditolak.

Menggabungkan kedua composable di dalam Box.

Menukar urutan komponen untuk mengamati perbedaan lapisan.

Mengembalikan urutan awal sebelum commit.

COMMIT 17 — M3-B2-S4: UjiPadding, gambar kertas dan bukti emulator

Tebakan:
Sebelum menjalankan program, saya memperkirakan modifier akan menghasilkan tiga lapisan.

Dari luar ke dalam:

Padding pertama sebesar 16 dp menjadi ruang kosong di luar background.

Background berwarna biru menjadi area utama.

Padding kedua sebesar 8 dp memberikan jarak antara tepi background dan teks.

Hasil:

Hasil pengujian pada emulator:

[Deskripsikan hasil tampilan yang sebenarnya dan bandingkan dengan gambar prediksi.]

Perbandingan dengan gambar kertas:

[Apakah hasilnya sesuai dengan prediksi? Jelaskan jika terdapat perbedaan.]

Error:
[Tuliskan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
Urutan modifier memengaruhi bagaimana tampilan dibentuk. Pada contoh ini, padding(16.dp) diletakkan sebelum background(), sehingga ruang 16 dp berada di luar area berwarna.

Kemudian padding(8.dp) diletakkan setelah background(), sehingga ruang tersebut berada di dalam area berwarna dan memperbesar jarak antara tepi background dengan teks.

Hal ini menunjukkan bahwa urutan modifier tidak boleh dianggap sama karena setiap modifier memengaruhi hasil berdasarkan posisinya.

Bukti screenshot dan dokumentasi:

docs/screenshots/m3-b2-s4-gambar-kertas.png

docs/screenshots/m3-b2-s4-emulator.png

Yang saya ubah:

Membuat ui/UjiPadding.kt.

Menggunakan Box sebagai wadah teks.

Menambahkan padding 16 dp sebelum background.

Menambahkan background berwarna biru.

Menambahkan padding 8 dp setelah background.

Membuat gambar prediksi di kertas.

Membandingkan gambar prediksi dengan hasil pada emulator.

MINGGU 3 — BAGIAN 3: KARTU LAPORAN DAN LAZY COLUMN

COMMIT 18 — M3-B3-S1: KartuLaporan dengan callback

Tebakan:
Saya memperkirakan KartuLaporan() dapat menerima objek laporan dan callback sebagai parameter. Ketika kartu ditekan, fungsi yang diberikan melalui onKlik akan dijalankan.

Hasil:

Pengujian pemanggilan kartu:

Callback kosong: [Jelaskan hasil tampilan kartu.]

Callback mencetak ID: [Tuliskan hasil yang muncul ketika kartu ditekan.]

Callback menjalankan aksi lain: [Jelaskan aksi yang terjadi.]

Error:
[Tuliskan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
KartuLaporan() merupakan composable yang menerima data laporan melalui parameter ringkas dan menerima tindakan melalui parameter onKlik.

Callback memungkinkan komponen menjalankan tindakan yang ditentukan oleh pemanggilnya. Dengan demikian, komponen kartu tidak perlu mengetahui secara langsung apa yang harus dilakukan ketika ditekan.

Pemisahan ini membuat komponen dapat digunakan kembali untuk berbagai kebutuhan, seperti menampilkan informasi, mencetak ID laporan, atau membuka halaman detail.

Yang saya ubah:

Membuat ui/KartuLaporan.kt.

Menerima objek Laporan melalui parameter ringkas.

Menampilkan judul, lokasi, dan status laporan.

Menambahkan Modifier.clickable() dengan callback onKlik.

Menguji tiga variasi callback.

COMMIT 19 — M3-B3-S2: filter dan urutkan daftar laporan

Tebakan:
Saya memperkirakan laporan dengan status Selesai tidak akan muncul pada daftar hasil filter. Setelah itu, laporan akan diurutkan berdasarkan ID dari yang terbesar ke terkecil.

Hasil:

Daftar sebelum filter: [Tuliskan jumlah dan data laporan awal.]

Daftar setelah filter dan pengurutan:

[Tempelkan hasil daftar yang benar-benar ditampilkan.]

Laporan dengan status Selesai tidak ditampilkan, sedangkan laporan lainnya diurutkan berdasarkan ID secara menurun.

Error:
[Tuliskan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
Fungsi filter() digunakan untuk membuat daftar baru yang hanya berisi laporan yang memenuhi kondisi tertentu. Pada percobaan ini, laporan dengan status Selesai dikeluarkan dari daftar.

Kemudian sortedByDescending() digunakan untuk mengurutkan laporan berdasarkan ID dari nilai terbesar ke terkecil.

Daftar asli tidak dihapus atau diubah. Kedua operasi tersebut menghasilkan daftar turunan yang digunakan untuk tampilan.

Yang saya ubah:

Menambahkan import StatusLaporan.

Membuat daftar turunan bernama laporanTampil.

Menggunakan filter untuk menghilangkan laporan berstatus Selesai.

Menggunakan sortedByDescending berdasarkan ID laporan.

Menampilkan daftar hasil pengolahan.

COMMIT 20 — M3-B3-S3: bandingkan Column dan LazyColumn

Tebakan:
Saya memperkirakan Column dengan forEach akan membuat seluruh komponen daftar sekaligus. Sementara itu, LazyColumn akan membuat atau menyusun item sesuai kebutuhan tampilan ketika pengguna melakukan scrolling.

Hasil:

Pengujian menggunakan 200 laporan:

Column dan forEach:

[Deskripsikan perilaku scrolling dan apa yang diamati.]

LazyColumn:

[Deskripsikan perilaku scrolling dan apa yang diamati.]

Perbedaan yang saya amati:

[Tuliskan perbedaan yang benar-benar terlihat. Jangan mencantumkan angka performa jika tidak diukur.]

Error:
[Tuliskan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
Column menyusun seluruh komponen anak yang diberikan kepadanya. Jika daftar berisi banyak item, seluruh item akan dibuat dalam susunan tersebut.

LazyColumn menggunakan pendekatan lazy, yaitu hanya membuat dan menyusun item yang diperlukan untuk tampilan saat ini beserta area yang dipersiapkan untuk scrolling. Pendekatan ini lebih sesuai untuk daftar panjang karena tidak harus langsung membuat seluruh item seperti pendekatan Column biasa.

Bukti screenshot:

docs/screenshots/m3-b3-column.png

docs/screenshots/m3-b3-lazycolumn.png

Yang saya ubah:

Membuat data pengujian berisi 200 laporan dengan ID unik.

Menampilkan daftar menggunakan Column dan forEach.

Mengganti tampilan daftar menjadi LazyColumn.

Menggunakan items() untuk menampilkan setiap laporan.

Menggunakan KartuLaporan() pada setiap item.

Menambahkan callback untuk mencetak ID laporan yang dipilih.

Menguji scrolling dan callback kartu.

MINGGU 4 — STATE, STATE HOISTING, DAN VIEWMODEL

COMMIT 21 — M4-B1-S1: state FormLaporan dengan variabel biasa dan remember

Tebakan:
Saya memperkirakan variabel lokal biasa seperti var judul = "" tidak dapat mempertahankan perubahan teks ketika terjadi recomposition. Sebaliknya, penggunaan remember dan mutableStateOf akan membuat Compose mengamati perubahan nilai dan memperbarui tampilan.

Hasil:

Percobaan 1 — Variabel biasa:

[Catat apa yang terjadi ketika mengetik beberapa karakter dan apakah teks tetap tampil.]

Log yang muncul:

[TEMPEL LOG YANG BENAR-BENAR MUNCUL]

Percobaan 2 — Menggunakan remember:

[Catat perubahan tampilan setelah mengetik.]

Percobaan 3 — Menghapus remember:

[Catat apa yang terjadi setelah remember dihapus.]

Setelah pengujian, kode dikembalikan menggunakan remember.

Error:
[Tuliskan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
Variabel lokal biasa tidak diamati oleh Compose. Ketika recomposition terjadi, fungsi composable dapat dijalankan kembali sehingga nilai variabel lokal dapat kembali ke nilai awal.

mutableStateOf membuat nilai menjadi state yang dapat diamati oleh Compose. Ketika nilainya berubah, Compose dapat menjadwalkan recomposition agar tampilan diperbarui.

remember mempertahankan objek state selama composable tetap berada dalam komposisi. Namun, remember sendiri tidak menjamin nilai bertahan ketika Activity dibuat ulang, misalnya karena rotasi perangkat.

Yang saya ubah:

Membuat ui/form/FormLaporan.kt.

Membuat percobaan menggunakan variabel lokal biasa.

Menghubungkan nilai judul dengan OutlinedTextField.

Menambahkan println() pada onValueChange.

Mengubah variabel menjadi remember { mutableStateOf("") }.

Menambahkan teks untuk mengamati perubahan judul.

Menguji dengan dan tanpa remember.

COMMIT 22 — M4-B1-S2: remember dibanding rememberSaveable

Tebakan:
Saya memperkirakan nilai yang disimpan menggunakan remember dapat bertahan selama composable masih berada dalam komposisi, tetapi dapat hilang ketika Activity dibuat ulang karena rotasi.

Saya memperkirakan rememberSaveable dapat memulihkan nilai yang didukung saved instance state setelah rotasi.

Hasil:

Sebelum rotasi:

Nilai field remember: [Isi teks yang dimasukkan.]

Nilai field rememberSaveable: [Isi teks yang dimasukkan.]

Setelah rotasi:

Nilai field remember: [Catat hasil sebenarnya.]

Nilai field rememberSaveable: [Catat hasil sebenarnya.]

Error:
[Tuliskan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Bukti screenshot:

docs/screenshots/m4-b1-s2-sebelum-rotasi.png

docs/screenshots/m4-b1-s2-sesudah-rotasi.png

Penjelasan:
remember mempertahankan state selama composable tetap berada dalam komposisi, tetapi tidak secara otomatis menyimpan nilai untuk pemulihan ketika Activity dibuat ulang.

rememberSaveable dapat menyimpan dan memulihkan nilai yang didukung melalui mekanisme saved instance state. Fitur ini berguna untuk mempertahankan input pengguna ketika terjadi perubahan konfigurasi seperti rotasi layar.

Namun, rememberSaveable bukan penyimpanan permanen seperti database.

Yang saya ubah:

Membuat composable UjiRotasi.

Menambahkan field dengan remember.

Menambahkan field dengan rememberSaveable.

Menguji kedua field menggunakan emulator Android.

Memutar emulator dan membandingkan nilai sebelum dan sesudah rotasi.

COMMIT 23 — M4-B1-S3: tiga gaya penulisan state Compose

Tebakan:
Saya memperkirakan ketiga cara penulisan state akan menghasilkan fungsi yang sama, yaitu mempertahankan nilai dan memperbarui tampilan ketika nilainya berubah.

Hasil:

Percobaan 1 — Delegated state dengan by:

[Catat hasil pengujian.]

Percobaan 2 — Menggunakan .value:

[Catat hasil pengujian.]

Percobaan 3 — Delegated state dengan rememberSaveable:

[Catat hasil pengujian.]

Error:
[Tuliskan error jika ada. Jika tidak ada, tulis: Tidak ditemukan error.]

Penjelasan:
State Compose dapat ditulis menggunakan beberapa bentuk sintaks.

Penggunaan by memanfaatkan property delegate agar nilai state dapat dibaca dan diubah seperti variabel biasa. Sementara itu, .value mengakses nilai state secara langsung melalui objek MutableState.

rememberSaveable menggunakan mekanisme penyimpanan state yang didukung agar nilai dapat dipulihkan setelah perubahan konfigurasi tertentu.

Ketiga cara tersebut memiliki tujuan yang berkaitan dengan pengelolaan state, tetapi mekanisme penyimpanannya tidak sepenuhnya sama.

Yang saya ubah:

Membuat percobaan state menggunakan by dan remember.

Membuat percobaan state menggunakan .value.

Membuat percobaan state menggunakan rememberSaveable.

Menguji perubahan nilai pada setiap variasi.
