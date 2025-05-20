package com.easyappsdevelopment.easynoteskmp.domain.model

import kotlinx.datetime.LocalDate

data class Note(
    var id: Long,
    var title: String,
    var body: String,
    var creationDate: LocalDate,
    var modificationDate: LocalDate,
    var isPinned: Boolean,
    var isPrivate: Boolean,
    var isHighlighted: Boolean,
    var priority: Int,
    var noteTheme: Int
)
