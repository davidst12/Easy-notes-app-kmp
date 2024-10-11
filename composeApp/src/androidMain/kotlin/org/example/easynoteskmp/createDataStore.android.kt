package org.example.easynoteskmp

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import org.example.easynoteskmp.PreferencesDatastore.DATA_STORE_FILE_NAME

fun createDataStore(context: Context): DataStore<Preferences> {
    return org.example.easynoteskmp.PreferencesDatastore.createDataStore {
        context.filesDir.resolve(DATA_STORE_FILE_NAME).absolutePath
    }
}