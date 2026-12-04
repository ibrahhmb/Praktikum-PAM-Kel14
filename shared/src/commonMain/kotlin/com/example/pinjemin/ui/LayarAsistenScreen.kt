package com.example.pinjemin.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pinjemin.ai.SaranPeminjaman

/**
 * Layar tab Asisten Pustaka AI untuk mengubah masukan bebas pengguna menjadi saran buku terstruktur.
 */
@Composable
fun LayarAsistenScreen(
    vm: AsistenViewModel,
    onPakaiSaran: (SaranPeminjaman) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by vm.uiState.collectAsState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFFF8FAFC)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Asisten Pustaka AI",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A)
                )
            )
            Text(
                text = "Ceritakan topik tugas atau materi yang ingin dipelajari, lalu koreksi saran buku sebelum dipakai ke form peminjaman.",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color(0xFF475569)
                )
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    KolomTeks(
                        label = "Kebutuhan Belajar / Topik",
                        value = state.masukan,
                        onValueChange = vm::ubahMasukan,
                        placeholder = "Contoh: Referensi belajar Kotlin Multiplatform dan Ktor...",
                        singleLine = false,
                        minLines = 3
                    )

                    Button(
                        onClick = vm::mintaSaran,
                        enabled = !state.sedangMemuat,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E3A8A))
                    ) {
                        if (state.sedangMemuat) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                color = Color.White,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text("Minta Saran AI")
                        }
                    }
                }
            }

            state.pesanError?.let { pesan ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFFEE2E2)
                ) {
                    Text(
                        text = pesan,
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color(0xFF991B1B),
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }

            state.saran?.let { saran ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Saran AI",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1E3A8A)
                                )
                            )
                            Text(
                                text = "Dapat diubah sebelum dipakai",
                                modifier = Modifier
                                    .background(Color(0xFFDBEAFE), RoundedCornerShape(8.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = Color(0xFF1E40AF),
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                        }

                        Text(
                            text = saran.alasanRingkas,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFF475569)
                            )
                        )

                        KolomTeks(
                            label = "Judul Buku",
                            value = saran.judulBuku,
                            onValueChange = vm::ubahJudulSaran,
                            placeholder = "Judul buku"
                        )

                        KolomTeks(
                            label = "Penulis",
                            value = saran.penulisBuku,
                            onValueChange = vm::ubahPenulisSaran,
                            placeholder = "Penulis buku"
                        )

                        KolomTeks(
                            label = "Kategori",
                            value = saran.kategoriBuku,
                            onValueChange = vm::ubahKategoriSaran,
                            placeholder = "Kategori buku"
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = vm::abaikanSaran,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Abaikan")
                            }
                            Button(
                                onClick = { onPakaiSaran(saran) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E3A8A))
                            ) {
                                Text("Pakai Saran")
                            }
                        }
                    }
                }
            }
        }
    }
}
