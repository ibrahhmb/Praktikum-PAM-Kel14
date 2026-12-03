package com.example.pinjemin.data

import com.example.pinjemin.model.Buku
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.model.StatusPeminjaman
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

/**
 * Sumber data palsu yang menyimpan daftar peminjaman di dalam [MutableStateFlow]
 * sehingga perubahan data otomatis terpantau oleh UI.
 */
class SumberPeminjamanPalsu(
    dataAwal: List<Peminjaman> = daftarPeminjamanDummy
) : Sumber<Peminjaman> {

    private val _daftar = MutableStateFlow(dataAwal)
    val daftar: StateFlow<List<Peminjaman>> = _daftar.asStateFlow()

    /**
     * Menambahkan peminjaman baru ke dalam [_daftar] dengan ID berurutan
     * dan status awal [StatusPeminjaman.Diajukan].
     */
    fun tambah(
        peminjam: String,
        judulBuku: String,
        penulisBuku: String,
        isbnBuku: String,
        kategoriBuku: String?,
        tanggalPinjam: String,
        catatan: String?
    ): Peminjaman {
        val idBaru = (_daftar.value.maxOfOrNull { it.id } ?: 0) + 1
        val idBukuBaru = (_daftar.value.maxOfOrNull { it.buku.id } ?: 100) + 1

        val peminjamanBaru = Peminjaman(
            id = idBaru,
            peminjam = peminjam.trim(),
            buku = Buku(
                id = idBukuBaru,
                judul = judulBuku.trim(),
                penulis = penulisBuku.trim(),
                isbn = isbnBuku.trim().ifBlank { "-" },
                kategori = kategoriBuku?.trim()?.takeIf { it.isNotEmpty() }
            ),
            tanggalPinjam = tanggalPinjam.trim(),
            catatan = catatan?.trim()?.takeIf { it.isNotEmpty() },
            status = StatusPeminjaman.Diajukan
        )

        _daftar.update { it + peminjamanBaru }
        return peminjamanBaru
    }

    /**
     * Memantau detail satu peminjaman berdasarkan [id] dari [_daftar].
     * Mengembalikan null jika data dengan [id] tersebut tidak ditemukan.
     */
    fun pantauDetail(id: Int): Flow<Peminjaman?> = flow {
        delay(250)
        emitAll(daftar.map { list -> list.find { it.id == id } })
    }

    override suspend fun semua(): List<Peminjaman> = _daftar.value

    override suspend fun kirim(baru: Peminjaman): Peminjaman = tambah(
        peminjam = baru.peminjam,
        judulBuku = baru.buku.judul,
        penulisBuku = baru.buku.penulis,
        isbnBuku = baru.buku.isbn,
        kategoriBuku = baru.buku.kategori,
        tanggalPinjam = baru.tanggalPinjam,
        catatan = baru.catatan
    )

    override suspend fun ambil(id: Int): Peminjaman {
        delay(1000)
        return _daftar.value.find { it.id == id } ?: Peminjaman(
            id = id,
            peminjam = "Saya Santoso",
            buku = Buku(
                id = 1,
                judul = "Pemrograman Kotlin Multiplatform",
                penulis = "Jane Doe",
                isbn = "978-602-0000-00-0",
                kategori = "Teknologi"
            ),
            tanggalPinjam = "2026-11-08",
            catatan = "Dipinjam untuk tugas praktikum",
            status = StatusPeminjaman.Diajukan
        )
    }

    override fun pantau(id: Int): Flow<Peminjaman> = flow {
        val peminjamanAwal = ambil(id)
        emit(peminjamanAwal.copy(status = StatusPeminjaman.Diajukan))
        delay(1500)
        emit(peminjamanAwal.copy(status = StatusPeminjaman.Disetujui("7 Hari", "Petugas Perpus")))
    }

    fun pantauStatus(id: Int): Flow<StatusPeminjaman> = flow {
        emit(StatusPeminjaman.Diajukan)
        delay(1500)
        emit(StatusPeminjaman.Disetujui("7 Hari", "Petugas Perpus"))
    }
}
