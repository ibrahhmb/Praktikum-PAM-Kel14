package com.example.pinjemin.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

interface LayananAsisten {
    suspend fun sarankan(masukan: String): SaranPeminjaman
}

@Serializable
private data class GeminiRequest(
    val contents: List<GeminiContent>,
    val generationConfig: GeminiGenerationConfig
)

@Serializable
private data class GeminiContent(
    val parts: List<GeminiPart>
)

@Serializable
private data class GeminiPart(
    val text: String
)

@Serializable
private data class GeminiGenerationConfig(
    val responseMimeType: String = "application/json"
)

@Serializable
private data class GeminiResponse(
    val candidates: List<GeminiCandidate> = emptyList()
)

@Serializable
private data class GeminiCandidate(
    val content: GeminiContent? = null
)

/**
 * Klien REST Gemini menggunakan Ktor [HttpClient] dengan keluaran JSON terstruktur.
 */
class AsistenGemini(
    private val client: HttpClient,
    private val apiKey: String = ambilGeminiApiKey(),
    private val model: String = "gemini-2.5-flash"
) : LayananAsisten {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun sarankan(masukan: String): SaranPeminjaman {
        if (apiKey.isBlank()) {
            return AsistenGeminiPalsu().sarankan(masukan)
        }

        val url = "https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent?key=$apiKey"
        val bodyRequest = GeminiRequest(
            contents = listOf(
                GeminiContent(parts = listOf(GeminiPart(PromptAsistenPeminjaman.rakitPrompt(masukan))))
            ),
            generationConfig = GeminiGenerationConfig(responseMimeType = "application/json")
        )

        val response: GeminiResponse = client.post(url) {
            contentType(ContentType.Application.Json)
            setBody(bodyRequest)
        }.body()

        val teksJson = response.candidates.firstOrNull()
            ?.content?.parts?.firstOrNull()?.text
            ?: error("Respons Gemini kosong")

        return json.decodeFromString<SaranPeminjaman>(teksJson)
    }
}

/**
 * Implementasi palsu [LayananAsisten] untuk unit test dan demo offline tanpa API key.
 */
class AsistenGeminiPalsu : LayananAsisten {
    override suspend fun sarankan(masukan: String): SaranPeminjaman {
        val teks = masukan.lowercase()
        return when {
            "kotlin" in teks || "pam" in teks || "mobile" in teks -> SaranPeminjaman(
                judulBuku = "Pemrograman Kotlin Multiplatform",
                penulisBuku = "Jane Doe",
                kategoriBuku = "Teknologi",
                alasanRingkas = "Cocok untuk memahami arsitektur KMP, Compose, dan Ktor."
            )
            "basis data" in teks || "sql" in teks || "database" in teks -> SaranPeminjaman(
                judulBuku = "Basis Data Relasional",
                penulisBuku = "Abdul Kadir",
                kategoriBuku = "Basis Data",
                alasanRingkas = "Membahas perancangan skema relasional dan kueri SQL."
            )
            else -> SaranPeminjaman(
                judulBuku = "Clean Architecture",
                penulisBuku = "Robert C. Martin",
                kategoriBuku = "Rekayasa Perangkat Lunak",
                alasanRingkas = "Memberikan prinsip dasar arsitektur perangkat lunak yang rapi."
            )
        }
    }
}
