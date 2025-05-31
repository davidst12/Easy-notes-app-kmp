package com.easyappsdevelopment.easynoteskmp.data.local.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import io.github.xxfast.kstore.file.utils.DocumentDirectory
import io.github.xxfast.kstore.utils.ExperimentalKStoreApi
import okio.Path.Companion.toPath
import platform.Foundation.NSFileManager

actual class PreferencesDatastoreFactory {
    actual fun create(): DataStore<Preferences> {

        return PreferenceDataStoreFactory.createWithPath(
            produceFile = {createPath().toPath()}
        )
    }

    @OptIn(ExperimentalKStoreApi::class)
    private fun createPath() : String {
        val directory = NSFileManager.defaultManager.DocumentDirectory?.relativePath
        return (requireNotNull(directory) + "/$DATA_STORE_FILE_NAME")
    }
}