package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.AppDatabase
import com.example.data.model.EmergencyLog
import com.example.data.model.ForeignerProfile
import com.example.data.repository.FyatriRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class FyatriViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: FyatriRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = FyatriRepository(database.profileDao())
    }

    private val _currentPassportNumber = MutableStateFlow<String?>(null)
    val currentPassportNumber: StateFlow<String?> = _currentPassportNumber.asStateFlow()

    val currentProfile: StateFlow<ForeignerProfile?> = _currentPassportNumber
        .flatMapLatest { passport ->
            if (passport == null) flowOf(null)
            else repository.getProfileFlow(passport)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val emergencyLogs: StateFlow<List<EmergencyLog>> = _currentPassportNumber
        .flatMapLatest { passport ->
            if (passport == null) flowOf(emptyList())
            else repository.getEmergencyLogsFlow(passport)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // UI state to drive current display
    private val _uiState = MutableStateFlow<FyatriUiState>(FyatriUiState.Welcome)
    val uiState: StateFlow<FyatriUiState> = _uiState.asStateFlow()

    fun navigateTo(state: FyatriUiState) {
        _uiState.value = state
    }

    fun loginWithPassport(passport: String) {
        viewModelScope.launch {
            val formattedPassport = passport.trim().uppercase()
            val existing = repository.getProfile(formattedPassport)
            _currentPassportNumber.value = formattedPassport
            if (existing != null) {
                _uiState.value = FyatriUiState.Dashboard
            } else {
                _uiState.value = FyatriUiState.RegistrationNeeded(formattedPassport)
            }
        }
    }

    fun logout() {
        _currentPassportNumber.value = null
        _uiState.value = FyatriUiState.Welcome
    }

    fun registerProfile(profile: ForeignerProfile) {
        viewModelScope.launch {
            repository.registerProfile(profile)
            _currentPassportNumber.value = profile.passportNumber
            _uiState.value = FyatriUiState.Dashboard
        }
    }

    fun updateCurrentLocation(lat: Double, lng: Double, locationName: String) {
        val passport = _currentPassportNumber.value ?: return
        viewModelScope.launch {
            repository.updateLocation(passport, lat, lng, locationName)
            // Save as location check-in record
            repository.logEmergency(
                EmergencyLog(
                    passportNumber = passport,
                    type = "LOCATION_UPDATE",
                    description = "Updated location: $locationName",
                    latitude = lat,
                    longitude = lng,
                    locationName = locationName
                )
            )
        }
    }

    fun triggerSOS(description: String, lat: Double, lng: Double, locationName: String) {
        val passport = _currentPassportNumber.value ?: "ANONYMOUS"
        viewModelScope.launch {
            val log = EmergencyLog(
                passportNumber = passport,
                type = "SOS",
                description = "SOS ALARM: $description",
                latitude = lat,
                longitude = lng,
                locationName = locationName
            )
            repository.logEmergency(log)
        }
    }

    fun requestAssistance(description: String, lat: Double, lng: Double, locationName: String) {
        val passport = _currentPassportNumber.value ?: "ANONYMOUS"
        viewModelScope.launch {
            val log = EmergencyLog(
                passportNumber = passport,
                type = "HELP_REQUEST",
                description = "Assistance Request: $description",
                latitude = lat,
                longitude = lng,
                locationName = locationName
            )
            repository.logEmergency(log)
        }
    }
}

sealed interface FyatriUiState {
    object Welcome : FyatriUiState
    data class RegistrationNeeded(val passportNumber: String) : FyatriUiState
    object Dashboard : FyatriUiState
}
