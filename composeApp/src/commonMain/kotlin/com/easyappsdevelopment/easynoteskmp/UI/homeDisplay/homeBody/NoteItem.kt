package com.easyappsdevelopment.easynoteskmp.UI.homeDisplay.homeBody

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.keep_icon
import kotlinx.coroutines.launch
import com.easyappsdevelopment.easynoteskmp.Objects.NoteForDisplay
import com.easyappsdevelopment.easynoteskmp.Objects.toNoteForDatabase
import com.easyappsdevelopment.easynoteskmp.Objects.toNoteForDisplay
import com.easyappsdevelopment.easynoteskmp.data.local.preferences.PreferencesHandler
import com.easyappsdevelopment.easynoteskmp.Theme.ColorScheme
import com.easyappsdevelopment.easynoteskmp.Theme.getNoteItemTheme
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteViewModel
import kotlinx.datetime.LocalDate
import org.jetbrains.compose.resources.vectorResource
import kotlin.math.roundToInt

@Composable
fun swipe2(
    noteForDisplay : NoteForDisplay,
    navToDetailedNote : (noteId: Int) -> Unit,
    viewModel: NoteViewModel,
    colorFactory: ColorScheme
){
    var deleteIconWidth by remember { mutableFloatStateOf(0f) }
    val offset = remember { androidx.compose.animation.core.Animatable(initialValue = 0f) }
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .background(Color.Transparent)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Transparent),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .wrapContentWidth()
                    .fillMaxHeight()
                    .padding(top = 8.dp, bottom = 8.dp, end = 8.dp)
                    .clip(shape = RoundedCornerShape(15.dp))
                    .onSizeChanged {
                        deleteIconWidth = it.width.toFloat()
                    }
            ){
                IconButton(
                    onClick = {viewModel.deleteNote(noteForDisplay)},
                    modifier = Modifier
                        .wrapContentWidth()
                        .fillMaxHeight()
                        .padding(end = 8.dp)
                        .clip(shape = RoundedCornerShape(15.dp))
                        .background(colorFactory.searchBarBackground)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "",
                        tint = Color.Red,
                        modifier = Modifier
                            .scale(1.5f)
                            .padding(start = 24.dp, end = 24.dp)
                    )
                }
            }
            Box(
                modifier = Modifier
                    .wrapContentWidth()
                    .fillMaxHeight()
                    .padding(top = 8.dp, bottom = 8.dp, start = 8.dp)
                    .clip(shape = RoundedCornerShape(15.dp))
                    .onSizeChanged {
                        deleteIconWidth = it.width.toFloat()
                    }
            ){
                IconButton(
                    onClick = {viewModel.deleteNote(noteForDisplay)},
                    modifier = Modifier
                        .wrapContentWidth()
                        .fillMaxHeight()
                        .padding(start = 8.dp)
                        .clip(shape = RoundedCornerShape(15.dp))
                        .background(colorFactory.searchBarBackground)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "",
                        tint = Color.Red,
                        modifier = Modifier
                            .scale(1.5f)
                            .padding(start = 24.dp, end = 24.dp)
                    )
                }
            }
        }
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Transparent)
                .offset { IntOffset(offset.value.roundToInt(), 0) }
                .pointerInput(deleteIconWidth) {
                    detectHorizontalDragGestures(
                        onHorizontalDrag = { _, dragAmount ->
                            viewModel.clearHighlightedList()
                            scope.launch {
                                val newOffset = (offset.value+dragAmount)
                                    .coerceIn(-deleteIconWidth, deleteIconWidth)
                                offset.snapTo(newOffset)
                            }
                        },
                        onDragEnd = {
                            when {
                                 offset.value >= deleteIconWidth * 0.75f -> {
                                    scope.launch {
                                        offset.animateTo(deleteIconWidth)
                                    }
                                }
                                (offset.value <= -deleteIconWidth * 0.75f &&
                                        offset.value <= 0 )-> {
                                    scope.launch {
                                        offset.animateTo(-deleteIconWidth)
                                    }
                                }
                                else -> {
                                    scope.launch {
                                        offset.animateTo(0f)
                                    }
                                }
                            }
                        }
                    )
                },
            color = Color.Transparent
        ) {
            NoteItem(noteForDisplay, navToDetailedNote, viewModel, colorFactory)
        }
    }

}

// Note
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NoteItem(
    noteForDisplay : NoteForDisplay,
    navToDetailedNote : (noteId: Int) -> Unit,
    viewModel: NoteViewModel,
    colorFactory: ColorScheme
){

    println("CARD CREATED: "+noteForDisplay.id)

    val event = viewModel.highlightEvent
    println("Home body, event = " + event)
    val note = noteForDisplay.toNoteForDatabase()
    val isHighlighted = viewModel.isThisNoteHighlighted(note)

    val fontSize = PreferencesHandler.getInstance().getFontSizeMultiplier()

    val perfsHandler = PreferencesHandler.getInstance()
    val appTheme = perfsHandler.getTheme()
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
            .background(Color.Transparent)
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
                    .background(Color.Transparent)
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
                    .wrapContentHeight()
                    .background(Color.Transparent),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ){
                if(note.toNoteForDisplay().creationDate != LocalDate(1999, 12, 31)) {
                    Text(
                        text = viewModel.refactorDateString(note.toNoteForDisplay().creationDate),
                        fontSize = 12.sp,
                        color = noteTheme.titleColor,
                    )
                }else {
                    Text(
                        text = "",
                        fontSize = 12.sp,
                        color = noteTheme.titleColor,
                    )
                }
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Max)
                .background(Color.Transparent)
                .padding(6.dp),
            contentAlignment = Alignment.CenterEnd
        ){
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .background(Color.Transparent)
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