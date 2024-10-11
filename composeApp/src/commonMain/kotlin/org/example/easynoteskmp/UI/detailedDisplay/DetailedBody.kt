package org.example.easynoteskmp.UI.detailedDisplay

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.example.easynoteskmp.Database.Note
import org.example.easynoteskmp.Database.NoteForDisplay
import org.example.easynoteskmp.Logic.NoteDetailedViewModel
import org.example.easynoteskmp.Logic.NoteViewModel
import org.example.easynoteskmp.UI.ColorScheme
import org.example.easynoteskmp.UI.PreferencesHandler
import org.example.easynoteskmp.UI.getNoteItemTheme

@Composable
fun DetailedBody(
    note: NoteForDisplay?,
    detailedViewModel:
    NoteDetailedViewModel,
    colorFactory: ColorScheme
){
    DetailedNoteItem(note, detailedViewModel, colorFactory)
}

// DetailedNoteItem
@Composable
fun DetailedNoteItem(
    note: NoteForDisplay?,
    detailedViewModel: NoteDetailedViewModel,
    colorFactory: ColorScheme
){

    var titleText by remember { mutableStateOf(TextFieldValue(note?.title ?: "")) }
    var bodyText by remember { mutableStateOf(TextFieldValue(note?.body ?: "")) }

    println("DetailedNoteItem: noteTtitle: " + note?.title)
    println("DetailedNoteItem: noteTtitle: " + titleText)

    val fontSize = PreferencesHandler.getInstance().getFontSizeMultiplier()

    val perfsHandler = PreferencesHandler.getInstance()
    val appTheme = perfsHandler.getCurrentTheme()
    val noteTheme = getNoteItemTheme(note!!.noteTheme, appTheme)

    Card(
        elevation = 8.dp,
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.9f)
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = 8.dp,
                bottom = 8.dp),
        shape = RoundedCornerShape(15.dp),
        backgroundColor = noteTheme.backgroundColor
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ){
            BasicTextField(
                modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                value = titleText,
                onValueChange = {
                    titleText = it
                    detailedViewModel.updateCurrentNoteTitle(titleText.text)
                },
                textStyle = TextStyle(
                    fontSize = 30.sp * fontSize,
                    color = noteTheme.titleColor,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = (20.sp * fontSize) * 1.4
                ),
                decorationBox = { innerTextField ->
                    if (titleText.text.isEmpty()) {
                        Text(
                            text = "Title",
                            color = colorFactory.noteHintText.copy(alpha = 0.5f),
                            fontSize = 30.sp * fontSize,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                    innerTextField()
                },
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences)
            )
            Spacer(modifier = Modifier.padding(12.dp))
            BasicTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                value = bodyText,
                onValueChange = {
                    bodyText = it
                    detailedViewModel.updateCurrentNoteBody(bodyText.text)
                },
                textStyle = TextStyle(
                    fontSize = 20.sp * fontSize,
                    color = noteTheme.bodyTextColor,
                    lineHeight = (20.sp * fontSize) * 1.4
                ),
                decorationBox = { innerTextField ->
                    if (bodyText.text.isEmpty()) {
                        Text(
                            text = "Note",
                            color = colorFactory.noteHintText.copy(alpha = 0.5f),
                            fontSize = 20.sp * fontSize,
                        )
                    }
                    innerTextField()
                },
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences)
            )
        }
    }
}