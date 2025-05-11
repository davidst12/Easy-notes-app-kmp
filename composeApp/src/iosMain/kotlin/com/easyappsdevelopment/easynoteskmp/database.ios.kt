package com.easyappsdevelopment.easynoteskmp

import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import io.github.xxfast.kstore.file.utils.DocumentDirectory
import io.github.xxfast.kstore.utils.ExperimentalKStoreApi
import com.easyappsdevelopment.easynoteskmp.data.local.database.NotesDatabase
import com.easyappsdevelopment.easynoteskmp.Database.instantiateImpl
import platform.Foundation.NSFileManager

@OptIn(ExperimentalKStoreApi::class)
fun getDataBaseBuilder(): RoomDatabase.Builder<NotesDatabase> {

    //val dbFilePath = NSHomeDirectory() + "notes.db"
    val dbFilePath = NSFileManager.defaultManager.DocumentDirectory?.relativePath + "/notes.db"

    return Room.databaseBuilder<NotesDatabase>(
        name = dbFilePath,
        factory = { NotesDatabase::class.instantiateImpl() }
    ).setDriver(BundledSQLiteDriver())
}
