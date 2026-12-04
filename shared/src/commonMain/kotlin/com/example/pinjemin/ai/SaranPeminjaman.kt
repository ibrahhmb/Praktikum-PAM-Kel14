package com.example.pinjemin.ai

import kotlinx.serialization.Serializable

/**
 * Keluaran JSON terstruktur dari Gemini untuk rekomendasi peminjaman buku.
 */
@Serializable
data class SaranPeminjaman(
    val judulBuku: String,
    val penulisBuku: String,
    val kategoriBuku: String,
    val alasanRingkas: String
)

/**
 * Prompt terstruktur untuk asisten perpustakaan Pinjemin.
 */
object PromptAsistenPeminjaman {
    const val SISTEM_PROMPT = """
Peran: Kamu adalah Asisten Pustaka Pinjemin untuk perpustakaan kampus.
Konteks: Pengguna menuliskan kebutuhan belajar atau topik tugas kuliah dalam bahasa bebas.
Tugas: Sarankan 1 buku yang paling relevan dalam format JSON terstruktur.
Format JSON wajib:
{
  "judulBuku": "string",
  "penulisBuku": "string",
  "kategoriBuku": "string",
  "alasanRingkas": "string (maksimal 1 kalimat)"
}
Contoh:
Masukan: "Saya butuh referensi belajar Kotlin Multiplatform dan Ktor untuk tugas PAM."
Keluaran: {"judulBuku":"Kotlin Multiplatform in Action","penulisBuku":"JetBrains & Tim","kategoriBuku":"Teknologi","alasanRingkas":"Membahas arsitektur KMP dan Ktor Client untuk aplikasi mobile."}
"""

    fun rakitPrompt(masukanPengguna: String): String =
        "$SISTEM_PROMPT\nMasukan pengguna: \"${masukanPengguna.trim()}\"\nKeluaran JSON:"
}
