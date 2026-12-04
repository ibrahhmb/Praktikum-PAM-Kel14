package com.example.pinjemin

import com.example.pinjemin.ai.AsistenGemini
import com.example.pinjemin.ai.AsistenGeminiPalsu
import com.example.pinjemin.data.buatClient
import com.example.pinjemin.ui.AsistenViewModel
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class AsistenGeminiTest {

    private val jsonHeaders = headersOf(HttpHeaders.ContentType, "application/json")

    @Test
    fun asistenGeminiMemparseJsonTerstrukturDariMockEngine() = runBlocking {
        val engine = MockEngine {
            respond(
                content = """
                    {
                      "candidates": [
                        {
                          "content": {
                            "parts": [
                              {
                                "text": "{\"judulBuku\":\"Kotlin Multiplatform\",\"penulisBuku\":\"Jane Doe\",\"kategoriBuku\":\"Teknologi\",\"alasanRingkas\":\"Cocok untuk proyek PAM.\"}"
                              }
                            ]
                          }
                        }
                      ]
                    }
                """.trimIndent(),
                status = HttpStatusCode.OK,
                headers = jsonHeaders
            )
        }
        val client = buatClient(engine)
        val layanan = AsistenGemini(client, apiKey = "kunci-uji")
        val vm = AsistenViewModel(layanan)

        vm.ubahMasukan("Referensi Kotlin Multiplatform")
        vm.prosesMintaSaran()

        val saran = vm.uiState.value.saran
        assertNotNull(saran)
        assertEquals("Kotlin Multiplatform", saran.judulBuku)
        assertEquals("Jane Doe", saran.penulisBuku)
        assertEquals("Teknologi", saran.kategoriBuku)
        assertFalse(vm.uiState.value.sedangMemuat)
        client.close()
    }

    @Test
    fun saranAiBisaDikoreksiDanDiabaikanTanpaTersimpanOtomatis() = runBlocking {
        val vm = AsistenViewModel(AsistenGeminiPalsu())
        vm.ubahMasukan("Saya butuh buku basis data SQL")
        vm.prosesMintaSaran()

        assertNotNull(vm.uiState.value.saran)
        vm.ubahKategoriSaran("Sistem Informasi")
        assertEquals("Sistem Informasi", vm.uiState.value.saran?.kategoriBuku)

        vm.abaikanSaran()
        assertNull(vm.uiState.value.saran)
    }
}
