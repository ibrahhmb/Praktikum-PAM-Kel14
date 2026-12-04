package com.example.pinjemin.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
            Column(modifier = modifier.fillMaxSize()) {
                state.pesanOffline?.let { pesan ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFFEF3C7))
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = pesan,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFF92400E),
                                fontWeight = FontWeight.Medium
                            ),
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = onCobaLagi) {
                            Text(
                                text = "Segarkan",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = Color(0xFF92400E),
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                }
                LayarDaftarPeminjaman(
                    semua = state.daftar,
                    onPilihPeminjaman = onPilihPeminjaman,
                    onTambahPeminjaman = onTambahPeminjaman,
                    modifier = Modifier.weight(1f)
                )
            }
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
