package com.example.pinjemin.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

/**
 * Alamat dasar REST API My JSON Server berbasis db.json repositori kelompok.
 */
const val BASE_URL = "https://my-json-server.typicode.com/ibrahhmb/Praktikum-PAM-Kel14"

/**
 * Lapisan HTTP Ktor untuk mengambil daftar, detail, dan mengirim peminjaman baru ke REST API.
 */
class PeminjamanApi(
    private val client: HttpClient,
    private val baseUrl: String = BASE_URL
) {
    suspend fun semua(): List<PeminjamanDto> =
        client.get("$baseUrl/peminjaman").body()

    suspend fun ambil(id: Int): PeminjamanDto =
        client.get("$baseUrl/peminjaman/$id").body()

    suspend fun kirim(baru: PeminjamanBaruDto): PeminjamanDto =
        client.post("$baseUrl/peminjaman") {
            contentType(ContentType.Application.Json)
            setBody(baru)
        }.body()
}
