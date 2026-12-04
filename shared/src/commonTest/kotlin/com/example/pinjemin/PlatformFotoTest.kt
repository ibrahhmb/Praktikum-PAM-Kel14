package com.example.pinjemin

import com.example.pinjemin.data.SumberPeminjamanPalsu
import com.example.pinjemin.platform.HasilFoto
import com.example.pinjemin.platform.PeluncurFotoPalsu
import com.example.pinjemin.ui.FormPeminjamanViewModel
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PlatformFotoTest {

    @Test
    fun peluncurFotoPalsuMengisiLabelSaatIzinDiberikan() {
        val vm = FormPeminjamanViewModel(SumberPeminjamanPalsu())
        val peluncur = PeluncurFotoPalsu(HasilFoto.Berhasil("Foto sampul buku")) { hasil ->
            vm.tanganiHasilFoto(hasil)
        }

        peluncur.luncurkan()

        assertEquals("Foto sampul buku", vm.uiState.value.labelFoto)
        assertFalse(vm.uiState.value.izinKameraDitolak)
    }

    @Test
    fun formTetapBisaDisimpanSaatIzinKameraDitolak() = runBlocking {
        val vm = FormPeminjamanViewModel(SumberPeminjamanPalsu())
        val peluncur = PeluncurFotoPalsu(HasilFoto.Ditolak) { hasil ->
            vm.tanganiHasilFoto(hasil)
        }

        peluncur.luncurkan()

        assertTrue(vm.uiState.value.izinKameraDitolak)
        assertNull(vm.uiState.value.labelFoto)
        assertNotNull(vm.uiState.value.pesan)

        vm.ubahNamaPeminjam("Sahiva")
        vm.ubahJudulBuku("Clean Architecture")
        vm.ubahPenulisBuku("Robert C. Martin")
        vm.ubahTanggalPinjam("2026-12-04")

        val tersimpan = vm.prosesSimpan()
        assertNotNull(tersimpan)
        assertEquals("Clean Architecture", tersimpan.buku.judul)
    }
}
