package com.example.archflow.ui.signup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.archflow.auth.AuthState

private val ArchBackground = Color(0xFFF4F0E8)
private val ArchGraphite = Color(0xFF252422)
private val ArchTerracotta = Color(0xFFB65F45)
private val ArchSecondary = Color(0xFF746F68)
private val ArchBorder = Color(0xFFD7D0C6)

@Composable
fun SignupScreen(
    authState: AuthState,
    onSignup: (String, String) -> Unit,
    onNavigateToLogin: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var localError by rememberSaveable { mutableStateOf<String?>(null) }

    val focusManager = LocalFocusManager.current
    val passwordFocusRequester = remember { FocusRequester() }
    val confirmPasswordFocusRequester = remember { FocusRequester() }
    
    val isLoading = authState is AuthState.Loading

    val handleSubmit = {
        if (password != confirmPassword) {
            localError = "As senhas não coincidem."
        } else {
            localError = null
            focusManager.clearFocus()
            onSignup(email.trim(), password)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ArchBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp)
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // Brand Header
            Box(
                modifier = Modifier
                    .width(40.dp)
                    .height(2.dp)
                    .background(ArchTerracotta)
            )
            
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "ARCHFLOW",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = ArchGraphite,
                letterSpacing = 4.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Crie sua conta.",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = ArchGraphite
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Comece sua jornada pela evolução da arquitetura.",
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = ArchSecondary
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Form
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("E-mail") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("signup_email"),
                singleLine = true,
                enabled = !isLoading,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { passwordFocusRequester.requestFocus() }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ArchTerracotta,
                    unfocusedBorderColor = ArchBorder,
                    focusedLabelColor = ArchTerracotta,
                    cursorColor = ArchTerracotta
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { 
                    password = it
                    if (localError != null) localError = null
                },
                label = { Text("Senha") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("signup_password")
                    .focusRequester(passwordFocusRequester),
                singleLine = true,
                enabled = !isLoading,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { confirmPasswordFocusRequester.requestFocus() }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ArchTerracotta,
                    unfocusedBorderColor = ArchBorder,
                    focusedLabelColor = ArchTerracotta,
                    cursorColor = ArchTerracotta
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { 
                    confirmPassword = it
                    if (localError != null) localError = null
                },
                label = { Text("Confirmar senha") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("signup_confirm_password")
                    .focusRequester(confirmPasswordFocusRequester),
                singleLine = true,
                enabled = !isLoading,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { if (!isLoading) handleSubmit() }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ArchTerracotta,
                    unfocusedBorderColor = ArchBorder,
                    focusedLabelColor = ArchTerracotta,
                    cursorColor = ArchTerracotta
                )
            )

            // Error Message
            val errorToShow = localError ?: (if (authState is AuthState.Error) authState.message else null)
            if (errorToShow != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = errorToShow,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Signup Button
            Button(
                onClick = { if (!isLoading) handleSubmit() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                enabled = !isLoading,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ArchTerracotta,
                    contentColor = Color.White,
                    disabledContainerColor = ArchTerracotta.copy(alpha = 0.6f)
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        text = "Criar conta",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Login Link
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Já tem uma conta?",
                    fontSize = 14.sp,
                    color = ArchSecondary
                )
                TextButton(onClick = onNavigateToLogin) {
                    Text(
                        text = "Entre",
                        color = ArchTerracotta,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
