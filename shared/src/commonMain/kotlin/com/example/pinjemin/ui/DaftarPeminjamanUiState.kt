package com.example.pinjemin.ui

import com.example.pinjemin.model.Peminjaman

/**
 * Tiga keadaan tampilan utama daftar peminjaman saat memuat data dari REST API.
 */
sealed interface DaftarPeminjamanUiState {
    data object Memuat : DaftarPeminjamanUiState
    data class Berhasil(
        val daftar: List<Peminjaman>,
        val pesanOffline: String? = null
    ) : DaftarPeminjamanUiState
    data class Gagal(val pesan: String) : DaftarPeminjamanUiState
}
