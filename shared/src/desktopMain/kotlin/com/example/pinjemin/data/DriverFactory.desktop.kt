package com.example.pinjemin.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.pinjemin.db.PinjeminDatabase

/**
 * Implementasi [DriverFactory] untuk target JVM/Desktop (in-memory SQLite).
 */
actual class DriverFactory {
    actual fun buatDriver(): SqlDriver {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        PinjeminDatabase.Schema.create(driver)
        return driver
    }
}
