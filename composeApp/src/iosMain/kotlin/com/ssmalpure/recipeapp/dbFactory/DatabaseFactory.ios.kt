package com.ssmalpure.recipeapp.dbFactory

import app.cash.sqldelight.async.coroutines.synchronous
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.ssmalpure.recipeapp.ReciperAppCmpAppDb


actual class DatabaseFactory {
    actual suspend fun createDriver(): SqlDriver {
        return NativeSqliteDriver(
            ReciperAppCmpAppDb.Schema.synchronous(),
            DB_FILE_NAME
        )
    }
}