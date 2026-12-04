package com.example.pinjemin.platform

import androidx.compose.runtime.Composable

/**
 * Hasil permintaan izin dan pengambilan foto buku.
 */
sealed interface HasilFoto {
    data class Berhasil(val labelFoto: String) : HasilFoto
    data object Ditolak : HasilFoto
    data object Dibatalkan : HasilFoto
}

/**
 * Kontrak peluncur kamera lintas platform.
 */
interface PeluncurFoto {
    fun luncurkan()
}

/**
 * Implementasi palsu [PeluncurFoto] untuk unit test dan preview tanpa perangkat fisik.
 */
class PeluncurFotoPalsu(
    private val hasilSimulasi: HasilFoto,
    private val onHasil: (HasilFoto) -> Unit
) : PeluncurFoto {
    override fun luncurkan() {
        onHasil(hasilSimulasi)
    }
}

/**
 * Menyediakan [PeluncurFoto] yang meminta izin kamera saat tombol ditekan.
 */
@Composable
expect fun rememberAmbilFoto(onHasil: (HasilFoto) -> Unit): PeluncurFoto

/**
 * Membuka halaman pengaturan aplikasi sistem agar pengguna dapat mengaktifkan izin kamera.
 */
expect fun bukaPengaturanAplikasi()
