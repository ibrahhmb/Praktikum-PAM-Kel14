package com.example.pinjemin

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pinjemin.ui.FormPeminjamanScreen
import com.example.pinjemin.ui.FormPeminjamanViewModel
import com.example.pinjemin.ui.LayarDaftarPeminjaman

@Composable
@Preview
fun App() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            val formViewModel: FormPeminjamanViewModel = viewModel { FormPeminjamanViewModel() }
            val daftarPeminjaman by formViewModel.daftarPeminjaman.collectAsState()
            var tampilkanForm by rememberSaveable { mutableStateOf(false) }

            if (tampilkanForm) {
                FormPeminjamanScreen(
                    vm = formViewModel,
                    onKembali = { tampilkanForm = false }
                )
            } else {
                LayarDaftarPeminjaman(
                    semua = daftarPeminjaman,
                    onTambahPeminjaman = { tampilkanForm = true }
                )
            }
        }
    }
}
