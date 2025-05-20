package com.easyappsdevelopment.easynoteskmp.domain.model

import com.easyappsdevelopment.easynoteskmp.presentation.note_list.SortOrder

data class UserPreferences(
    val theme: ThemeMode = ThemeMode.SYSTEM,
    val fontSize: FontSize = FontSize.MEDIUM,
    val notesOrder: SortOrder = SortOrder.BY_DATE_DESC,
    val layoutStyle: LayoutStyle = LayoutStyle.LIST,
)
