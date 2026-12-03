package com.example.pinjemin.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pinjemin.data.SumberPeminjamanPalsu
import com.example.pinjemin.model.Peminjaman
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel untuk mengelola state form tambah peminjaman dan menyimpannya ke [SumberPeminjamanPalsu].
 */
class FormPeminjamanViewModel(
    private val sumber: SumberPeminjamanPalsu = SumberPeminjamanPalsu()
) : ViewModel() {

    val daftarPeminjaman: StateFlow<List<Peminjaman>> = sumber.daftar

    private val _uiState = MutableStateFlow(FormPeminjamanUiState())
    val uiState: StateFlow<FormPeminjamanUiState> = _uiState.asStateFlow()

    fun ubahNamaPeminjam(teks: String) {
        _uiState.update { it.copy(namaPeminjam = teks, pesan = null) }
    }

    fun ubahJudulBuku(teks: String) {
        _uiState.update { it.copy(judulBuku = teks.take(80), pesan = null) }
    }

    fun ubahPenulisBuku(teks: String) {
        _uiState.update { it.copy(penulisBuku = teks, pesan = null) }
    }

    fun ubahIsbnBuku(teks: String) {
        _uiState.update { it.copy(isbnBuku = teks, pesan = null) }
    }

    fun ubahKategoriBuku(teks: String) {
        _uiState.update { it.copy(kategoriBuku = teks, pesan = null) }
    }

    fun ubahTanggalPinjam(teks: String) {
        _uiState.update { it.copy(tanggalPinjam = teks, pesan = null) }
    }

    fun ubahCatatan(teks: String) {
        _uiState.update { it.copy(catatan = teks, pesan = null) }
    }

    fun resetPesan() {
        _uiState.update { it.copy(pesan = null) }
    }

    /**
     * Memvalidasi state form lalu menyimpan peminjaman baru melalui [viewModelScope].
     */
    fun simpan(onBerhasil: () -> Unit = {}) {
        if (!_uiState.value.bisaSimpan) {
            _uiState.update {
                it.copy(pesan = "Lengkapi nama peminjam, judul buku, penulis, dan tanggal pinjam.")
            }
            return
        }

        viewModelScope.launch {
            prosesSimpan()
            onBerhasil()
        }
    }

    internal suspend fun prosesSimpan(): Peminjaman? {
        val state = _uiState.value
        if (!state.bisaSimpan) return null

        _uiState.update { it.copy(sedangMenyimpan = true, pesan = null) }
        delay(400)

        val peminjamanBaru = sumber.tambah(
            peminjam = state.namaPeminjam,
            judulBuku = state.judulBuku,
            penulisBuku = state.penulisBuku,
            isbnBuku = state.isbnBuku,
            kategoriBuku = state.kategoriBuku,
            tanggalPinjam = state.tanggalPinjam,
            catatan = state.catatan
        )

        _uiState.value = FormPeminjamanUiState(
            pesan = "Peminjaman #${peminjamanBaru.id} berhasil diajukan"
        )
        return peminjamanBaru
    }
}
