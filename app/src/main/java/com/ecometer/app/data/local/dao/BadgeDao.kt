package com.ecometer.app.data.local.dao

import androidx.room.*
import com.ecometer.app.data.local.entity.Badge
import kotlinx.coroutines.flow.Flow

@Dao
interface BadgeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(badge: Badge)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(badges: List<Badge>)

    @Update
    suspend fun update(badge: Badge)

    @Query("SELECT * FROM badges ORDER BY isUnlocked DESC, unlockedDate DESC")
    fun getAllBadges(): Flow<List<Badge>>

    @Query("SELECT * FROM badges WHERE isUnlocked = 1")
    fun getUnlockedBadges(): Flow<List<Badge>>

    @Query("SELECT * FROM badges WHERE id = :id")
    suspend fun getBadgeById(id: String): Badge?

    @Query("UPDATE badges SET isUnlocked = 1, unlockedDate = :date WHERE id = :id")
    suspend fun unlockBadge(id: String, date: Long = System.currentTimeMillis())

    @Query("SELECT COUNT(*) FROM badges WHERE isUnlocked = 1")
    suspend fun getUnlockedCount(): Int
}
