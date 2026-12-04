package com.example.pinjemin.data

import app.cash.sqldelight.db.SqlDriver
import com.example.pinjemin.db.PinjeminDatabase

/**
 * Pabrik driver SQLDelight lintas platform (Android & iOS).
 */
expect class DriverFactory {
    fun buatDriver(): SqlDriver
}

/**
 * Membuat instance [PinjeminDatabase] dari [DriverFactory] platform aktif.
 */
fun buatDatabase(driverFactory: DriverFactory): PinjeminDatabase =
    PinjeminDatabase(driverFactory.buatDriver())
