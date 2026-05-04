package com.ecometer.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ecometer.app.data.local.dao.BadgeDao
import com.ecometer.app.data.local.dao.CarbonEntryDao
import com.ecometer.app.data.local.dao.CarbonTargetDao
import com.ecometer.app.data.local.dao.UserProfileDao
import com.ecometer.app.data.local.entity.Badge
import com.ecometer.app.data.local.entity.CarbonEntry
import com.ecometer.app.data.local.entity.CarbonTarget
import com.ecometer.app.data.local.entity.UserProfile

@Database(
    entities = [
        CarbonEntry::class,
        UserProfile::class,
        Badge::class,
        CarbonTarget::class
    ],
    version = 1,
    exportSchema = false
)
abstract class EcometerDatabase : RoomDatabase() {
    abstract fun carbonEntryDao(): CarbonEntryDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun badgeDao(): BadgeDao
    abstract fun carbonTargetDao(): CarbonTargetDao

    companion object {
        @Volatile
        private var INSTANCE: EcometerDatabase? = null

        fun getDatabase(context: Context): EcometerDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    EcometerDatabase::class.java,
                    "ecometer_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
