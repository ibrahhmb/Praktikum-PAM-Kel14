package com.example.pinjemin.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pinjemin.data.SumberPeminjamanPalsu
import com.example.pinjemin.model.Peminjaman
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * State tampilan untuk layar detail satu peminjaman buku.
 */
sealed interface DetailPeminjamanUiState {
    data object Memuat : DetailPeminjamanUiState
    data class Ditemukan(val peminjaman: Peminjaman) : DetailPeminjamanUiState
    data class TidakDitemukan(val id: Int) : DetailPeminjamanUiState
}

/**
 * ViewModel layar detail yang memuat data peminjaman secara mandiri dari [SumberPeminjamanPalsu]
 * berdasarkan [id].
 */
class DetailPeminjamanViewModel(
    id: Int,
    sumber: SumberPeminjamanPalsu
) : ViewModel() {

    val uiState: StateFlow<DetailPeminjamanUiState> = sumber.pantauDetail(id)
        .map { peminjaman ->
            if (peminjaman != null) {
                DetailPeminjamanUiState.Ditemukan(peminjaman)
            } else {
                DetailPeminjamanUiState.TidakDitemukan(id)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailPeminjamanUiState.Memuat
        )
}
