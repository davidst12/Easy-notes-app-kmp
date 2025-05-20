package com.easyappsdevelopment.easynoteskmp.data.local

import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.easyappsdevelopment.easynoteskmp.data.local.database.NotesDatabase
import io.github.xxfast.kstore.utils.ExperimentalKStoreApi

@OptIn(ExperimentalKStoreApi::class)
class DatabaseFactory {
    actual fun create(): RoomDatabase.Builder<NotesDatabase> {

        val dbFilePath = NSFileManager.defaultManager.DocumentDirectory?.relativePath + "/notes.db"

        return Room.databaseBuilder<NotesDatabase>(
            name = dbFilePath,
            factory = { NotesDatabase::class.instantiateImpl() }
        ).setDriver(BundledSQLiteDriver())
    }

    /*private fun documentDirectory(): String {
        val documentDirectory = NSFileManager.defaultManager.URLsForDirectory(
            directory = NSDocumentDirectory,
            inDomains = NSUserDomainMask,
        )
        return requireNotNull(documentDirectory?)
    }*/
}