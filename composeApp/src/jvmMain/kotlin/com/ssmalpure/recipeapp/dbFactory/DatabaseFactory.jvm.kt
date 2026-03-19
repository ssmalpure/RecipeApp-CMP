package com.ssmalpure.recipeapp.dbFactory

import app.cash.sqldelight.async.coroutines.awaitCreate
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.ssmalpure.recipeapp.ReciperAppCmpAppDb

actual class DatabaseFactory {
    actual suspend fun createDriver(): SqlDriver {
        val driver= JdbcSqliteDriver(
            JdbcSqliteDriver.IN_MEMORY
        )

        ReciperAppCmpAppDb.Schema.awaitCreate(driver)
        return driver

    }
}