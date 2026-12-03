package com.example.pinjemin

import com.example.pinjemin.data.daftarPeminjamanDummy
import com.example.pinjemin.model.StatusPeminjaman
import com.example.pinjemin.ui.filterPeminjamanAktif
import com.example.pinjemin.ui.urutkanPeminjamanTerbaru
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DaftarPeminjamanTest {

    @Test
    fun daftarDummyMinimalSepuluhDataDanSemuaStatusTersedia() {
        assertTrue(daftarPeminjamanDummy.size >= 10)
        assertTrue(daftarPeminjamanDummy.any { it.status is StatusPeminjaman.Diajukan })
        assertTrue(daftarPeminjamanDummy.any { it.status is StatusPeminjaman.Disetujui })
        assertTrue(daftarPeminjamanDummy.any { it.status is StatusPeminjaman.Ditolak })
    }

    @Test
    fun urutkanPeminjamanTerbaruMenaruhIdTerbesarDiAtas() {
        val hasil = urutkanPeminjamanTerbaru(daftarPeminjamanDummy)
        assertEquals(daftarPeminjamanDummy.maxOf { it.id }, hasil.first().id)
        assertEquals(daftarPeminjamanDummy.minOf { it.id }, hasil.last().id)
    }

    @Test
    fun filterPeminjamanAktifMenghapusStatusDitolak() {
        val aktif = filterPeminjamanAktif(daftarPeminjamanDummy)
        assertTrue(aktif.none { it.status is StatusPeminjaman.Ditolak })
        assertEquals(
            daftarPeminjamanDummy.count { it.status !is StatusPeminjaman.Ditolak },
            aktif.size
        )
    }
}
