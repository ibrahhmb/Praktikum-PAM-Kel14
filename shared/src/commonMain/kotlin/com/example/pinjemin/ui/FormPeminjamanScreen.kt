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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import com.example.pinjemin.platform.bukaPengaturanAplikasi
import com.example.pinjemin.platform.rememberAmbilFoto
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pinjemin.model.Peminjaman

/**
 * Layar form tambah peminjaman buku perpustakaan yang membaca state
 * dari [FormPeminjamanViewModel] dan memakai ulang [KolomTeks].
 */
@Composable
fun FormPeminjamanScreen(
    vm: FormPeminjamanViewModel = viewModel { FormPeminjamanViewModel() },
    onKembali: () -> Unit = {},
    onBerhasilSimpan: () -> Unit = onKembali,
    onTersimpan: (Peminjaman) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val state by vm.uiState.collectAsState()
    val peluncurFoto = rememberAmbilFoto(onHasil = vm::tanganiHasilFoto)
    val scrollState = rememberScrollState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFFF8FAFC)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            HeaderFormPeminjaman(onKembali = onKembali)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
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
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Data Peminjam & Buku",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0F172A)
                            )
                        )

                        KolomTeks(
                            label = "Nama Peminjam *",
                            value = state.namaPeminjam,
                            onValueChange = vm::ubahNamaPeminjam,
                            placeholder = "Contoh: Budi Santoso"
                        )

                        KolomTeks(
                            label = "Judul Buku *",
                            value = state.judulBuku,
                            onValueChange = vm::ubahJudulBuku,
                            placeholder = "Contoh: Pemrograman Kotlin"
                        )

                        KolomTeks(
                            label = "Penulis Buku *",
                            value = state.penulisBuku,
                            onValueChange = vm::ubahPenulisBuku,
                            placeholder = "Contoh: Marcin Moskala"
                        )

                        KolomTeks(
                            label = "ISBN (Opsional)",
                            value = state.isbnBuku,
                            onValueChange = vm::ubahIsbnBuku,
                            placeholder = "Contoh: 978-602-0001-01-1"
                        )

                        KolomTeks(
                            label = "Kategori (Opsional)",
                            value = state.kategoriBuku,
                            onValueChange = vm::ubahKategoriBuku,
                            placeholder = "Contoh: Teknologi"
                        )

                        KolomTeks(
                            label = "Tanggal Pinjam *",
                            value = state.tanggalPinjam,
                            onValueChange = vm::ubahTanggalPinjam,
                            placeholder = "YYYY-MM-DD"
                        )

                        KolomTeks(
                            label = "Catatan (Opsional)",
                            value = state.catatan,
                            onValueChange = vm::ubahCatatan,
                            placeholder = "Keperluan peminjaman...",
                            singleLine = false,
                            minLines = 2
                        )

                        OutlinedButton(
                            onClick = { peluncurFoto.luncurkan() },
                            enabled = !state.sedangMenyimpan,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = if (state.labelFoto != null) {
                                    "Ubah Foto Buku (${state.labelFoto})"
                                } else {
                                    "Ambil Foto Buku (Opsional)"
                                }
                            )
                        }

                        if (state.izinKameraDitolak) {
                            TextButton(
                                onClick = { bukaPengaturanAplikasi() },
                                modifier = Modifier.align(Alignment.End)
                            ) {
                                Text("Buka Pengaturan")
                            }
                        }
                    }
                }

                PratinjauFormCard(state = state)

                state.pesan?.let { pesan ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFFEF3C7)
                    ) {
                        Text(
                            text = pesan,
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFFB45309),
                                fontWeight = FontWeight.Medium
                            )
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onKembali,
                        enabled = !state.sedangMenyimpan,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Batal")
                    }

                    Button(
                        onClick = {
                            vm.simpan(
                                onBerhasil = onBerhasilSimpan,
                                onTersimpan = onTersimpan
                            )
                        },
                        enabled = state.bisaSimpan,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1E3A8A),
                            contentColor = Color.White
                        )
                    ) {
                        if (state.sedangMenyimpan) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Menyimpan...")
                        } else {
                            Text("Simpan")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun HeaderFormPeminjaman(onKembali: () -> Unit) {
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
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Ajukan Peminjaman",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Isi data buku yang ingin dipinjam",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color(0xFFE2E8F0)
                    )
                )
            }

            Surface(
                onClick = onKembali,
                shape = RoundedCornerShape(10.dp),
                color = Color.White.copy(alpha = 0.2f)
            ) {
                Text(
                    text = "Kembali",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
        }
    }
}

@Composable
private fun PratinjauFormCard(state: FormPeminjamanUiState) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Pratinjau Pengajuan",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E3A8A)
                )
            )
            val judul = state.judulBuku.ifBlank { "(Judul buku belum diisi)" }
            val peminjam = state.namaPeminjam.ifBlank { "(Peminjam belum diisi)" }
            val penulis = state.penulisBuku.ifBlank { "(Penulis belum diisi)" }
            Text(
                text = "$judul — $penulis",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF0F172A)
                )
            )
            Text(
                text = "Peminjam: $peminjam • Tanggal: ${state.tanggalPinjam}",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = Color(0xFF475569)
                )
            )
        }
    }
}

@Preview
@Composable
private fun FormPeminjamanScreenPreview() {
    MaterialTheme {
        FormPeminjamanScreen()
    }
}
