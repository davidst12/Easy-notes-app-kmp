@file:OptIn(ExperimentalMaterialApi::class)

package org.example.easynoteskmp.UI.homeDisplay

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissState
import androidx.compose.material.DismissValue
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.FractionalThreshold
import androidx.compose.material.Icon
import androidx.compose.material.Surface
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.rememberDismissState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.traceEventEnd
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.keep_icon
import kotlinx.coroutines.launch
import org.example.easynoteskmp.Database.Note
import org.example.easynoteskmp.Database.NoteForDisplay
import org.example.easynoteskmp.Database.toNoteForDatabase
import org.example.easynoteskmp.Database.toNoteForDisplay
import org.example.easynoteskmp.Logic.NoteViewModel
import org.example.easynoteskmp.UI.ColorScheme
import org.example.easynoteskmp.UI.PreferencesHandler
import org.example.easynoteskmp.UI.getColorScheme
import org.example.easynoteskmp.UI.getNoteItemTheme
import org.jetbrains.compose.resources.vectorResource

@Composable
fun HomeBody(
    navToDetailedNote : (noteId: Int) -> Unit,
    viewModel: NoteViewModel,
    colorFactory: ColorScheme){

    println("HomeBody created")
    val notesList = viewModel.listState.noteList
    println("HomeBody created -> notesList size = " + notesList.size)
    val filteredPinnedList = viewModel.listPinnedFiltered
    val filteredNotPinnedList = viewModel.listNotPinnedFiltered
    val pinnedList = viewModel.listPinned
    val notPinnedList = viewModel.listNotPinned
    val userIsSearching = viewModel.isSearching
    val filteredListHasChange = viewModel.filteredListHasChange
    val event = viewModel.highlightEvent

    val perfsHandler = PreferencesHandler.getInstance()
    val normalGrid = perfsHandler.normalLazyColumLayoutExample
    val event2 = perfsHandler.themeValueChangeEvent
    //viewModel.newOrder(notesOrder)
    //println("New order = "+notesOrder.name)

    val notesOrder = perfsHandler.getNoteOrder()
    viewModel.newOrder(notesOrder) //--> Desde el dialog
    val currentPinnedList = viewModel.currentListPinned
    val currentNotPinnedList = viewModel.currentListNotPinned

    if(normalGrid){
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
                        //NoteItem(note, navToDetailedNote, viewModel, colorFactory)
                        swipe(note, navToDetailedNote, viewModel, colorFactory)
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
                        //NoteItem(note, navToDetailedNote, viewModel, colorFactory)
                        swipe(note, navToDetailedNote, viewModel, colorFactory)
                        if (i == pinnedList.lastIndex){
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
                    //NoteItem(note, navToDetailedNote, viewModel, colorFactory)
                    swipe(note, navToDetailedNote, viewModel, colorFactory)
                }
            }else{
                items(
                    currentNotPinnedList,
                    key = {it -> it.id}
                ){note ->
                    //NoteItem(note, navToDetailedNote, viewModel, colorFactory)
                    swipe(note, navToDetailedNote, viewModel, colorFactory)
                }
            }
        }
    }else{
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
}

@Composable
fun swipe(noteForDisplay : NoteForDisplay,
          navToDetailedNote : (noteId: Int) -> Unit,
          viewModel: NoteViewModel,
          colorFactory: ColorScheme)
{
    val dismissState = rememberDismissState()
    val scope = rememberCoroutineScope()

    println("Dismiss state (noteId = ${noteForDisplay.title}) !! = "+dismissState.currentValue)

    if(dismissState.currentValue == DismissValue.DismissedToEnd
        || dismissState.currentValue == DismissValue.DismissedToStart){
        viewModel.deleteNote(noteForDisplay)
        scope.launch {
            dismissState.reset()
        }
    }
    if(dismissState.offset.value>0f){viewModel.clearHighlightedList()}

    SwipeToDismiss(
        state = dismissState,
        modifier = Modifier
            .padding(vertical = Dp(1f)),
        directions = setOf(
            DismissDirection.StartToEnd,
            DismissDirection.EndToStart
        ),
        dismissThresholds = { direction ->
            FractionalThreshold(0.7f)
        },
        background = {
            val icon = Icons.Default.Delete
            val alignment = when (dismissState.dismissDirection) {
                DismissDirection.StartToEnd -> Alignment.CenterStart
                DismissDirection.EndToStart -> Alignment.CenterEnd
                else-> Alignment.Center
            }
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(top = 8.dp, bottom = 8.dp, start = 16.dp, end = 16.dp)
                    .background(Color.Transparent),
                contentAlignment = alignment
            ) {
                Icon(
                    icon,
                    contentDescription = "Delete Icon",
                    modifier = Modifier.scale(1.2f),
                    tint = colorFactory.icons
                )
            }
        },
        dismissContent = {
            NoteItem(noteForDisplay, navToDetailedNote, viewModel, colorFactory)
        }
    )
}

// Note
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NoteItem(
    noteForDisplay : NoteForDisplay,
    navToDetailedNote : (noteId: Int) -> Unit,
    viewModel: NoteViewModel,
    colorFactory: ColorScheme){

    println("CARD CREATED: "+noteForDisplay.id)

    val event = viewModel.highlightEvent
    println("Home body, event = " + event)
    val note = noteForDisplay.toNoteForDatabase()
    val isHighlighted = viewModel.isThisNoteHighlighted(note)

    val fontSize = PreferencesHandler.getInstance().getFontSizeMultiplier()

    val perfsHandler = PreferencesHandler.getInstance()
    val appTheme = perfsHandler.getCurrentTheme()
    val noteTheme = getNoteItemTheme(noteForDisplay.noteTheme, appTheme)

    val priorityColor = when(note.priority){
        1 -> Color.Yellow
        2 -> Color(0xFFFFA500)
        3 -> Color.Red
        else -> Color.Transparent
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 300.dp)
            .padding(top = 8.dp, bottom = 8.dp)
            .combinedClickable(
                onClick = {
                    if(viewModel.isAnyNoteHighlighted()){
                        if(isHighlighted){
                            viewModel.onNoteNotHighlighted(note)
                        }else{
                            viewModel.onNoteHighlighted(note)
                        }
                    }else{
                        navToDetailedNote(note.id)
                    }
                          },
                onLongClick = {
                    viewModel.onNoteHighlighted(note)
                },
            ),
        elevation = if(isHighlighted) 8.dp else 2.dp,
        shape = RoundedCornerShape(15.dp),
        backgroundColor = if(isHighlighted) colorFactory.noteBackgroundHighlighted else noteTheme.backgroundColor,
        border = if(isHighlighted) BorderStroke(2.dp, colorFactory.noteBorderHighlighted) else BorderStroke(0.dp, Color.Transparent)

    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(top = 8.dp, start = 16.dp, end = 12.dp, bottom = 4.dp)
                .background(Color.Transparent),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ){
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 220.dp)
            ) {
                if(note.title.isNotEmpty()){
                    Text(
                        text = note.title,
                        fontSize = 24.sp * fontSize,
                        color = noteTheme.titleColor,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Default,
                        fontStyle = FontStyle.Normal,
                        modifier = Modifier.padding(end = 12.dp),
                        lineHeight = (24.sp * fontSize) * 1.4
                    )
                    Spacer(modifier = Modifier.padding(8.dp))
                }
                if(note.body.isNotEmpty()){
                    Text(
                        text = note.body,
                        fontSize = 16.sp * fontSize,
                        color = noteTheme.bodyTextColor,
                        modifier = Modifier.padding(end = (4*fontSize).dp),
                        lineHeight = (15.sp * fontSize) * 1.4
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ){
                Text(
                    text = viewModel.refactorDateString(note.toNoteForDisplay().creationDate),
                    fontSize = 12.sp,
                    color = noteTheme.titleColor,
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(6.dp),
            contentAlignment = Alignment.CenterEnd
        ){
            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .width(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if(note.isPinned) {
                    Icon(
                        imageVector = vectorResource(Res.drawable.keep_icon),
                        "",
                        modifier = Modifier
                            .wrapContentSize()
                            .size(16.dp)
                            .rotate(45.0f),
                        tint = noteTheme.titleColor,
                    )
                    Spacer(
                        modifier = Modifier
                            .padding(top = 8.dp)
                    )
                }
                if(note.priority != 0){
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(shape = CircleShape)
                            .background(priorityColor)
                            .border(width = 2.dp, shape = CircleShape, color = colorFactory.icons)
                    )
                }
            }
        }
    }
}

