package com.easyappsdevelopment.easynoteskmp.presentation.navigation

sealed class ScreenRoutes(val route: String) {
    data object NoteList : ScreenRoutes("note_list")
    data object NoteDetail : ScreenRoutes("note_detail/{noteId}") {
        fun createRoute(noteId: Long) = "note_detail/$noteId"
    }
}