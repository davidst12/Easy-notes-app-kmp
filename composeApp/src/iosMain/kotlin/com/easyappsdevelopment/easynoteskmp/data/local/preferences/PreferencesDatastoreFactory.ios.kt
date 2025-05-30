package com.easyappsdevelopment.easynoteskmp.data.local.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath

actual class PreferencesDatastoreFactory {
    actual fun create(): DataStore<Preferences> {

        return PreferenceDataStoreFactory.createWithPath(
            produceFile = {createPath().toPath()}
        )
    }

    private fun createPath() : String {
        val directory = NSFileManager.defaultManager.DocumentDirectory?.relativePath
        return (requireNotNull(directory) + "/$DATA_STORE_FILE_NAME")
    }
}