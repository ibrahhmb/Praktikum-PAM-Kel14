package com.example.pinjemin

import com.example.pinjemin.ui.AsistenViewModel
import com.example.pinjemin.ui.DaftarPeminjamanUiState
import com.example.pinjemin.ui.DaftarPeminjamanViewModel
import com.example.pinjemin.ui.FormPeminjamanUiState
import com.example.pinjemin.ui.FormPeminjamanViewModel
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class UnitTestMinggu10 {

    @Test
    fun formUiStateKosongTidakBisaSimpan() {
        val state = FormPeminjamanUiState()
        assertFalse(state.bisaSimpan)
    }

    @Test
    fun formUiStateTerisiWajibBisaSimpan() {
        val state = FormPeminjamanUiState(
            namaPeminjam = "Budi",
            judulBuku = "Kotlin",
            penulisBuku = "Jane Doe",
            tanggalPinjam = "2026-12-04"
        )
        assertTrue(state.bisaSimpan)
    }

    @Test
    fun formUiStateSedangMenyimpanTidakBisaSimpan() {
        val state = FormPeminjamanUiState(
            namaPeminjam = "Budi",
            judulBuku = "Kotlin",
            penulisBuku = "Jane Doe",
            tanggalPinjam = "2026-12-04",
            sedangMenyimpan = true
        )
        assertFalse(state.bisaSimpan)
    }

    @Test
    fun formViewModelMemotongJudulLebihDari80Karakter() {
        val vm = FormPeminjamanViewModel(SumberPeminjamanUji())
        vm.ubahJudulBuku("A".repeat(100))
        assertEquals(80, vm.uiState.value.judulBuku.length)
    }

    @Test
    fun formViewModelBerhasilMenyimpanDenganSumberUji() = runBlocking<Unit> {
        val sumber = SumberPeminjamanUji()
        val vm = FormPeminjamanViewModel(sumber)
        vm.ubahNamaPeminjam("OyRiqq")
        vm.ubahJudulBuku("Clean Code")
        vm.ubahPenulisBuku("Robert C. Martin")
        vm.ubahTanggalPinjam("2026-12-04")

        val hasil = vm.prosesSimpan()
        assertNotNull(hasil)
        assertEquals("Clean Code", hasil.buku.judul)
    }

    @Test
    fun formViewModelMenampilkanPesanSaatSumberGagal() = runBlocking<Unit> {
        val sumber = SumberPeminjamanUji(harusGagal = true)
        val vm = FormPeminjamanViewModel(sumber)
        vm.ubahNamaPeminjam("OyRiqq")
        vm.ubahJudulBuku("Clean Code")
        vm.ubahPenulisBuku("Robert C. Martin")
        vm.ubahTanggalPinjam("2026-12-04")

        val hasil = vm.prosesSimpan()
        assertNull(hasil)
        assertNotNull(vm.uiState.value.pesan)
    }

    @Test
    fun daftarViewModelAwalnyaDalamKeadaanMemuat() {
        val vm = DaftarPeminjamanViewModel(SumberPeminjamanUji(), autoMuat = false)
        assertIs<DaftarPeminjamanUiState.Memuat>(vm.state.value)
    }

    @Test
    fun daftarViewModelBerhasilMemuatDaftarDariSumberUji() = runBlocking<Unit> {
        val vm = DaftarPeminjamanViewModel(SumberPeminjamanUji(), autoMuat = false)
        vm.prosesMuat()
        val state = assertIs<DaftarPeminjamanUiState.Berhasil>(vm.state.value)
        assertEquals(3, state.daftar.size)
    }

    @Test
    fun daftarViewModelGagalMemuatSaatSumberError() = runBlocking<Unit> {
        val vm = DaftarPeminjamanViewModel(SumberPeminjamanUji(harusGagal = true), autoMuat = false)
        vm.prosesMuat()
        assertIs<DaftarPeminjamanUiState.Gagal>(vm.state.value)
    }

    @Test
    fun asistenViewModelMengelolaSaranBerhasilDanGagal() = runBlocking<Unit> {
        val layanan = LayananAsistenUji(harusGagal = false)
        val vm = AsistenViewModel(layanan)
        vm.ubahMasukan("Kotlin Multiplatform")
        vm.prosesMintaSaran()
        assertNotNull(vm.uiState.value.saran)
        assertNull(vm.uiState.value.pesanError)

        layanan.harusGagal = true
        vm.prosesMintaSaran()
        assertNotNull(vm.uiState.value.pesanError)
    }
}
