package com.ssmalpure.recipeapp.features.common.data.database

import com.ssmalpure.recipeapp.ReciperAppCmpAppDb
import com.ssmalpure.recipeapp.dbFactory.DatabaseFactory
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class DbHelper(private val driverFactory: DatabaseFactory) {
    private var db: ReciperAppCmpAppDb?=null
    private val mutex= Mutex()

    suspend fun <Result: Any> withDatabase(block: suspend (ReciperAppCmpAppDb)->Result) = mutex.withLock{
        if(db==null){
            db= createDb(driverFactory)
        }

        return@withLock block(db!!)
    }

    private suspend fun createDb(driverFactory: DatabaseFactory) : ReciperAppCmpAppDb {
        return ReciperAppCmpAppDb(driver = driverFactory.createDriver())
    }
}