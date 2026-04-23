package com.easyappsdevelopment.easynoteskmp.presentation.shared

import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences

data class PreferencesState(
    val userPreferences : UserPreferences   = UserPreferences(),
)
