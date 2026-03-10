package com.aquilax.dunkler_falk

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "DunklerFalke",
    ) {
        App(BiometricManager(null))
    }
}