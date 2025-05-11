package com.easyappsdevelopment.easynoteskmp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class NoteEntity(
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
