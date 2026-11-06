package com.example.modul_2

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.modul_2.ui.theme.Modul_2Theme
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Before
    fun setUp() {
        composeTestRule.setContent {
            Modul_2Theme {
                WaterTracker()
            }
        }
    }

    private fun addGlasses(count: Int) {
        repeat(count) {
            composeTestRule.onNodeWithText("+250 мл").performClick()
        }
    }

    @Test
    fun addButton_increasesWaterBy250() {
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()

        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("250 мл").assertIsDisplayed()

        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("500 мл").assertIsDisplayed()
    }

    @Test
    fun endDayButton_resetsWaterToZero() {
        addGlasses(3)
        composeTestRule.onNodeWithText("750 мл").assertIsDisplayed()

        composeTestRule.onNodeWithText("Завершить день").performClick()

        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
    }

    @Test
    fun streak_increasesWhenGoalReached() {
        addGlasses(6)
        composeTestRule.onNodeWithText("Завершить день").performClick()

        composeTestRule.onNodeWithText("Дней подряд (1500 мл и больше): 1").assertIsDisplayed()
    }
}
