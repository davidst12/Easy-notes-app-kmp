package com.easyappsdevelopment.easynoteskmp.data.local.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

expect class PreferencesDatastoreFactory {
    fun create() : DataStore<Preferences>
}

internal const val DATA_STORE_FILE_NAME = "perfs.preferences_pb"