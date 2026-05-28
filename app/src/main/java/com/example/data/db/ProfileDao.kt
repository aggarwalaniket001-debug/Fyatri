package com.example.data.db

import androidx.room.*
import com.example.data.model.EmergencyLog
import com.example.data.model.ForeignerProfile
import kotlinx.coroutines.flow.Flow

@Dao
interface ProfileDao {
    @Query("SELECT * FROM foreigner_profiles WHERE passportNumber = :passportNumber")
    fun getProfileFlow(passportNumber: String): Flow<ForeignerProfile?>

    @Query("SELECT * FROM foreigner_profiles WHERE passportNumber = :passportNumber")
    suspend fun getProfile(passportNumber: String): ForeignerProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: ForeignerProfile)

    @Query("UPDATE foreigner_profiles SET currentLatitude = :lat, currentLongitude = :lng, locationName = :locationName, lastLocationUpdate = :updateTime WHERE passportNumber = :passportNumber")
    suspend fun updateLocation(passportNumber: String, lat: Double, lng: Double, locationName: String, updateTime: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmergencyLog(log: EmergencyLog)

    @Query("SELECT * FROM emergency_logs WHERE passportNumber = :passportNumber ORDER BY timestamp DESC")
    fun getEmergencyLogsFlow(passportNumber: String): Flow<List<EmergencyLog>>
}
