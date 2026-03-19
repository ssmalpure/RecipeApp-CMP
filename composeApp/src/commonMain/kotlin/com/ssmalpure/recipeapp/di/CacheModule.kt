package com.ssmalpure.recipeapp.di

import com.ssmalpure.recipeapp.features.common.data.database.DbHelper
import com.ssmalpure.recipeapp.features.common.data.database.daos.RecipeDao
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import org.koin.dsl.module
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext.get

fun cacheModule()=module{
    single<CoroutineContext>{
        Dispatchers.Default
    }
    single { CoroutineScope(get()) }

    single{ DbHelper(get()) }
    single{ RecipeDao(get()) }
}