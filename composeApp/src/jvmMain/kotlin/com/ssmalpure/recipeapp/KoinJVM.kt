package com.ssmalpure.recipeapp

import com.ssmalpure.recipeapp.di.initMain
import org.koin.dsl.module

val jvmModules= module {

}

fun initKoinJVM()= initMain(additionModules = listOf(jvmModules))