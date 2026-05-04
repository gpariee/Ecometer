package com.ecometer.app.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.ecometer.app.data.local.dao.BadgeDao;
import com.ecometer.app.data.local.dao.BadgeDao_Impl;
import com.ecometer.app.data.local.dao.CarbonEntryDao;
import com.ecometer.app.data.local.dao.CarbonEntryDao_Impl;
import com.ecometer.app.data.local.dao.CarbonTargetDao;
import com.ecometer.app.data.local.dao.CarbonTargetDao_Impl;
import com.ecometer.app.data.local.dao.UserProfileDao;
import com.ecometer.app.data.local.dao.UserProfileDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class EcometerDatabase_Impl extends EcometerDatabase {
  private volatile CarbonEntryDao _carbonEntryDao;

  private volatile UserProfileDao _userProfileDao;

  private volatile BadgeDao _badgeDao;

  private volatile CarbonTargetDao _carbonTargetDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `carbon_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `electricityBillRupees` REAL NOT NULL, `electricityUnitsKwh` REAL NOT NULL, `waterBillRupees` REAL NOT NULL, `waterUsageLitresPerDay` REAL NOT NULL, `petrolLitres` REAL NOT NULL, `dieselLitres` REAL NOT NULL, `cngKg` REAL NOT NULL, `evChargingKwh` REAL NOT NULL, `foodType` TEXT NOT NULL, `foodWasteKg` REAL NOT NULL, `shoppingSpendRupees` REAL NOT NULL, `onlineOrdersCount` INTEGER NOT NULL, `householdMembers` INTEGER NOT NULL, `city` TEXT NOT NULL, `state` TEXT NOT NULL, `electricityScore` REAL NOT NULL, `waterScore` REAL NOT NULL, `fuelScore` REAL NOT NULL, `foodScore` REAL NOT NULL, `shoppingScore` REAL NOT NULL, `totalScore` REAL NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `user_profile` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `email` TEXT NOT NULL, `mobile` TEXT NOT NULL, `city` TEXT NOT NULL, `state` TEXT NOT NULL, `carbonCredits` INTEGER NOT NULL, `currentLevel` INTEGER NOT NULL, `streakDays` INTEGER NOT NULL, `lastEntryDate` INTEGER NOT NULL, `totalEntries` INTEGER NOT NULL, `displayName` TEXT NOT NULL, `joinedTimestamp` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `badges` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `description` TEXT NOT NULL, `iconName` TEXT NOT NULL, `isUnlocked` INTEGER NOT NULL, `unlockedDate` INTEGER, `category` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `carbon_targets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `targetScore` REAL NOT NULL, `currentScore` REAL NOT NULL, `weeklyGoal` REAL NOT NULL, `monthlyGoal` REAL NOT NULL, `electricityTarget` REAL NOT NULL, `waterTarget` REAL NOT NULL, `fuelTarget` REAL NOT NULL, `foodTarget` REAL NOT NULL, `shoppingTarget` REAL NOT NULL, `startDate` INTEGER NOT NULL, `endDate` INTEGER NOT NULL, `isActive` INTEGER NOT NULL, `progressPercent` REAL NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'af1ddd268f6450060348c2264b22e83f')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `carbon_entries`");
        db.execSQL("DROP TABLE IF EXISTS `user_profile`");
        db.execSQL("DROP TABLE IF EXISTS `badges`");
        db.execSQL("DROP TABLE IF EXISTS `carbon_targets`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsCarbonEntries = new HashMap<String, TableInfo.Column>(23);
        _columnsCarbonEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("electricityBillRupees", new TableInfo.Column("electricityBillRupees", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("electricityUnitsKwh", new TableInfo.Column("electricityUnitsKwh", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("waterBillRupees", new TableInfo.Column("waterBillRupees", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("waterUsageLitresPerDay", new TableInfo.Column("waterUsageLitresPerDay", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("petrolLitres", new TableInfo.Column("petrolLitres", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("dieselLitres", new TableInfo.Column("dieselLitres", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("cngKg", new TableInfo.Column("cngKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("evChargingKwh", new TableInfo.Column("evChargingKwh", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("foodType", new TableInfo.Column("foodType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("foodWasteKg", new TableInfo.Column("foodWasteKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("shoppingSpendRupees", new TableInfo.Column("shoppingSpendRupees", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("onlineOrdersCount", new TableInfo.Column("onlineOrdersCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("householdMembers", new TableInfo.Column("householdMembers", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("city", new TableInfo.Column("city", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("state", new TableInfo.Column("state", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("electricityScore", new TableInfo.Column("electricityScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("waterScore", new TableInfo.Column("waterScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("fuelScore", new TableInfo.Column("fuelScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("foodScore", new TableInfo.Column("foodScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("shoppingScore", new TableInfo.Column("shoppingScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonEntries.put("totalScore", new TableInfo.Column("totalScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCarbonEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCarbonEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCarbonEntries = new TableInfo("carbon_entries", _columnsCarbonEntries, _foreignKeysCarbonEntries, _indicesCarbonEntries);
        final TableInfo _existingCarbonEntries = TableInfo.read(db, "carbon_entries");
        if (!_infoCarbonEntries.equals(_existingCarbonEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "carbon_entries(com.ecometer.app.data.local.entity.CarbonEntry).\n"
                  + " Expected:\n" + _infoCarbonEntries + "\n"
                  + " Found:\n" + _existingCarbonEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsUserProfile = new HashMap<String, TableInfo.Column>(13);
        _columnsUserProfile.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("email", new TableInfo.Column("email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("mobile", new TableInfo.Column("mobile", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("city", new TableInfo.Column("city", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("state", new TableInfo.Column("state", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("carbonCredits", new TableInfo.Column("carbonCredits", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("currentLevel", new TableInfo.Column("currentLevel", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("streakDays", new TableInfo.Column("streakDays", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("lastEntryDate", new TableInfo.Column("lastEntryDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("totalEntries", new TableInfo.Column("totalEntries", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("displayName", new TableInfo.Column("displayName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("joinedTimestamp", new TableInfo.Column("joinedTimestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserProfile = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserProfile = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserProfile = new TableInfo("user_profile", _columnsUserProfile, _foreignKeysUserProfile, _indicesUserProfile);
        final TableInfo _existingUserProfile = TableInfo.read(db, "user_profile");
        if (!_infoUserProfile.equals(_existingUserProfile)) {
          return new RoomOpenHelper.ValidationResult(false, "user_profile(com.ecometer.app.data.local.entity.UserProfile).\n"
                  + " Expected:\n" + _infoUserProfile + "\n"
                  + " Found:\n" + _existingUserProfile);
        }
        final HashMap<String, TableInfo.Column> _columnsBadges = new HashMap<String, TableInfo.Column>(7);
        _columnsBadges.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBadges.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBadges.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBadges.put("iconName", new TableInfo.Column("iconName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBadges.put("isUnlocked", new TableInfo.Column("isUnlocked", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBadges.put("unlockedDate", new TableInfo.Column("unlockedDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBadges.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBadges = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBadges = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBadges = new TableInfo("badges", _columnsBadges, _foreignKeysBadges, _indicesBadges);
        final TableInfo _existingBadges = TableInfo.read(db, "badges");
        if (!_infoBadges.equals(_existingBadges)) {
          return new RoomOpenHelper.ValidationResult(false, "badges(com.ecometer.app.data.local.entity.Badge).\n"
                  + " Expected:\n" + _infoBadges + "\n"
                  + " Found:\n" + _existingBadges);
        }
        final HashMap<String, TableInfo.Column> _columnsCarbonTargets = new HashMap<String, TableInfo.Column>(14);
        _columnsCarbonTargets.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("targetScore", new TableInfo.Column("targetScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("currentScore", new TableInfo.Column("currentScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("weeklyGoal", new TableInfo.Column("weeklyGoal", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("monthlyGoal", new TableInfo.Column("monthlyGoal", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("electricityTarget", new TableInfo.Column("electricityTarget", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("waterTarget", new TableInfo.Column("waterTarget", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("fuelTarget", new TableInfo.Column("fuelTarget", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("foodTarget", new TableInfo.Column("foodTarget", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("shoppingTarget", new TableInfo.Column("shoppingTarget", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("startDate", new TableInfo.Column("startDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("endDate", new TableInfo.Column("endDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarbonTargets.put("progressPercent", new TableInfo.Column("progressPercent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCarbonTargets = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCarbonTargets = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCarbonTargets = new TableInfo("carbon_targets", _columnsCarbonTargets, _foreignKeysCarbonTargets, _indicesCarbonTargets);
        final TableInfo _existingCarbonTargets = TableInfo.read(db, "carbon_targets");
        if (!_infoCarbonTargets.equals(_existingCarbonTargets)) {
          return new RoomOpenHelper.ValidationResult(false, "carbon_targets(com.ecometer.app.data.local.entity.CarbonTarget).\n"
                  + " Expected:\n" + _infoCarbonTargets + "\n"
                  + " Found:\n" + _existingCarbonTargets);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "af1ddd268f6450060348c2264b22e83f", "5ab261c334df3691b40b9b5f62f8081e");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "carbon_entries","user_profile","badges","carbon_targets");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `carbon_entries`");
      _db.execSQL("DELETE FROM `user_profile`");
      _db.execSQL("DELETE FROM `badges`");
      _db.execSQL("DELETE FROM `carbon_targets`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(CarbonEntryDao.class, CarbonEntryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(UserProfileDao.class, UserProfileDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BadgeDao.class, BadgeDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CarbonTargetDao.class, CarbonTargetDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public CarbonEntryDao carbonEntryDao() {
    if (_carbonEntryDao != null) {
      return _carbonEntryDao;
    } else {
      synchronized(this) {
        if(_carbonEntryDao == null) {
          _carbonEntryDao = new CarbonEntryDao_Impl(this);
        }
        return _carbonEntryDao;
      }
    }
  }

  @Override
  public UserProfileDao userProfileDao() {
    if (_userProfileDao != null) {
      return _userProfileDao;
    } else {
      synchronized(this) {
        if(_userProfileDao == null) {
          _userProfileDao = new UserProfileDao_Impl(this);
        }
        return _userProfileDao;
      }
    }
  }

  @Override
  public BadgeDao badgeDao() {
    if (_badgeDao != null) {
      return _badgeDao;
    } else {
      synchronized(this) {
        if(_badgeDao == null) {
          _badgeDao = new BadgeDao_Impl(this);
        }
        return _badgeDao;
      }
    }
  }

  @Override
  public CarbonTargetDao carbonTargetDao() {
    if (_carbonTargetDao != null) {
      return _carbonTargetDao;
    } else {
      synchronized(this) {
        if(_carbonTargetDao == null) {
          _carbonTargetDao = new CarbonTargetDao_Impl(this);
        }
        return _carbonTargetDao;
      }
    }
  }
}
