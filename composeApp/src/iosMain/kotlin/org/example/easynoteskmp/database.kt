package org.example.easynoteskmp

import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import io.github.xxfast.kstore.file.utils.DocumentDirectory
import io.github.xxfast.kstore.utils.ExperimentalKStoreApi
import kotlinx.cinterop.ExperimentalForeignApi
import org.example.easynoteskmp.Database.NotesDatabase
import org.example.easynoteskmp.Database.instantiateImpl
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSHomeDirectory
import platform.Foundation.NSUserDomainMask

@OptIn(ExperimentalKStoreApi::class)
fun getDataBaseBuilder(): RoomDatabase.Builder<NotesDatabase> {

    //val dbFilePath = NSHomeDirectory() + "notes.db"
    val dbFilePath = NSFileManager.defaultManager.DocumentDirectory?.relativePath + "/notes.db"

    return Room.databaseBuilder<NotesDatabase>(
        name = dbFilePath,
        factory = { NotesDatabase::class.instantiateImpl() }
    ).setDriver(BundledSQLiteDriver())
}
