package com.easyappsdevelopment.easynoteskmp.data.local.preferences

import com.easyappsdevelopment.easynoteskmp.domain.model.ThemeMode

data class PreferencesData(
    var theme: ThemeMode?,
    var normalNotesGrid: Boolean?,
    //var notesOrganization: Notes?
)
