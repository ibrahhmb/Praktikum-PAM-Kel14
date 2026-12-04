package com.example.pinjemin.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pinjemin.ai.AsistenGeminiPalsu
import com.example.pinjemin.ai.LayananAsisten
import com.example.pinjemin.ai.SaranPeminjaman
import com.example.pinjemin.data.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * State UI untuk tab Asisten Pustaka AI.
 * Saran AI bersifat sementara dan dapat dikoreksi pengguna sebelum dipakai ke form.
 */
data class AsistenUiState(
    val masukan: String = "",
    val sedangMemuat: Boolean = false,
    val saran: SaranPeminjaman? = null,
    val pesanError: String? = null
)

class AsistenViewModel(
    private val layanan: LayananAsisten = AsistenGeminiPalsu()
) : ViewModel() {

    private val _uiState = MutableStateFlow(AsistenUiState())
    val uiState: StateFlow<AsistenUiState> = _uiState.asStateFlow()

    fun ubahMasukan(teks: String) {
        _uiState.update { it.copy(masukan = teks, pesanError = null) }
    }

    fun ubahJudulSaran(teks: String) {
        _uiState.update { state ->
            state.copy(saran = state.saran?.copy(judulBuku = teks))
        }
    }

    fun ubahPenulisSaran(teks: String) {
        _uiState.update { state ->
            state.copy(saran = state.saran?.copy(penulisBuku = teks))
        }
    }

    fun ubahKategoriSaran(teks: String) {
        _uiState.update { state ->
            state.copy(saran = state.saran?.copy(kategoriBuku = teks))
        }
    }

    fun abaikanSaran() {
        _uiState.update { it.copy(saran = null, pesanError = null) }
    }

    fun mintaSaran() {
        val masukan = _uiState.value.masukan.trim()
        if (masukan.isEmpty()) {
            _uiState.update { it.copy(pesanError = "Tuliskan topik atau kebutuhan buku terlebih dahulu.") }
            return
        }
        viewModelScope.launch {
            prosesMintaSaran()
        }
    }

    internal suspend fun prosesMintaSaran() {
        val masukan = _uiState.value.masukan.trim()
        _uiState.update { it.copy(sedangMemuat = true, pesanError = null) }
        try {
            val hasil = layanan.sarankan(masukan)
            _uiState.update { it.copy(sedangMemuat = false, saran = hasil) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            _uiState.update { it.copy(sedangMemuat = false, pesanError = pesanUntuk(e)) }
        }
    }
}
