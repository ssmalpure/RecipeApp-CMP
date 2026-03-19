package com.ssmalpure.recipeapp

import android.app.Application
import com.ssmalpure.recipeapp.dbFactory.DatabaseFactory
import com.ssmalpure.recipeapp.di.initMain
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

class MainApplication: Application() {
    
    private val androidModules= module { 
        single { DatabaseFactory(applicationContext) }
    }

    override fun onCreate() {
        super.onCreate()
        setupKoin()
    }
    
    private fun setupKoin(){
        initMain(additionModules = listOf(androidModules)){
            androidContext(this@MainApplication)
        }
    }
}
