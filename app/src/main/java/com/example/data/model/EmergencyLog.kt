package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "emergency_logs")
data class EmergencyLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val passportNumber: String,
    val type: String, // "SOS", "HELP_REQUEST", "LOCATION_UPDATE"
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val locationName: String,
    val timestamp: Long = System.currentTimeMillis()
)
