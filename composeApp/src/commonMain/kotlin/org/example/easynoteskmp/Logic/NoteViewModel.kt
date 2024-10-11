package org.example.easynoteskmp.Logic

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import org.example.easynoteskmp.Database.FakeRepository
import org.example.easynoteskmp.Database.Note
import org.example.easynoteskmp.Database.NoteForDisplay
import org.example.easynoteskmp.Database.NotesRepository
import org.example.easynoteskmp.Database.toNoteForDatabase
import org.example.easynoteskmp.Database.toNoteForDisplay

class NoteViewModel(
    val noteRepository: NotesRepository
): ViewModel() {

    data class ListState(
        var loading: Boolean = false,
        var noteList: List<NoteForDisplay> = emptyList()
    )

    var initLoading by mutableStateOf(false)
        private set

    var listState by mutableStateOf(ListState())
        private set

    var listPinned by mutableStateOf(mutableListOf<NoteForDisplay>())
        private set

    var listNotPinned by mutableStateOf(mutableListOf<NoteForDisplay>())
        private set

    var currentListPinned by mutableStateOf(emptyList<NoteForDisplay>())
        private set

    var currentListNotPinned by mutableStateOf(emptyList<NoteForDisplay>())
        private set

    var listPinnedFiltered by mutableStateOf(mutableListOf<NoteForDisplay>())
        private set
    var listNotPinnedFiltered by mutableStateOf(mutableListOf<NoteForDisplay>())
        private set

    var filteredListHasChange by mutableStateOf(false)
        private set

    var isSearching by mutableStateOf(false)
        private set

    private var filterWord : String? = null

    var noteIdHighlighted = mutableListOf<Note>()

    var highlightEvent by mutableStateOf(false)
        private set

    var currentNoteOrder = OrderValues.TIME_NEW_TO_OLD

    init {

        println("NoteViewModel init")

        viewModelScope.launch {
            noteRepository.getList().collect {
                val aux = mutableListOf<NoteForDisplay>()
                println("Getting list with size: " + it.size)
                if (it.isNotEmpty()){
                    it.forEach { note ->
                        aux.add(note.toNoteForDisplay())
                    }
                    listState = ListState(false, aux.asReversed())
                }else{
                    println("Empty list")
                    listState = ListState(false, emptyList<NoteForDisplay>())
                }
                handlePinnedLists()
            }
        }
    }

    fun userIsSearching(value: Boolean){
        isSearching = value
    }

    fun searchFilterUpdated(filter: String){
        filterWord = filter
        listPinnedFiltered.clear()
        listNotPinnedFiltered.clear()

        currentListPinned.forEach { note ->
            if(note.title.contains(filterWord.toString(), true) || note.body.contains(filterWord.toString(), true)){
                listPinnedFiltered.add(note)
            }
        }
        currentListNotPinned.forEach { note ->
            if(note.title.contains(filterWord.toString(), true) || note.body.contains(filterWord.toString(), true)){
                listNotPinnedFiltered.add(note)
            }
        }
        filteredListHasChange = !filteredListHasChange
    }

    fun onNoteHighlighted(note: Note){
        noteIdHighlighted.add(note)
        highlightEvent()
    }

    fun onNoteNotHighlighted(note: Note){
        noteIdHighlighted.remove(note)
        highlightEvent()
    }

    fun isAnyNoteHighlighted(): Boolean{
        return noteIdHighlighted.isNotEmpty()
    }

    fun isJustOneNoteHighlighted(): Boolean{
        return noteIdHighlighted.size == 1
    }

    fun clearHighlightedList(){
        noteIdHighlighted.clear()
        highlightEvent()
    }

    fun isThisNoteHighlighted(note: Note): Boolean{
        return noteIdHighlighted.contains(note)
    }

    private fun highlightEvent(){
        print("highlightEvent")
        highlightEvent = !highlightEvent
    }

    fun deleteHighlightNotes(){
        if(noteIdHighlighted.isNotEmpty()){
            viewModelScope.launch {
                noteRepository.deleteNotes(noteIdHighlighted.toList())
                highlightEvent
            }
        }
    }

    fun areTherePinnedNotes(): Boolean{
        var pinnedNote = false
        listState.noteList.forEach { note ->
            if(note.isPinned){
                pinnedNote = true
                return@forEach
            }
        }
        return pinnedNote
    }

    fun handlePinnedLists(){
        listPinned.clear()
        listNotPinned.clear()
        listState.noteList.forEach { note ->
            if(note.isPinned){
                listPinned.add(note)
            }else{
                listNotPinned.add(note)
            }
        }
        currentListPinned = listPinned
        currentListNotPinned = listNotPinned
        refactorListBaseOnOrder()
    }

    fun pinHighlightedNotes(){
        noteIdHighlighted.forEach { note ->
            note.isPinned = true
            viewModelScope.launch {
                noteRepository.updateNote(note.toNoteForDisplay())
            }
        }
    }

    fun unpinHighlightedNotes(){
        noteIdHighlighted.forEach { note ->
            note.isPinned = false
            viewModelScope.launch {
                noteRepository.updateNote(note.toNoteForDisplay())
            }
        }
    }

    fun isAllHighlightedNotesPinned(): Boolean{
        var allPinnedNotes = true
        noteIdHighlighted.forEach { note ->
            if(!note.isPinned){
                allPinnedNotes = false
                return@forEach
            }
        }
        return allPinnedNotes
    }

    fun isAllHighlightedNotesNotPinned(): Boolean{
        var allNotPinnedNotes = true
        noteIdHighlighted.forEach { note ->
            if(note.isPinned){
                allNotPinnedNotes = false
                return@forEach
            }
        }
        return allNotPinnedNotes
    }

    fun refactorDateString(date: LocalDate): String{
        val currentDate = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date
        return if(date == currentDate) "Today"
        else if(date.dayOfYear+1 == currentDate.dayOfYear
            && date.month == currentDate.month
            && date.year == currentDate.year) "Yesterday"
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

    fun deleteNote(note: NoteForDisplay){
        viewModelScope.launch {
            noteRepository.deleteNote(note)
        }
    }

    fun updateHighlightedNoteTheme(themeId: Int){
        noteIdHighlighted.first().noteTheme = themeId
        viewModelScope.launch {
            noteRepository.updateNote(noteIdHighlighted.first().toNoteForDisplay())
        }
    }

    fun updateHighlightedNotePriority(priorityValue: Int){
        noteIdHighlighted.first().priority = priorityValue
        viewModelScope.launch {
            noteRepository.updateNote(noteIdHighlighted.first().toNoteForDisplay())
        }
    }

    enum class OrderValues {TIME_NEW_TO_OLD, TIME_OLD_TO_NEW, PRIORITY_HIGH_TO_LOW, PRIORITY_LOW_TO_HIGH}

    fun newOrder(orderValue: OrderValues){
        if(orderValue != currentNoteOrder){
            currentNoteOrder = orderValue
            println("ViewModel currentOrder = "+currentNoteOrder)
            when(orderValue){
                OrderValues.TIME_NEW_TO_OLD -> listsToTimeNewOld()
                OrderValues.TIME_OLD_TO_NEW -> listsToTimeOldNew()
                OrderValues.PRIORITY_HIGH_TO_LOW -> listsToPriorityHighLow()
                OrderValues.PRIORITY_LOW_TO_HIGH -> listsToPriorityLowHigh()
            }
        }
    }

    private fun refactorListBaseOnOrder(){
        println("ViewModel currentOrder2 = "+currentNoteOrder)
        when(currentNoteOrder){
            OrderValues.TIME_NEW_TO_OLD -> listsToTimeNewOld()
            OrderValues.TIME_OLD_TO_NEW -> listsToTimeOldNew()
            OrderValues.PRIORITY_HIGH_TO_LOW -> listsToPriorityHighLow()
            OrderValues.PRIORITY_LOW_TO_HIGH -> listsToPriorityLowHigh()
        }
    }

    fun listsToTimeNewOld(){
        currentListPinned = listPinned.toList().sortedByDescending { note ->
            note.creationDate.toEpochDays()
        }
        currentListNotPinned = listNotPinned.toList().sortedByDescending { note ->
            note.creationDate.toEpochDays()
        }
        println("New order: T-N-O: "+currentListNotPinned)
        highlightEvent()
    }

    fun listsToTimeOldNew(){
        currentListPinned = listPinned.toList().sortedBy { note ->
            note.creationDate.toEpochDays()
        }
        currentListNotPinned = listNotPinned.toList().sortedBy { note ->
            note.creationDate.toEpochDays()
        }
        println("New order: T-O-N: "+currentListNotPinned)
        highlightEvent()
    }

    fun listsToPriorityHighLow(){
        currentListPinned = listPinned.toList().sortedByDescending { note ->
            note.priority
        }
        currentListNotPinned = listNotPinned.toList().sortedByDescending { note ->
            note.priority
        }
        println("New order: P-H-L: "+currentListNotPinned)
        highlightEvent()
    }

    fun listsToPriorityLowHigh(){
        currentListPinned = listPinned.toList().sortedBy { note ->
            note.priority
        }
        currentListNotPinned = listNotPinned.toList().sortedBy { note ->
            note.priority
        }
        println("New order: P-L-H: "+currentListNotPinned)
        highlightEvent()
    }

    fun startMainScreen(){
        if(!initLoading){
            viewModelScope.launch {
                delay(1000)
                initLoading = true
            }
        }
    }

}