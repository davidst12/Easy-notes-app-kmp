package com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppColorScheme
import com.easyappsdevelopment.easynoteskmp.presentation.theme.note.NoteThemeProvider
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.detailed_note_body_hint
import easynoteskmp.composeapp.generated.resources.detailed_note_title_hint
import org.jetbrains.compose.resources.stringResource

@Composable
fun NoteDetailContent(
    modifier: Modifier = Modifier,
    note: Note?,
    onNoteTextsChange: (String, String) -> Unit,
    preferences: UserPreferences,
    colorScheme: AppColorScheme
) {

    val fontSize = preferences.fontSize
    val noteColorScheme = NoteThemeProvider.getNoteColorScheme(note?.noteTheme ?: 0, preferences.theme)

    var titleCurrentValue by remember { mutableStateOf(TextFieldValue("")) }
    var bodyCurrentValue by remember { mutableStateOf(TextFieldValue("")) }

    LaunchedEffect(note?.id) {
        note?.let {
            titleCurrentValue = TextFieldValue(it.title)
            bodyCurrentValue = TextFieldValue(it.body)
        }
    }

    Card(
        elevation = 8.dp,
        modifier = modifier
            .fillMaxWidth()
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = 8.dp,
                bottom = 8.dp),
        shape = RoundedCornerShape(15.dp),
        backgroundColor = noteColorScheme.backgroundColor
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
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                value = titleCurrentValue,
                onValueChange = {
                    titleCurrentValue = it
                    onNoteTextsChange(it.text, bodyCurrentValue.text)
                },
                textStyle = TextStyle(
                    fontSize = 30.sp,
                    color = noteColorScheme.titleColor,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = (20.sp) * 1.4
                ),
                decorationBox = { innerTextField ->
                    if (titleCurrentValue.text.isEmpty()) {
                        Text(
                            text = stringResource(Res.string.detailed_note_title_hint),
                            color = colorScheme.noteHintText.copy(alpha = 0.5f),
                            fontSize = 30.sp,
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
                value = bodyCurrentValue,
                onValueChange = {
                    bodyCurrentValue = it
                    onNoteTextsChange(titleCurrentValue.text, it.text)
                },
                textStyle = TextStyle(
                    fontSize = 20.sp,
                    color = noteColorScheme.bodyTextColor,
                    lineHeight = (20.sp) * 1.4
                ),
                decorationBox = { innerTextField ->
                    if (bodyCurrentValue.text.isEmpty()) {
                        Text(
                            text = stringResource(Res.string.detailed_note_body_hint),
                            color = colorScheme.noteHintText.copy(alpha = 0.5f),
                            fontSize = 20.sp,
                        )
                    }
                    innerTextField()
                },
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences)
            )
        }
    }
}