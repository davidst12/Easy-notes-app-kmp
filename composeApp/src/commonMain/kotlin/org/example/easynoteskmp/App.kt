package org.example.easynoteskmp

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.lifecycle.viewmodel.compose.viewModel
import org.jetbrains.compose.ui.tooling.preview.Preview

import org.example.easynoteskmp.Database.NoteDao
import org.example.easynoteskmp.Database.NotesRepository
import org.example.easynoteskmp.ViewModels.NoteDetailedViewModel
import org.example.easynoteskmp.ViewModels.NoteViewModel
import org.example.easynoteskmp.UI.Navigation
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler

@Composable
@Preview
fun App(
    notesDao: NoteDao,
    perfs: DataStore<Preferences>,
) {
    MaterialTheme {
        val repository = NotesRepository(notesDao)
        val viewModel : NoteViewModel = viewModel { NoteViewModel(repository) }
        val detailedViewModel : NoteDetailedViewModel = viewModel { NoteDetailedViewModel(repository) }

        val prefHandler = PreferencesHandler.getInstance(perfs)
        val event = prefHandler.preferencesChangeEvent

        Navigation(viewModel, detailedViewModel)
    }
}
