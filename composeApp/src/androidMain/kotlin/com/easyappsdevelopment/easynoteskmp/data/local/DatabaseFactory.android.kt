package com.easyappsdevelopment.easynoteskmp.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.easyappsdevelopment.easynoteskmp.data.local.database.DATABASE_NAME
import com.easyappsdevelopment.easynoteskmp.data.local.database.NotesDatabase

class DatabaseFactory(
    private val context : Context
) {
    /*actual fun create(): RoomDatabase.Builder<NotesDatabase> {

        val appContext = context.applicationContext
        val dbFile = appContext.getDatabasePath(DATABASE_NAME)

        return Room.databaseBuilder(
            context = appContext,
            name = dbFile.absolutePath
        )

    }*/
}