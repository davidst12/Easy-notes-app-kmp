package com.easyappsdevelopment.easynoteskmp.di

import com.easyappsdevelopment.easynoteskmp.data.local.DatabaseFactory
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.Module
import org.koin.dsl.module

val platformModule: Module
    get() = module {
        single { DatabaseFactory(androidApplication()) }
        // single { PreferencesDatastoreFactory(androidApplication()) }
    }