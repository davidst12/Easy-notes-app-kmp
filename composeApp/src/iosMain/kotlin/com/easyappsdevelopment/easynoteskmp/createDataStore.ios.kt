package com.easyappsdevelopment.easynoteskmp

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import io.github.xxfast.kstore.file.utils.DocumentDirectory
import io.github.xxfast.kstore.utils.ExperimentalKStoreApi
import kotlinx.cinterop.ExperimentalForeignApi
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.DATA_STORE_FILE_NAME
import platform.Foundation.NSFileManager

@OptIn(ExperimentalForeignApi::class, ExperimentalKStoreApi::class)
fun createDataStore(): DataStore<Preferences> {
    return com.easyappsdevelopment.easynoteskmp.data.local.preferences.createDataStore {
        /*val directory = NSFileManager.defaultManager.URLForDirectory(
            directory = NSDocumentDirectory,
            inDomain = NSUserDomainMask,
            appropriateForURL = null,
            create = false,
            error = null
        )*/
        val directory = NSFileManager.defaultManager.DocumentDirectory?.relativePath
        requireNotNull(directory) + "/$DATA_STORE_FILE_NAME"
    }
}