package com.example.pinjemin.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pinjemin.data.daftarPeminjamanDummy
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.model.StatusPeminjaman
import com.example.pinjemin.model.label

/**
 * Layar detail peminjaman yang membaca state dari [DetailPeminjamanViewModel].
 */
@Composable
fun LayarDetailPeminjaman(
    vm: DetailPeminjamanViewModel,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by vm.uiState.collectAsState()

    LayarDetailPeminjamanKonten(
        state = state,
        onKembali = onKembali,
        modifier = modifier
    )
}

@Composable
fun LayarDetailPeminjamanKonten(
    state: DetailPeminjamanUiState,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFFF8FAFC)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            HeaderDetailPeminjaman(
                subjudul = when (state) {
                    is DetailPeminjamanUiState.Memuat -> "Memuat informasi peminjaman..."
                    is DetailPeminjamanUiState.Ditemukan -> "Peminjaman #${state.peminjaman.id}"
                    is DetailPeminjamanUiState.TidakDitemukan -> "Data tidak ditemukan"
                },
                onKembali = onKembali
            )

            when (state) {
                is DetailPeminjamanUiState.Memuat -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(color = Color(0xFF2563EB))
                            Text(
                                text = "Memuat detail peminjaman...",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = Color(0xFF64748B)
                                )
                            )
                        }
                    }
                }

                is DetailPeminjamanUiState.TidakDitemukan -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = "Peminjaman #${state.id} tidak ditemukan",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0F172A)
                                    )
                                )
                                Text(
                                    text = "Pastikan data peminjaman masih tersedia di daftar.",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = Color(0xFF64748B)
                                    )
                                )
                                Button(
                                    onClick = onKembali,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF1E3A8A)
                                    )
                                ) {
                                    Text("Kembali ke Daftar")
                                }
                            }
                        }
                    }
                }

                is DetailPeminjamanUiState.Ditemukan -> {
                    DetailPeminjamanBody(
                        peminjaman = state.peminjaman,
                        onKembali = onKembali
                    )
                }
            }
        }
    }
}

@Composable
private fun HeaderDetailPeminjaman(
    subjudul: String,
    onKembali: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF1E3A8A),
                        Color(0xFF2563EB),
                        Color(0xFF0284C7)
                    )
                )
            )
            .padding(horizontal = 8.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onKembali) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = Color.White
                )
            }

            Spacer(modifier = Modifier.width(4.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Detail Peminjaman",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                )
                Text(
                    text = subjudul,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color(0xFFE2E8F0)
                    )
                )
            }
        }
    }
}

@Composable
private fun DetailPeminjamanBody(
    peminjaman: Peminjaman,
    onKembali: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFEFF6FF)
                    ) {
                        Text(
                            text = peminjaman.buku.kategori ?: "Umum",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF1D4ED8)
                            )
                        )
                    }

                    LabelStatus(status = peminjaman.status)
                }

                Text(
                    text = peminjaman.buku.judul,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )
                )

                Text(
                    text = "Oleh ${peminjaman.buku.penulis}",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color(0xFF475569)
                    )
                )

                HorizontalDivider(color = Color(0xFFF1F5F9))

                BarisDetail(label = "ID Buku", value = "#${peminjaman.buku.id}")
                BarisDetail(label = "ISBN", value = peminjaman.buku.isbn)
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Informasi Peminjaman",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )
                )

                HorizontalDivider(color = Color(0xFFF1F5F9))

                BarisDetail(label = "Nomor Peminjaman", value = "#${peminjaman.id}")
                BarisDetail(label = "Nama Peminjam", value = peminjaman.peminjam)
                BarisDetail(label = "Tanggal Pinjam", value = peminjaman.tanggalPinjam)
                BarisDetail(
                    label = "Catatan",
                    value = peminjaman.catatan ?: "Tidak ada catatan"
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Status Pengajuan",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )
                )

                Text(
                    text = peminjaman.status.label(),
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF334155)
                    )
                )

                val penjelasan = when (val status = peminjaman.status) {
                    is StatusPeminjaman.Diajukan ->
                        "Pengajuan sedang menunggu persetujuan dari petugas perpustakaan."
                    is StatusPeminjaman.Disetujui ->
                        "Buku telah disetujui oleh ${status.petugas} dengan batas waktu peminjaman ${status.batasPinjam}."
                    is StatusPeminjaman.Ditolak ->
                        "Pengajuan belum dapat diproses karena: ${status.alasan}."
                }

                Text(
                    text = penjelasan,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color(0xFF64748B)
                    )
                )
            }
        }

        Button(
            onClick = onKembali,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1E3A8A),
                contentColor = Color.White
            )
        ) {
            Text("Kembali ke Daftar")
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun BarisDetail(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(
                color = Color(0xFF64748B),
                fontWeight = FontWeight.Medium
            ),
            modifier = Modifier.weight(0.42f)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall.copy(
                color = Color(0xFF0F172A),
                fontWeight = FontWeight.SemiBold
            ),
            modifier = Modifier.weight(0.58f)
        )
    }
}

@Preview
@Composable
private fun LayarDetailPeminjamanPreview() {
    MaterialTheme {
        LayarDetailPeminjamanKonten(
            state = DetailPeminjamanUiState.Ditemukan(daftarPeminjamanDummy.first()),
            onKembali = {}
        )
    }
}
