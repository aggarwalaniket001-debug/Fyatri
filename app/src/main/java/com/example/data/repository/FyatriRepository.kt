package com.example.data.repository

import com.example.data.db.ProfileDao
import com.example.data.model.EmergencyLog
import com.example.data.model.ForeignerProfile
import kotlinx.coroutines.flow.Flow

class FyatriRepository(private val profileDao: ProfileDao) {
    fun getProfileFlow(passportNumber: String): Flow<ForeignerProfile?> {
        return profileDao.getProfileFlow(passportNumber)
    }

    suspend fun getProfile(passportNumber: String): ForeignerProfile? {
        return profileDao.getProfile(passportNumber)
    }

    suspend fun registerProfile(profile: ForeignerProfile) {
        profileDao.insertProfile(profile)
    }

    suspend fun updateLocation(passportNumber: String, lat: Double, lng: Double, locationName: String) {
        profileDao.updateLocation(passportNumber, lat, lng, locationName, System.currentTimeMillis())
    }

    suspend fun logEmergency(log: EmergencyLog) {
        profileDao.insertEmergencyLog(log)
    }

    fun getEmergencyLogsFlow(passportNumber: String): Flow<List<EmergencyLog>> {
        return profileDao.getEmergencyLogsFlow(passportNumber)
    }
}
