package com.easyappsdevelopment.easynoteskmp.Objects

import kotlinx.datetime.LocalDate

data class NoteForDisplay(
    var id: Int,
    var title: String,
    var body: String,
    var creationDate: LocalDate,
    var modificationDate: LocalDate,
    var isPinned: Boolean,
    var isPrivate: Boolean,
    var priority: Int,
    var noteTheme: Int
)

fun NoteForDisplay.toNoteForDatabase(): Note {
    return Note(
        id = id,
        title = title,
        body = body,
        creationDate = creationDate.toString(),
        modificationDate = modificationDate.toString(),
        isPinned = isPinned,
        isPrivate = isPrivate,
        priority = priority,
        noteTheme = noteTheme
    )
}
