package com.example.pinjemin

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import com.example.pinjemin.data.daftarPeminjamanDummy
import com.example.pinjemin.ui.AsistenViewModel
import com.example.pinjemin.ui.DaftarPeminjamanScreen
import com.example.pinjemin.ui.DaftarPeminjamanUiState
import com.example.pinjemin.ui.FormPeminjamanScreen
import com.example.pinjemin.ui.FormPeminjamanViewModel
import com.example.pinjemin.ui.LayarAsistenScreen
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class UiTestMinggu10 {

    @Test
    fun uiTestFormPeminjamanMenampilkanTombolSimpanNonaktifSaatKosong() = runComposeUiTest {
        val vm = FormPeminjamanViewModel(SumberPeminjamanUji())
        setContent {
            FormPeminjamanScreen(
                vm = vm,
                onKembali = {}
            )
        }
        onNodeWithText("Ajukan Peminjaman").assertIsDisplayed()
        onNodeWithText("Simpan").assertIsNotEnabled()
    }

    @Test
    fun uiTestDaftarPeminjamanMenampilkanKeadaanBerhasilDanGagal() = runComposeUiTest {
        val contoh = daftarPeminjamanDummy.take(1)
        val state = androidx.compose.runtime.mutableStateOf<DaftarPeminjamanUiState>(
            DaftarPeminjamanUiState.Berhasil(contoh)
        )
        setContent {
            DaftarPeminjamanScreen(
                state = state.value,
                onCobaLagi = {},
                onPilihPeminjaman = {},
                onTambahPeminjaman = {}
            )
        }
        onNodeWithText(contoh.first().buku.judul, substring = true).assertIsDisplayed()

        state.value = DaftarPeminjamanUiState.Gagal("Koneksi terputus")
        waitForIdle()
        onNodeWithText("Koneksi terputus", substring = true).assertIsDisplayed()
    }

    @Test
    fun uiTestLayarAsistenMenampilkanTombolMintaSaranAi() = runComposeUiTest {
        val vm = AsistenViewModel(LayananAsistenUji())
        setContent {
            LayarAsistenScreen(
                vm = vm,
                onPakaiSaran = {}
            )
        }
        onNodeWithText("Asisten Pustaka AI").assertIsDisplayed()
        onNodeWithText("Minta Saran AI").assertIsDisplayed()
    }
}
