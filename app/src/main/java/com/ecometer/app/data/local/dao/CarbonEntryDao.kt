package com.ecometer.app.data.local.dao

import androidx.room.*
import com.ecometer.app.data.local.entity.CarbonEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface CarbonEntryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: CarbonEntry): Long

    @Update
    suspend fun update(entry: CarbonEntry)

    @Delete
    suspend fun delete(entry: CarbonEntry)

    @Query("SELECT * FROM carbon_entries ORDER BY timestamp DESC")
    fun getAllEntries(): Flow<List<CarbonEntry>>

    @Query("SELECT * FROM carbon_entries ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestEntry(): CarbonEntry?

    @Query("SELECT * FROM carbon_entries ORDER BY timestamp DESC LIMIT :limit")
    fun getRecentEntries(limit: Int): Flow<List<CarbonEntry>>

    @Query("SELECT * FROM carbon_entries WHERE timestamp BETWEEN :startTime AND :endTime ORDER BY timestamp DESC")
    fun getEntriesByDateRange(startTime: Long, endTime: Long): Flow<List<CarbonEntry>>

    @Query("SELECT * FROM carbon_entries WHERE id = :id")
    suspend fun getEntryById(id: Long): CarbonEntry?

    @Query("SELECT COUNT(*) FROM carbon_entries")
    suspend fun getEntryCount(): Int

    @Query("SELECT AVG(totalScore) FROM carbon_entries")
    suspend fun getAverageScore(): Double?

    @Query("SELECT MIN(totalScore) FROM carbon_entries")
    suspend fun getBestScore(): Double?

    @Query("DELETE FROM carbon_entries")
    suspend fun deleteAll()
}
