package com.example.pinjemin.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pinjemin.data.Sumber
import com.example.pinjemin.data.SumberPeminjamanOffline
import com.example.pinjemin.data.SumberPeminjamanPalsu
import com.example.pinjemin.data.pesanUntuk
import com.example.pinjemin.model.Buku
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.model.StatusPeminjaman
import com.example.pinjemin.platform.HasilFoto
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel untuk mengelola state form tambah peminjaman dan mengirimnya melalui [Sumber].
 */
class FormPeminjamanViewModel(
    val sumber: Sumber<Peminjaman> = SumberPeminjamanPalsu()
) : ViewModel() {

    val daftarPeminjaman: StateFlow<List<Peminjaman>> =
        (sumber as? SumberPeminjamanPalsu)?.daftar ?: MutableStateFlow(emptyList())

    private val _uiState = MutableStateFlow(FormPeminjamanUiState())
    val uiState: StateFlow<FormPeminjamanUiState> = _uiState.asStateFlow()

    init {
        if (sumber is SumberPeminjamanOffline) {
            sumber.ambilDraf()?.let { draf ->
                _uiState.value = FormPeminjamanUiState(
                    namaPeminjam = draf.namaPeminjam,
                    judulBuku = draf.judulBuku,
                    penulisBuku = draf.penulisBuku,
                    isbnBuku = draf.isbn,
                    kategoriBuku = draf.kategori,
                    tanggalPinjam = draf.tanggalPinjam,
                    catatan = draf.catatan
                )
            }
        }
    }

    private fun simpanDrafJikaOffline() {
        if (sumber is SumberPeminjamanOffline) {
            val s = _uiState.value
            sumber.simpanDraf(
                namaPeminjam = s.namaPeminjam,
                judulBuku = s.judulBuku,
                penulisBuku = s.penulisBuku,
                isbn = s.isbnBuku,
                kategori = s.kategoriBuku,
                tanggalPinjam = s.tanggalPinjam,
                catatan = s.catatan
            )
        }
    }

    fun ubahNamaPeminjam(teks: String) {
        _uiState.update { it.copy(namaPeminjam = teks, pesan = null) }
        simpanDrafJikaOffline()
    }

    fun ubahJudulBuku(teks: String) {
        _uiState.update { it.copy(judulBuku = teks.take(80), pesan = null) }
        simpanDrafJikaOffline()
    }

    fun ubahPenulisBuku(teks: String) {
        _uiState.update { it.copy(penulisBuku = teks, pesan = null) }
        simpanDrafJikaOffline()
    }

    fun ubahIsbnBuku(teks: String) {
        _uiState.update { it.copy(isbnBuku = teks, pesan = null) }
        simpanDrafJikaOffline()
    }

    fun ubahKategoriBuku(teks: String) {
        _uiState.update { it.copy(kategoriBuku = teks, pesan = null) }
        simpanDrafJikaOffline()
    }

    fun ubahTanggalPinjam(teks: String) {
        _uiState.update { it.copy(tanggalPinjam = teks, pesan = null) }
        simpanDrafJikaOffline()
    }

    fun ubahCatatan(teks: String) {
        _uiState.update { it.copy(catatan = teks, pesan = null) }
        simpanDrafJikaOffline()
    }

    fun resetPesan() {
        _uiState.update { it.copy(pesan = null) }
    }

    fun tanganiHasilFoto(hasil: HasilFoto) {
        when (hasil) {
            is HasilFoto.Berhasil -> _uiState.update {
                it.copy(
                    labelFoto = hasil.labelFoto,
                    izinKameraDitolak = false,
                    pesan = null
                )
            }
            HasilFoto.Ditolak -> _uiState.update {
                it.copy(
                    izinKameraDitolak = true,
                    pesan = "Izin kamera ditolak. Pengajuan tetap bisa dikirim tanpa foto buku."
                )
            }
            HasilFoto.Dibatalkan -> Unit
        }
    }

    /**
     * Memvalidasi state form lalu mengirim peminjaman baru melalui [viewModelScope].
     * Bila gagal karena kesalahan jaringan, isi form dipertahankan dan pesan error ditampilkan.
     */
    fun simpan(
        onBerhasil: () -> Unit = {},
        onTersimpan: (Peminjaman) -> Unit = {}
    ) {
        if (!_uiState.value.bisaSimpan) {
            _uiState.update {
                it.copy(pesan = "Lengkapi nama peminjam, judul buku, penulis, dan tanggal pinjam.")
            }
            return
        }

        viewModelScope.launch {
            val hasil = prosesSimpan()
            if (hasil != null) {
                onTersimpan(hasil)
                onBerhasil()
            }
        }
    }

    internal suspend fun prosesSimpan(): Peminjaman? {
        val state = _uiState.value
        if (!state.bisaSimpan) return null

        _uiState.update { it.copy(sedangMenyimpan = true, pesan = null) }

        val kandidat = Peminjaman(
            id = 0,
            peminjam = state.namaPeminjam.trim(),
            buku = Buku(
                id = 0,
                judul = state.judulBuku.trim(),
                penulis = state.penulisBuku.trim(),
                isbn = state.isbnBuku.trim().ifBlank { "-" },
                kategori = state.kategoriBuku.trim().takeIf { it.isNotEmpty() }
            ),
            tanggalPinjam = state.tanggalPinjam.trim(),
            catatan = state.catatan.trim().takeIf { it.isNotEmpty() },
            status = StatusPeminjaman.Diajukan
        )

        return try {
            val peminjamanBaru = sumber.kirim(kandidat)
            if (sumber is SumberPeminjamanOffline) {
                sumber.hapusDraf()
            }
            _uiState.value = FormPeminjamanUiState(
                pesan = "Peminjaman #${peminjamanBaru.id} berhasil diajukan"
            )
            peminjamanBaru
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _uiState.update {
                it.copy(
                    sedangMenyimpan = false,
                    pesan = pesanUntuk(e)
                )
            }
            null
        }
    }
}
