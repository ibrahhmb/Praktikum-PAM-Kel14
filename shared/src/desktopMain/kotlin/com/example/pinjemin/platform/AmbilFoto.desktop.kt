package com.example.pinjemin.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

@Composable
actual fun rememberAmbilFoto(onHasil: (HasilFoto) -> Unit): PeluncurFoto {
    return remember(onHasil) {
        object : PeluncurFoto {
            override fun luncurkan() {
                onHasil(HasilFoto.Dibatalkan)
            }
        }
    }
}

actual fun bukaPengaturanAplikasi() {
    // Tidak tersedia di target Desktop/JVM
}
