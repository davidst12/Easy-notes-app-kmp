package com.easyappsdevelopment.easynoteskmp.UI.homeDisplay.homeHeader

import androidx.compose.runtime.Composable
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteViewModel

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
