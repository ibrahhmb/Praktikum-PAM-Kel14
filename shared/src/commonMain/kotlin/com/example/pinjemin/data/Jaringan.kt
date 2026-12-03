package com.example.pinjemin.data

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

private val jsonJaringan = Json {
    ignoreUnknownKeys = true
}

private fun HttpClientConfig<*>.konfigurasiUmum() {
    expectSuccess = true
    install(ContentNegotiation) {
        json(jsonJaringan)
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 10_000
    }
}

/**
 * Membuat instance [HttpClient] dengan engine bawaan platform (OkHttp/Darwin)
 * serta konfigurasi JSON, batas waktu, dan validasi status HTTP.
 */
fun buatClient(): HttpClient = HttpClient {
    konfigurasiUmum()
}

/**
 * Membuat [HttpClient] menggunakan [engine] khusus (misalnya `MockEngine` pada unit test)
 * dengan konfigurasi identik dengan klien produksi.
 */
fun buatClient(engine: HttpClientEngine): HttpClient = HttpClient(engine) {
    konfigurasiUmum()
}
