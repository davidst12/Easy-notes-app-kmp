package com.easyappsdevelopment.easynoteskmp.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.easyappsdevelopment.easynoteskmp.data.local.database.DatabaseFactory
import com.easyappsdevelopment.easynoteskmp.data.local.database.NotesDatabase
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesDatastoreFactory
import com.easyappsdevelopment.easynoteskmp.data.repository.NotesRepositoryImpl
import com.easyappsdevelopment.easynoteskmp.domain.repository.IPreferencesRepository
import com.easyappsdevelopment.easynoteskmp.domain.repository.IRepository
import com.easyappsdevelopment.easynoteskmp.data.repository.PreferencesRepositoryImpl
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.AddNotesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.DeleteNotesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.GetNoteByIdUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.GetNotesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.NoteUseCases
import com.easyappsdevelopment.easynoteskmp.domain.usecase.notes.UpdateNotesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.GetUserPreferencesUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.PreferencesUseCases
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.UpdateFontSizeUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.UpdateLayoutStyleUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.UpdateSortOrderUseCase
import com.easyappsdevelopment.easynoteskmp.domain.usecase.preferences.UpdateThemeUseCase
import com.easyappsdevelopment.easynoteskmp.presentation.shared.NoteSharedViewModel
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule = module {

    // Database
    single {
        get<DatabaseFactory>().create()
            .build()
    }
    single {get<NotesDatabase>().notesDao()}

    // Preferences
    single<DataStore<Preferences>> {
        get<PreferencesDatastoreFactory>().create()
    }

    // repositories
    // singleOf(::FakeRepository).bind(IRepository::class)
    singleOf(::NotesRepositoryImpl).bind(IRepository::class)
    singleOf(::PreferencesRepositoryImpl).bind<IPreferencesRepository>()

    single { GetUserPreferencesUseCase(get()) }
    single { UpdateThemeUseCase(get()) }
    single { UpdateFontSizeUseCase(get()) }
    single { UpdateSortOrderUseCase(get()) }
    single { UpdateLayoutStyleUseCase(get()) }
    single {
        PreferencesUseCases(
            getPreferences = get(),
            updateTheme = get(),
            updateFontSize = get(),
            updateSortOrder = get(),
            updateLayoutStyle = get()
        )
    }

    single { AddNotesUseCase(get()) }
    single { DeleteNotesUseCase(get()) }
    single { GetNotesUseCase(get()) }
    single { GetNoteByIdUseCase(get()) }
    single { UpdateNotesUseCase(get()) }

    single {
        NoteUseCases(
            addNotes = get(),
            deleteNotes = get(),
            getNotes = get(),
            getNoteById = get(),
            updateNotes = get()
        )
    }

    // ViewModels
    viewModel {
        NoteSharedViewModel(
            notesUseCase = get(),
            preferencesUseCase = get()
        )
    }

}