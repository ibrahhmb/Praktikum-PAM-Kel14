package com.example.pinjemin.data

import com.example.pinjemin.model.Buku
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.model.StatusPeminjaman
import kotlinx.serialization.Serializable

/**
 * Representasi JSON dari endpoint `/posts` JSONPlaceholder yang dipetakan ke domain [Peminjaman].
 */
@Serializable
data class PeminjamanDto(
    val id: Int,
    val userId: Int = 1,
    val title: String,
    val body: String = ""
)

/**
 * Payload JSON untuk membuat pengajuan peminjaman baru melalui POST `/posts`.
 */
@Serializable
data class PeminjamanBaruDto(
    val userId: Int = 1,
    val title: String,
    val body: String = ""
)

fun PeminjamanDto.kePeminjaman(): Peminjaman {
    val statusDomain = when (id % 3) {
        1 -> StatusPeminjaman.Disetujui(
            batasPinjam = "7 Hari",
            petugas = "Petugas Perpus"
        )
        2 -> StatusPeminjaman.Diajukan
        else -> StatusPeminjaman.Ditolak(
            alasan = "Stok buku sedang habis dipinjam"
        )
    }

    val judulBuku = title.trim().replaceFirstChar { it.uppercase() }

    return Peminjaman(
        id = id,
        peminjam = "Anggota #$userId",
        buku = Buku(
            id = 100 + id,
            judul = judulBuku,
            penulis = "Koleksi Perpustakaan #$userId",
            isbn = "978-602-0001-${id.toString().padStart(2, '0')}",
            kategori = "Umum"
        ),
        tanggalPinjam = "2026-12-04",
        catatan = body.trim().takeIf { it.isNotEmpty() },
        status = statusDomain
    )
}

fun Peminjaman.kePeminjamanBaruDto(): PeminjamanBaruDto = PeminjamanBaruDto(
    userId = 1,
    title = buku.judul,
    body = catatan ?: "Peminjam: $peminjam"
)
