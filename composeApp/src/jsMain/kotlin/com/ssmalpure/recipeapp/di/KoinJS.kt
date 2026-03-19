package com.ssmalpure.recipeapp.di

import com.ssmalpure.recipeapp.dbFactory.DatabaseFactory
import org.koin.dsl.module

val jsModules= module {
    single { DatabaseFactory() }
}

fun initKoinJS()= initMain(additionModules = listOf(jsModules))