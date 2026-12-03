# PAM - Kelompok 14

Tema Kelompok = Peminjaman Buku Perpustakaan  

| Nama                     | NIM       |
| :----------------------- | :-------- |
| Deva Hafid Chairul Fani  | 123140026 |
| Ibrahim Budi Satria      | 123140097 |
| Ariq Ramadhinov Ronny    | 123140105 |
| Hezkiel Rajani Aritonang | 123140118 |
| Sahiva Syamdo Vinoza     | 123140194 |

## Progress Kelompok

### Minggu 1
- init repo  
- Halaman berisikan anggota kelompok

### Minggu 2
| Nama                     | Bagian Dikerjakan                                              |
| :----------------------- |:---------------------------------------------------------------|
| Deva Hafid Chairul Fani  | Implementasi SumberPinjamanPalsu, delay, dan flow.             |
| Ibrahim Budi Satria      | Membuat class Buku dan sealed class StatusPeminjaman.          |
| Ariq Ramadhinov Ronny    | Membuat generic interface sumber dan coroutine error handling. |
| Hezkiel Rajani Aritonang | Menambahkan pengujian flow dan membuktikan eksekusi konsol     |
| Sahiva Syamdo Vinoza     | Membuat data class Peminjaman dan fungsi ekstensi              |

Output Console :  
![Output Console](Screenshots/Console%20Output%20-%20P2.png)

### Minggu 3
| Nama                     | Bagian Dikerjakan                                                                        |
| :----------------------- | :--------------------------------------------------------------------------------------- |
| Deva Hafid Chairul Fani  | Membuat 12 data dummy peminjaman buku perpustakaan (`DataDummyPeminjaman.kt`).           |
| Ibrahim Budi Satria      | Membuat komponen `LabelStatus` untuk `sealed class StatusPeminjaman` (`LabelStatus.kt`). |
| Ariq Ramadhinov Ronny    | Membuat komponen kartu entitas `KartuPeminjaman` (`KartuPeminjaman.kt`).                 |
| Sahiva Syamdo Vinoza     | Membuat `LayarDaftarPeminjaman` (`LazyColumn`, pengolahan koleksi, dan FAB tambah data). |
| Hezkiel Rajani Aritonang | Menghubungkan `App.kt` ke layar daftar dan menambahkan unit test (`DaftarPeminjamanTest`). |

Tangkapan Layar Aplikasi (Android) :

<img src="Screenshots/Layar%20Daftar%20Peminjaman%20-%20P3.png" alt="Layar Daftar Peminjaman" width="300" />

### Minggu 4
| Nama                     | Bagian Dikerjakan                                                                                              |
| :----------------------- | :------------------------------------------------------------------------------------------------------------- |
| Deva Hafid Chairul Fani  | Menyimpan daftar peminjaman dalam `MutableStateFlow` dan menambah fungsi `tambah` di `SumberPeminjamanPalsu`.  |
| Ibrahim Budi Satria      | Membuat `FormPeminjamanUiState` dengan kolom peminjaman buku dan validasi terhitung `bisaSimpan`.              |
| Ariq Ramadhinov Ronny    | Membuat `FormPeminjamanViewModel` (`MutableStateFlow` private, `StateFlow` publik, dan validasi sebelum simpan). |
| Sahiva Syamdo Vinoza     | Membuat komponen stateless `KolomTeks` yang dipakai ulang dan layar `FormPeminjamanScreen`.                    |
| Hezkiel Rajani Aritonang | Menghubungkan FAB ke form dan daftar reaktif di `App.kt` serta menambahkan unit test (`FormPeminjamanTest`).   |

Tangkapan Layar Aplikasi (Android) :

| Form Tambah Peminjaman | Daftar Setelah Data Ditambah |
| :---: | :---: |
| <img src="Screenshots/Form%20Peminjaman%20-%20P4.png" alt="Form Tambah Peminjaman" width="280" /> | <img src="Screenshots/Daftar%20Setelah%20Tambah%20-%20P4.png" alt="Daftar Setelah Data Ditambah" width="280" /> |
