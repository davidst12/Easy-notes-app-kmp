package com.easyappsdevelopment.easynoteskmp

import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.longClick
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onChildren
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTouchInput
import com.easyappsdevelopment.easynoteskmp.utils.TestTags
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.BODY_NOTE_TEXT_FIELD
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.CLEAN_SEARCH_BAR_ICON
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.DETAIL_MENU_DELETE_OPTION
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.DETAIL_MENU_ICON
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.LIST_HIGHLIGHT_MENU_DELETE_OPTION
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.LIST_HIGHLIGHT_MENU_PIN_OPTION
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.LIST_MENU
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.LIST_MENU_ORDER_OPTION
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.NEW_NOTE_BUTTON
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.NOTE_LIST
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.NOTE_PIN_ICON
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.ORDER_DIALOG_ACCEPT
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.ORDER_DIALOG_SELECTION
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.SAVE_NOTE_BUTTON
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.SEARCH_BAR
import com.easyappsdevelopment.easynoteskmp.utils.TestTags.TITLE_NOTE_TEXT_FIELD
import org.junit.Rule
import org.junit.Test
import org.koin.test.KoinTest

class EndToEndTests : KoinTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun add_update_delete_note_from_detail_screen() {
        composeTestRule.setContent {
            App()
        }
        // 1. Note creation
        // Add new note
        composeTestRule.onNodeWithTag(NEW_NOTE_BUTTON).assertExists()
        composeTestRule.onNodeWithTag(NEW_NOTE_BUTTON).performClick()
        // Fill note
        composeTestRule.onNodeWithTag(TITLE_NOTE_TEXT_FIELD).performTextInput("Title 1")
        composeTestRule.onNodeWithTag(BODY_NOTE_TEXT_FIELD).performTextInput("Body 1")
        composeTestRule.onNodeWithTag(SAVE_NOTE_BUTTON).performClick()
        composeTestRule.waitUntilNodeExists(NEW_NOTE_BUTTON) // Wait until home screen is loaded
        // Check note in home screen
        composeTestRule.onNodeWithText("Title 1").assertExists()

        // 2. Note update
        // Open existing note
        composeTestRule.onNodeWithText("Title 1").performClick()
        // Check note in detail screen
        composeTestRule.onNodeWithText("Title 1").assertExists()
        composeTestRule.onNodeWithText("Body 1").assertExists()
        // Edit note
        composeTestRule.onNodeWithTag(TITLE_NOTE_TEXT_FIELD)
            .performClick()
            .performTextInput(" updated")
        composeTestRule.onNodeWithTag(BODY_NOTE_TEXT_FIELD)
            .performClick()
            .performTextInput(" updated")
        composeTestRule.onNodeWithTag(SAVE_NOTE_BUTTON).performClick()
        // Check note in home screen
        composeTestRule.onNodeWithText("Title 1 updated").assertExists()
        composeTestRule.onNodeWithText("Body 1 updated").assertExists()

        // 3. Delete note
        // Open existing note
        composeTestRule.onNodeWithText("Title 1 updated").performClick()
        // Check note in detail screen
        composeTestRule.onNodeWithText("Title 1 updated").assertExists()
        composeTestRule.onNodeWithText("Body 1 updated").assertExists()
        // Delete note
        composeTestRule.onNodeWithTag(DETAIL_MENU_ICON).performClick()
        composeTestRule.onNodeWithTag(DETAIL_MENU_DELETE_OPTION).performClick()
        // Check note is not in home screen
        composeTestRule.onNodeWithText("Title 1 updated").assertDoesNotExist()
    }

    @Test
    fun add_update_delete_note_from_home_screen() {
        composeTestRule.setContent {
            App()
        }
        // 1. Note creation
        // Add new note
        composeTestRule.onNodeWithTag(NEW_NOTE_BUTTON).assertExists()
        composeTestRule.onNodeWithTag(NEW_NOTE_BUTTON).performClick()
        // Fill note
        composeTestRule.onNodeWithTag(TITLE_NOTE_TEXT_FIELD).performTextInput("Title 1")
        composeTestRule.onNodeWithTag(BODY_NOTE_TEXT_FIELD).performTextInput("Body 1")
        composeTestRule.onNodeWithTag(SAVE_NOTE_BUTTON).performClick()
        composeTestRule.waitUntilNodeExists(NEW_NOTE_BUTTON) // Wait until home screen is loaded
        // Check note in home screen
        composeTestRule.onNodeWithText("Title 1").assertExists()
        composeTestRule.onNodeWithTag("${NOTE_PIN_ICON}_Title 1", useUnmergedTree = true).assertDoesNotExist()

        // 2. Note update
        // Select existing note
        composeTestRule.onNodeWithText("Title 1").performTouchInput { longClick() }
        // Check highlighted options in topbar
        composeTestRule.onNodeWithTag(LIST_HIGHLIGHT_MENU_DELETE_OPTION).assertExists()
        composeTestRule.onNodeWithTag(LIST_HIGHLIGHT_MENU_PIN_OPTION).assertExists()
        // Edit note to pin note
        composeTestRule.onNodeWithTag(LIST_HIGHLIGHT_MENU_PIN_OPTION).performClick()
        composeTestRule.waitUntilNodeExists(SEARCH_BAR) // Wait highlight topbar is gone
        // Check highlighted  top bar is gone
        composeTestRule.onNodeWithTag(LIST_HIGHLIGHT_MENU_DELETE_OPTION).assertDoesNotExist()
        composeTestRule.onNodeWithTag(LIST_HIGHLIGHT_MENU_PIN_OPTION).assertDoesNotExist()
        // Check note has pinned icon
        composeTestRule.onNodeWithTag("${NOTE_PIN_ICON}_Title 1", useUnmergedTree = true).assertExists()

        // 3. Delete note
        // Select existing note
        composeTestRule.onNodeWithText("Title 1").performTouchInput { longClick() }
        // Check highlighted options in topbar
        composeTestRule.onNodeWithTag(LIST_HIGHLIGHT_MENU_DELETE_OPTION).assertExists()
        composeTestRule.onNodeWithTag(LIST_HIGHLIGHT_MENU_PIN_OPTION).assertExists()
        // Edit note to pin note
        composeTestRule.onNodeWithTag(LIST_HIGHLIGHT_MENU_DELETE_OPTION).performClick()
        // Check note is not in home screen
        composeTestRule.onNodeWithText("Title 1").assertDoesNotExist()
    }

    @Test
    fun filter_notes_in_home_screen() {
        composeTestRule.setContent {
            App()
        }

        // 1. Create notes
        // Note 1
        composeTestRule.onNodeWithTag(NEW_NOTE_BUTTON).performClick()
        composeTestRule.onNodeWithTag(TITLE_NOTE_TEXT_FIELD).performTextInput("Title 1")
        composeTestRule.onNodeWithTag(BODY_NOTE_TEXT_FIELD).performTextInput("Body 1")
        composeTestRule.onNodeWithTag(SAVE_NOTE_BUTTON).performClick()
        composeTestRule.waitUntilNodeExists(NEW_NOTE_BUTTON) // Wait until home screen is loaded
        // Note 2
        composeTestRule.onNodeWithTag(NEW_NOTE_BUTTON).performClick()
        composeTestRule.onNodeWithTag(TITLE_NOTE_TEXT_FIELD).performTextInput("Title 2")
        composeTestRule.onNodeWithTag(BODY_NOTE_TEXT_FIELD).performTextInput("Body 2")
        composeTestRule.onNodeWithTag(SAVE_NOTE_BUTTON).performClick()
        composeTestRule.waitUntilNodeExists(NEW_NOTE_BUTTON) // Wait until home screen is loaded
        // Note 3
        composeTestRule.onNodeWithTag(NEW_NOTE_BUTTON).performClick()
        composeTestRule.onNodeWithTag(TITLE_NOTE_TEXT_FIELD).performTextInput("Title 22")
        composeTestRule.onNodeWithTag(BODY_NOTE_TEXT_FIELD).performTextInput("Body 22")
        composeTestRule.onNodeWithTag(SAVE_NOTE_BUTTON).performClick()
        composeTestRule.waitUntilNodeExists(NEW_NOTE_BUTTON) // Wait until home screen is loaded
        // Check note in home screen
        composeTestRule.onNodeWithText("Title 1").assertExists()
        composeTestRule.onNodeWithText("Title 2").assertExists()
        composeTestRule.onNodeWithText("Title 22").assertExists()

        // 2. Filter notes for "2"
        // Filter by title
        composeTestRule.onNodeWithTag(SEARCH_BAR).performTextInput("2")
        composeTestRule.onNodeWithText("Title 1").assertDoesNotExist()
        composeTestRule.onNodeWithText("Title 2").assertExists()
        composeTestRule.onNodeWithText("Title 22").assertExists()

        // 3. Filter notes for "22"
        // Filter by title
        composeTestRule.onNodeWithTag(SEARCH_BAR)
            .performClick()
            .performTextInput("2")
        composeTestRule.onNodeWithText("Title 1").assertDoesNotExist()
        composeTestRule.onNodeWithText("Title 2").assertDoesNotExist()
        composeTestRule.onNodeWithText("Title 22").assertExists()

        // 4. Clean test
        composeTestRule.onNodeWithTag(CLEAN_SEARCH_BAR_ICON).performClick()
        composeTestRule.onNodeWithText("Title 1").performTouchInput { longClick() }
        composeTestRule.onNodeWithText("Title 2").performClick()
        composeTestRule.onNodeWithText("Title 22").performClick()
        composeTestRule.onNodeWithTag(LIST_HIGHLIGHT_MENU_DELETE_OPTION).performClick()

    }

    @Test
    fun change_notes_order_by_time_in_home_screen() {
        composeTestRule.setContent {
            App()
        }

        // Note 1
        composeTestRule.onNodeWithTag(NEW_NOTE_BUTTON).performClick()
        composeTestRule.onNodeWithTag(TITLE_NOTE_TEXT_FIELD).performTextInput("Note A")
        composeTestRule.onNodeWithTag(BODY_NOTE_TEXT_FIELD).performTextInput("Body A")
        composeTestRule.onNodeWithTag(SAVE_NOTE_BUTTON).performClick()
        composeTestRule.waitUntilNodeExists(NEW_NOTE_BUTTON) // Wait until home screen is loaded

        // Note 2
        composeTestRule.onNodeWithTag(NEW_NOTE_BUTTON).performClick()
        composeTestRule.onNodeWithTag(TITLE_NOTE_TEXT_FIELD).performTextInput("Note B")
        composeTestRule.onNodeWithTag(BODY_NOTE_TEXT_FIELD).performTextInput("Body B")
        composeTestRule.onNodeWithTag(SAVE_NOTE_BUTTON).performClick()
        composeTestRule.waitUntilNodeExists(NEW_NOTE_BUTTON) // Wait until home screen is loaded

        // Check that Title B is on top of Title A (order newer first)
        var topBoundNoteA = composeTestRule.onNodeWithText("Note A").getBoundsInRoot().top.value
        var topBoundNoteB = composeTestRule.onNodeWithText("Note B").getBoundsInRoot().top.value
        assert(topBoundNoteA > topBoundNoteB)

        // Change order selection to older first
        composeTestRule.onNodeWithTag(LIST_MENU).performClick()
        composeTestRule.onNodeWithTag(LIST_MENU_ORDER_OPTION).performClick()
        composeTestRule.onNodeWithTag("${ORDER_DIALOG_SELECTION}_1").performClick()
        composeTestRule.onNodeWithTag(ORDER_DIALOG_ACCEPT).performClick()

        // Check that Title A is on top of Title B (order older first)
        topBoundNoteA = composeTestRule.onNodeWithText("Note A").getBoundsInRoot().top.value
        topBoundNoteB = composeTestRule.onNodeWithText("Note B").getBoundsInRoot().top.value
        assert(topBoundNoteA < topBoundNoteB)

        // 4. Clean test
        composeTestRule.onNodeWithText("Note A").performTouchInput { longClick() }
        composeTestRule.onNodeWithText("Note B").performClick()
        composeTestRule.onNodeWithTag(LIST_HIGHLIGHT_MENU_DELETE_OPTION).performClick()
    }

    fun ComposeTestRule.waitUntilNodeExists(
        tag: String,
        timeoutMillis: Long = 3_000
    ) {
        this.waitUntil(timeoutMillis) {
            this.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty()
        }
    }
}