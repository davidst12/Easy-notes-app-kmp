package com.easyappsdevelopment.easynoteskmp.Objects

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.datetime.LocalDate

@Entity
data class Note(
    @PrimaryKey var id: Int,
    var title: String,
    var body: String,
    var creationDate: String,
    var modificationDate: String,
    var isPinned: Boolean,
    var isPrivate: Boolean,
    var priority: Int,
    var noteTheme: Int
)

fun Note.toNoteForDisplay(): NoteForDisplay {
    return NoteForDisplay(
        id = id,
        title = title,
        body = body,
        creationDate = LocalDate.parse(
            creationDate),
        modificationDate = LocalDate.parse(
            modificationDate),
        isPinned = isPinned,
        isPrivate = isPrivate,
        priority = priority,
        noteTheme = noteTheme
    )
}
