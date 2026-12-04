package com.example.pinjemin.di

import com.example.pinjemin.ai.AsistenGemini
import com.example.pinjemin.ai.AsistenGeminiPalsu
import com.example.pinjemin.ai.LayananAsisten
import com.example.pinjemin.data.DriverFactory
import com.example.pinjemin.data.PeminjamanApi
import com.example.pinjemin.data.Sumber
import com.example.pinjemin.data.SumberPeminjamanJaringan
import com.example.pinjemin.data.SumberPeminjamanOffline
import com.example.pinjemin.data.SumberPeminjamanPalsu
import com.example.pinjemin.data.buatClient
import com.example.pinjemin.data.buatDatabase
import com.example.pinjemin.model.Peminjaman
import com.example.pinjemin.ui.AsistenViewModel
import com.example.pinjemin.ui.DaftarPeminjamanViewModel
import com.example.pinjemin.ui.DetailPeminjamanViewModel
import com.example.pinjemin.ui.FormPeminjamanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun modulData(driverFactory: DriverFactory? = null) = module {
    single { buatClient() }
    single { PeminjamanApi(get()) }
    single<Sumber<Peminjaman>> {
        val api: PeminjamanApi = get()
        if (driverFactory != null) {
            SumberPeminjamanOffline(buatDatabase(driverFactory), api)
        } else {
            SumberPeminjamanJaringan(api)
        }
    }
    single<LayananAsisten> { AsistenGemini(get()) }
}

val modulUi = module {
    viewModel { DaftarPeminjamanViewModel(get()) }
    viewModel { FormPeminjamanViewModel(get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { (id: Int, cadangan: Peminjaman?) ->
        DetailPeminjamanViewModel(id = id, sumber = get(), cadangan = cadangan)
    }
}

fun modulUji(
    sumber: Sumber<Peminjaman> = SumberPeminjamanPalsu(),
    layananAsisten: LayananAsisten = AsistenGeminiPalsu()
) = module {
    single<Sumber<Peminjaman>> { sumber }
    single<LayananAsisten> { layananAsisten }
    viewModel { DaftarPeminjamanViewModel(get(), autoMuat = false) }
    viewModel { FormPeminjamanViewModel(get()) }
    viewModel { AsistenViewModel(get()) }
}
