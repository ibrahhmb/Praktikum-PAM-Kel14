package com.example.pinjemin.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.example.pinjemin.db.PinjeminDatabase

actual class DriverFactory {
    actual fun buatDriver(): SqlDriver =
        NativeSqliteDriver(PinjeminDatabase.Schema, "pinjemin.db")
}
