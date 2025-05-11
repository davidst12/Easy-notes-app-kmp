package com.easyappsdevelopment.easynoteskmp

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.DATA_STORE_FILE_NAME

fun createDataStore(context: Context): DataStore<Preferences> {
    return com.easyappsdevelopment.easynoteskmp.data.local.preferences.createDataStore {
        context.filesDir.resolve(DATA_STORE_FILE_NAME).absolutePath
    }
}