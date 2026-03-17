package com.ssmalpure.recipeapp.di

import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import kotlin.collections.plus

fun initMain(
    additionModules: List<Module> = emptyList(),
    appDeclaration: KoinAppDeclaration={}
)= startKoin{
    appDeclaration()
    modules(additionModules + cacheModule() + networkModule() + viewmodelModule() + dataModule())
}