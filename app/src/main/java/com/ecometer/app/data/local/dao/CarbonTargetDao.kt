package com.ecometer.app.data.local.dao

import androidx.room.*
import com.ecometer.app.data.local.entity.CarbonTarget
import kotlinx.coroutines.flow.Flow

@Dao
interface CarbonTargetDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(target: CarbonTarget): Long

    @Update
    suspend fun update(target: CarbonTarget)

    @Query("SELECT * FROM carbon_targets WHERE isActive = 1 ORDER BY startDate DESC LIMIT 1")
    fun getActiveTarget(): Flow<CarbonTarget?>

    @Query("SELECT * FROM carbon_targets WHERE isActive = 1 ORDER BY startDate DESC LIMIT 1")
    suspend fun getActiveTargetSync(): CarbonTarget?

    @Query("SELECT * FROM carbon_targets ORDER BY startDate DESC")
    fun getAllTargets(): Flow<List<CarbonTarget>>

    @Query("UPDATE carbon_targets SET isActive = 0")
    suspend fun deactivateAllTargets()

    @Query("UPDATE carbon_targets SET progressPercent = :progress WHERE id = :id")
    suspend fun updateProgress(id: Long, progress: Float)
}
