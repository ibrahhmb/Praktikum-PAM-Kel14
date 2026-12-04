package com.example.pinjemin.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneNotNull
import com.example.pinjemin.db.DrafEntity
import com.example.pinjemin.db.PeminjamanEntity
import com.example.pinjemin.db.PinjeminDatabase
import com.example.pinjemin.model.Buku
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.model.StatusPeminjaman
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Implementasi [Sumber] offline-first menggunakan SQLDelight ([PinjeminDatabase])
 * sebagai sumber kebenaran lokal dan [PeminjamanApi] untuk sinkronisasi jaringan.
 */
class SumberPeminjamanOffline(
    private val db: PinjeminDatabase,
    private val api: PeminjamanApi
) : Sumber<Peminjaman> {

    private val queries = db.peminjamanQueries
    private val drafQueries = db.drafQueries

    fun pantauSemua(): Flow<List<Peminjaman>> =
        queries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftar -> daftar.map { it.keDomain() } }

    suspend fun segarkan() {
        val dariApi = api.semua().map { it.kePeminjaman() }
        db.transaction {
            queries.hapusSemua()
            dariApi.forEach { simpanKeDb(it) }
        }
    }

    override suspend fun semua(): List<Peminjaman> =
        queries.semua().executeAsList().map { it.keDomain() }

    override suspend fun ambil(id: Int): Peminjaman {
        val lokal = queries.byId(id.toLong()).executeAsOneOrNull()?.keDomain()
        if (lokal != null) return lokal
        val dariApi = api.ambil(id).kePeminjaman()
        simpanKeDb(dariApi)
        return dariApi
    }

    override fun pantau(id: Int): Flow<Peminjaman> =
        queries.byId(id.toLong())
            .asFlow()
            .mapToOneNotNull(Dispatchers.Default)
            .map { it.keDomain() }

    override suspend fun kirim(baru: Peminjaman): Peminjaman {
        val tersimpan = api.kirim(baru.kePeminjamanBaruDto()).kePeminjaman()
        simpanKeDb(tersimpan)
        return tersimpan
    }

    fun simpanDraf(
        namaPeminjam: String,
        judulBuku: String,
        penulisBuku: String,
        isbn: String,
        kategori: String,
        tanggalPinjam: String,
        catatan: String
    ) {
        drafQueries.simpan(
            namaPeminjam = namaPeminjam,
            judulBuku = judulBuku,
            penulisBuku = penulisBuku,
            isbn = isbn,
            kategori = kategori,
            tanggalPinjam = tanggalPinjam,
            catatan = catatan
        )
    }

    fun ambilDraf(): DrafEntity? =
        drafQueries.ambil().executeAsOneOrNull()

    fun hapusDraf() {
        drafQueries.hapus()
    }

    private fun simpanKeDb(item: Peminjaman) {
        val (statusTipe, batasPinjam, petugas, alasan) = when (val s = item.status) {
            is StatusPeminjaman.Disetujui -> StatusDb("DISETUJUI", s.batasPinjam, s.petugas, null)
            is StatusPeminjaman.Ditolak -> StatusDb("DITOLAK", null, null, s.alasan)
            StatusPeminjaman.Diajukan -> StatusDb("DIAJUKAN", null, null, null)
        }
        queries.simpan(
            id = item.id.toLong(),
            peminjam = item.peminjam,
            bukuId = item.buku.id.toLong(),
            judulBuku = item.buku.judul,
            penulisBuku = item.buku.penulis,
            isbnBuku = item.buku.isbn,
            kategoriBuku = item.buku.kategori,
            tanggalPinjam = item.tanggalPinjam,
            catatan = item.catatan,
            statusTipe = statusTipe,
            batasPinjam = batasPinjam,
            petugas = petugas,
            alasan = alasan
        )
    }

    private data class StatusDb(
        val tipe: String,
        val batasPinjam: String?,
        val petugas: String?,
        val alasan: String?
    )
}

private fun PeminjamanEntity.keDomain(): Peminjaman {
    val statusDomain = when (statusTipe) {
        "DISETUJUI" -> StatusPeminjaman.Disetujui(
            batasPinjam = batasPinjam ?: "7 Hari",
            petugas = petugas ?: "Petugas Perpus"
        )
        "DITOLAK" -> StatusPeminjaman.Ditolak(
            alasan = alasan ?: "Pengajuan ditolak petugas"
        )
        else -> StatusPeminjaman.Diajukan
    }
    return Peminjaman(
        id = id.toInt(),
        peminjam = peminjam,
        buku = Buku(
            id = bukuId.toInt(),
            judul = judulBuku,
            penulis = penulisBuku,
            isbn = isbnBuku,
            kategori = kategoriBuku
        ),
        tanggalPinjam = tanggalPinjam,
        catatan = catatan,
        status = statusDomain
    )
}
