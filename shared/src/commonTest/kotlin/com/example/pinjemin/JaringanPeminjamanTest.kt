package com.example.pinjemin

import com.example.pinjemin.data.BukuDto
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
            peminjam = "Budi",
            buku = BukuDto(101, "Kotlin", "Jane", "123", "Teknologi"),
            tanggalPinjam = "2026-12-01",
            status = "Disetujui",
            batasPinjam = "7 Hari",
            petugas = "Ibu Sari"
        ).kePeminjaman()
        assertIs<StatusPeminjaman.Disetujui>(disetujui.status)
        assertEquals("7 Hari", (disetujui.status as StatusPeminjaman.Disetujui).batasPinjam)

        val ditolak = PeminjamanDto(
            id = 2,
            peminjam = "Rizky",
            buku = BukuDto(102, "Algoritma", "Rinaldi"),
            tanggalPinjam = "2026-12-02",
            status = "Ditolak",
            alasan = "Stok habis"
        ).kePeminjaman()
        assertIs<StatusPeminjaman.Ditolak>(ditolak.status)
        assertEquals("Stok habis", (ditolak.status as StatusPeminjaman.Ditolak).alasan)

        val diajukan = PeminjamanDto(
            id = 3,
            peminjam = "Fajar",
            buku = BukuDto(103, "Basis Data", "Abdul"),
            tanggalPinjam = "2026-12-03",
            status = "Diajukan"
        ).kePeminjaman()
        assertEquals(StatusPeminjaman.Diajukan, diajukan.status)
    }

    @Test
    fun apiDanSumberJaringanGetSemuaAmbilDanPostKirimDenganMockEngine() = runBlocking {
        var methodTerakhir: HttpMethod? = null
        var pathTerakhir: String? = null

        val engine = MockEngine { request ->
            methodTerakhir = request.method
            pathTerakhir = request.url.encodedPath

            when {
                request.method == HttpMethod.Get && request.url.encodedPath.endsWith("/peminjaman") -> {
                    respond(
                        content = """
                            [
                              {
                                "id": 1,
                                "peminjam": "Budi Santoso",
                                "buku": {
                                  "id": 101,
                                  "judul": "Kotlin Multiplatform",
                                  "penulis": "Jane Doe",
                                  "isbn": "978-602-0001-01-1",
                                  "kategori": "Teknologi"
                                },
                                "tanggalPinjam": "2026-11-20",
                                "catatan": "Uji API",
                                "status": "Disetujui",
                                "batasPinjam": "7 Hari",
                                "petugas": "Ibu Sari",
                                "fieldTambahanTakDikenal": "diabaikan"
                              }
                            ]
                        """.trimIndent(),
                        status = HttpStatusCode.OK,
                        headers = jsonHeaders
                    )
                }

                request.method == HttpMethod.Get && request.url.encodedPath.endsWith("/peminjaman/1") -> {
                    respond(
                        content = """
                            {
                              "id": 1,
                              "peminjam": "Budi Santoso",
                              "buku": {
                                "id": 101,
                                "judul": "Kotlin Multiplatform",
                                "penulis": "Jane Doe",
                                "isbn": "978-602-0001-01-1",
                                "kategori": "Teknologi"
                              },
                              "tanggalPinjam": "2026-11-20",
                              "status": "Diajukan"
                            }
                        """.trimIndent(),
                        status = HttpStatusCode.OK,
                        headers = jsonHeaders
                    )
                }

                request.method == HttpMethod.Post && request.url.encodedPath.endsWith("/peminjaman") -> {
                    respond(
                        content = """
                            {
                              "id": 9,
                              "peminjam": "Sahiva",
                              "buku": {
                                "id": 0,
                                "judul": "Ktor Client",
                                "penulis": "JetBrains",
                                "isbn": "-",
                                "kategori": "Networking"
                              },
                              "tanggalPinjam": "2026-12-04",
                              "catatan": "Pengajuan baru",
                              "status": "Diajukan"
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
        assertEquals("Budi Santoso", daftar.first().peminjam)
        assertEquals(HttpMethod.Get, methodTerakhir)

        val detail = sumber.ambil(1)
        assertEquals(1, detail.id)
        assertEquals("/peminjaman/1", pathTerakhir)

        val baru = sumber.kirim(detail.copy(id = 0, peminjam = "Sahiva"))
        assertEquals(HttpMethod.Post, methodTerakhir)
        assertEquals(9, baru.id)
        assertEquals("Sahiva", baru.peminjam)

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
                        "peminjam": "Nadia Putri",
                        "buku": {
                          "id": 104,
                          "judul": "Desain Antarmuka",
                          "penulis": "Don Norman",
                          "isbn": "978-046-5050-65-9"
                        },
                        "tanggalPinjam": "2026-11-24",
                        "status": "Diajukan"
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
        assertEquals("Nadia Putri", stateBerhasil.daftar.first().peminjam)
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
