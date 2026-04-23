package com.easyappsdevelopment.easynoteskmp.presentation.note_detail.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.BringIntoViewResponder
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.easyappsdevelopment.easynoteskmp.domain.model.Note
import com.easyappsdevelopment.easynoteskmp.domain.model.UserPreferences
import com.easyappsdevelopment.easynoteskmp.presentation.theme.app.AppThemeProvider
import com.easyappsdevelopment.easynoteskmp.presentation.theme.note.NoteThemeProvider
import com.easyappsdevelopment.easynoteskmp.presentation.utils.getFontSizeMultiplier
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.BODY_NOTE_TEXT_FIELD
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.TITLE_NOTE_TEXT_FIELD
import easynoteskmp.composeapp.generated.resources.Res
import easynoteskmp.composeapp.generated.resources.detailed_note_body_hint
import easynoteskmp.composeapp.generated.resources.detailed_note_title_hint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NoteDetailContent(
    modifier: Modifier = Modifier,
    note: Note?,
    onNoteTextsChange: (String, String) -> Unit,
    preferences: UserPreferences,
) {

    val fontSizeMultiplier = getFontSizeMultiplier(preferences.fontSize)
    val appColorScheme = AppThemeProvider.getAppColorScheme(preferences.theme)
    val noteColorScheme = NoteThemeProvider.getNoteColorScheme(note?.noteTheme ?: 0, preferences.theme)

    var titleCurrentValue by remember { mutableStateOf(TextFieldValue("")) }
    var bodyCurrentValue by remember { mutableStateOf(TextFieldValue("")) }

    LaunchedEffect(note?.id) {
        note?.let {
            titleCurrentValue = TextFieldValue(it.title)
            bodyCurrentValue = TextFieldValue(it.body)
        }
    }

    val coroutineScope = rememberCoroutineScope()
    val scrollState = rememberScrollState()
    var textLayoutResult by remember { mutableStateOf<TextLayoutResult?>(null) }
    val density = LocalDensity.current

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
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ){
            BasicTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .testTag(TITLE_NOTE_TEXT_FIELD),
                value = titleCurrentValue,
                onValueChange = {
                    titleCurrentValue = it
                    onNoteTextsChange(it.text, bodyCurrentValue.text)
                },
                textStyle = TextStyle(
                    fontSize = 30.sp * fontSizeMultiplier,
                    color = noteColorScheme.titleColor,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = (20.sp * fontSizeMultiplier) * 1.4
                ),
                decorationBox = { innerTextField ->
                    if (titleCurrentValue.text.isEmpty()) {
                        Text(
                            text = stringResource(Res.string.detailed_note_title_hint),
                            color = appColorScheme.noteHintText.copy(alpha = 0.5f),
                            fontSize = 30.sp * fontSizeMultiplier,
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
                    .testTag(BODY_NOTE_TEXT_FIELD)
                    .onFocusEvent { event ->
                        if (event.isFocused) {
                            coroutineScope.launch {
                                try {
                                    delay(200)
                                    val cursorOffset = textLayoutResult
                                        ?.getCursorRect(bodyCurrentValue.selection.start)
                                        ?.top
                                    if (cursorOffset != null) {
                                        val offsetExtra = with(density) { 100.dp.toPx() }
                                        scrollState.animateScrollTo((cursorOffset - offsetExtra).toInt().coerceAtLeast(0))
                                    }
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }
                        }
                    },
                value = bodyCurrentValue,
                onValueChange = {
                    bodyCurrentValue = it
                    onNoteTextsChange(titleCurrentValue.text, it.text)
                },
                textStyle = TextStyle(
                    fontSize = 20.sp * fontSizeMultiplier,
                    color = noteColorScheme.bodyTextColor,
                    lineHeight = (20.sp * fontSizeMultiplier) * 1.4
                ),
                decorationBox = { innerTextField ->
                    if (bodyCurrentValue.text.isEmpty()) {
                        Text(
                            text = stringResource(Res.string.detailed_note_body_hint),
                            color = appColorScheme.noteHintText.copy(alpha = 0.5f),
                            fontSize = 20.sp * fontSizeMultiplier,
                        )
                    }
                    innerTextField()
                },
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                onTextLayout = { result ->
                    textLayoutResult = result
                }
            )
        }
    }
}