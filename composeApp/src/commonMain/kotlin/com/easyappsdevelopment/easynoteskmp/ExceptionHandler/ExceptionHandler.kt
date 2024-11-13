package com.easyappsdevelopment.easynoteskmp.ExceptionHandler

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.concurrent.Volatile

class ExceptionHandler {

    var exceptionEvent by mutableStateOf(false)
        private set

    var isDetailedScreenOpen = false

    companion object {
        @Volatile
        private var instance: ExceptionHandler? = null

        fun getInstance() =
            instance ?: ExceptionHandler().also { instance = it }
    }

     suspend fun <T> wrapExceptionHandler(function: suspend () -> T) {
        try {
            function()
        } catch (e: Exception) {
            exceptionEvent = true
            println("EXCEPTION !!!")
            resetExceptionEvent()
        }
    }

    fun resetExceptionEvent(){
        val scope = CoroutineScope(Dispatchers.Unconfined)
        scope.launch {
            delay(1000)
            exceptionEvent = false
        }
    }

}