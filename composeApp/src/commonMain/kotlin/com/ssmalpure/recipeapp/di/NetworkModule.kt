package com.ssmalpure.recipeapp.di

import com.ssmalpure.recipeapp.features.data.api.httpClient
import io.ktor.client.HttpClient
import org.koin.dsl.module

fun networkModule()=module{
    single<HttpClient>{
        httpClient
    }
}