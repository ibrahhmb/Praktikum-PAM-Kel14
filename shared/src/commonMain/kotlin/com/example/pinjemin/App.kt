package com.example.pinjemin

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.pinjemin.ai.AsistenGemini
import com.example.pinjemin.data.DriverFactory
import com.example.pinjemin.data.PeminjamanApi
import com.example.pinjemin.data.Sumber
import com.example.pinjemin.data.SumberPeminjamanJaringan
import com.example.pinjemin.data.SumberPeminjamanOffline
import com.example.pinjemin.data.buatClient
import com.example.pinjemin.data.buatDatabase
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.nav.RuteAsisten
import com.example.pinjemin.nav.RuteBeranda
import com.example.pinjemin.nav.RuteDetail
import com.example.pinjemin.nav.RuteForm
import com.example.pinjemin.nav.RuteProfil
import com.example.pinjemin.nav.TAB_UTAMA
import com.example.pinjemin.nav.pindahTab
import com.example.pinjemin.ui.AsistenViewModel
import com.example.pinjemin.ui.DaftarPeminjamanScreen
import com.example.pinjemin.ui.DaftarPeminjamanUiState
import com.example.pinjemin.ui.DaftarPeminjamanViewModel
import com.example.pinjemin.ui.DetailPeminjamanViewModel
import com.example.pinjemin.ui.FormPeminjamanScreen
import com.example.pinjemin.ui.FormPeminjamanViewModel
import com.example.pinjemin.ui.LayarAsistenScreen
import com.example.pinjemin.ui.LayarDetailPeminjaman
import com.example.pinjemin.ui.LayarProfilScreen

@Composable
@Preview
fun App(driverFactory: DriverFactory? = null) {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            val httpClient = remember { buatClient() }
            DisposableEffect(httpClient) {
                onDispose { httpClient.close() }
            }

            val sumberJaringan: Sumber<Peminjaman> = remember(httpClient, driverFactory) {
                val api = PeminjamanApi(httpClient)
                if (driverFactory != null) {
                    SumberPeminjamanOffline(buatDatabase(driverFactory), api)
                } else {
                    SumberPeminjamanJaringan(api)
                }
            }

            val daftarViewModel: DaftarPeminjamanViewModel = viewModel {
                DaftarPeminjamanViewModel(sumberJaringan)
            }
            val formViewModel: FormPeminjamanViewModel = viewModel {
                FormPeminjamanViewModel(sumberJaringan)
            }

            val daftarState by daftarViewModel.state.collectAsState()
            val daftarPeminjaman = (daftarState as? DaftarPeminjamanUiState.Berhasil)?.daftar.orEmpty()

            val nav = rememberNavController()
            val entry by nav.currentBackStackEntryAsState()
            val destinasi = entry?.destination

            val tampilkanBottomBar = destinasi == null ||
                TAB_UTAMA.any { destinasi.hasRoute(it.rute::class) }

            Scaffold(
                containerColor = Color(0xFFF8FAFC),
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                bottomBar = {
                    if (tampilkanBottomBar) {
                        NavigationBar(
                            containerColor = Color.White
                        ) {
                            TAB_UTAMA.forEach { tab ->
                                NavigationBarItem(
                                    selected = destinasi?.hasRoute(tab.rute::class) == true,
                                    onClick = { pindahTab(nav, tab.rute) },
                                    icon = {
                                        Icon(
                                            imageVector = tab.ikon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = Color(0xFF1E3A8A),
                                        selectedTextColor = Color(0xFF1E3A8A),
                                        indicatorColor = Color(0xFFDBEAFE),
                                        unselectedIconColor = Color(0xFF64748B),
                                        unselectedTextColor = Color(0xFF64748B)
                                    )
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = nav,
                    startDestination = RuteBeranda,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .consumeWindowInsets(innerPadding)
                ) {
                    composable<RuteBeranda> {
                        DaftarPeminjamanScreen(
                            state = daftarState,
                            onCobaLagi = daftarViewModel::muat,
                            onPilihPeminjaman = { peminjaman ->
                                nav.navigate(RuteDetail(peminjaman.id))
                            },
                            onTambahPeminjaman = {
                                nav.navigate(RuteForm)
                            }
                        )
                    }

                    composable<RuteAsisten> {
                        val asistenViewModel: AsistenViewModel = viewModel {
                            AsistenViewModel(AsistenGemini(httpClient))
                        }
                        LayarAsistenScreen(
                            vm = asistenViewModel,
                            onPakaiSaran = { saran ->
                                formViewModel.ubahJudulBuku(saran.judulBuku)
                                formViewModel.ubahPenulisBuku(saran.penulisBuku)
                                formViewModel.ubahKategoriBuku(saran.kategoriBuku)
                                nav.navigate(RuteForm)
                            }
                        )
                    }

                    composable<RuteProfil> {
                        LayarProfilScreen(daftarPeminjaman = daftarPeminjaman)
                    }

                    composable<RuteDetail> { backStackEntry ->
                        val rute: RuteDetail = backStackEntry.toRoute()
                        val cadangan = daftarPeminjaman.find { it.id == rute.id }
                        val detailViewModel: DetailPeminjamanViewModel = viewModel(
                            key = "detail_${rute.id}"
                        ) {
                            DetailPeminjamanViewModel(
                                id = rute.id,
                                sumber = sumberJaringan,
                                cadangan = cadangan
                            )
                        }
                        LayarDetailPeminjaman(
                            vm = detailViewModel,
                            onKembali = { nav.popBackStack() }
                        )
                    }

                    composable<RuteForm> {
                        FormPeminjamanScreen(
                            vm = formViewModel,
                            onKembali = { nav.popBackStack() },
                            onBerhasilSimpan = { nav.popBackStack() },
                            onTersimpan = { tersimpan ->
                                daftarViewModel.sisipkanAtauPerbarui(tersimpan)
                            }
                        )
                    }
                }
            }
        }
    }
}
