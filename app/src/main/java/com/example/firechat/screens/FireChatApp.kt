package com.example.firechat.screens

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.firechat.viewmodel.AuthViewModel

@Composable
fun FlashChatApp() {
    val authViewModel: AuthViewModel = viewModel()

    val user by authViewModel.user.collectAsState()
    val error by authViewModel.error.collectAsState()

    val context = LocalContext.current


    LaunchedEffect(error) {
        error?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
        }
    }


    if (user != null) {
        ChatScreen(
            currentUser = user!!,
            onLogout = { authViewModel.logOut() }
        )
    } else {
        LoginScreen(
            onLoginClick = { email, pass -> authViewModel.logIn(email, pass) },
            onSignUpClick = { email, pass -> authViewModel.signIn(email, pass) }
        )
    }
}