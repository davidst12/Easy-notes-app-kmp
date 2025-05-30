package com.easyappsdevelopment.easynoteskmp.presentation.utils

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime

val EMPTY_DATE_TIME = LocalDateTime(
    LocalDate(1999, 12, 31),
    LocalTime(23, 59, 59)
)

const val PROCESS_BEFORE_APP_STARTS = 2