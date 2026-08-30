package com.example.archflow.ui.detail

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertTrue

class DetailScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun detailScreen_gothic_displaysCorrectContent() {
        composeTestRule.setContent {
            DetailScreen(styleId = "gothic", onBack = {})
        }

        composeTestRule.onNodeWithText("GÓTICO").assertIsDisplayed()
        composeTestRule.onNodeWithText("Verticalidade, luz e monumentalidade.").assertIsDisplayed()
        composeTestRule.onNodeWithText("— Arcos ogivais").assertIsDisplayed()
        composeTestRule.onNodeWithText("Catedral de Notre-Dame").assertIsDisplayed()
        composeTestRule.onNodeWithText("Paris, França").assertIsDisplayed()
    }

    @Test
    fun detailScreen_classical_displaysCorrectContent() {
        composeTestRule.setContent {
            DetailScreen(styleId = "classical", onBack = {})
        }

        composeTestRule.onNodeWithText("CLÁSSICO").assertIsDisplayed()
        composeTestRule.onNodeWithText("— Colunas e ordens arquitetônicas").assertIsDisplayed()
        composeTestRule.onNodeWithText("Partenon").assertIsDisplayed()
        composeTestRule.onNodeWithText("Atenas, Grécia").assertIsDisplayed()
    }

    @Test
    fun detailScreen_brutalist_displaysCorrectContent() {
        composeTestRule.setContent {
            DetailScreen(styleId = "brutalist", onBack = {})
        }

        composeTestRule.onNodeWithText("BRUTALISTA").assertIsDisplayed()
        composeTestRule.onNodeWithText("— Concreto aparente").assertIsDisplayed()
        composeTestRule.onNodeWithText("Barbican Estate").assertIsDisplayed()
        composeTestRule.onNodeWithText("Londres, Reino Unido").assertIsDisplayed()
    }

    @Test
    fun detailScreen_contemporary_displaysCorrectContent() {
        composeTestRule.setContent {
            DetailScreen(styleId = "contemporary", onBack = {})
        }

        composeTestRule.onNodeWithText("CONTEMPORÂNEO").assertIsDisplayed()
        composeTestRule.onNodeWithText("— Integração de tecnologia").assertIsDisplayed()
        composeTestRule.onNodeWithText("Heydar Aliyev Center").assertIsDisplayed()
        composeTestRule.onNodeWithText("Baku, Azerbaijão").assertIsDisplayed()
    }

    @Test
    fun detailScreen_unknownId_displaysNotFound() {
        composeTestRule.setContent {
            DetailScreen(styleId = "unknown", onBack = {})
        }

        composeTestRule.onNodeWithText("Estilo não encontrado").assertIsDisplayed()
        composeTestRule.onNodeWithTag("detail_not_found").assertExists()
    }

    @Test
    fun detailScreen_back_callsCallback() {
        var backCalled = false
        composeTestRule.setContent {
            DetailScreen(styleId = "gothic", onBack = { backCalled = true })
        }

        composeTestRule.onNodeWithTag("detail_back").performClick()
        assertTrue(backCalled)
    }

    @Test
    fun detailScreen_gothic_displaysReferenceImages() {
        composeTestRule.setContent {
            DetailScreen(styleId = "gothic", onBack = {})
        }

        composeTestRule.onNodeWithContentDescription("Foto de Catedral de Notre-Dame").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Foto de Catedral de Colônia").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun detailScreen_classical_displaysReferenceImages() {
        composeTestRule.setContent {
            DetailScreen(styleId = "classical", onBack = {})
        }

        composeTestRule.onNodeWithContentDescription("Foto de Partenon").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Foto de Panteão").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun detailScreen_brutalist_displaysReferenceImages() {
        composeTestRule.setContent {
            DetailScreen(styleId = "brutalist", onBack = {})
        }

        composeTestRule.onNodeWithContentDescription("Foto de Barbican Estate").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Foto de Habitat 67").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun detailScreen_contemporary_displaysReferenceImages() {
        composeTestRule.setContent {
            DetailScreen(styleId = "contemporary", onBack = {})
        }

        composeTestRule.onNodeWithContentDescription("Foto de Heydar Aliyev Center").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Foto de The Shard").performScrollTo().assertIsDisplayed()
    }
}
