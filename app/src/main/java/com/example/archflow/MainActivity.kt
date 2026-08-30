package com.example.archflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.archflow.auth.AuthViewModel
import com.example.archflow.navigation.AppNavigation
import com.example.archflow.ui.theme.ArchFlowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArchFlowTheme {
                val authViewModel: AuthViewModel = viewModel()
                AppNavigation(authViewModel)
            }
        }
    }
}
