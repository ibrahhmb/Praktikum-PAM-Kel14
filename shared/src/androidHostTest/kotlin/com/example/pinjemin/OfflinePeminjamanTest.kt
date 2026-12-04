package com.example.pinjemin

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.pinjemin.data.PeminjamanApi
import com.example.pinjemin.data.SumberPeminjamanOffline
import com.example.pinjemin.data.buatClient
import com.example.pinjemin.db.PinjeminDatabase
import com.example.pinjemin.ui.DaftarPeminjamanUiState
import com.example.pinjemin.ui.DaftarPeminjamanViewModel
import com.example.pinjemin.ui.FormPeminjamanViewModel
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class OfflinePeminjamanTest {

    private val jsonHeaders = headersOf(HttpHeaders.ContentType, "application/json")

    private fun buatDbInMemory(): PinjeminDatabase {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        PinjeminDatabase.Schema.create(driver)
        return PinjeminDatabase(driver)
    }

    @Test
    fun segarkanMenyimpanKeDatabaseDanModeOfflineTetapMenampilkanDaftar() = runBlocking {
        val db = buatDbInMemory()
        var gagalJaringan = false

        val engine = MockEngine { request ->
            if (gagalJaringan) {
                respond("Server Error", HttpStatusCode.InternalServerError)
            } else if (request.method == HttpMethod.Get) {
                respond(
                    content = """
                        [
                          { "id": 1, "userId": 1, "title": "Kotlin Offline-First", "body": "SQLDelight" }
                        ]
                    """.trimIndent(),
                    status = HttpStatusCode.OK,
                    headers = jsonHeaders
                )
            } else {
                respond("Not Found", HttpStatusCode.NotFound)
            }
        }

        val client = buatClient(engine)
        val sumber = SumberPeminjamanOffline(db, PeminjamanApi(client, "https://api.contoh.test"))
        val vm = DaftarPeminjamanViewModel(sumber, autoMuat = false)

        // Online: segarkan berhasil dan menyimpan ke DB
        vm.prosesMuat()
        val berhasilOnline = assertIs<DaftarPeminjamanUiState.Berhasil>(vm.state.value)
        assertEquals(1, berhasilOnline.daftar.size)
        assertNull(berhasilOnline.pesanOffline)

        // Offline: jaringan gagal, tetapi data terakhir dari DB tetap tampil dengan pesanOffline
        gagalJaringan = true
        vm.prosesMuat()
        val berhasilOffline = assertIs<DaftarPeminjamanUiState.Berhasil>(vm.state.value)
        assertEquals(1, berhasilOffline.daftar.size)
        assertEquals("Kotlin Offline-First", berhasilOffline.daftar.first().buku.judul)
        assertNotNull(berhasilOffline.pesanOffline)
        assertTrue(berhasilOffline.pesanOffline.contains("Mode offline"))

        client.close()
    }

    @Test
    fun drafFormTersimpanOtomatisDanKembaliSaatFormDibukaUlang() = runBlocking {
        val db = buatDbInMemory()
        val engine = MockEngine { request ->
            if (request.method == HttpMethod.Post) {
                respond(
                    content = """{ "id": 10, "userId": 1, "title": "Clean Code", "body": "Draf" }""",
                    status = HttpStatusCode.Created,
                    headers = jsonHeaders
                )
            } else {
                respond("Not Found", HttpStatusCode.NotFound)
            }
        }

        val client = buatClient(engine)
        val sumber = SumberPeminjamanOffline(db, PeminjamanApi(client, "https://api.contoh.test"))

        val vm1 = FormPeminjamanViewModel(sumber)
        vm1.ubahNamaPeminjam("Ibrahim")
        vm1.ubahJudulBuku("Clean Code")
        vm1.ubahPenulisBuku("Robert C. Martin")
        vm1.ubahTanggalPinjam("2026-12-04")

        // Buka form baru (simulasi aplikasi dibuka ulang): draf harus kembali
        val vm2 = FormPeminjamanViewModel(sumber)
        assertEquals("Ibrahim", vm2.uiState.value.namaPeminjam)
        assertEquals("Clean Code", vm2.uiState.value.judulBuku)
        assertEquals("Robert C. Martin", vm2.uiState.value.penulisBuku)

        // Setelah kirim berhasil, draf dihapus
        val tersimpan = vm2.prosesSimpan()
        assertNotNull(tersimpan)
        assertNull(sumber.ambilDraf())

        client.close()
    }
}
