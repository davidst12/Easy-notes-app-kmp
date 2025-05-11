@file:OptIn(ExperimentalMaterialApi::class)

package com.easyappsdevelopment.easynoteskmp.UI.homeDisplay.homeBody

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteViewModel
import com.easyappsdevelopment.easynoteskmp.Theme.ColorScheme
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesHandler
import com.easyappsdevelopment.easynoteskmp.Utils.OrderValues

@Composable
fun HomeBody(
    navToDetailedNote : (noteId: Int) -> Unit,
    viewModel: NoteViewModel
){
    val filteredPinnedList = viewModel.listPinnedFiltered
    val filteredNotPinnedList = viewModel.listNotPinnedFiltered
    val pinnedList = viewModel.listPinned
    val userIsSearching = viewModel.isSearching

    val preferencesHandler = PreferencesHandler.getInstance()
    val colorFactory = preferencesHandler.getColorFactory()
    val normalGrid = preferencesHandler.getIfIsNormalGrid()

    val notesOrder = preferencesHandler.getNoteOrder()
    viewModel.newOrder(notesOrder)
    val currentPinnedList = viewModel.currentListPinned
    val currentNotPinnedList = viewModel.currentListNotPinned

    if(normalGrid){
        normalGrid(viewModel, notesOrder, colorFactory, navToDetailedNote)
    }else{
        dashboardGrid(viewModel, notesOrder, colorFactory, navToDetailedNote)
    }
}

@Composable
fun normalGrid(
    viewModel: NoteViewModel,
    notesOrder: OrderValues,
    colorFactory: ColorScheme,
    navToDetailedNote : (noteId: Int) -> Unit,
) {

    println("normalGrid created")

    val filteredPinnedList = viewModel.listPinnedFiltered
    val filteredNotPinnedList = viewModel.listNotPinnedFiltered
    val pinnedList = viewModel.listPinned
    val userIsSearching = viewModel.isSearching

    viewModel.newOrder(notesOrder)
    val currentPinnedList = viewModel.currentListPinned
    val currentNotPinnedList = viewModel.currentListNotPinned
    val event = viewModel.filteredListHasChange
    val eventListChange = viewModel.listState.noteList

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp, top = 8.dp)
            .clickable(
                interactionSource = MutableInteractionSource(),
                indication = null,
                onClick = {viewModel.clearHighlightedList()}
            ),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ){
        if(viewModel.areTherePinnedNotes()){
            if(userIsSearching){
                itemsIndexed(
                    filteredPinnedList,
                    key = {i, it -> it.id}
                ){ i, note ->
                    swipe2(note, navToDetailedNote, viewModel, colorFactory)
                    if (i == filteredPinnedList.lastIndex){
                        Divider(
                            modifier = Modifier
                                .padding(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 10.dp),
                            color = colorFactory.noteBackground)
                    }
                }
            }else{
                itemsIndexed(
                    currentPinnedList,
                    key = {i, it -> it.id}
                ){ i, note ->
                    swipe2(note, navToDetailedNote, viewModel, colorFactory)
                    if (i == currentPinnedList.lastIndex){
                        Divider(
                            modifier = Modifier
                                .padding(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 10.dp),
                            color = colorFactory.noteBackground)
                    }
                }
            }
        }
        if(userIsSearching){
            items(
                filteredNotPinnedList,
                key = {it -> it.id}
            ){ note ->
                swipe2(note, navToDetailedNote, viewModel, colorFactory)
            }
        }else{
            items(
                currentNotPinnedList,
                key = {it -> it.id}
            ){note ->
                swipe2(note, navToDetailedNote, viewModel, colorFactory)
            }
        }
    }
}

@Composable
fun dashboardGrid(
    viewModel: NoteViewModel,
    notesOrder: OrderValues,
    colorFactory: ColorScheme,
    navToDetailedNote : (noteId: Int) -> Unit,
) {

    println("dashboardGrid created")

    val filteredPinnedList = viewModel.listPinnedFiltered
    val filteredNotPinnedList = viewModel.listNotPinnedFiltered
    val userIsSearching = viewModel.isSearching
    val event = viewModel.filteredListHasChange
    val eventListChange = viewModel.listState.noteList

    viewModel.newOrder(notesOrder)
    val pinnedList = viewModel.listPinned
    val currentPinnedList = viewModel.currentListPinned
    val currentNotPinnedList = viewModel.currentListNotPinned

    val list = if (userIsSearching) filteredPinnedList + filteredNotPinnedList
    else currentPinnedList + currentNotPinnedList
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp, top = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(list){ note->
            NoteItem(note, navToDetailedNote, viewModel, colorFactory)
        }
    }
}


