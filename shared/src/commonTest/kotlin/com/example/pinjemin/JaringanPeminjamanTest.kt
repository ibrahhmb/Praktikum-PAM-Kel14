package com.example.pinjemin

import com.example.pinjemin.data.PeminjamanApi
import com.example.pinjemin.data.PeminjamanDto
import com.example.pinjemin.data.SumberPeminjamanJaringan
import com.example.pinjemin.data.buatClient
import com.example.pinjemin.data.kePeminjaman
import com.example.pinjemin.data.pesanUntuk
import com.example.pinjemin.model.StatusPeminjaman
import com.example.pinjemin.ui.DaftarPeminjamanUiState
import com.example.pinjemin.ui.DaftarPeminjamanViewModel
import com.example.pinjemin.ui.FormPeminjamanViewModel
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue

class JaringanPeminjamanTest {

    private val jsonHeaders = headersOf(HttpHeaders.ContentType, "application/json")

    @Test
    fun pemetaanDtoKeDomainMenanganiSemuaStatus() {
        val disetujui = PeminjamanDto(
            id = 1,
            userId = 1,
            title = "kotlin multiplatform",
            body = "Referensi praktikum"
        ).kePeminjaman()
        assertIs<StatusPeminjaman.Disetujui>(disetujui.status)
        assertEquals("7 Hari", disetujui.status.batasPinjam)

        val diajukan = PeminjamanDto(
            id = 2,
            userId = 2,
            title = "basis data",
            body = ""
        ).kePeminjaman()
        assertEquals(StatusPeminjaman.Diajukan, diajukan.status)
        assertNull(diajukan.catatan)

        val ditolak = PeminjamanDto(
            id = 3,
            userId = 3,
            title = "algoritma",
            body = "Persiapan UTS"
        ).kePeminjaman()
        assertIs<StatusPeminjaman.Ditolak>(ditolak.status)
        assertEquals("Stok buku sedang habis dipinjam", ditolak.status.alasan)
    }

    @Test
    fun apiDanSumberJaringanGetSemuaAmbilDanPostKirimDenganMockEngine() = runBlocking {
        var methodTerakhir: HttpMethod? = null
        var pathTerakhir: String? = null

        val engine = MockEngine { request ->
            methodTerakhir = request.method
            pathTerakhir = request.url.encodedPath

            when {
                request.method == HttpMethod.Get && request.url.encodedPath.endsWith("/posts") -> {
                    respond(
                        content = """
                            [
                              {
                                "id": 1,
                                "userId": 1,
                                "title": "Kotlin Multiplatform",
                                "body": "Uji API",
                                "fieldTambahanTakDikenal": "diabaikan"
                              }
                            ]
                        """.trimIndent(),
                        status = HttpStatusCode.OK,
                        headers = jsonHeaders
                    )
                }

                request.method == HttpMethod.Get && request.url.encodedPath.endsWith("/posts/1") -> {
                    respond(
                        content = """
                            {
                              "id": 1,
                              "userId": 1,
                              "title": "Kotlin Multiplatform",
                              "body": ""
                            }
                        """.trimIndent(),
                        status = HttpStatusCode.OK,
                        headers = jsonHeaders
                    )
                }

                request.method == HttpMethod.Post && request.url.encodedPath.endsWith("/posts") -> {
                    respond(
                        content = """
                            {
                              "id": 9,
                              "userId": 1,
                              "title": "Ktor Client",
                              "body": "Pengajuan baru"
                            }
                        """.trimIndent(),
                        status = HttpStatusCode.Created,
                        headers = jsonHeaders
                    )
                }

                else -> respond("Not Found", HttpStatusCode.NotFound)
            }
        }

        val client = buatClient(engine)
        val sumber = SumberPeminjamanJaringan(PeminjamanApi(client, "https://api.contoh.test"))

        val daftar = sumber.semua()
        assertEquals(1, daftar.size)
        assertEquals("Anggota #1", daftar.first().peminjam)
        assertEquals(HttpMethod.Get, methodTerakhir)

        val detail = sumber.ambil(1)
        assertEquals(1, detail.id)
        assertEquals("/posts/1", pathTerakhir)

        val baru = sumber.kirim(detail.copy(id = 0, peminjam = "Sahiva"))
        assertEquals(HttpMethod.Post, methodTerakhir)
        assertEquals(9, baru.id)
        assertEquals("Anggota #1", baru.peminjam)

        client.close()
    }

    @Test
    fun daftarViewModelMengelolaStateBerhasilDanGagal() = runBlocking {
        val engineGagal = MockEngine {
            respond("Server Error", HttpStatusCode.InternalServerError)
        }
        val clientGagal = buatClient(engineGagal)
        val vmGagal = DaftarPeminjamanViewModel(
            sumber = SumberPeminjamanJaringan(PeminjamanApi(clientGagal, "https://api.contoh.test")),
            autoMuat = false
        )

        assertIs<DaftarPeminjamanUiState.Memuat>(vmGagal.state.value)
        vmGagal.prosesMuat()
        val stateError = assertIs<DaftarPeminjamanUiState.Gagal>(vmGagal.state.value)
        assertTrue(stateError.pesan.contains("Server", ignoreCase = true))
        clientGagal.close()

        val engineSukses = MockEngine {
            respond(
                content = """
                    [
                      {
                        "id": 4,
                        "userId": 4,
                        "title": "Desain Antarmuka",
                        "body": "Bahan tugas besar"
                      }
                    ]
                """.trimIndent(),
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val clientSukses = buatClient(engineSukses)
        val vmSukses = DaftarPeminjamanViewModel(
            sumber = SumberPeminjamanJaringan(PeminjamanApi(clientSukses, "https://api.contoh.test")),
            autoMuat = false
        )
        vmSukses.prosesMuat()
        val stateBerhasil = assertIs<DaftarPeminjamanUiState.Berhasil>(vmSukses.state.value)
        assertEquals(1, stateBerhasil.daftar.size)
        assertEquals("Anggota #4", stateBerhasil.daftar.first().peminjam)
        clientSukses.close()
    }

    @Test
    fun formViewModelMempertahankanInputSaatJaringanGagalDanPesanErrorTimeout() = runBlocking {
        val engineTimeout = MockEngine {
            throw HttpRequestTimeoutException("https://api.contoh.test/peminjaman", 10_000L)
        }
        val client = buatClient(engineTimeout)
        val vm = FormPeminjamanViewModel(
            SumberPeminjamanJaringan(PeminjamanApi(client, "https://api.contoh.test"))
        )

        vm.ubahNamaPeminjam("Ariq Ronny")
        vm.ubahJudulBuku("Jaringan Ktor")
        vm.ubahPenulisBuku("Tim Kotlin")
        vm.ubahCatatan("Jangan terhapus saat gagal")

        val hasil = vm.prosesSimpan()
        assertNull(hasil)
        assertEquals("Ariq Ronny", vm.uiState.value.namaPeminjam)
        assertEquals("Jaringan Ktor", vm.uiState.value.judulBuku)
        assertEquals("Jangan terhapus saat gagal", vm.uiState.value.catatan)
        assertTrue(vm.uiState.value.pesan?.contains("habis waktu", ignoreCase = true) == true)

        assertTrue(pesanUntuk(IllegalStateException("offline")).contains("internet", ignoreCase = true))
        client.close()
    }
}
