package com.ecometer.app.data.local.dao

import androidx.room.*
import com.ecometer.app.data.local.entity.UserProfile
import kotlinx.coroutines.flow.Flow

@Dao
interface UserProfileDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(profile: UserProfile)

    @Update
    suspend fun update(profile: UserProfile)

    @Query("SELECT * FROM user_profile WHERE id = 'current_user'")
    fun getProfile(): Flow<UserProfile?>

    @Query("SELECT * FROM user_profile WHERE id = 'current_user'")
    suspend fun getProfileSync(): UserProfile?

    @Query("UPDATE user_profile SET carbonCredits = carbonCredits + :points WHERE id = 'current_user'")
    suspend fun addCarbonCredits(points: Int)

    @Query("UPDATE user_profile SET streakDays = :streak WHERE id = 'current_user'")
    suspend fun updateStreak(streak: Int)

    @Query("UPDATE user_profile SET currentLevel = :level WHERE id = 'current_user'")
    suspend fun updateLevel(level: Int)

    @Query("UPDATE user_profile SET totalEntries = totalEntries + 1, lastEntryDate = :date WHERE id = 'current_user'")
    suspend fun incrementEntries(date: Long = System.currentTimeMillis())

    @Query("DELETE FROM user_profile")
    suspend fun deleteAll()
}
