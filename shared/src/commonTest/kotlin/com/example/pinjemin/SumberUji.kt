package com.example.pinjemin

import com.example.pinjemin.ai.LayananAsisten
import com.example.pinjemin.ai.SaranPeminjaman
import com.example.pinjemin.data.daftarPeminjamanDummy
import com.example.pinjemin.data.Sumber
import com.example.pinjemin.model.Peminjaman
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class SumberPeminjamanUji(
    awal: List<Peminjaman> = daftarPeminjamanDummy.take(3),
    var harusGagal: Boolean = false
) : Sumber<Peminjaman> {

    private val _daftar = MutableStateFlow(awal)

    override suspend fun semua(): List<Peminjaman> {
        if (harusGagal) error("Simulasi gagal mengambil daftar")
        return _daftar.value
    }

    override suspend fun ambil(id: Int): Peminjaman {
        if (harusGagal) error("Simulasi gagal mengambil detail #$id")
        return _daftar.value.first { it.id == id }
    }

    override fun pantau(id: Int): Flow<Peminjaman> =
        _daftar.map { list -> list.first { it.id == id } }

    override suspend fun kirim(baru: Peminjaman): Peminjaman {
        if (harusGagal) error("Simulasi gagal mengirim peminjaman")
        val tersimpan = baru.copy(id = (_daftar.value.maxOfOrNull { it.id } ?: 0) + 1)
        _daftar.value = listOf(tersimpan) + _daftar.value
        return tersimpan
    }
}

class LayananAsistenUji(
    var harusGagal: Boolean = false
) : LayananAsisten {
    override suspend fun sarankan(masukan: String): SaranPeminjaman {
        if (harusGagal) error("Simulasi gagal memanggil AI")
        return SaranPeminjaman(
            judulBuku = "Pemrograman Kotlin Multiplatform",
            penulisBuku = "Jane Doe",
            kategoriBuku = "Teknologi",
            alasanRingkas = "Sesuai untuk topik: $masukan"
        )
    }
}
