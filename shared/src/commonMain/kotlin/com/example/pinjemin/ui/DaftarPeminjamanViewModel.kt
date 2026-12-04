package com.example.pinjemin.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pinjemin.data.Sumber
import com.example.pinjemin.data.SumberPeminjamanOffline
import com.example.pinjemin.data.pesanUntuk
import com.example.pinjemin.model.Peminjaman
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel yang memuat daftar peminjaman dari [Sumber] dan mengelola tiga state UI:
 * [DaftarPeminjamanUiState.Memuat], [DaftarPeminjamanUiState.Berhasil], dan [DaftarPeminjamanUiState.Gagal].
 */
class DaftarPeminjamanViewModel(
    private val sumber: Sumber<Peminjaman>,
    autoMuat: Boolean = true
) : ViewModel() {

    private val _state = MutableStateFlow<DaftarPeminjamanUiState>(DaftarPeminjamanUiState.Memuat)
    val state: StateFlow<DaftarPeminjamanUiState> = _state.asStateFlow()

    init {
        if (autoMuat) {
            if (sumber is SumberPeminjamanOffline) {
                viewModelScope.launch {
                    sumber.pantauSemua().collect { daftar ->
                        if (daftar.isNotEmpty()) {
                            val pesanLama = (_state.value as? DaftarPeminjamanUiState.Berhasil)?.pesanOffline
                            _state.value = DaftarPeminjamanUiState.Berhasil(daftar, pesanLama)
                        }
                    }
                }
            }
            muat()
        }
    }

    /**
     * Memulai pengambilan daftar peminjaman secara asinkron dari server.
     */
    fun muat() {
        viewModelScope.launch {
            prosesMuat()
        }
    }

    internal suspend fun prosesMuat() {
        if (sumber is SumberPeminjamanOffline) {
            val lokalAwal = sumber.semua()
            if (lokalAwal.isEmpty()) {
                _state.value = DaftarPeminjamanUiState.Memuat
            }
            try {
                sumber.segarkan()
                val terbaru = sumber.semua()
                _state.value = DaftarPeminjamanUiState.Berhasil(terbaru, pesanOffline = null)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                val lokal = sumber.semua()
                if (lokal.isNotEmpty()) {
                    _state.value = DaftarPeminjamanUiState.Berhasil(
                        daftar = lokal,
                        pesanOffline = "Mode offline: ${pesanUntuk(e)}"
                    )
                } else {
                    _state.value = DaftarPeminjamanUiState.Gagal(pesanUntuk(e))
                }
            }
            return
        }

        _state.value = DaftarPeminjamanUiState.Memuat
        try {
            val data = sumber.semua()
            _state.value = DaftarPeminjamanUiState.Berhasil(data)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _state.value = DaftarPeminjamanUiState.Gagal(pesanUntuk(e))
        }
    }

    /**
     * Menyisipkan atau memperbarui item yang baru dikirim ke daftar saat berada pada state Berhasil.
     */
    fun sisipkanAtauPerbarui(peminjaman: Peminjaman) {
        _state.update { current ->
            when (current) {
                is DaftarPeminjamanUiState.Berhasil -> {
                    val diperbarui = current.daftar.filterNot { it.id == peminjaman.id } + peminjaman
                    DaftarPeminjamanUiState.Berhasil(diperbarui)
                }
                else -> current
            }
        }
    }
}
