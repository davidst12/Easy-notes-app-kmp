package com.easyappsdevelopment.easynoteskmp.data.local.preferences

import com.easyappsdevelopment.easynoteskmp.UI.dialogs.TextSizeValue
import com.easyappsdevelopment.easynoteskmp.Utils.OrderValues
import com.easyappsdevelopment.easynoteskmp.Utils.ThemeValue

data class PreferencesData(
    var theme: ThemeValue?,
    var fontSize: TextSizeValue?,
    var normalNotesGrid: Boolean?,
    var notesOrganization: OrderValues?
)
