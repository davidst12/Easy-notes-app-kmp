package com.easyappsdevelopment.easynoteskmp

import androidx.compose.ui.window.ComposeUIViewController
import com.easyappsdevelopment.easynoteskmp.data.repository.NotesRepository
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesHandler
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteDetailedViewModel
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteViewModel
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