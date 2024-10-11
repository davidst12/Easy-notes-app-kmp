package org.example.easynoteskmp.UI

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.InternalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.example.easynoteskmp.Logic.NoteViewModel
import org.example.easynoteskmp.UI.homeDisplay.dialogs.TextSizeValue
import org.example.easynoteskmp.UI.homeDisplay.dialogs.ThemeValue
import kotlin.concurrent.Volatile

class PreferencesHandler(preferences: DataStore<Preferences>?) {

    companion object {

        @Volatile
        private var instance: PreferencesHandler? = null

        @OptIn(InternalCoroutinesApi::class)
        fun getInstance(preferences: DataStore<Preferences>? = null) =
            instance ?: PreferencesHandler(preferences).also { instance = it }
    }

    // Theme attributes
    private val pref: DataStore<Preferences> = preferences!!

    private var currentTheme: ThemeValue = ThemeValue.SYSTEM
    private var temporaryTheme: ThemeValue = ThemeValue.SYSTEM

    var themeValueChangeEvent by mutableStateOf(true)
        private set
    var temporaryThemeValueChangeEvent by mutableStateOf(true)
        private set

    var dataBaseEvent by mutableStateOf(false)
        private set

    // Font size attributes
    private var currentFontSize: TextSizeValue = TextSizeValue.MEDIUM
    private var temporaryFontSize: TextSizeValue = TextSizeValue.MEDIUM

    var fontSizeValueChangeEvent by mutableStateOf(true)
        private set
    var temporaryFontSizeValueChangeEvent by mutableStateOf(true)
        private set

    val scope = CoroutineScope(Job() + Dispatchers.Main)

    var normalLazyColumLayoutExample = true

    private var noteOrder = NoteViewModel.OrderValues.TIME_NEW_TO_OLD

    init {
        themeValueChangeEvent = false
        scope.launch {
            pref.data.map { dataStore ->
                dataStore[intPreferencesKey("ThemeApp")]
            }.collect{
                currentTheme = ThemeValue.entries[it ?: 2]
                temporaryTheme = currentTheme
                themeEvent()
                initialDataBaseEvent()
                println("PreferencesHandler: theme: "+currentTheme)
            }
        }
        scope.launch {
            pref.data.map { dataStore ->
                dataStore[intPreferencesKey("FontSize")]
            }.collect{
                currentFontSize = TextSizeValue.entries[it ?: 1]
                temporaryFontSize = currentFontSize
                println("PreferencesHandler: textsize: "+currentFontSize)
            }
        }
        scope.launch {
            pref.data.map { dataStore ->
                dataStore[booleanPreferencesKey("ColumGrid")]
            }.collect{
                normalLazyColumLayoutExample = it ?: true
                themeEvent()
            }
        }
        scope.launch {
            pref.data.map { dataStore ->
                dataStore[intPreferencesKey("NoteOrder2")]
            }.collect{
                noteOrder = NoteViewModel.OrderValues.entries[it ?: 0]
                println("PreferencesHandler: newOrder: "+noteOrder)
                themeEvent()
            }
        }
    }

    fun initialDataBaseEvent(){
        if (!dataBaseEvent){
            dataBaseEvent = true
        }
    }

    // Theme methods
    fun saveTheme(){
        scope.launch {
            pref.edit { dataStore ->
                dataStore[intPreferencesKey("ThemeApp")] = temporaryTheme.ordinal
            }
            currentTheme = temporaryTheme
            themeEvent()
        }
    }

    fun getCurrentTheme(): ThemeValue {
        return currentTheme
    }

    fun getCurrentTemporaryTheme(): ThemeValue {
        return temporaryTheme
    }

    private fun themeEvent(){
        themeValueChangeEvent = !themeValueChangeEvent
    }

    private fun temporaryThemeEvent(){
        temporaryThemeValueChangeEvent = !temporaryThemeValueChangeEvent
    }

    fun updateTemporaryThemeSelected(theme: ThemeValue){
        println("PreferencesHandler updateTemporaryThemeSelected: "+theme.name)
        temporaryTheme = theme
        temporaryThemeEvent()
    }

    fun resetTemporaryThemeValue(){
        temporaryTheme = currentTheme
    }

    // Font size methods
    fun saveFontSize(){
        scope.launch {
            pref.edit { dataStore ->
                dataStore[intPreferencesKey("FontSize")] = temporaryFontSize.ordinal
            }
            currentFontSize = temporaryFontSize
            themeEvent()
        }
    }

    fun getCurrentFontSize(): TextSizeValue {
        return currentFontSize
    }

    fun getCurrentTemporaryFontSize(): TextSizeValue {
        return temporaryFontSize
    }

    private fun fontSizeEvent(){
        fontSizeValueChangeEvent = !fontSizeValueChangeEvent
    }

    private fun temporaryFontSizeEvent(){
        temporaryFontSizeValueChangeEvent = !temporaryFontSizeValueChangeEvent
    }

    fun updateTemporaryFontSizeSelected(fontSize: TextSizeValue){
        println("updateTemporaryFontSizeSelected: "+fontSize.name)
        temporaryFontSize = fontSize
        temporaryFontSizeEvent()
    }

    fun resetTemporaryFontSizeValue(){
        temporaryFontSize = currentFontSize
    }

    fun getFontSizeMultiplier(): Double{
        return when(currentFontSize){
            TextSizeValue.SMALL -> 0.75
            TextSizeValue.MEDIUM -> 1.0
            else -> 1.35
        }
    }

    // Colum grid
    fun saveNotesColumGrid(){
        scope.launch {
            normalLazyColumLayoutExample = !normalLazyColumLayoutExample
            pref.edit { dataStore ->
                dataStore[booleanPreferencesKey("ColumGrid")] = normalLazyColumLayoutExample
            }
        }
    }

    // Notes order
    fun saveNotesOrder(newNoteOrder: NoteViewModel.OrderValues){
        println("Save new order = "+newNoteOrder.name)
        scope.launch {
            pref.edit { dataStore ->
                dataStore[intPreferencesKey("NoteOrder2")] = newNoteOrder.ordinal
            }
            noteOrder = newNoteOrder
            println("Save new order = "+noteOrder)
        }
    }

    fun getNoteOrder(): NoteViewModel.OrderValues{
        return noteOrder
    }
}