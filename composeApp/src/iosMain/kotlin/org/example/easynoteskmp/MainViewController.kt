package org.example.easynoteskmp

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController {
    val db = getDataBaseBuilder().build()
    App(
        db.notesDao(),
        perfs = remember { createDataStore() }
    )
}