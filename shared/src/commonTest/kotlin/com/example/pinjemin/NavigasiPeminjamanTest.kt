package com.example.pinjemin

import com.example.pinjemin.data.SumberPeminjamanPalsu
import com.example.pinjemin.nav.RuteAsisten
import com.example.pinjemin.nav.RuteBeranda
import com.example.pinjemin.nav.RuteDetail
import com.example.pinjemin.nav.RuteForm
import com.example.pinjemin.nav.RuteProfil
import com.example.pinjemin.nav.TAB_UTAMA
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlinx.serialization.json.Json
import kotlin.test.assertNull

class NavigasiPeminjamanTest {

    @Test
    fun limaRuteTersediaDanTigaTabUtamaTerdaftar() {
        assertEquals(3, TAB_UTAMA.size)
        assertEquals(RuteBeranda, TAB_UTAMA[0].rute)
        assertEquals(RuteAsisten, TAB_UTAMA[1].rute)
        assertEquals(RuteProfil, TAB_UTAMA[2].rute)

        val detail = RuteDetail(id = 7)
        val encoded = Json.encodeToString(RuteDetail.serializer(), detail)
        val decoded = Json.decodeFromString(RuteDetail.serializer(), encoded)
        assertEquals(7, decoded.id)
        assertNotNull(RuteForm)
    }

    @Test
    fun pantauDetailMengambilDataSesuaiIdDanNullJikaTidakAda() = runBlocking {
        val sumber = SumberPeminjamanPalsu()

        val ditemukan = sumber.pantauDetail(3).first()
        assertNotNull(ditemukan)
        assertEquals(3, ditemukan.id)

        val baru = sumber.tambah(
            peminjam = "Tester Navigasi",
            judulBuku = "Navigasi Compose",
            penulisBuku = "Tim Android",
            isbnBuku = "978-602-1111-22-3",
            kategoriBuku = "Mobile",
            tanggalPinjam = "2026-12-04",
            catatan = null
        )

        val detailBaru = sumber.pantauDetail(baru.id).first()
        assertNotNull(detailBaru)
        assertEquals("Tester Navigasi", detailBaru.peminjam)

        val tidakAda = sumber.pantauDetail(9999).first()
        assertNull(tidakAda)
    }
}
