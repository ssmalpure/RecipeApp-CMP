package com.ssmalpure.recipeapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

val koin=initKoinJVM()

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "RecipeApp",
    ) {
        App()
    }
}