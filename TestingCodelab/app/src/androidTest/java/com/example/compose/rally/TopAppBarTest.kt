package com.example.compose.rally

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasParent
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.printToLog
import com.example.compose.rally.ui.components.RallyTopAppBar
import org.junit.Rule
import org.junit.Test

class TopAppBarTest {

    @get: Rule
    val composeTestRule  = createComposeRule()

    @Test
    fun myTest() {
        composeTestRule.setContent {
            val allScreens = RallyScreen.entries
            RallyTopAppBar(
                allScreens = allScreens,
                onTabSelected = { /*TODO*/ },
                currentScreen = RallyScreen.Accounts
            )
        }

        composeTestRule
            .onRoot(useUnmergedTree = true)
            .printToLog("currentLabelExists")

        composeTestRule
            .onNode(
                matcher = hasText(RallyScreen.Accounts.name.uppercase()) and
                        hasParent(
                            hasContentDescription(RallyScreen.Accounts.name)
                        ),
                useUnmergedTree = true
            )
            .assertExists()
    }

    @Test
    fun optionalExercise() {
        val allScreens = RallyScreen.entries
        composeTestRule.setContent {
            RallyApp()
        }

        for (t: RallyScreen in allScreens) {
            Thread.sleep(500)
            composeTestRule
                .onNodeWithContentDescription(label = t.name)
                .performClick()
            Thread.sleep(500)
            composeTestRule
                .onNodeWithText(
                    text = t.name.uppercase(),
                    useUnmergedTree = true
                ).assertIsDisplayed()
        }
    }
}