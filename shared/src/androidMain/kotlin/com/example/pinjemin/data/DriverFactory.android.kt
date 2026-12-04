package com.example.pinjemin.data

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.pinjemin.db.PinjeminDatabase

actual class DriverFactory(private val context: Context) {
    actual fun buatDriver(): SqlDriver =
        AndroidSqliteDriver(PinjeminDatabase.Schema, context, "pinjemin.db")
}
