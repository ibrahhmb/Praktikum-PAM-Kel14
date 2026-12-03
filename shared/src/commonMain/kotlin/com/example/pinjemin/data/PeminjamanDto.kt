package com.example.pinjemin.data

import com.example.pinjemin.model.Buku
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.model.StatusPeminjaman
import kotlinx.serialization.Serializable

/**
 * Representasi JSON untuk objek buku yang dikirim dan diterima dari REST API.
 */
@Serializable
data class BukuDto(
    val id: Int = 0,
    val judul: String,
    val penulis: String,
    val isbn: String = "-",
    val kategori: String? = null
)

/**
 * Representasi JSON lengkap untuk satu data peminjaman dari server.
 */
@Serializable
data class PeminjamanDto(
    val id: Int,
    val peminjam: String,
    val buku: BukuDto,
    val tanggalPinjam: String,
    val catatan: String? = null,
    val status: String = "Diajukan",
    val batasPinjam: String? = null,
    val petugas: String? = null,
    val alasan: String? = null
)

/**
 * Payload JSON untuk membuat pengajuan peminjaman baru melalui POST.
 */
@Serializable
data class PeminjamanBaruDto(
    val peminjam: String,
    val buku: BukuDto,
    val tanggalPinjam: String,
    val catatan: String? = null,
    val status: String = "Diajukan",
    val batasPinjam: String? = null,
    val petugas: String? = null,
    val alasan: String? = null
)

fun BukuDto.keBuku(): Buku = Buku(
    id = id,
    judul = judul,
    penulis = penulis,
    isbn = isbn.ifBlank { "-" },
    kategori = kategori?.takeIf { it.isNotBlank() }
)

fun Buku.keBukuDto(): BukuDto = BukuDto(
    id = id,
    judul = judul,
    penulis = penulis,
    isbn = isbn,
    kategori = kategori
)

fun PeminjamanDto.kePeminjaman(): Peminjaman {
    val statusDomain = when (status.trim().lowercase()) {
        "disetujui" -> StatusPeminjaman.Disetujui(
            batasPinjam = batasPinjam?.ifBlank { null } ?: "7 Hari",
            petugas = petugas?.ifBlank { null } ?: "Petugas Perpus"
        )
        "ditolak" -> StatusPeminjaman.Ditolak(
            alasan = alasan?.ifBlank { null } ?: "Pengajuan ditolak petugas"
        )
        else -> StatusPeminjaman.Diajukan
    }

    return Peminjaman(
        id = id,
        peminjam = peminjam,
        buku = buku.keBuku(),
        tanggalPinjam = tanggalPinjam,
        catatan = catatan?.takeIf { it.isNotBlank() },
        status = statusDomain
    )
}

fun Peminjaman.kePeminjamanBaruDto(): PeminjamanBaruDto = when (val st = status) {
    StatusPeminjaman.Diajukan -> PeminjamanBaruDto(
        peminjam = peminjam,
        buku = buku.keBukuDto(),
        tanggalPinjam = tanggalPinjam,
        catatan = catatan,
        status = "Diajukan"
    )
    is StatusPeminjaman.Disetujui -> PeminjamanBaruDto(
        peminjam = peminjam,
        buku = buku.keBukuDto(),
        tanggalPinjam = tanggalPinjam,
        catatan = catatan,
        status = "Disetujui",
        batasPinjam = st.batasPinjam,
        petugas = st.petugas
    )
    is StatusPeminjaman.Ditolak -> PeminjamanBaruDto(
        peminjam = peminjam,
        buku = buku.keBukuDto(),
        tanggalPinjam = tanggalPinjam,
        catatan = catatan,
        status = "Ditolak",
        alasan = st.alasan
    )
}
