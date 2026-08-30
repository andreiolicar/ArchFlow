package com.example.archflow.ui.login

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.archflow.auth.AuthState
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertEquals

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_emailNext_focusesPassword() {
        composeTestRule.setContent {
            LoginScreen(
                authState = AuthState.Unauthenticated,
                onLogin = { _, _ -> },
                onNavigateToSignup = {}
            )
        }

        // Focar e-mail
        composeTestRule.onNodeWithTag("login_email").performClick()
        
        // Executar IME Next
        composeTestRule.onNodeWithTag("login_email").performImeAction()

        // Verificar foco no campo senha
        composeTestRule.onNodeWithTag("login_password").assertIsFocused()
    }

    @Test
    fun loginScreen_passwordDone_triggersLoginWithTrimmedEmail() {
        var loggedEmail = ""
        var loggedPassword = ""
        
        composeTestRule.setContent {
            LoginScreen(
                authState = AuthState.Unauthenticated,
                onLogin = { email, password ->
                    loggedEmail = email
                    loggedPassword = password
                },
                onNavigateToSignup = {}
            )
        }

        // Preencher campos
        composeTestRule.onNodeWithTag("login_email").performTextInput(" teste@archflow.com ")
        composeTestRule.onNodeWithTag("login_password").performTextInput("123456")

        // Executar IME Done no campo senha
        composeTestRule.onNodeWithTag("login_password").performImeAction()

        // Verificar se onLogin foi chamado com e-mail limpo
        assertEquals("teste@archflow.com", loggedEmail)
        assertEquals("123456", loggedPassword)
    }
}
