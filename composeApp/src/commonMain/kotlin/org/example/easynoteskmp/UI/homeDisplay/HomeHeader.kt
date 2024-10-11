package org.example.easynoteskmp.UI.homeDisplay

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
import androidx.compose.ui.text.font.FontWeight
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
import org.example.easynoteskmp.Logic.NoteViewModel
import org.example.easynoteskmp.UI.ColorScheme
import org.example.easynoteskmp.UI.PreferencesHandler
import org.example.easynoteskmp.UI.homeDisplay.dialogs.fontSizeDialog
import org.example.easynoteskmp.UI.homeDisplay.dialogs.noteItemColorsDialog
import org.example.easynoteskmp.UI.homeDisplay.dialogs.orderDialog
import org.example.easynoteskmp.UI.homeDisplay.dialogs.priorityDialog
import org.example.easynoteskmp.UI.homeDisplay.dialogs.themeDialog
import org.jetbrains.compose.resources.vectorResource

@Composable
fun HomeHeader(
    viewModel: NoteViewModel,
    colorFactory: ColorScheme){

    val highlightEvent = viewModel.highlightEvent

    if(viewModel.isAnyNoteHighlighted()){
        highlightTopBar(viewModel, colorFactory)
    }else{
        searchTopBar(viewModel, colorFactory)
    }

}

@Composable
fun highlightTopBar(
    viewModel: NoteViewModel,
    colorFactory: ColorScheme
){

    var notePaletteMenuVisible by remember { mutableStateOf(false) }
    var priorityMenuVisible by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .padding(
                start = 12.dp,
                end = 12.dp,
                top = 16.dp,
                bottom = 16.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ){
        Box(
            modifier = Modifier
                .wrapContentWidth()
                .size(40.dp)
                .background(color = Color.Transparent, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Clear,
                "",
                modifier = Modifier
                    .size(28.dp)
                    .clickable {
                        viewModel.clearHighlightedList()
                    },
                tint = colorFactory.icons,
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .size(40.dp)
                .background(color = Color.Transparent, shape = CircleShape)
                .padding(end = 6.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if(viewModel.isJustOneNoteHighlighted()){
                Icon(
                    imageVector = vectorResource(Res.drawable.palette_icon),
                    "",
                    modifier = Modifier
                        .size(28.dp)
                        .clickable {
                            notePaletteMenuVisible = true
                        }
                        .rotate(45.0f),
                    tint = colorFactory.icons,
                )
                Spacer(modifier = Modifier.size(24.dp))
                Icon(
                    imageVector = vectorResource(Res.drawable.priority_high),
                    "",
                    modifier = Modifier
                        .size(28.dp)
                        .clickable {
                            priorityMenuVisible = true
                        },
                    tint = colorFactory.icons,
                )
            }
            if(viewModel.isAllHighlightedNotesPinned()){
                Spacer(modifier = Modifier.size(24.dp))
                Icon(
                    imageVector = vectorResource(Res.drawable.keep_off_icon),
                    "",
                    modifier = Modifier
                        .size(30.dp)
                        .clickable {
                            viewModel.unpinHighlightedNotes()
                            viewModel.clearHighlightedList()
                        }
                        .rotate(45.0f),
                    tint = colorFactory.icons,
                )
            }else if(viewModel.isAllHighlightedNotesNotPinned()){
                Spacer(modifier = Modifier.size(24.dp))
                Icon(
                    imageVector = vectorResource(Res.drawable.keep_icon),
                    "",
                    modifier = Modifier
                        .size(28.dp)
                        .clickable {
                            viewModel.pinHighlightedNotes()
                            viewModel.clearHighlightedList()
                        }
                        .rotate(45.0f),
                    tint = colorFactory.icons,
                )
            }

            Spacer(modifier = Modifier.size(24.dp))
            Icon(
                imageVector = Icons.Filled.Delete,
                "",
                modifier = Modifier
                    .size(28.dp)
                    .clickable {
                        viewModel.deleteHighlightNotes()
                        viewModel.clearHighlightedList()
                    },
                tint = colorFactory.icons,
            )
        }
    }
    if(notePaletteMenuVisible){
        noteItemColorsDialog(
            { notePaletteMenuVisible = false
                viewModel.clearHighlightedList()},
            viewModel
        )
    }
    if(priorityMenuVisible){
        priorityDialog(
            {priorityMenuVisible = false
                viewModel.clearHighlightedList()},
            {prioritySelected: Int -> viewModel.updateHighlightedNotePriority(prioritySelected)
                viewModel.clearHighlightedList()},
            viewModel.noteIdHighlighted.first().priority
        )
    }
}

@Composable
fun searchTopBar(
    viewModel: NoteViewModel,
    colorFactory: ColorScheme
){

    var homeMenuVisible by remember { mutableStateOf(false) }
    var openThemeDialog by remember { mutableStateOf(false) }
    var openTextSizeValue by remember { mutableStateOf(false) }
    var openOrderDialog by remember { mutableStateOf(false) }

    val perfsHandler = PreferencesHandler.getInstance()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .padding(
                start = 12.dp,
                end = 12.dp,
                top = 16.dp,
                bottom = 16.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ){
        SearchBar("Search in notes", viewModel = viewModel, colorFactory = colorFactory)
        Spacer(modifier = Modifier
            .size(5.dp)
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .height(50.dp)
                .background(color = Color.Transparent, shape = CircleShape)
                .clickable { },
            contentAlignment = Alignment.Center
        ) {
            Row (
                modifier = Modifier
                    .fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.padding(start = 4.dp))
                Icon(
                    imageVector = if(perfsHandler.normalLazyColumLayoutExample){
                        vectorResource(Res.drawable.dashboard)
                    }else{
                        vectorResource(Res.drawable.view_agenda)
                    },
                    "",
                    modifier = Modifier
                        .wrapContentSize()
                        .size(32.dp)
                        .clickable {
                            perfsHandler.saveNotesColumGrid()
                            viewModel.clearHighlightedList()
                        },
                    tint = colorFactory.icons,
                )
                Spacer(modifier = Modifier.padding(start = 6.dp))
                Icon(
                    imageVector = Icons.Filled.MoreVert,
                    "",
                    modifier = Modifier
                        .wrapContentSize()
                        .size(32.dp)
                        .clickable {
                            viewModel.clearHighlightedList()
                            homeMenuVisible = true
                        },
                    tint = colorFactory.icons,
                )
            }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(end = 12.dp)
            .background(Color.Transparent)
        ,
        contentAlignment = Alignment.CenterEnd
    ){
        Row (
            horizontalArrangement = Arrangement.End,
            modifier = Modifier.background(Color.Transparent)
        ) {
            DropdownMenu(
                expanded = homeMenuVisible,
                onDismissRequest = {
                    homeMenuVisible = false
                },
                modifier = Modifier
                    .background(colorFactory.noteBackground)
            ) {
                DropdownMenuItem(
                    content = {
                        Text("Theme",
                            color = colorFactory.noteTitle)
                    },
                    onClick = {
                        homeMenuVisible = false
                        openThemeDialog = true
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
                DropdownMenuItem(
                    content = {
                        Text("Font size",
                            color = colorFactory.noteTitle)
                    },
                    onClick = {
                        homeMenuVisible = false
                        openTextSizeValue = true
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
                DropdownMenuItem(
                    content = {
                        Text("Order",
                            color = colorFactory.noteTitle)
                    },
                    onClick = {
                        homeMenuVisible = false
                        openOrderDialog = true
                    },
                    modifier = Modifier
                        .align(Alignment.End)
                )
            }
        }
    }

    if(openThemeDialog){
        themeDialog(
            { openThemeDialog = false },
            colorFactory
        )
    }
    if(openTextSizeValue){
        fontSizeDialog(
            { openTextSizeValue = false },
        )
    }
    if(openOrderDialog){
        orderDialog(
            {openOrderDialog = false},
            {
                newOrder: NoteViewModel.OrderValues ->
                viewModel.newOrder(newOrder)
            }
        )
    }
}

@Composable
fun SearchBar(
    hint: String,
    modifier: Modifier = Modifier,
    isEnabled: (Boolean) = true,
    height: Dp = 50.dp,
    elevation: Dp = 1.dp,
    cornerShape: Shape = RoundedCornerShape(30.dp),
    backgroundColor: Color = Color.LightGray,
    onSearchClicked: () -> Unit = {},
    onTextChange: (String) -> Unit = {},
    viewModel: NoteViewModel,
    colorFactory: ColorScheme
) {
    var text by remember { mutableStateOf(TextFieldValue()) }

    if(text.text.isNotEmpty()){
        println("User is searching")
        viewModel.userIsSearching(true)
    }else{
        viewModel.userIsSearching(false)
        println("User is not searching")
    }

    Row(
        modifier = Modifier
            .height(height)
            .fillMaxWidth(0.77f)
            .shadow(elevation = elevation, shape = cornerShape)
            .background(colorFactory.searchBarBackground),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BasicTextField(
            modifier = modifier
                .weight(5f)
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            value = text,
            onValueChange = {
                println("zzzzzzzz")
                text = it
                onTextChange(it.text)
                viewModel.searchFilterUpdated(it.text)
            },
            enabled = isEnabled,
            textStyle = TextStyle(
                color = colorFactory.searchBarText,
                fontSize = 16.sp,
                //fontWeight = FontWeight.Bold
            ),
            decorationBox = { innerTextField ->
                if (text.text.isEmpty()) {
                    Text(
                        text = hint,
                        color = colorFactory.searchBarHintText,
                        fontSize = 16.sp,
                        //fontWeight = FontWeight.Bold,
                    )
                }
                innerTextField()
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Search
            ),
            keyboardActions = KeyboardActions(onSearch = { onSearchClicked() }),
            singleLine = true
        )
        Box(
            modifier = modifier
                .weight(1f)
                .size(40.dp)
                .background(color = Color.Transparent, shape = CircleShape)
                .clickable {
                    viewModel.clearHighlightedList()
                    if (text.text.isNotEmpty()) {
                        text = TextFieldValue(text = "")
                        onTextChange("")
                    }
                },
        ) {
            if (text.text.isNotEmpty()) {
                Icon(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(10.dp),
                    imageVector = Icons.Filled.Clear,
                    contentDescription = "contentDescription",
                    tint = colorFactory.icons,
                )
            } else {
                Icon(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(10.dp),
                    imageVector = Icons.Filled.Search,
                    contentDescription = "contentDescription",
                    tint = colorFactory.icons,
                )
            }
        }
    }
}