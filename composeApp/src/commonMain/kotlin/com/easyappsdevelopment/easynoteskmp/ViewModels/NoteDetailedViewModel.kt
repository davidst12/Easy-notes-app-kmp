package com.easyappsdevelopment.easynoteskmp.ViewModels

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.today
import easynoteskmp.composeapp.generated.resources.yesterday
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import com.easyappsdevelopment.easynoteskmp.Objects.NoteForDisplay
import com.easyappsdevelopment.easynoteskmp.Database.NotesRepository
import com.easyappsdevelopment.easynoteskmp.Objects.Note
import com.easyappsdevelopment.easynoteskmp.Objects.toNoteForDatabase
import com.easyappsdevelopment.easynoteskmp.Objects.toNoteForDisplay
import kotlinx.datetime.format.DateTimeFormatBuilder
import org.jetbrains.compose.resources.stringResource
import kotlin.random.Random

class NoteDetailedViewModel(
    val noteRepository: NotesRepository
): ViewModel() {

    data class CurrentNote(
        var loading: Boolean = false,
        var note: NoteForDisplay? = null
    )

    var currentNoteSelected by mutableStateOf(CurrentNote())
        private set

    var isNoteSaved by mutableStateOf(false)
        private set

    var isNoteDeleted by mutableStateOf(false)
        private set

    var noteJustDeleted by mutableStateOf(false)
        private set

    var keyboardMustBeClosed by mutableStateOf(false)
        private set

    var titleEditTextIsFocused by mutableStateOf(false)
        private set

    var bodyEditTextIsFocused by mutableStateOf(false)
        private set

    private var cachedNote: Note? = null

    init {
        println("NoteDetailedViewModel init")
    }

    fun updateCurrentNoteTitle(title: String){
        currentNoteSelected.note?.title = title
    }

    fun updateCurrentNoteBody(body: String){
        currentNoteSelected.note?.body = body
    }

    fun getCurrentNode(noteId: Int){

        currentNoteSelected = CurrentNote(loading = false, note = null)

        if(noteId == -1) {
            try {
                currentNoteSelected = CurrentNote(loading = false, note = NoteForDisplay(
                    Clock.System.now().toEpochMilliseconds().toInt(),
                    "",
                    "",
                    Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date,
                    Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date,
                    false,
                    false,
                    0,
                    0
                    )
                )
            } catch (e: Exception) {
                currentNoteSelected = CurrentNote(loading = false, note = NoteForDisplay(
                    Random.nextInt(100000000),
                    "",
                    "",
                    LocalDate(1999, 12, 31),
                    LocalDate(1999, 12, 31),
                    false,
                    false,
                    0,
                    0
                )
                )
            }
        }else{
            viewModelScope.launch {
                currentNoteSelected = CurrentNote(loading = true)
                val note = noteRepository.getNote(noteId)
                currentNoteSelected = CurrentNote(loading = false, note = note?.toNoteForDisplay())
            }
        }
    }

    fun saveNote(){
        viewModelScope.launch {
            if(currentNoteSelected.note != null){
                if(currentNoteSelected.note!!.title.isNotEmpty()
                    ||  currentNoteSelected.note!!.body.isNotEmpty())
                {
                    try {
                        currentNoteSelected.note?.modificationDate = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date
                    } catch (e: Exception) {
                        currentNoteSelected.note?.modificationDate = LocalDate(1999, 12, 31)
                    }
                    noteRepository.addNote(currentNoteSelected.note!!)
                    currentNoteSelected = CurrentNote(loading = true, note = null)
                }
                //isNoteSaved = true
            }
            currentNoteSelected = CurrentNote(loading = true, note = null)
        }
    }

    fun deleteNote(){
        //println("QQQQQQQQ detailed: deleted: "+currentNoteSelected.note!!.title)
        viewModelScope.launch {
            currentNoteSelected.loading = true
            val result = noteRepository.deleteNote(currentNoteSelected.note!!)
            if(result){
                saveToCacheDeletedNote(currentNoteSelected.note!!.toNoteForDatabase())
                noteJustDeleted = true
            }
            currentNoteSelected = CurrentNote(loading = false, note = null)
            isNoteDeleted = true
        }
    }

    fun resetNavigationVariables(){
        isNoteSaved = false
        isNoteDeleted = false
        currentNoteSelected = CurrentNote(loading = false, note = null)
    }

    @Composable
    fun refactorDateString(date: LocalDate): String{
        if(date == LocalDate(1999, 12, 31)){
            return "-/--/----"
        }
        var currentDate = LocalDate(1999, 12, 31)
        try {
            currentDate = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date
        } catch (e: Exception) {
            return "-/--/----"
        }
        return if(date == currentDate) stringResource(Res.string.today)
        else if(date.dayOfYear+1 == currentDate.dayOfYear
            && date.month == currentDate.month
            && date.year == currentDate.year) stringResource(Res.string.yesterday)
        else date.format(
            LocalDate.Format {
                dayOfMonth()
                char('/')
                monthNumber()
                char('/')
                year()
            }
        )
    }

    fun isPinned(): Boolean {
        return currentNoteSelected.note?.isPinned ?: false
    }

    fun pinNote(){
        currentNoteSelected.note?.isPinned = true
    }

    fun unpinNote(){
        currentNoteSelected.note?.isPinned = false
    }

    fun updateHighlightedNotePriority(priorityValue: Int){
        currentNoteSelected.note?.priority = priorityValue
    }

    fun saveToCacheDeletedNote(noteDeleted: Note){
        cachedNote = noteDeleted
    }

    suspend fun undoDeleteAction(){
        viewModelScope.launch {
            if(cachedNote != null){
                noteRepository.addNotes(listOf(cachedNote!!))
            }
        }
    }

    fun resetDeletedNoteAction() {
        noteJustDeleted = false
    }

    fun resetCachedNote() {
        cachedNote = null
    }

    fun keyboardMustBeClosed(value: Boolean){
        keyboardMustBeClosed = value
    }

    fun titleEditTextIsFocused(value: Boolean){
        titleEditTextIsFocused = value
    }

    fun bodyEditTextIsFocused(value: Boolean){
        bodyEditTextIsFocused = value
    }
}