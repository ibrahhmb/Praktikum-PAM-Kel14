package com.example.pinjemin.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pinjemin.model.Buku
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.model.StatusPeminjaman

/**
 * Komponen kartu reusable untuk menampilkan entitas utama [Peminjaman]
 * lengkap dengan [LabelStatus] dan detail ringkas buku/status.
 */
@Composable
fun KartuPeminjaman(
    peminjaman: Peminjaman,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onKlik() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    val infoKategori = peminjaman.buku.kategori ?: "Umum"
                    Text(
                        text = "#${peminjaman.id} • $infoKategori",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF2563EB)
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = peminjaman.buku.judul,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F172A)
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = peminjaman.buku.penulis,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color(0xFF64748B)
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                LabelStatus(status = peminjaman.status)
            }

            if (!ringkas) {
                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = Color(0xFFF1F5F9))
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Peminjam: ${peminjaman.peminjam}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF334155)
                        ),
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = peminjaman.tanggalPinjam,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color(0xFF64748B)
                        )
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                val keteranganStatus = when (val status = peminjaman.status) {
                    is StatusPeminjaman.Diajukan -> "Menunggu verifikasi petugas perpustakaan"
                    is StatusPeminjaman.Disetujui -> "Batas: ${status.batasPinjam} • Petugas: ${status.petugas}"
                    is StatusPeminjaman.Ditolak -> "Alasan: ${status.alasan}"
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color(0xFFF8FAFC),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = keteranganStatus,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color(0xFF475569)
                        )
                    )
                }

                if (!peminjaman.catatan.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Catatan: ${peminjaman.catatan}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color(0xFF64748B),
                            fontStyle = FontStyle.Italic
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun KartuPeminjamanPreview() {
    MaterialTheme {
        KartuPeminjaman(
            peminjaman = Peminjaman(
                id = 12,
                peminjam = "Bagas Saputra",
                buku = Buku(
                    id = 112,
                    judul = "Dasar-Dasar Coroutines dan Flow",
                    penulis = "Marcin Moskala",
                    isbn = "978-839-6120-45-8",
                    kategori = "Teknologi"
                ),
                tanggalPinjam = "2026-12-03",
                catatan = "Pengajuan terbaru hari ini",
                status = StatusPeminjaman.Disetujui("7 Hari", "Ibu Sari")
            )
        )
    }
}
