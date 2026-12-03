package com.example.pinjemin.data

import com.example.pinjemin.model.Buku
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.model.StatusPeminjaman

/**
 * Daftar data dummy peminjaman buku perpustakaan (12 data contoh)
 * untuk kebutuhan tampilan daftar di Pertemuan 3.
 */
val daftarPeminjamanDummy: List<Peminjaman> = listOf(
    Peminjaman(
        id = 1,
        peminjam = "Budi Santoso",
        buku = Buku(
            id = 101,
            judul = "Pemrograman Kotlin Multiplatform",
            penulis = "Jane Doe",
            isbn = "978-602-0001-01-1",
            kategori = "Teknologi"
        ),
        tanggalPinjam = "2026-11-20",
        catatan = "Referensi praktikum PAM",
        status = StatusPeminjaman.Disetujui(
            batasPinjam = "7 Hari",
            petugas = "Ibu Sari"
        )
    ),
    Peminjaman(
        id = 2,
        peminjam = "Siti Aminah",
        buku = Buku(
            id = 102,
            judul = "Clean Architecture",
            penulis = "Robert C. Martin",
            isbn = "978-013-4494-16-6",
            kategori = "Rekayasa Perangkat Lunak"
        ),
        tanggalPinjam = "2026-11-21",
        catatan = null,
        status = StatusPeminjaman.Disetujui(
            batasPinjam = "14 Hari",
            petugas = "Pak Hendra"
        )
    ),
    Peminjaman(
        id = 3,
        peminjam = "Rizky Pratama",
        buku = Buku(
            id = 103,
            judul = "Algoritma dan Struktur Data",
            penulis = "Rinaldi Munir",
            isbn = "978-602-1514-88-7",
            kategori = "Ilmu Komputer"
        ),
        tanggalPinjam = "2026-11-22",
        catatan = "Persiapan ujian tengah semester",
        status = StatusPeminjaman.Ditolak(
            alasan = "Stok buku sedang habis dipinjam"
        )
    ),
    Peminjaman(
        id = 4,
        peminjam = "Nadia Putri",
        buku = Buku(
            id = 104,
            judul = "Desain Antarmuka Pengguna Modern",
            penulis = "Don Norman",
            isbn = "978-046-5050-65-9",
            kategori = "UI/UX"
        ),
        tanggalPinjam = "2026-11-24",
        catatan = "Bahan tugas besar desain",
        status = StatusPeminjaman.Disetujui(
            batasPinjam = "7 Hari",
            petugas = "Ibu Sari"
        )
    ),
    Peminjaman(
        id = 5,
        peminjam = "Fajar Nugroho",
        buku = Buku(
            id = 105,
            judul = "Basis Data Relasional",
            penulis = "Abdul Kadir",
            isbn = "978-979-2951-20-2",
            kategori = null
        ),
        tanggalPinjam = "2026-11-25",
        catatan = null,
        status = StatusPeminjaman.Diajukan
    ),
    Peminjaman(
        id = 6,
        peminjam = "Dewi Lestari",
        buku = Buku(
            id = 106,
            judul = "Jaringan Komputer Dasar",
            penulis = "Andrew S. Tanenbaum",
            isbn = "978-013-2126-95-3",
            kategori = "Jaringan"
        ),
        tanggalPinjam = "2026-11-26",
        catatan = "Dipinjam untuk studi kelompok",
        status = StatusPeminjaman.Disetujui(
            batasPinjam = "10 Hari",
            petugas = "Pak Hendra"
        )
    ),
    Peminjaman(
        id = 7,
        peminjam = "Andi Wijaya",
        buku = Buku(
            id = 107,
            judul = "Kecerdasan Buatan Praktis",
            penulis = "Stuart Russell",
            isbn = "978-013-4610-99-3",
            kategori = "AI & Data"
        ),
        tanggalPinjam = "2026-11-28",
        catatan = "Riset tugas akhir",
        status = StatusPeminjaman.Ditolak(
            alasan = "Melebihi batas maksimal 3 buku aktif"
        )
    ),
    Peminjaman(
        id = 8,
        peminjam = "Putra Mahendra",
        buku = Buku(
            id = 108,
            judul = "Jetpack Compose untuk Pemula",
            penulis = "Thomas Künneth",
            isbn = "978-180-3240-11-4",
            kategori = "Mobile"
        ),
        tanggalPinjam = "2026-11-29",
        catatan = "Mengikuti modul Pertemuan 3",
        status = StatusPeminjaman.Diajukan
    ),
    Peminjaman(
        id = 9,
        peminjam = "Aulia Rahma",
        buku = Buku(
            id = 109,
            judul = "Sistem Operasi Modern",
            penulis = "Abraham Silberschatz",
            isbn = "978-111-9456-33-9",
            kategori = "Sistem"
        ),
        tanggalPinjam = "2026-11-30",
        catatan = null,
        status = StatusPeminjaman.Disetujui(
            batasPinjam = "7 Hari",
            petugas = "Ibu Sari"
        )
    ),
    Peminjaman(
        id = 10,
        peminjam = "Galih Permana",
        buku = Buku(
            id = 110,
            judul = "Keamanan Aplikasi Web & Mobile",
            penulis = "Tanya Janca",
            isbn = "978-111-9687-35-1",
            kategori = "Keamanan Siber"
        ),
        tanggalPinjam = "2026-12-01",
        catatan = "Audit keamanan proyek",
        status = StatusPeminjaman.Diajukan
    ),
    Peminjaman(
        id = 11,
        peminjam = "Tari Kusuma",
        buku = Buku(
            id = 111,
            judul = "Refactoring Kode Bersih",
            penulis = "Martin Fowler",
            isbn = "978-013-4757-59-9",
            kategori = "Rekayasa Perangkat Lunak"
        ),
        tanggalPinjam = "2026-12-02",
        catatan = "Bacaan akhir pekan",
        status = StatusPeminjaman.Disetujui(
            batasPinjam = "7 Hari",
            petugas = "Pak Hendra"
        )
    ),
    Peminjaman(
        id = 12,
        peminjam = "Bagas Saputra",
        buku = Buku(
            id = 112,
            judul = "Dasar-Dasar Coroutines dan Flow",
            penulis = "Marcin Moskala",
            isbn = "978-839-6120-45-8",
            kategori = "Teknologi"
        ),
        tanggalPinjam = "2026-12-03",
        catatan = "Pengajuan terbaru hari ini",
        status = StatusPeminjaman.Diajukan
    )
)
