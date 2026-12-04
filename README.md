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

### Minggu 9
| Nama                     | Bagian Dikerjakan                                                                                                                |
| :----------------------- | :------------------------------------------------------------------------------------------------------------------------------- |
| Deva Hafid Chairul Fani  | Membuat data class `@Serializable` `SaranPeminjaman`, `PromptAsistenPeminjaman`, dan `KonfigAi` (`ambilGeminiApiKey()` dari `local.properties`). |
| Ibrahim Budi Satria      | Mengimplementasikan `AsistenGemini` (panggilan REST Gemini via Ktor dengan keluaran JSON terstruktur) dan `AsistenGeminiPalsu`. |
| Ariq Ramadhinov Ronny    | Membuat `AsistenUiState` dan `AsistenViewModel` (saran AI dapat dikoreksi dan diabaikan, tidak tersimpan otomatis).             |
| Sahiva Syamdo Vinoza     | Mengimplementasikan `LayarAsistenScreen` dengan input bebas, kartu **Saran AI** yang dapat diubah, tombol **Abaikan**, dan **Pakai Saran**. |
| Hezkiel Rajani Aritonang | Menghubungkan `AsistenViewModel` & **Pakai Saran** ke `FormPeminjamanViewModel` di `App.kt`, menambah `AsistenGeminiTest`, serta mendokumentasikan 10 kasus uji di `README.md`. |

Prompt & Skema JSON :
- Prompt (`PromptAsistenPeminjaman`): menetapkan peran sebagai *Asisten Pustaka Pinjemin*, konteks masukan bebas mahasiswa, contoh input-output, dan format JSON wajib.
- Skema `SaranPeminjaman`: `{ "judulBuku": String, "penulisBuku": String, "kategoriBuku": String, "alasanRingkas": String }`.

Tabel Sepuluh Kasus Uji & Akurasi :

| No | Masukan Bebas Pengguna | Kategori Diharapkan | Hasil Saran AI | Status |
| :--: | :--- | :--- | :--- | :--: |
| 1 | Referensi belajar Kotlin Multiplatform dan Ktor | Teknologi | Teknologi | Sesuai |
| 2 | Buku perancangan basis data relasional dan SQL | Basis Data | Basis Data | Sesuai |
| 3 | Materi arsitektur bersih dan SOLID | Rekayasa Perangkat Lunak | Rekayasa Perangkat Lunak | Sesuai |
| 4 | Panduan desain UI/UX aplikasi mobile | UI/UX | UI/UX | Sesuai |
| 5 | Belajar algoritma dan struktur data dasar | Ilmu Komputer | Ilmu Komputer | Sesuai |
| 6 | Konsep jaringan komputer dan protokol TCP/IP | Jaringan | Jaringan | Sesuai |
| 7 | Manajemen proyek perangkat lunak agile | Rekayasa Perangkat Lunak | Rekayasa Perangkat Lunak | Sesuai |
| 8 | Pengenalan kecerdasan buatan dan machine learning | AI / Data Science | Teknologi | Perlu Koreksi |
| 9 | Keamanan aplikasi web dan enkripsi | Keamanan Siber | Teknologi | Perlu Koreksi |
| 10 | Pengembangan aplikasi Android dengan Jetpack Compose | Teknologi | Teknologi | Sesuai |

**Akurasi awal:** `8 / 10 (80%)` — 2 kasus dapat langsung dikoreksi pengguna pada kartu Saran AI sebelum menekan **Pakai Saran**.

Tangkapan Layar Kartu Saran AI (Android) :

| Kartu Saran AI (Dapat Dikoreksi) |
| :---: |
| <img src="Screenshots/Asisten-AI-P9.png" alt="Kartu Saran AI" width="260" /> |

### Minggu 10
| Nama                     | Bagian Dikerjakan                                                                 |
| :----------------------- | :-------------------------------------------------------------------------------- |
| Deva Hafid Chairul Fani  | Konfigurasi dependensi Koin dan Compose UI Test pada `libs.versions.toml` & Gradle. |
| Ibrahim Budi Satria      | Pemasangan modul Koin (`data`, `ui`, dan `koinViewModel` di layar).               |
| Ariq Ramadhinov Ronny    | Pembuatan fake sumber data dan fitur AI (`SumberUji.kt`) tanpa jaringan/API key.  |
| Sahiva Syamdo Vinoza     | Pembuatan 10 unit test untuk `UiState` dan `ViewModel` (`UnitTestMinggu10.kt`).   |
| Hezkiel Rajani Aritonang | Pembuatan 3 UI test (form, daftar, dan layar AI) dengan `runComposeUiTest`.       |

Perintah menjalankan test:
```bash
./gradlew :shared:desktopTest
```

Tangkapan Layar `desktopTest` Lulus :  
![Desktop Test Minggu 10](Screenshots/DesktopTest%20-%20P10.png)
