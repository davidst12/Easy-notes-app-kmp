package com.easyappsdevelopment.easynoteskmp.domain.model

data class UserPreferences(
    val theme: ThemeMode = ThemeMode.SYSTEM,
    val fontSize: FontSize = FontSize.MEDIUM,
    val notesOrder: SortOrder = SortOrder.DATE_NEWEST_FIRST,
    val layoutStyle: LayoutStyle = LayoutStyle.LIST,
)
