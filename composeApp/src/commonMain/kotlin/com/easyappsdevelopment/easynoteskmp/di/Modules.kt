package com.easyappsdevelopment.easynoteskmp.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.easyappsdevelopment.easynoteskmp.data.local.database.NotesDatabase
import com.easyappsdevelopment.easynoteskmp.data.repository.FakeRepository
import com.easyappsdevelopment.easynoteskmp.data.repository.IRepository
import com.easyappsdevelopment.easynoteskmp.data.repository.NotesRepository
import com.easyappsdevelopment.easynoteskmp.presentation.note_shared.NoteSharedViewModel
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.compose.viewmodel.dsl.viewModelOf
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.binds
import org.koin.dsl.module

// expect val platformModule: Module

val sharedModule = module {

    // Database
    /*single {
        get<DatabaseFactory>().create()
            .build()
    }*/
    single {get<NotesDatabase>().notesDao()}

    // Preferences
    /*single<DataStore<Preferences>> {
        get<PreferencesDatastoreFactory>().create()
    }*/

    // repositories
    singleOf(::FakeRepository).bind(IRepository::class)
    // singleOf(::NotesRepository).bind<IRepository>()
    //singleOf(::PreferencesRepositoryImpl).bind<IPreferencesRepository>()

    // viewModels
    // viewModelOf(::NoteSharedViewModel)
    // viewModelOf(::NoteSharedViewModel)
    // ViewModels
    viewModel {
        NoteSharedViewModel(
            repository = get()
        )
    }

}