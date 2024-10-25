package org.example.easynoteskmp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "EasyNotesKMP",
    ) {
        //App()
    }
}

fun isIosSystem(): Boolean{
    return false
}