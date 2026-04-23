package com.easyappsdevelopment.easynoteskmp.presentation.note_list.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.easyappsdevelopment.easynoteskmp.domain.model.FontSize
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppThemeProvider
import com.easyappsdevelopment.easynoteskmp.presentation.theme.note.NoteThemeProvider
import com.easyappsdevelopment.easynoteskmp.presentation.utils.EMPTY_DATE_TIME
import com.easyappsdevelopment.easynoteskmp.presentation.utils.formatDate
import com.easyappsdevelopment.easynoteskmp.presentation.utils.getFontSizeMultiplier
import com.easyappsdevelopment.easynoteskmp.presentation.utils.getNotePriorityColor
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.NOTE_PIN_ICON
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.keep_icon
import org.jetbrains.compose.resources.vectorResource

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NoteItemCard(
    modifier: Modifier = Modifier,
    note: Note,
    onNoteClick: () -> Unit,
    onNoteLongClick: () -> Unit,
    preferences: UserPreferences,
) {

    val appColorScheme = AppThemeProvider.getAppColorScheme(preferences.theme)
    val noteColorScheme = NoteThemeProvider.getNoteColorScheme(
        noteColorIndex = note.noteTheme,
        appTheme = preferences.theme,
    )

    val fontSizeMultiplier = getFontSizeMultiplier(preferences.fontSize)

    val priorityColor = getNotePriorityColor(note.priority)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 300.dp)
            .background(Color.Transparent)
            .padding(top = 8.dp, bottom = 8.dp)
            .combinedClickable(
                onClick = {
                    onNoteClick()
                },
                onLongClick = {
                    onNoteLongClick()
                },
            ),
        elevation = if(note.isHighlighted) 8.dp else 2.dp,
        shape = RoundedCornerShape(15.dp),
        backgroundColor = if(note.isHighlighted) appColorScheme.noteBackgroundHighlighted else noteColorScheme.backgroundColor,
        border = if(note.isHighlighted) BorderStroke(2.dp, appColorScheme.noteBorderHighlighted) else BorderStroke(0.dp, Color.Transparent)
    ){
        // Column: Note title, body and creation date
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
                        fontSize = 24.sp * fontSizeMultiplier,
                        color = noteColorScheme.titleColor,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Default,
                        fontStyle = FontStyle.Normal,
                        modifier = Modifier.padding(end = 12.dp),
                        lineHeight = (24.sp * fontSizeMultiplier) * 1.4
                    )
                    Spacer(modifier = Modifier.padding(8.dp))
                }
                if(note.body.isNotEmpty()){
                    Text(
                        text = note.body,
                        fontSize = 16.sp * fontSizeMultiplier,
                        color = noteColorScheme.bodyTextColor,
                        modifier = Modifier.padding(end = (4*fontSizeMultiplier).dp),
                        lineHeight = (15.sp * fontSizeMultiplier) * 1.4,
                        overflow = TextOverflow.Ellipsis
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
                if(note.creationDate != EMPTY_DATE_TIME) {
                    Text(
                        text = formatDate(note.creationDate.date),
                        fontSize = 12.sp,
                        color = noteColorScheme.titleColor,
                    )
                }else {
                    Text(
                        text = "",
                        fontSize = 12.sp,
                        color = noteColorScheme.titleColor,
                    )
                }
            }
        }
        // Box: Pin and priority icons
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
                            .rotate(45.0f)
                            .testTag("${NOTE_PIN_ICON}_${note.title}"),
                        tint = noteColorScheme.titleColor,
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
                            .border(width = 2.dp, shape = CircleShape, color = appColorScheme.icons)
                    )
                }
            }
        }
    }
}