package org.example.easynoteskmp.UI.homeDisplay.homeHeader

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.dashboard
import easynoteskmp.composeapp.generated.resources.keep_icon
import easynoteskmp.composeapp.generated.resources.keep_off_icon
import easynoteskmp.composeapp.generated.resources.palette_icon
import easynoteskmp.composeapp.generated.resources.priority_high
import easynoteskmp.composeapp.generated.resources.view_agenda
import org.example.easynoteskmp.ViewModels.NoteViewModel
import org.example.easynoteskmp.Theme.ColorScheme
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.UI.dialogs.fontSizeDialog
import org.example.easynoteskmp.UI.dialogs.noteItemColorsDialog
import org.example.easynoteskmp.UI.dialogs.orderDialog
import org.example.easynoteskmp.UI.dialogs.priorityDialog
import org.example.easynoteskmp.UI.dialogs.themeDialog
import org.example.easynoteskmp.Utils.OrderValues
import org.jetbrains.compose.resources.vectorResource

@Composable
fun HomeHeader(
    viewModel: NoteViewModel
){

    val highlightEvent = viewModel.highlightEvent

    if(viewModel.isAnyNoteHighlighted()){
        highlightTopBar(viewModel)
    }else{
        searchTopBar(viewModel)
    }
}
