package com.example.pinjemin.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pinjemin.model.Peminjaman

/**
 * Pembungkus tampilan beranda yang menampilkan tiga keadaan dari [DaftarPeminjamanUiState]:
 * Memuat, Berhasil (memakai ulang [LayarDaftarPeminjaman] tanpa modifikasi), dan Gagal ([PesanGagal]).
 */
@Composable
fun DaftarPeminjamanScreen(
    state: DaftarPeminjamanUiState,
    onCobaLagi: () -> Unit,
    onPilihPeminjaman: (Peminjaman) -> Unit,
    onTambahPeminjaman: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (state) {
        DaftarPeminjamanUiState.Memuat -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(color = Color(0xFF1E3A8A))
                    Text(
                        text = "Memuat daftar peminjaman...",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color(0xFF64748B),
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }

        is DaftarPeminjamanUiState.Berhasil -> {
            LayarDaftarPeminjaman(
                semua = state.daftar,
                onPilihPeminjaman = onPilihPeminjaman,
                onTambahPeminjaman = onTambahPeminjaman,
                modifier = modifier
            )
        }

        is DaftarPeminjamanUiState.Gagal -> {
            PesanGagal(
                pesan = state.pesan,
                onCobaLagi = onCobaLagi,
                modifier = modifier
            )
        }
    }
}
