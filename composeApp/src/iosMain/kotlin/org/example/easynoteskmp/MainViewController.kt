package org.example.easynoteskmp

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import org.example.easynoteskmp.Database.NotesRepository
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.ViewModels.NoteViewModel
import platform.UIKit.UIDevice

fun MainViewController() = ComposeUIViewController {

    val db = getDataBaseBuilder().build()
    val dao = db.notesDao()
    val repository = NotesRepository(dao)
    val homeViewModel = NoteViewModel(repository)
    val detailedViewModel = NoteDetailedViewModel(repository)

    val perfs = createDataStore()
    val prefHandler = PreferencesHandler.getInstance(perfs)

    App(
        homeViewModel,
        detailedViewModel
    )
}

actual fun isIosSystem(): Boolean{
    return UIDevice.currentDevice.systemName().contains("ios", true)
}