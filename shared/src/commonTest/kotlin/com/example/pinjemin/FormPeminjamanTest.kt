package com.example.pinjemin

import com.example.pinjemin.data.SumberPeminjamanPalsu
import com.example.pinjemin.model.StatusPeminjaman
import com.example.pinjemin.ui.FormPeminjamanUiState
import com.example.pinjemin.ui.FormPeminjamanViewModel
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FormPeminjamanTest {

    @Test
    fun uiStateBisaSimpanHanyaSaatKolomWajibTerisi() {
        val kosong = FormPeminjamanUiState()
        assertFalse(kosong.bisaSimpan)

        val valid = FormPeminjamanUiState(
            namaPeminjam = "Budi Santoso",
            judulBuku = "Kotlin Multiplatform",
            penulisBuku = "Jane Doe",
            tanggalPinjam = "2026-12-04"
        )
        assertTrue(valid.bisaSimpan)

        val sedangMenyimpan = valid.copy(sedangMenyimpan = true)
        assertFalse(sedangMenyimpan.bisaSimpan)
    }

    @Test
    fun sumberPalsuMenambahDaftarDiStateFlow() {
        val sumber = SumberPeminjamanPalsu()
        val jumlahAwal = sumber.daftar.value.size

        val baru = sumber.tambah(
            peminjam = "Rina Kartika",
            judulBuku = "Arsitektur MVVM",
            penulisBuku = "Ahmad Fauzi",
            isbnBuku = "978-602-9999-01-0",
            kategoriBuku = "Mobile",
            tanggalPinjam = "2026-12-04",
            catatan = "Uji tambah data"
        )

        assertEquals(jumlahAwal + 1, sumber.daftar.value.size)
        assertEquals(baru, sumber.daftar.value.last())
        assertEquals(StatusPeminjaman.Diajukan, baru.status)
    }

    @Test
    fun viewModelValidasiDanSimpanMenambahDaftar() = runBlocking {
        val sumber = SumberPeminjamanPalsu()
        val vm = FormPeminjamanViewModel(sumber)
        val jumlahAwal = vm.daftarPeminjaman.value.size

        // Simpan saat belum valid tidak menambah daftar dan memberi pesan
        vm.simpan()
        assertNotNull(vm.uiState.value.pesan)
        assertEquals(jumlahAwal, vm.daftarPeminjaman.value.size)
        assertNull(vm.prosesSimpan())

        // Isi kolom wajib
        vm.ubahNamaPeminjam("Dina Marlina")
        vm.ubahJudulBuku("State Management Compose")
        vm.ubahPenulisBuku("Dewi Sartika")
        vm.ubahKategoriBuku("Teknologi")
        vm.ubahCatatan("Pinjam 1 minggu")

        assertTrue(vm.uiState.value.bisaSimpan)

        val tersimpan = vm.prosesSimpan()
        assertNotNull(tersimpan)
        assertEquals(jumlahAwal + 1, vm.daftarPeminjaman.value.size)
        assertEquals("Dina Marlina", vm.daftarPeminjaman.value.last().peminjam)
        assertEquals("", vm.uiState.value.namaPeminjam)
    }
}
