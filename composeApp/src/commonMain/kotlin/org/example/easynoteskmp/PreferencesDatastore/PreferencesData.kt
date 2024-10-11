package org.example.easynoteskmp.PreferencesDatastore

import org.example.easynoteskmp.UI.dialogs.TextSizeValue
import org.example.easynoteskmp.Utils.OrderValues
import org.example.easynoteskmp.Utils.ThemeValue

data class PreferencesData(
    var theme: ThemeValue?,
    var fontSize: TextSizeValue?,
    var normalNotesGrid: Boolean?,
    var notesOrganization: OrderValues?
)
