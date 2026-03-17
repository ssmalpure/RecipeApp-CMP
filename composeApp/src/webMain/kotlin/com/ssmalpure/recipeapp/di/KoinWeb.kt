package com.ssmalpure.recipeapp.di

import org.koin.dsl.module

val webModules= module {

}

fun initKoinWEB()= initMain(additionModules = listOf(webModules))