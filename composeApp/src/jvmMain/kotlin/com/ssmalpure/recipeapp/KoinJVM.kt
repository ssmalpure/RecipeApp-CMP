package com.ssmalpure.recipeapp

import com.ssmalpure.recipeapp.dbFactory.DatabaseFactory
import com.ssmalpure.recipeapp.di.initMain
import org.koin.dsl.module

val jvmModules= module {
    single { DatabaseFactory() }
}

fun initKoinJVM()= initMain(additionModules = listOf(jvmModules))