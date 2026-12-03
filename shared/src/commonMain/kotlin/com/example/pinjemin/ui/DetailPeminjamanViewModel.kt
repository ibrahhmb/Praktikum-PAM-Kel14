package com.example.pinjemin.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pinjemin.data.Sumber
import com.example.pinjemin.data.SumberPeminjamanPalsu
import com.example.pinjemin.model.Peminjaman
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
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
 * ViewModel layar detail yang memuat data peminjaman secara mandiri dari [Sumber]
 * berdasarkan [id].
 */
class DetailPeminjamanViewModel(
    id: Int,
    sumber: Sumber<Peminjaman>,
    cadangan: Peminjaman? = null
) : ViewModel() {

    private val aliranDetail: Flow<DetailPeminjamanUiState> =
        if (sumber is SumberPeminjamanPalsu) {
            sumber.pantauDetail(id).map { peminjaman ->
                if (peminjaman != null) {
                    DetailPeminjamanUiState.Ditemukan(peminjaman)
                } else {
                    DetailPeminjamanUiState.TidakDitemukan(id)
                }
            }
        } else {
            flow {
                emit(DetailPeminjamanUiState.Memuat)
                val hasil = try {
                    DetailPeminjamanUiState.Ditemukan(sumber.ambil(id))
                } catch (e: CancellationException) {
                    throw e
                } catch (_: Exception) {
                    cadangan?.let { DetailPeminjamanUiState.Ditemukan(it) }
                        ?: DetailPeminjamanUiState.TidakDitemukan(id)
                }
                emit(hasil)
            }
        }

    val uiState: StateFlow<DetailPeminjamanUiState> = aliranDetail.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DetailPeminjamanUiState.Memuat
    )
}
