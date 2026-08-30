package com.example.archflow.ui.home

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue

class HomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun homeScreen_displaysAllArchitectureStyles() {
        composeTestRule.setContent {
             HomeScreen(
                onSignOut = {},
                onNavigateToDetail = {}
            )
        }

        composeTestRule.onNodeWithText("GÓTICO").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText("CLÁSSICO").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText("BRUTALISTA").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText("CONTEMPORÂNEO").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun homeScreen_gothicClick_emitsCorrectId() {
        var capturedId = ""
        composeTestRule.setContent {
            HomeScreen(
                onSignOut = {},
                onNavigateToDetail = { capturedId = it }
            )
        }

        composeTestRule.onNodeWithTag("style_gothic").performScrollTo().performClick()
        assertEquals("gothic", capturedId)
    }

    @Test
    fun homeScreen_contemporaryClick_emitsCorrectId() {
        var capturedId = ""
        composeTestRule.setContent {
            HomeScreen(
                onSignOut = {},
                onNavigateToDetail = { capturedId = it }
            )
        }

        composeTestRule.onNodeWithTag("style_contemporary").performScrollTo().performClick()
        assertEquals("contemporary", capturedId)
    }

    @Test
    fun homeScreen_signOut_callsCallback() {
        var signOutCalled = false
        composeTestRule.setContent {
            HomeScreen(
                onSignOut = { signOutCalled = true },
                onNavigateToDetail = {}
            )
        }

        composeTestRule.onNodeWithTag("home_signout").performClick()
        assertTrue(signOutCalled)
    }

    @Test
    fun homeScreen_displaysGothicThumbnail() {
        composeTestRule.setContent {
            HomeScreen(onSignOut = {}, onNavigateToDetail = {})
        }
        composeTestRule.onNodeWithContentDescription("Arquitetura gótica — Catedral de Notre-Dame").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun homeScreen_displaysClassicalThumbnail() {
        composeTestRule.setContent {
            HomeScreen(onSignOut = {}, onNavigateToDetail = {})
        }
        composeTestRule.onNodeWithContentDescription("Arquitetura clássica — Partenon").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun homeScreen_displaysBrutalistThumbnail() {
        composeTestRule.setContent {
            HomeScreen(onSignOut = {}, onNavigateToDetail = {})
        }
        composeTestRule.onNodeWithContentDescription("Arquitetura brutalista — Barbican Estate").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun homeScreen_displaysContemporaryThumbnail() {
        composeTestRule.setContent {
            HomeScreen(onSignOut = {}, onNavigateToDetail = {})
        }
        composeTestRule.onNodeWithContentDescription("Arquitetura contemporânea — Heydar Aliyev Center").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun homeScreen_classicalClick_emitsCorrectId() {
        var capturedId = ""
        composeTestRule.setContent {
            HomeScreen(onSignOut = {}, onNavigateToDetail = { capturedId = it })
        }
        composeTestRule.onNodeWithTag("style_classical").performScrollTo().performClick()
        assertEquals("classical", capturedId)
    }

    @Test
    fun homeScreen_brutalistClick_emitsCorrectId() {
        var capturedId = ""
        composeTestRule.setContent {
            HomeScreen(onSignOut = {}, onNavigateToDetail = { capturedId = it })
        }
        composeTestRule.onNodeWithTag("style_brutalist").performScrollTo().performClick()
        assertEquals("brutalist", capturedId)
    }
}
