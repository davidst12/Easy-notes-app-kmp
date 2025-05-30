package com.easyappsdevelopment.easynoteskmp.data.mapper

import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.data.local.database.NoteEntity
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime

fun NoteEntity.toNote(): Note {
    return Note(
        id = id,
        title = title,
        body = body,
        creationDate = LocalDateTime.parse(creationDate),
        modificationDate = LocalDateTime.parse(modificationDate),
        isPinned = isPinned,
        isPrivate = isPrivate,
        isHighlighted = false,
        priority = priority,
        noteTheme = noteTheme
    )
}

fun Note.toNoteEntity(): NoteEntity {
    return NoteEntity(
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