package com.ssmalpure.recipeapp

import com.ssmalpure.recipeappcmp.di.initMain
import org.koin.dsl.module

val iosModules= module {

}

fun initKoinIOS()= initMain(additionModules = listOf(iosModules))