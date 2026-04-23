package com.easyappsdevelopment.easynoteskmp.presentation.note_list.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.easyappsdevelopment.easynoteskmp.domain.model.LayoutStyle
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppColorScheme
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.CLEAN_SEARCH_BAR_ICON
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.LIST_MENU
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.SEARCH_BAR
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.dashboard
import easynoteskmp.composeapp.generated.resources.home_search_hint
import easynoteskmp.composeapp.generated.resources.view_agenda
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource

@Composable
fun SearchTopBar(
    modifier: Modifier = Modifier,
    searchString: String = "",
    onSearchStringChange: (String) -> Unit = {},
    notesLayout: LayoutStyle = LayoutStyle.LIST,
    onChangeLayoutClick: () -> Unit = {},
    onMenuClick: () -> Unit = {},
    colorScheme: AppColorScheme
) {
    Row (
        modifier = modifier
            .fillMaxWidth()
            .height(90.dp)
            .background(colorScheme.screenBackground)
            .padding(
                start = 16.dp,
                end = 10.dp,
                top = 16.dp,
                bottom = 16.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ){
        SearchBar(
            modifier = Modifier.weight(1f),
            hint = stringResource(Res.string.home_search_hint),
            searchString = searchString,
            onSearchClicked = {},
            onTextChange = onSearchStringChange,
            colorScheme = colorScheme,
        )
        Row (
            modifier = Modifier.width(95.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            Spacer(modifier = Modifier.padding(start = 14.dp))

            Icon(
                imageVector = if(notesLayout == LayoutStyle.LIST){
                    vectorResource(Res.drawable.dashboard)
                }else{
                    vectorResource(Res.drawable.view_agenda)
                },
                "",
                modifier = Modifier
                    .wrapContentSize()
                    .size(34.dp)
                    .clickable {
                        onChangeLayoutClick()
                    },
                tint = colorScheme.icons,
            )
            Spacer(modifier = Modifier.padding(start = 8.dp))
            Icon(
                imageVector = Icons.Filled.MoreVert,
                "",
                modifier = Modifier
                    .wrapContentSize()
                    .size(36.dp)
                    .clickable {
                        onMenuClick()
                    }
                    .testTag(LIST_MENU),
                tint = colorScheme.icons,
            )
        }
    }
}

@Composable
fun SearchBar(
    modifier: Modifier = Modifier,
    hint: String,
    searchString: String,
    onSearchClicked: () -> Unit = {},
    onTextChange: (String) -> Unit = {},
    colorScheme: AppColorScheme,
) {

    Row(
        modifier = modifier
            .height(50.dp)
            .fillMaxWidth()
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(30.dp))
            .background(colorScheme.searchBarBackground)
            .padding(end = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        BasicTextField(
            modifier = modifier
                .weight(1f)
                .padding(horizontal = 24.dp)
                .testTag(SEARCH_BAR),
            value = searchString,
            onValueChange = { newSearchString ->
                onTextChange(newSearchString)
            },
            enabled = true,
            textStyle = TextStyle(
                color = colorScheme.searchBarText,
                fontSize = 16.sp,
            ),
            decorationBox = { innerTextField ->
                if (searchString.isEmpty()) {
                    Text(
                        text = hint,
                        color = colorScheme.searchBarHintText,
                        fontSize = 16.sp,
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
            modifier = Modifier
                .wrapContentSize()
                .background(color = Color.Transparent, shape = CircleShape)
                .clickable {
                    if (searchString.isNotEmpty()) {
                        onTextChange("")
                    }
                }.testTag(CLEAN_SEARCH_BAR_ICON),
        ) {
            if (searchString.isNotEmpty()) {
                Icon(
                    modifier = modifier
                        .wrapContentSize()
                        .padding(10.dp),
                    imageVector = Icons.Filled.Clear,
                    contentDescription = "contentDescription",
                    tint = colorScheme.icons,
                )
            } else {
                Icon(
                    modifier = modifier
                        .wrapContentSize()
                        .padding(10.dp),
                    imageVector = Icons.Filled.Search,
                    contentDescription = "contentDescription",
                    tint = colorScheme.icons,
                )
            }
        }
    }
}