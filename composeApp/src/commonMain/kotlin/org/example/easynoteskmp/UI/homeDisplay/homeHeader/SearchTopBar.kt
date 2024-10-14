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
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import easynoteskmp.composeapp.generated.resources.dialog_accept
import easynoteskmp.composeapp.generated.resources.dialog_theme_light_option
import easynoteskmp.composeapp.generated.resources.home_search_hint
import easynoteskmp.composeapp.generated.resources.menu_font_text
import easynoteskmp.composeapp.generated.resources.menu_order_text
import easynoteskmp.composeapp.generated.resources.menu_theme_text
import easynoteskmp.composeapp.generated.resources.view_agenda
import org.example.easynoteskmp.PreferencesDatastore.PreferencesHandler
import org.example.easynoteskmp.Theme.ColorScheme
import org.example.easynoteskmp.UI.dialogs.fontSizeDialog
import org.example.easynoteskmp.UI.dialogs.orderDialog
import org.example.easynoteskmp.UI.dialogs.themeDialog
import org.example.easynoteskmp.Utils.OrderValues
import org.example.easynoteskmp.ViewModels.NoteViewModel
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource

@Composable
fun searchTopBar(
    viewModel: NoteViewModel, ){

    var homeMenuVisible by remember { mutableStateOf(false) }
    var openThemeDialog by remember { mutableStateOf(false) }
    var openTextSizeValue by remember { mutableStateOf(false) }
    var openOrderDialog by remember { mutableStateOf(false) }

    val preferencesHandler = PreferencesHandler.getInstance()
    val colorFactory = preferencesHandler.getColorFactory()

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
        SearchBar(stringResource(Res.string.home_search_hint), viewModel = viewModel, colorFactory = colorFactory)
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
                    imageVector = if(preferencesHandler.getIfIsNormalGrid()){
                        vectorResource(Res.drawable.dashboard)
                    }else{
                        vectorResource(Res.drawable.view_agenda)
                    },
                    "",
                    modifier = Modifier
                        .wrapContentSize()
                        .size(32.dp)
                        .clickable {
                            preferencesHandler.saveNotesColumGrid()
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
                        Text(stringResource(Res.string.menu_theme_text),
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
                        Text(stringResource(Res.string.menu_font_text),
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
                        Text(stringResource(Res.string.menu_order_text),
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
                    newOrder: OrderValues ->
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