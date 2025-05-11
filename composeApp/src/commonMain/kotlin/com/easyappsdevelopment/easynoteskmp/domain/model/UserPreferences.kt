package com.easyappsdevelopment.easynoteskmp.domain.model

data class UserPreferences(
    val theme: ThemeMode = ThemeMode.SYSTEM,
    val fontSize: FontSize = FontSize.MEDIUM,
    val layoutStyle: LayoutStyle = LayoutStyle.LIST,
)
