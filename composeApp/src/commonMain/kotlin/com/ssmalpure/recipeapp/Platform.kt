package com.ssmalpure.recipeapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform