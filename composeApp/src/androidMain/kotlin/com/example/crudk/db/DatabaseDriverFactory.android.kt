package com.example.crudk.db

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver

actual class DatabaseDriverFactory actual constructor(
    context: Any?
) {
    private val appContext = context as Context

    actual fun createDriver(): SqlDriver =
        AndroidSqliteDriver(
            AppDatabase.Schema,
            appContext,
            "task.db"
        )
}
