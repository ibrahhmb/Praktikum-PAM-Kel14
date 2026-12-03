package com.example.pinjemin.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pinjemin.data.daftarPeminjamanDummy
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.model.StatusPeminjaman

/**
 * Mengolah daftar peminjaman sebelum ditampilkan:
 * mengurutkan data terbaru di atas berdasarkan [Peminjaman.id] menurun.
 */
fun urutkanPeminjamanTerbaru(semua: List<Peminjaman>): List<Peminjaman> =
    semua.sortedByDescending { it.id }

/**
 * Menyaring daftar peminjaman yang berstatus aktif (bukan ditolak).
 */
fun filterPeminjamanAktif(semua: List<Peminjaman>): List<Peminjaman> =
    semua.filter { it.status !is StatusPeminjaman.Ditolak }

/**
 * Layar utama daftar peminjaman buku perpustakaan Pinjem.in.
 */
@Composable
fun LayarDaftarPeminjaman(
    semua: List<Peminjaman> = daftarPeminjamanDummy,
    onPilihPeminjaman: (Peminjaman) -> Unit = {},
    onTambahPeminjaman: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    // Olah koleksi sebelum tampil: urutkan terbaru di atas dan hitung ringkasan status
    val peminjamanTerbaru = urutkanPeminjamanTerbaru(semua)
    val peminjamanAktif = filterPeminjamanAktif(peminjamanTerbaru)
    val jumlahDiajukan = peminjamanTerbaru.count { it.status is StatusPeminjaman.Diajukan }
    val jumlahDisetujui = peminjamanTerbaru.count { it.status is StatusPeminjaman.Disetujui }
    val jumlahDitolak = peminjamanTerbaru.count { it.status is StatusPeminjaman.Ditolak }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFFF8FAFC),
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onTambahPeminjaman,
                containerColor = Color(0xFF1E3A8A),
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                icon = {
                    Text(
                        text = "+",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Text(
                        text = "Pinjam",
                        fontWeight = FontWeight.SemiBold
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            HeaderDaftarPeminjaman(
                totalData = peminjamanTerbaru.size,
                totalAktif = peminjamanAktif.size,
                jumlahDiajukan = jumlahDiajukan,
                jumlahDisetujui = jumlahDisetujui,
                jumlahDitolak = jumlahDitolak
            )

            DaftarPeminjaman(
                semua = peminjamanTerbaru,
                onPilih = onPilihPeminjaman,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

/**
 * Daftar scrollable menggunakan [LazyColumn] untuk menampilkan kartu-kartu [Peminjaman].
 */
@Composable
fun DaftarPeminjaman(
    semua: List<Peminjaman>,
    onPilih: (Peminjaman) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 88.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { peminjaman ->
            KartuPeminjaman(
                peminjaman = peminjaman,
                onKlik = { onPilih(peminjaman) }
            )
        }
    }
}

@Composable
private fun HeaderDaftarPeminjaman(
    totalData: Int,
    totalAktif: Int,
    jumlahDiajukan: Int,
    jumlahDisetujui: Int,
    jumlahDitolak: Int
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
            .padding(horizontal = 16.dp, vertical = 18.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Pinjem.in",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Daftar Peminjaman Buku Perpustakaan",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color(0xFFE2E8F0)
                        )
                    )
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White.copy(alpha = 0.2f)
                ) {
                    Text(
                        text = "$totalAktif/$totalData Aktif",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                RingkasanChip(
                    label = "Diajukan: $jumlahDiajukan",
                    modifier = Modifier.weight(1f)
                )
                RingkasanChip(
                    label = "Disetujui: $jumlahDisetujui",
                    modifier = Modifier.weight(1f)
                )
                RingkasanChip(
                    label = "Ditolak: $jumlahDitolak",
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun RingkasanChip(
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = Color.White.copy(alpha = 0.16f)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = Color.White,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}

@Preview
@Composable
private fun LayarDaftarPeminjamanPreview() {
    MaterialTheme {
        LayarDaftarPeminjaman()
    }
}
