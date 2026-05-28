package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.RegistrationFormScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.FyatriUiState
import com.example.ui.viewmodel.FyatriViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        val viewModel: FyatriViewModel = viewModel()
        val uiState by viewModel.uiState.collectAsState()
        val profile by viewModel.currentProfile.collectAsState()
        val logs by viewModel.emergencyLogs.collectAsState()

        when (val state = uiState) {
          is FyatriUiState.Welcome -> {
            WelcomeScreen(
              onLoginSubmit = { passport ->
                viewModel.loginWithPassport(passport)
              }
            )
          }
          is FyatriUiState.RegistrationNeeded -> {
            RegistrationFormScreen(
              passportNumber = state.passportNumber,
              onRegisterSubmit = { newProfile ->
                viewModel.registerProfile(newProfile)
              },
              onBack = {
                viewModel.navigateTo(FyatriUiState.Welcome)
              }
            )
          }
          is FyatriUiState.Dashboard -> {
            DashboardScreen(
              profile = profile,
              emergencyLogs = logs,
              onUpdateLocation = { lat, lng, name ->
                viewModel.updateCurrentLocation(lat, lng, name)
              },
              onTriggerSOS = { desc, lat, lng, name ->
                viewModel.triggerSOS(desc, lat, lng, name)
              },
              onLogout = {
                viewModel.logout()
              }
            )
          }
        }
      }
    }
  }
}

