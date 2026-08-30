package com.example.archflow.ui.signup

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.archflow.auth.AuthState
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue

class SignupScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun signupScreen_emailNext_focusesPassword() {
        composeTestRule.setContent {
            SignupScreen(
                authState = AuthState.Unauthenticated,
                onSignup = { _, _ -> },
                onNavigateToLogin = {}
            )
        }

        composeTestRule.onNodeWithTag("signup_email").performClick()
        composeTestRule.onNodeWithTag("signup_email").performImeAction()
        composeTestRule.onNodeWithTag("signup_password").assertIsFocused()
    }

    @Test
    fun signupScreen_passwordNext_focusesConfirmation() {
        composeTestRule.setContent {
            SignupScreen(
                authState = AuthState.Unauthenticated,
                onSignup = { _, _ -> },
                onNavigateToLogin = {}
            )
        }

        composeTestRule.onNodeWithTag("signup_password").performClick()
        composeTestRule.onNodeWithTag("signup_password").performImeAction()
        composeTestRule.onNodeWithTag("signup_confirm_password").assertIsFocused()
    }

    @Test
    fun signupScreen_mismatchedPasswords_doesNotSignup() {
        var signupCalled = false
        composeTestRule.setContent {
            SignupScreen(
                authState = AuthState.Unauthenticated,
                onSignup = { _, _ -> signupCalled = true },
                onNavigateToLogin = {}
            )
        }

        composeTestRule.onNodeWithTag("signup_email").performTextInput("teste@archflow.com")
        composeTestRule.onNodeWithTag("signup_password").performTextInput("123456")
        composeTestRule.onNodeWithTag("signup_confirm_password").performTextInput("654321")
        
        composeTestRule.onNodeWithTag("signup_confirm_password").performImeAction()

        assertTrue("onSignup should not be called when passwords mismatch", !signupCalled)
        composeTestRule.onNodeWithText("As senhas não coincidem.").assertIsDisplayed()
    }

    @Test
    fun signupScreen_matchingPasswords_triggersSignup() {
        var capturedEmail = ""
        var capturedPassword = ""
        composeTestRule.setContent {
            SignupScreen(
                authState = AuthState.Unauthenticated,
                onSignup = { e, p -> 
                    capturedEmail = e
                    capturedPassword = p
                },
                onNavigateToLogin = {}
            )
        }

        composeTestRule.onNodeWithTag("signup_email").performTextInput(" teste@archflow.com ")
        composeTestRule.onNodeWithTag("signup_password").performTextInput("123456")
        composeTestRule.onNodeWithTag("signup_confirm_password").performTextInput("123456")
        
        composeTestRule.onNodeWithTag("signup_confirm_password").performImeAction()

        assertEquals("teste@archflow.com", capturedEmail)
        assertEquals("123456", capturedPassword)
    }
}
