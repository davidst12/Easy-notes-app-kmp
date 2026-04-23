package com.easyappsdevelopment.easynoteskmp.data.local.database

import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import io.github.xxfast.kstore.file.utils.DocumentDirectory
import io.github.xxfast.kstore.utils.ExperimentalKStoreApi
import platform.Foundation.NSFileManager

@OptIn(ExperimentalKStoreApi::class)
actual class DatabaseFactory {
    actual fun create(): RoomDatabase.Builder<NotesDatabase> {

        val dbFilePath = NSFileManager.defaultManager.DocumentDirectory?.relativePath + "/notes.db"

        return Room.databaseBuilder<NotesDatabase>(
            name = dbFilePath,
            factory = { NotesDatabase::class.instantiateImpl() }
        ).setDriver(BundledSQLiteDriver())
    }
}