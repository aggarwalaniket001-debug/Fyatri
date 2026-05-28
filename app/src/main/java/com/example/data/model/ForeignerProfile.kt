package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "foreigner_profiles")
data class ForeignerProfile(
    @PrimaryKey val passportNumber: String,
    val name: String,
    val nationality: String,
    val email: String,
    val phone: String,
    val arrivalDate: String,
    val profileType: String, // "STUDENT", "TOURIST", "VISITOR"
    
    // Student-specific fields
    val academicInstitution: String = "",
    val studentCourse: String = "",
    val localGuardian: String = "",
    
    // Tourist-specific fields
    val hotelHostelName: String = "",
    val touristDuration: String = "",
    val plannedLocations: String = "",
    
    // Visitor-specific fields
    val visitPurpose: String = "",
    val hostOrgName: String = "",
    val hostContactPhone: String = "",
    
    // Common safety & location tracking
    val currentLatitude: Double = 28.6139, // Defaults to New Delhi
    val currentLongitude: Double = 77.2090,
    val locationName: String = "Indira Gandhi Int'l Airport, New Delhi",
    val lastLocationUpdate: Long = System.currentTimeMillis(),
    
    // System clearance & QR Check-in Code
    val clearanceStatus: String = "APPROVED", // Mocks standard approval
    val qrCodeId: String = ""
)
