package com.easyappsdevelopment.easynoteskmp.domain.model

import kotlinx.datetime.LocalDateTime

data class Note(
    var id: Long,
    var title: String,
    var body: String,
    var creationDate: LocalDateTime,
    var modificationDate: LocalDateTime,
    var isPinned: Boolean,
    var isPrivate: Boolean,
    var isHighlighted: Boolean,
    var priority: Int,
    var noteTheme: Int
)
