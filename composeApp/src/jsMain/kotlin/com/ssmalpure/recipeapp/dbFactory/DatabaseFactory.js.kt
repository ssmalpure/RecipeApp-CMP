package com.ssmalpure.recipeapp.dbFactory

import app.cash.sqldelight.async.coroutines.awaitCreate
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.worker.WebWorkerDriver
import com.ssmalpure.recipeapp.ReciperAppCmpAppDb
import org.w3c.dom.Worker
import kotlin.js.js

actual class DatabaseFactory {
    actual suspend fun createDriver(): SqlDriver {
        val driver = WebWorkerDriver(
            Worker(
                js("""new URL("@cashapp/sqldelight-sqljs-worker/sqljs.worker.js", import.meta.url)""")
            )
        )

        ReciperAppCmpAppDb.Schema.awaitCreate(driver)
        return driver

    }
}