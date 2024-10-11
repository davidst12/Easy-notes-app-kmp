package org.example.easynoteskmp

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import org.example.easynoteskmp.Database.DATABASE_NAME
import org.example.easynoteskmp.Database.NotesDatabase

fun getDataBaseBuilder(ctx: Context): RoomDatabase.Builder<NotesDatabase> {
    val appContext = ctx.applicationContext
    val dbFile = appContext.getDatabasePath(DATABASE_NAME)
    return Room.databaseBuilder(
        context = appContext,
        name = dbFile.absolutePath
    )
}