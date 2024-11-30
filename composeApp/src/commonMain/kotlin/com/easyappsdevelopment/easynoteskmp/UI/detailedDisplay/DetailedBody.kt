package com.easyappsdevelopment.easynoteskmp.UI.detailedDisplay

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.detailed_note_body_hint
import easynoteskmp.composeapp.generated.resources.detailed_note_title_hint
import com.easyappsdevelopment.easynoteskmp.Objects.NoteForDisplay
import com.easyappsdevelopment.easynoteskmp.ViewModels.NoteDetailedViewModel
import com.easyappsdevelopment.easynoteskmp.Theme.ColorScheme
import com.easyappsdevelopment.easynoteskmp.PreferencesDatastore.PreferencesHandler
import com.easyappsdevelopment.easynoteskmp.Theme.getNoteItemTheme
import com.easyappsdevelopment.easynoteskmp.Utils.ThemeValue
import com.easyappsdevelopment.easynoteskmp.isIosSystem
import org.jetbrains.compose.resources.stringResource

@Composable
fun DetailedBody(
    note: NoteForDisplay?,
    detailedViewModel:
    NoteDetailedViewModel,
    colorFactory: ColorScheme,
    modifier: Modifier
){
    DetailedNoteItem(note, detailedViewModel, colorFactory, modifier)
}

// DetailedNoteItem
@Composable
fun DetailedNoteItem(
    note: NoteForDisplay?,
    detailedViewModel: NoteDetailedViewModel,
    colorFactory: ColorScheme,
    modifier: Modifier
){

    var titleText by remember { mutableStateOf(TextFieldValue(note?.title ?: "")) }
    var bodyText by remember { mutableStateOf(TextFieldValue(note?.body ?: "")) }

    val fontSize = PreferencesHandler.getInstance().getFontSizeMultiplier()

    val preferencesHandler = PreferencesHandler.getInstance()
    val appTheme = preferencesHandler.getTheme()
    val noteTheme = getNoteItemTheme(note?.noteTheme ?: ThemeValue.LIGHT.ordinal, appTheme)

    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current

    val keyboardMustBeClosed = detailedViewModel.keyboardMustBeClosed
    if(com.easyappsdevelopment.easynoteskmp.isIosSystem() && keyboardMustBeClosed) {
        focusManager.clearFocus()
        detailedViewModel.keyboardMustBeClosed(false)
    }

    Card(
        elevation = 8.dp,
        modifier = modifier
            .fillMaxWidth()
            //.fillMaxHeight(0.9f)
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
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .onFocusEvent { focus ->
                        if(focus.isFocused) {
                            println("SEARCH FOCUSED")
                            detailedViewModel.titleEditTextIsFocused(true)
                        }
                        else {
                            println("SEARCH UNFOCUSED")
                            detailedViewModel.titleEditTextIsFocused(false)
                        }
                    }
                    .focusRequester(focusRequester),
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
                            text = stringResource(Res.string.detailed_note_title_hint),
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
                    .wrapContentHeight()
                    .onFocusEvent { focus ->
                        if(focus.isFocused) {
                            println("SEARCH FOCUSED")
                            detailedViewModel.bodyEditTextIsFocused(true)
                        }
                        else {
                            println("SEARCH UNFOCUSED")
                            detailedViewModel.bodyEditTextIsFocused(false)
                        }
                    }
                    .focusRequester(focusRequester),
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
                            text = stringResource(Res.string.detailed_note_body_hint),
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