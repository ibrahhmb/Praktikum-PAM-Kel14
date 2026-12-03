package com.example.pinjemin.data

import com.example.pinjemin.model.Peminjaman
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * Implementasi [Sumber] yang mengambil dan mengirim data peminjaman ke REST API via [PeminjamanApi].
 */
class SumberPeminjamanJaringan(
    private val api: PeminjamanApi
) : Sumber<Peminjaman> {

    override suspend fun semua(): List<Peminjaman> =
        api.semua().map { it.kePeminjaman() }

    override suspend fun ambil(id: Int): Peminjaman =
        api.ambil(id).kePeminjaman()

    override fun pantau(id: Int): Flow<Peminjaman> = flow {
        emit(ambil(id))
    }

    override suspend fun kirim(baru: Peminjaman): Peminjaman =
        api.kirim(baru.kePeminjamanBaruDto()).kePeminjaman()
}
