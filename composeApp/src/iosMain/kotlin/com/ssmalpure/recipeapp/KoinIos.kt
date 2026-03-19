package com.ssmalpure.recipeapp

import com.ssmalpure.recipeapp.dbFactory.DatabaseFactory
import com.ssmalpure.recipeapp.di.initMain
import org.koin.dsl.module

val iosModules= module {
    single { DatabaseFactory() }
}

fun initKoinIOS()= initMain(additionModules = listOf(iosModules))