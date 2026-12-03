package com.example.pinjemin.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import kotlinx.serialization.Serializable

/**
 * Lima rute bertipe untuk aplikasi Pinjem.in:
 * 1. [RuteBeranda] — Layar daftar peminjaman (tab utama)
 * 2. [RuteAsisten] — Layar asisten AI perpustakaan (tab utama, fitur AI minggu 9)
 * 3. [RuteProfil] — Layar profil anggota & info kelompok (tab utama)
 * 4. [RuteDetail] — Layar detail peminjaman berdasarkan [id]
 * 5. [RuteForm] — Layar form pengajuan peminjaman baru
 */
@Serializable
data object RuteBeranda

@Serializable
data object RuteAsisten

@Serializable
data object RuteProfil

@Serializable
data class RuteDetail(val id: Int)

@Serializable
data object RuteForm

data class ItemTabNavigasi(
    val label: String,
    val ikon: ImageVector,
    val rute: Any
)

val TAB_UTAMA = listOf(
    ItemTabNavigasi(
        label = "Beranda",
        ikon = Icons.Default.Home,
        rute = RuteBeranda
    ),
    ItemTabNavigasi(
        label = "Asisten",
        ikon = Icons.Default.Star,
        rute = RuteAsisten
    ),
    ItemTabNavigasi(
        label = "Profil",
        ikon = Icons.Default.Person,
        rute = RuteProfil
    )
)

/**
 * Berpindah tab pada NavigationBar tanpa menumpuk back stack dan menjaga state tiap tab.
 */
fun pindahTab(nav: NavController, rute: Any) {
    nav.navigate(rute) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
