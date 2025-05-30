package com.easyappsdevelopment.easynoteskmp.di

import com.easyappsdevelopment.easynoteskmp.data.local.database.DatabaseFactory
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesDatastoreFactory
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModule: Module
    get() = module {
        single { DatabaseFactory(androidApplication()) }
        single { PreferencesDatastoreFactory(androidApplication()) }
    }