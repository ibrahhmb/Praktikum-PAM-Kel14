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

### Minggu 5
| Nama                     | Bagian Dikerjakan                                                                                                                |
| :----------------------- | :------------------------------------------------------------------------------------------------------------------------------- |
| Deva Hafid Chairul Fani  | Menambahkan dependency `navigation-compose` & `serialization`, 5 rute bertipe (`Rute.kt`), serta helper `pindahTab`.             |
| Ibrahim Budi Satria      | Membuat `DetailPeminjamanViewModel`, `LayarDetailPeminjaman`, dan `pantauDetail(id)` di `SumberPeminjamanPalsu`.                 |
| Ariq Ramadhinov Ronny    | Membuat layar tab `LayarAsistenScreen` sebagai placeholder fitur AI perpustakaan untuk Pertemuan 9.                              |
| Sahiva Syamdo Vinoza     | Membuat layar tab `LayarProfilScreen` yang menampilkan ringkasan peminjaman dan profil anggota Kelompok 14.                      |
| Hezkiel Rajani Aritonang | Menghubungkan 5 layar dengan `NavHost` dan `NavigationBar` (`popUpTo`, `saveState`, `restoreState`) di `App.kt` + unit test.     |

Peta Navigasi Lima Layar :

```mermaid
flowchart TD
    subgraph BottomBar["NavigationBar (3 Tab Utama)"]
        B["RuteBeranda - Daftar Peminjaman"]
        A["RuteAsisten - Asisten Pustaka AI"]
        P["RuteProfil - Profil & Kelompok"]
    end

    B <-->|"pindahTab (popUpTo + saveState + restoreState)"| A
    A <-->|"pindahTab (popUpTo + saveState + restoreState)"| P
    B <-->|"pindahTab (popUpTo + saveState + restoreState)"| P

    B -->|"Ketuk kartu peminjaman"| D["RuteDetail(id) - Detail Peminjaman"]
    B -->|"Ketuk FAB + Pinjam"| F["RuteForm - Form Tambah Peminjaman"]
    D -->|"Tombol Kembali"| B
    F -->|"Batal / Selesai Simpan"| B
```

Tangkapan Layar Kelima Layar (Android) :

| Beranda (Daftar) | Detail Peminjaman | Form Tambah |
| :---: | :---: | :---: |
| <img src="Screenshots/Beranda%20-%20P5.jpeg" alt="Beranda" width="220" /> | <img src="Screenshots/Detail%20-%20P5.jpeg" alt="Detail Peminjaman" width="220" /> | <img src="Screenshots/Form%20-%20P5.jpeg" alt="Form Tambah" width="220" /> |

| Asisten AI | Profil |
| :---: | :---: |
| <img src="Screenshots/Asisten%20-%20P5.jpeg" alt="Asisten AI" width="220" /> | <img src="Screenshots/Profil%20-%20P5.jpeg" alt="Profil" width="220" /> |

### Minggu 6
| Nama                     | Bagian Dikerjakan                                                                                                                               |
| :----------------------- | :---------------------------------------------------------------------------------------------------------------------------------------------- |
| Deva Hafid Chairul Fani  | Menyiapkan mock REST API (`db.json` via My JSON Server), dependensi Ktor & `INTERNET` permission, `PeminjamanDto`, serta `PeminjamanApi` (GET & POST). |
| Ibrahim Budi Satria      | Membuat konfigurasi `HttpClient` (`Jaringan.kt`), pemetaan `PesanError.kt`, dan memperbarui kontrak `Sumber.kt` (`ambilSemua`, `muatUlang`, `tambah` suspend). |
| Ariq Ramadhinov Ronny    | Mengimplementasikan `SumberPeminjamanJaringan` (jaringan + fallback/state lokal) dan menyesuaikan `SumberPeminjamanPalsu`.                       |
| Sahiva Syamdo Vinoza     | Membuat `DaftarPeminjamanUiState` (Memuat, Berhasil, Gagal), `DaftarPeminjamanViewModel`, komponen `PesanGagal`, serta `DaftarPeminjamanScreen`. |
| Hezkiel Rajani Aritonang | Menghubungkan `SumberPeminjamanJaringan` & `DaftarPeminjamanViewModel` di `App.kt` (beserta penyesuaian ViewModel lain) dan menambah `JaringanPeminjamanTest`. |

REST API yang dipakai :
- Base URL: `https://jsonplaceholder.typicode.com` (endpoint `/posts` untuk GET daftar, GET detail, dan POST pengajuan)

Tangkapan Layar Keadaan Memuat & Error (Android) :

| Keadaan Memuat | Keadaan Error (Tombol Coba Lagi) |
| :---: | :---: |
| <img src="Screenshots/Memuat%20-%20P6.png" alt="Keadaan Memuat" width="260" /> | <img src="Screenshots/Error%20-%20P6.png" alt="Keadaan Error" width="260" /> |

### Minggu 7
| Nama                     | Bagian Dikerjakan                                                                                                                |
| :----------------------- | :------------------------------------------------------------------------------------------------------------------------------- |
| Deva Hafid Chairul Fani  | Menambahkan dependensi SQLDelight dan skema `.sq` (`Peminjaman.sq` dengan query `semua`, `byId`, `simpan`, `hapusSemua`, serta `Draf.sq`). |
| Ibrahim Budi Satria      | Membuat `expect`/`actual DriverFactory` untuk Android (`AndroidSqliteDriver`) dan iOS (`NativeSqliteDriver`) serta `buatDatabase()`. |
| Ariq Ramadhinov Ronny    | Mengimplementasikan `SumberPeminjamanOffline` (`pantauSemua`, `segarkan`, serta `simpanDraf`, `ambilDraf`, `hapusDraf`).          |
| Sahiva Syamdo Vinoza     | Memperbarui `DaftarPeminjamanViewModel`, `DaftarPeminjamanScreen` (banner mode offline), dan `FormPeminjamanViewModel` (draf otomatis). |
| Hezkiel Rajani Aritonang | Menghubungkan `DriverFactory` & `SumberPeminjamanOffline` di `App.kt`, `MainActivity.kt`, `MainViewController.kt`, serta menambah `OfflinePeminjamanTest`. |

Alur Offline-First :
1. `DaftarPeminjamanViewModel` mengamati tabel `PeminjamanEntity` melalui `pantauSemua()` (`Flow`) sehingga daftar langsung tampil dari database lokal.
2. `segarkan()` mengambil data terbaru dari REST API lalu menyimpannya ke SQLDelight; jika jaringan gagal (mode pesawat), daftar terakhir tetap tampil dengan banner pesan kecil di atasnya.
3. Setiap perubahan input di `FormPeminjamanViewModel` otomatis disimpan ke `DrafEntity`, dipulihkan saat form dibuka ulang, dan dihapus setelah pengajuan berhasil dikirim.

Tangkapan Layar Mode Pesawat (Android) :

|                               Daftar Saat Mode Pesawat                               |
|:------------------------------------------------------------------------------------:|
| <img src="Screenshots/Offline%20-%20P7.png" alt="Daftar Mode Pesawat" width="260" /> |

### Minggu 8
| Nama                     | Bagian Dikerjakan                                                                                                                |
| :----------------------- | :------------------------------------------------------------------------------------------------------------------------------- |
| Deva Hafid Chairul Fani  | Membuat kontrak `expect` di `commonMain` (`AmbilFoto.kt`: `HasilFoto`, `PeluncurFoto`, `rememberAmbilFoto`, `bukaPengaturanAplikasi`, `PeluncurFotoPalsu`). |
| Ibrahim Budi Satria      | Mengimplementasikan `actual rememberAmbilFoto` & `bukaPengaturanAplikasi` di `androidMain` serta menambahkan izin `CAMERA` di `AndroidManifest.xml`. |
| Ariq Ramadhinov Ronny    | Mengimplementasikan `actual rememberAmbilFoto` & `bukaPengaturanAplikasi` di `iosMain` serta menambahkan `NSCameraUsageDescription` di `Info.plist`. |
| Sahiva Syamdo Vinoza     | Mengintegrasikan tombol ambil foto opsional, pesan saat izin ditolak, dan tombol Buka Pengaturan ke `FormPeminjamanUiState`, `FormPeminjamanViewModel`, & `FormPeminjamanScreen`. |
| Hezkiel Rajani Aritonang | Menambahkan unit test `PlatformFotoTest` (skenario izin diberikan & ditolak) serta mendokumentasikan tabel pola fitur platform di `README.md`. |

Tabel Pola Fitur Platform (Kamera) :

| Aspek | Detail Implementasi |
| :--- | :--- |
| Fitur | Ambil foto sampul buku opsional saat mengajukan peminjaman |
| Kontrak `commonMain` | `expect fun rememberAmbilFoto(...)`, `expect fun bukaPengaturanAplikasi()`, `PeluncurFotoPalsu` |
| Implementasi Android | `ActivityResultContracts.RequestPermission` + `TakePicturePreview` + `Settings.ACTION_APPLICATION_DETAILS_SETTINGS` |
| Implementasi iOS | `AVCaptureDevice.requestAccessForMediaType(AVMediaTypeVideo)` + `UIApplicationOpenSettingsURLString` |
| Deklarasi Izin | `android.permission.CAMERA` (`AndroidManifest.xml`) & `NSCameraUsageDescription` (`Info.plist`) |
| Jalur Saat Izin Ditolak | Menampilkan pesan singkat + tombol **Buka Pengaturan**; pengajuan peminjaman tetap bisa dikirim tanpa foto |

Klip Pendek Fitur Kamera (Android) :

| Izin Diberikan | Izin Ditolak (Tetap Bisa Kirim + Buka Pengaturan) |
| :---: | :---: |
| <img src="Screenshots/Kamera-Diizinkan-P8.webp" alt="Izin Kamera Diberikan" width="260" /> | <img src="Screenshots/Kamera-Ditolak-P8.webp" alt="Izin Kamera Ditolak" width="260" /> |
