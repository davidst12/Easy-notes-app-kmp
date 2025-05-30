package com.easyappsdevelopment.easynoteskmp.presentation.note_list.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Surface
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppThemeProvider
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun SwipeNoteItemCard(
    modifier: Modifier = Modifier,
    note: Note,
    onNoteClick: () -> Unit,
    onNoteLongClick: () -> Unit,
    onDeleteNote: (Note) -> Unit,
    preferences: UserPreferences,
) {

    val appColorScheme = AppThemeProvider.getAppColorScheme(preferences.theme)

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
                    onClick = { onDeleteNote(note) },
                    modifier = Modifier
                        .wrapContentWidth()
                        .fillMaxHeight()
                        .padding(end = 8.dp)
                        .clip(shape = RoundedCornerShape(15.dp))
                        .background(appColorScheme.searchBarBackground)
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
                    onClick = { onDeleteNote(note) },
                    modifier = Modifier
                        .wrapContentWidth()
                        .fillMaxHeight()
                        .padding(start = 8.dp)
                        .clip(shape = RoundedCornerShape(15.dp))
                        .background(appColorScheme.searchBarBackground)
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
            NoteItemCard(
                note = note,
                onNoteClick = {onNoteClick()},
                onNoteLongClick = { onNoteLongClick() },
                preferences = preferences
            )
        }
    }

}
