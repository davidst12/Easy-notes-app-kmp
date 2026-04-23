package com.easyappsdevelopment.easynoteskmp.presentation.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.today
import easynoteskmp.composeapp.generated.resources.yesterday
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource

@Composable
fun formatDate(localDate: LocalDate): String {
    val currentDate = getCurrentTimeDate().date
    return if(localDate == currentDate) {
        stringResource(Res.string.today)
    } else if (localDate.dayOfYear+1 == currentDate.dayOfYear
        && localDate.month == currentDate.month
        && localDate.year == currentDate.year) {
        stringResource(Res.string.yesterday)
    } else {
        "${localDate.dayOfMonth} ${localDate.month.name.substring(0,3).lowercase()} ${localDate.year}"
    }
}

@Composable
fun formatDateTime(localDate: LocalDateTime): String {
    val currentDate = getCurrentTimeDate().date
    return if(localDate.date == currentDate) {
        stringResource(Res.string.today)
    } else if (localDate.date.dayOfYear+1 == currentDate.dayOfYear
        && localDate.date.month == currentDate.month
        && localDate.date.year == currentDate.year) {
        stringResource(Res.string.yesterday)
    } else {
        "${localDate.dayOfMonth} ${localDate.month.name.substring(0,3).lowercase()} ${localDate.year} at ${localDate.hour}:${localDate.minute}"
    }
}

fun getCurrentTimeDate() : LocalDateTime {
    return try {
        Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
    } catch (e: Exception) {
        EMPTY_DATE_TIME
    }
}

fun getFontSizeMultiplier(fontSize: FontSize): Float {
    return when(fontSize) {
        FontSize.SMALL -> 0.75f
        FontSize.MEDIUM -> 1.0f
        FontSize.LARGE -> 1.35f
    }
}

fun getNotePriorityColor(priority: Int) : androidx.compose.ui.graphics.Color {
    return when(priority){
        1 -> androidx.compose.ui.graphics.Color.Yellow
        2 -> Color(0xFFFFA500)
        3 -> androidx.compose.ui.graphics.Color.Red
        else -> androidx.compose.ui.graphics.Color.Transparent
    }
}