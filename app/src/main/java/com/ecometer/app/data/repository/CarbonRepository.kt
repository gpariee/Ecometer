package com.ecometer.app.data.repository

import com.ecometer.app.data.local.dao.BadgeDao
import com.ecometer.app.data.local.dao.CarbonEntryDao
import com.ecometer.app.data.local.dao.CarbonTargetDao
import com.ecometer.app.data.local.dao.UserProfileDao
import com.ecometer.app.data.local.entity.Badge
import com.ecometer.app.data.local.entity.CarbonEntry
import com.ecometer.app.data.local.entity.CarbonTarget
import com.ecometer.app.data.local.entity.UserProfile
import kotlinx.coroutines.flow.Flow

class CarbonRepository(
    private val carbonEntryDao: CarbonEntryDao,
    private val userProfileDao: UserProfileDao,
    private val badgeDao: BadgeDao,
    private val carbonTargetDao: CarbonTargetDao
) {
    // Carbon Entries
    fun getAllEntries(): Flow<List<CarbonEntry>> = carbonEntryDao.getAllEntries()
    fun getRecentEntries(limit: Int = 5): Flow<List<CarbonEntry>> = carbonEntryDao.getRecentEntries(limit)
    fun getEntriesByDateRange(start: Long, end: Long): Flow<List<CarbonEntry>> =
        carbonEntryDao.getEntriesByDateRange(start, end)
    suspend fun getLatestEntry(): CarbonEntry? = carbonEntryDao.getLatestEntry()
    suspend fun getEntryById(id: Long): CarbonEntry? = carbonEntryDao.getEntryById(id)
    suspend fun insertEntry(entry: CarbonEntry): Long = carbonEntryDao.insert(entry)
    suspend fun deleteEntry(entry: CarbonEntry) = carbonEntryDao.delete(entry)
    suspend fun getEntryCount(): Int = carbonEntryDao.getEntryCount()
    suspend fun getAverageScore(): Double? = carbonEntryDao.getAverageScore()
    suspend fun getBestScore(): Double? = carbonEntryDao.getBestScore()

    // User Profile
    fun getProfile(): Flow<UserProfile?> = userProfileDao.getProfile()
    suspend fun getProfileSync(): UserProfile? = userProfileDao.getProfileSync()
    suspend fun saveProfile(profile: UserProfile) = userProfileDao.insert(profile)
    suspend fun updateProfile(profile: UserProfile) = userProfileDao.update(profile)
    suspend fun addCarbonCredits(points: Int) = userProfileDao.addCarbonCredits(points)
    suspend fun updateStreak(streak: Int) = userProfileDao.updateStreak(streak)
    suspend fun updateLevel(level: Int) = userProfileDao.updateLevel(level)
    suspend fun incrementEntries() = userProfileDao.incrementEntries()

    // Badges
    fun getAllBadges(): Flow<List<Badge>> = badgeDao.getAllBadges()
    fun getUnlockedBadges(): Flow<List<Badge>> = badgeDao.getUnlockedBadges()
    suspend fun insertBadges(badges: List<Badge>) = badgeDao.insertAll(badges)
    suspend fun unlockBadge(id: String) = badgeDao.unlockBadge(id)
    suspend fun getUnlockedBadgeCount(): Int = badgeDao.getUnlockedCount()

    // Carbon Targets
    fun getActiveTarget(): Flow<CarbonTarget?> = carbonTargetDao.getActiveTarget()
    suspend fun getActiveTargetSync(): CarbonTarget? = carbonTargetDao.getActiveTargetSync()
    fun getAllTargets(): Flow<List<CarbonTarget>> = carbonTargetDao.getAllTargets()
    suspend fun insertTarget(target: CarbonTarget): Long {
        carbonTargetDao.deactivateAllTargets()
        return carbonTargetDao.insert(target)
    }
    suspend fun updateTargetProgress(id: Long, progress: Float) =
        carbonTargetDao.updateProgress(id, progress)
}
