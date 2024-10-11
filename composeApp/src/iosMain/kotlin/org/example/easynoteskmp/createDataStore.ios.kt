package org.example.easynoteskmp

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import io.github.xxfast.kstore.file.utils.DocumentDirectory
import io.github.xxfast.kstore.utils.ExperimentalKStoreApi
import kotlinx.cinterop.ExperimentalForeignApi
import org.example.easynoteskmp.Database.DATA_STORE_FILE_NAME
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask
import platform.posix.err

@OptIn(ExperimentalForeignApi::class, ExperimentalKStoreApi::class)
fun createDataStore(): DataStore<Preferences> {
    return org.example.easynoteskmp.Database.createDataStore {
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