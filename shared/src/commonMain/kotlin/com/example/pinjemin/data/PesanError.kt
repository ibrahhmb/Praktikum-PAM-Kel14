package com.example.pinjemin.data

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.http.HttpStatusCode

/**
 * Memetakan exception jaringan Ktor menjadi pesan kesalahan yang ramah pengguna.
 */
fun pesanUntuk(e: Throwable): String = when (e) {
    is HttpRequestTimeoutException -> "Koneksi habis waktu. Coba lagi."
    is ClientRequestException -> when (e.response.status) {
        HttpStatusCode.NotFound -> "Data peminjaman tidak ditemukan."
        else -> "Permintaan ditolak (${e.response.status.value})."
    }
    is ServerResponseException -> "Server sedang bermasalah, coba lagi nanti."
    else -> "Gagal terhubung ke server. Periksa koneksi internet Anda."
}
