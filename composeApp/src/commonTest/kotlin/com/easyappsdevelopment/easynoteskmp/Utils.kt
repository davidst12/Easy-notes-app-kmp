package com.easyappsdevelopment.easynoteskmp

import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime

val localDateTest: LocalDate = LocalDate(2020, 1, 1)
val localTime: LocalTime = LocalTime(12, 0, 0)

val testNote: Note = Note(
    id = 0,
    title = "Titulo 0",
    body = "Body 0",
    creationDate = LocalDateTime(localDateTest, localTime),
    modificationDate = LocalDateTime(localDateTest, localTime),
    isPinned = false,
    isPrivate = false,
    isHighlighted = false,
    priority = 0,
    noteTheme = 0
)

val testNote1: Note = Note(
    id = 1,
    title = "Titulo 1",
    body = "Body 1",
    creationDate = LocalDateTime(localDateTest, localTime),
    modificationDate = LocalDateTime(localDateTest, localTime),
    isPinned = false,
    isPrivate = false,
    isHighlighted = false,
    priority = 0,
    noteTheme = 0
)

val testNotesList0 = listOf(testNote, testNote1)