package com.ecometer.app.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ecometer.app.data.local.entity.CarbonEntry;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CarbonEntryDao_Impl implements CarbonEntryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CarbonEntry> __insertionAdapterOfCarbonEntry;

  private final EntityDeletionOrUpdateAdapter<CarbonEntry> __deletionAdapterOfCarbonEntry;

  private final EntityDeletionOrUpdateAdapter<CarbonEntry> __updateAdapterOfCarbonEntry;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public CarbonEntryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCarbonEntry = new EntityInsertionAdapter<CarbonEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `carbon_entries` (`id`,`timestamp`,`electricityBillRupees`,`electricityUnitsKwh`,`waterBillRupees`,`waterUsageLitresPerDay`,`petrolLitres`,`dieselLitres`,`cngKg`,`evChargingKwh`,`foodType`,`foodWasteKg`,`shoppingSpendRupees`,`onlineOrdersCount`,`householdMembers`,`city`,`state`,`electricityScore`,`waterScore`,`fuelScore`,`foodScore`,`shoppingScore`,`totalScore`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CarbonEntry entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindDouble(3, entity.getElectricityBillRupees());
        statement.bindDouble(4, entity.getElectricityUnitsKwh());
        statement.bindDouble(5, entity.getWaterBillRupees());
        statement.bindDouble(6, entity.getWaterUsageLitresPerDay());
        statement.bindDouble(7, entity.getPetrolLitres());
        statement.bindDouble(8, entity.getDieselLitres());
        statement.bindDouble(9, entity.getCngKg());
        statement.bindDouble(10, entity.getEvChargingKwh());
        statement.bindString(11, entity.getFoodType());
        statement.bindDouble(12, entity.getFoodWasteKg());
        statement.bindDouble(13, entity.getShoppingSpendRupees());
        statement.bindLong(14, entity.getOnlineOrdersCount());
        statement.bindLong(15, entity.getHouseholdMembers());
        statement.bindString(16, entity.getCity());
        statement.bindString(17, entity.getState());
        statement.bindDouble(18, entity.getElectricityScore());
        statement.bindDouble(19, entity.getWaterScore());
        statement.bindDouble(20, entity.getFuelScore());
        statement.bindDouble(21, entity.getFoodScore());
        statement.bindDouble(22, entity.getShoppingScore());
        statement.bindDouble(23, entity.getTotalScore());
      }
    };
    this.__deletionAdapterOfCarbonEntry = new EntityDeletionOrUpdateAdapter<CarbonEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `carbon_entries` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CarbonEntry entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfCarbonEntry = new EntityDeletionOrUpdateAdapter<CarbonEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `carbon_entries` SET `id` = ?,`timestamp` = ?,`electricityBillRupees` = ?,`electricityUnitsKwh` = ?,`waterBillRupees` = ?,`waterUsageLitresPerDay` = ?,`petrolLitres` = ?,`dieselLitres` = ?,`cngKg` = ?,`evChargingKwh` = ?,`foodType` = ?,`foodWasteKg` = ?,`shoppingSpendRupees` = ?,`onlineOrdersCount` = ?,`householdMembers` = ?,`city` = ?,`state` = ?,`electricityScore` = ?,`waterScore` = ?,`fuelScore` = ?,`foodScore` = ?,`shoppingScore` = ?,`totalScore` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CarbonEntry entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindDouble(3, entity.getElectricityBillRupees());
        statement.bindDouble(4, entity.getElectricityUnitsKwh());
        statement.bindDouble(5, entity.getWaterBillRupees());
        statement.bindDouble(6, entity.getWaterUsageLitresPerDay());
        statement.bindDouble(7, entity.getPetrolLitres());
        statement.bindDouble(8, entity.getDieselLitres());
        statement.bindDouble(9, entity.getCngKg());
        statement.bindDouble(10, entity.getEvChargingKwh());
        statement.bindString(11, entity.getFoodType());
        statement.bindDouble(12, entity.getFoodWasteKg());
        statement.bindDouble(13, entity.getShoppingSpendRupees());
        statement.bindLong(14, entity.getOnlineOrdersCount());
        statement.bindLong(15, entity.getHouseholdMembers());
        statement.bindString(16, entity.getCity());
        statement.bindString(17, entity.getState());
        statement.bindDouble(18, entity.getElectricityScore());
        statement.bindDouble(19, entity.getWaterScore());
        statement.bindDouble(20, entity.getFuelScore());
        statement.bindDouble(21, entity.getFoodScore());
        statement.bindDouble(22, entity.getShoppingScore());
        statement.bindDouble(23, entity.getTotalScore());
        statement.bindLong(24, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM carbon_entries";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final CarbonEntry entry, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfCarbonEntry.insertAndReturnId(entry);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final CarbonEntry entry, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCarbonEntry.handle(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final CarbonEntry entry, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCarbonEntry.handle(entry);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAll.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CarbonEntry>> getAllEntries() {
    final String _sql = "SELECT * FROM carbon_entries ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"carbon_entries"}, new Callable<List<CarbonEntry>>() {
      @Override
      @NonNull
      public List<CarbonEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfElectricityBillRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityBillRupees");
          final int _cursorIndexOfElectricityUnitsKwh = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityUnitsKwh");
          final int _cursorIndexOfWaterBillRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "waterBillRupees");
          final int _cursorIndexOfWaterUsageLitresPerDay = CursorUtil.getColumnIndexOrThrow(_cursor, "waterUsageLitresPerDay");
          final int _cursorIndexOfPetrolLitres = CursorUtil.getColumnIndexOrThrow(_cursor, "petrolLitres");
          final int _cursorIndexOfDieselLitres = CursorUtil.getColumnIndexOrThrow(_cursor, "dieselLitres");
          final int _cursorIndexOfCngKg = CursorUtil.getColumnIndexOrThrow(_cursor, "cngKg");
          final int _cursorIndexOfEvChargingKwh = CursorUtil.getColumnIndexOrThrow(_cursor, "evChargingKwh");
          final int _cursorIndexOfFoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "foodType");
          final int _cursorIndexOfFoodWasteKg = CursorUtil.getColumnIndexOrThrow(_cursor, "foodWasteKg");
          final int _cursorIndexOfShoppingSpendRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingSpendRupees");
          final int _cursorIndexOfOnlineOrdersCount = CursorUtil.getColumnIndexOrThrow(_cursor, "onlineOrdersCount");
          final int _cursorIndexOfHouseholdMembers = CursorUtil.getColumnIndexOrThrow(_cursor, "householdMembers");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfElectricityScore = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityScore");
          final int _cursorIndexOfWaterScore = CursorUtil.getColumnIndexOrThrow(_cursor, "waterScore");
          final int _cursorIndexOfFuelScore = CursorUtil.getColumnIndexOrThrow(_cursor, "fuelScore");
          final int _cursorIndexOfFoodScore = CursorUtil.getColumnIndexOrThrow(_cursor, "foodScore");
          final int _cursorIndexOfShoppingScore = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingScore");
          final int _cursorIndexOfTotalScore = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScore");
          final List<CarbonEntry> _result = new ArrayList<CarbonEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CarbonEntry _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final double _tmpElectricityBillRupees;
            _tmpElectricityBillRupees = _cursor.getDouble(_cursorIndexOfElectricityBillRupees);
            final double _tmpElectricityUnitsKwh;
            _tmpElectricityUnitsKwh = _cursor.getDouble(_cursorIndexOfElectricityUnitsKwh);
            final double _tmpWaterBillRupees;
            _tmpWaterBillRupees = _cursor.getDouble(_cursorIndexOfWaterBillRupees);
            final double _tmpWaterUsageLitresPerDay;
            _tmpWaterUsageLitresPerDay = _cursor.getDouble(_cursorIndexOfWaterUsageLitresPerDay);
            final double _tmpPetrolLitres;
            _tmpPetrolLitres = _cursor.getDouble(_cursorIndexOfPetrolLitres);
            final double _tmpDieselLitres;
            _tmpDieselLitres = _cursor.getDouble(_cursorIndexOfDieselLitres);
            final double _tmpCngKg;
            _tmpCngKg = _cursor.getDouble(_cursorIndexOfCngKg);
            final double _tmpEvChargingKwh;
            _tmpEvChargingKwh = _cursor.getDouble(_cursorIndexOfEvChargingKwh);
            final String _tmpFoodType;
            _tmpFoodType = _cursor.getString(_cursorIndexOfFoodType);
            final double _tmpFoodWasteKg;
            _tmpFoodWasteKg = _cursor.getDouble(_cursorIndexOfFoodWasteKg);
            final double _tmpShoppingSpendRupees;
            _tmpShoppingSpendRupees = _cursor.getDouble(_cursorIndexOfShoppingSpendRupees);
            final int _tmpOnlineOrdersCount;
            _tmpOnlineOrdersCount = _cursor.getInt(_cursorIndexOfOnlineOrdersCount);
            final int _tmpHouseholdMembers;
            _tmpHouseholdMembers = _cursor.getInt(_cursorIndexOfHouseholdMembers);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpState;
            _tmpState = _cursor.getString(_cursorIndexOfState);
            final double _tmpElectricityScore;
            _tmpElectricityScore = _cursor.getDouble(_cursorIndexOfElectricityScore);
            final double _tmpWaterScore;
            _tmpWaterScore = _cursor.getDouble(_cursorIndexOfWaterScore);
            final double _tmpFuelScore;
            _tmpFuelScore = _cursor.getDouble(_cursorIndexOfFuelScore);
            final double _tmpFoodScore;
            _tmpFoodScore = _cursor.getDouble(_cursorIndexOfFoodScore);
            final double _tmpShoppingScore;
            _tmpShoppingScore = _cursor.getDouble(_cursorIndexOfShoppingScore);
            final double _tmpTotalScore;
            _tmpTotalScore = _cursor.getDouble(_cursorIndexOfTotalScore);
            _item = new CarbonEntry(_tmpId,_tmpTimestamp,_tmpElectricityBillRupees,_tmpElectricityUnitsKwh,_tmpWaterBillRupees,_tmpWaterUsageLitresPerDay,_tmpPetrolLitres,_tmpDieselLitres,_tmpCngKg,_tmpEvChargingKwh,_tmpFoodType,_tmpFoodWasteKg,_tmpShoppingSpendRupees,_tmpOnlineOrdersCount,_tmpHouseholdMembers,_tmpCity,_tmpState,_tmpElectricityScore,_tmpWaterScore,_tmpFuelScore,_tmpFoodScore,_tmpShoppingScore,_tmpTotalScore);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getLatestEntry(final Continuation<? super CarbonEntry> $completion) {
    final String _sql = "SELECT * FROM carbon_entries ORDER BY timestamp DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CarbonEntry>() {
      @Override
      @Nullable
      public CarbonEntry call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfElectricityBillRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityBillRupees");
          final int _cursorIndexOfElectricityUnitsKwh = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityUnitsKwh");
          final int _cursorIndexOfWaterBillRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "waterBillRupees");
          final int _cursorIndexOfWaterUsageLitresPerDay = CursorUtil.getColumnIndexOrThrow(_cursor, "waterUsageLitresPerDay");
          final int _cursorIndexOfPetrolLitres = CursorUtil.getColumnIndexOrThrow(_cursor, "petrolLitres");
          final int _cursorIndexOfDieselLitres = CursorUtil.getColumnIndexOrThrow(_cursor, "dieselLitres");
          final int _cursorIndexOfCngKg = CursorUtil.getColumnIndexOrThrow(_cursor, "cngKg");
          final int _cursorIndexOfEvChargingKwh = CursorUtil.getColumnIndexOrThrow(_cursor, "evChargingKwh");
          final int _cursorIndexOfFoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "foodType");
          final int _cursorIndexOfFoodWasteKg = CursorUtil.getColumnIndexOrThrow(_cursor, "foodWasteKg");
          final int _cursorIndexOfShoppingSpendRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingSpendRupees");
          final int _cursorIndexOfOnlineOrdersCount = CursorUtil.getColumnIndexOrThrow(_cursor, "onlineOrdersCount");
          final int _cursorIndexOfHouseholdMembers = CursorUtil.getColumnIndexOrThrow(_cursor, "householdMembers");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfElectricityScore = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityScore");
          final int _cursorIndexOfWaterScore = CursorUtil.getColumnIndexOrThrow(_cursor, "waterScore");
          final int _cursorIndexOfFuelScore = CursorUtil.getColumnIndexOrThrow(_cursor, "fuelScore");
          final int _cursorIndexOfFoodScore = CursorUtil.getColumnIndexOrThrow(_cursor, "foodScore");
          final int _cursorIndexOfShoppingScore = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingScore");
          final int _cursorIndexOfTotalScore = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScore");
          final CarbonEntry _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final double _tmpElectricityBillRupees;
            _tmpElectricityBillRupees = _cursor.getDouble(_cursorIndexOfElectricityBillRupees);
            final double _tmpElectricityUnitsKwh;
            _tmpElectricityUnitsKwh = _cursor.getDouble(_cursorIndexOfElectricityUnitsKwh);
            final double _tmpWaterBillRupees;
            _tmpWaterBillRupees = _cursor.getDouble(_cursorIndexOfWaterBillRupees);
            final double _tmpWaterUsageLitresPerDay;
            _tmpWaterUsageLitresPerDay = _cursor.getDouble(_cursorIndexOfWaterUsageLitresPerDay);
            final double _tmpPetrolLitres;
            _tmpPetrolLitres = _cursor.getDouble(_cursorIndexOfPetrolLitres);
            final double _tmpDieselLitres;
            _tmpDieselLitres = _cursor.getDouble(_cursorIndexOfDieselLitres);
            final double _tmpCngKg;
            _tmpCngKg = _cursor.getDouble(_cursorIndexOfCngKg);
            final double _tmpEvChargingKwh;
            _tmpEvChargingKwh = _cursor.getDouble(_cursorIndexOfEvChargingKwh);
            final String _tmpFoodType;
            _tmpFoodType = _cursor.getString(_cursorIndexOfFoodType);
            final double _tmpFoodWasteKg;
            _tmpFoodWasteKg = _cursor.getDouble(_cursorIndexOfFoodWasteKg);
            final double _tmpShoppingSpendRupees;
            _tmpShoppingSpendRupees = _cursor.getDouble(_cursorIndexOfShoppingSpendRupees);
            final int _tmpOnlineOrdersCount;
            _tmpOnlineOrdersCount = _cursor.getInt(_cursorIndexOfOnlineOrdersCount);
            final int _tmpHouseholdMembers;
            _tmpHouseholdMembers = _cursor.getInt(_cursorIndexOfHouseholdMembers);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpState;
            _tmpState = _cursor.getString(_cursorIndexOfState);
            final double _tmpElectricityScore;
            _tmpElectricityScore = _cursor.getDouble(_cursorIndexOfElectricityScore);
            final double _tmpWaterScore;
            _tmpWaterScore = _cursor.getDouble(_cursorIndexOfWaterScore);
            final double _tmpFuelScore;
            _tmpFuelScore = _cursor.getDouble(_cursorIndexOfFuelScore);
            final double _tmpFoodScore;
            _tmpFoodScore = _cursor.getDouble(_cursorIndexOfFoodScore);
            final double _tmpShoppingScore;
            _tmpShoppingScore = _cursor.getDouble(_cursorIndexOfShoppingScore);
            final double _tmpTotalScore;
            _tmpTotalScore = _cursor.getDouble(_cursorIndexOfTotalScore);
            _result = new CarbonEntry(_tmpId,_tmpTimestamp,_tmpElectricityBillRupees,_tmpElectricityUnitsKwh,_tmpWaterBillRupees,_tmpWaterUsageLitresPerDay,_tmpPetrolLitres,_tmpDieselLitres,_tmpCngKg,_tmpEvChargingKwh,_tmpFoodType,_tmpFoodWasteKg,_tmpShoppingSpendRupees,_tmpOnlineOrdersCount,_tmpHouseholdMembers,_tmpCity,_tmpState,_tmpElectricityScore,_tmpWaterScore,_tmpFuelScore,_tmpFoodScore,_tmpShoppingScore,_tmpTotalScore);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CarbonEntry>> getRecentEntries(final int limit) {
    final String _sql = "SELECT * FROM carbon_entries ORDER BY timestamp DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"carbon_entries"}, new Callable<List<CarbonEntry>>() {
      @Override
      @NonNull
      public List<CarbonEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfElectricityBillRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityBillRupees");
          final int _cursorIndexOfElectricityUnitsKwh = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityUnitsKwh");
          final int _cursorIndexOfWaterBillRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "waterBillRupees");
          final int _cursorIndexOfWaterUsageLitresPerDay = CursorUtil.getColumnIndexOrThrow(_cursor, "waterUsageLitresPerDay");
          final int _cursorIndexOfPetrolLitres = CursorUtil.getColumnIndexOrThrow(_cursor, "petrolLitres");
          final int _cursorIndexOfDieselLitres = CursorUtil.getColumnIndexOrThrow(_cursor, "dieselLitres");
          final int _cursorIndexOfCngKg = CursorUtil.getColumnIndexOrThrow(_cursor, "cngKg");
          final int _cursorIndexOfEvChargingKwh = CursorUtil.getColumnIndexOrThrow(_cursor, "evChargingKwh");
          final int _cursorIndexOfFoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "foodType");
          final int _cursorIndexOfFoodWasteKg = CursorUtil.getColumnIndexOrThrow(_cursor, "foodWasteKg");
          final int _cursorIndexOfShoppingSpendRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingSpendRupees");
          final int _cursorIndexOfOnlineOrdersCount = CursorUtil.getColumnIndexOrThrow(_cursor, "onlineOrdersCount");
          final int _cursorIndexOfHouseholdMembers = CursorUtil.getColumnIndexOrThrow(_cursor, "householdMembers");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfElectricityScore = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityScore");
          final int _cursorIndexOfWaterScore = CursorUtil.getColumnIndexOrThrow(_cursor, "waterScore");
          final int _cursorIndexOfFuelScore = CursorUtil.getColumnIndexOrThrow(_cursor, "fuelScore");
          final int _cursorIndexOfFoodScore = CursorUtil.getColumnIndexOrThrow(_cursor, "foodScore");
          final int _cursorIndexOfShoppingScore = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingScore");
          final int _cursorIndexOfTotalScore = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScore");
          final List<CarbonEntry> _result = new ArrayList<CarbonEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CarbonEntry _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final double _tmpElectricityBillRupees;
            _tmpElectricityBillRupees = _cursor.getDouble(_cursorIndexOfElectricityBillRupees);
            final double _tmpElectricityUnitsKwh;
            _tmpElectricityUnitsKwh = _cursor.getDouble(_cursorIndexOfElectricityUnitsKwh);
            final double _tmpWaterBillRupees;
            _tmpWaterBillRupees = _cursor.getDouble(_cursorIndexOfWaterBillRupees);
            final double _tmpWaterUsageLitresPerDay;
            _tmpWaterUsageLitresPerDay = _cursor.getDouble(_cursorIndexOfWaterUsageLitresPerDay);
            final double _tmpPetrolLitres;
            _tmpPetrolLitres = _cursor.getDouble(_cursorIndexOfPetrolLitres);
            final double _tmpDieselLitres;
            _tmpDieselLitres = _cursor.getDouble(_cursorIndexOfDieselLitres);
            final double _tmpCngKg;
            _tmpCngKg = _cursor.getDouble(_cursorIndexOfCngKg);
            final double _tmpEvChargingKwh;
            _tmpEvChargingKwh = _cursor.getDouble(_cursorIndexOfEvChargingKwh);
            final String _tmpFoodType;
            _tmpFoodType = _cursor.getString(_cursorIndexOfFoodType);
            final double _tmpFoodWasteKg;
            _tmpFoodWasteKg = _cursor.getDouble(_cursorIndexOfFoodWasteKg);
            final double _tmpShoppingSpendRupees;
            _tmpShoppingSpendRupees = _cursor.getDouble(_cursorIndexOfShoppingSpendRupees);
            final int _tmpOnlineOrdersCount;
            _tmpOnlineOrdersCount = _cursor.getInt(_cursorIndexOfOnlineOrdersCount);
            final int _tmpHouseholdMembers;
            _tmpHouseholdMembers = _cursor.getInt(_cursorIndexOfHouseholdMembers);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpState;
            _tmpState = _cursor.getString(_cursorIndexOfState);
            final double _tmpElectricityScore;
            _tmpElectricityScore = _cursor.getDouble(_cursorIndexOfElectricityScore);
            final double _tmpWaterScore;
            _tmpWaterScore = _cursor.getDouble(_cursorIndexOfWaterScore);
            final double _tmpFuelScore;
            _tmpFuelScore = _cursor.getDouble(_cursorIndexOfFuelScore);
            final double _tmpFoodScore;
            _tmpFoodScore = _cursor.getDouble(_cursorIndexOfFoodScore);
            final double _tmpShoppingScore;
            _tmpShoppingScore = _cursor.getDouble(_cursorIndexOfShoppingScore);
            final double _tmpTotalScore;
            _tmpTotalScore = _cursor.getDouble(_cursorIndexOfTotalScore);
            _item = new CarbonEntry(_tmpId,_tmpTimestamp,_tmpElectricityBillRupees,_tmpElectricityUnitsKwh,_tmpWaterBillRupees,_tmpWaterUsageLitresPerDay,_tmpPetrolLitres,_tmpDieselLitres,_tmpCngKg,_tmpEvChargingKwh,_tmpFoodType,_tmpFoodWasteKg,_tmpShoppingSpendRupees,_tmpOnlineOrdersCount,_tmpHouseholdMembers,_tmpCity,_tmpState,_tmpElectricityScore,_tmpWaterScore,_tmpFuelScore,_tmpFoodScore,_tmpShoppingScore,_tmpTotalScore);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<CarbonEntry>> getEntriesByDateRange(final long startTime, final long endTime) {
    final String _sql = "SELECT * FROM carbon_entries WHERE timestamp BETWEEN ? AND ? ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startTime);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endTime);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"carbon_entries"}, new Callable<List<CarbonEntry>>() {
      @Override
      @NonNull
      public List<CarbonEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfElectricityBillRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityBillRupees");
          final int _cursorIndexOfElectricityUnitsKwh = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityUnitsKwh");
          final int _cursorIndexOfWaterBillRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "waterBillRupees");
          final int _cursorIndexOfWaterUsageLitresPerDay = CursorUtil.getColumnIndexOrThrow(_cursor, "waterUsageLitresPerDay");
          final int _cursorIndexOfPetrolLitres = CursorUtil.getColumnIndexOrThrow(_cursor, "petrolLitres");
          final int _cursorIndexOfDieselLitres = CursorUtil.getColumnIndexOrThrow(_cursor, "dieselLitres");
          final int _cursorIndexOfCngKg = CursorUtil.getColumnIndexOrThrow(_cursor, "cngKg");
          final int _cursorIndexOfEvChargingKwh = CursorUtil.getColumnIndexOrThrow(_cursor, "evChargingKwh");
          final int _cursorIndexOfFoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "foodType");
          final int _cursorIndexOfFoodWasteKg = CursorUtil.getColumnIndexOrThrow(_cursor, "foodWasteKg");
          final int _cursorIndexOfShoppingSpendRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingSpendRupees");
          final int _cursorIndexOfOnlineOrdersCount = CursorUtil.getColumnIndexOrThrow(_cursor, "onlineOrdersCount");
          final int _cursorIndexOfHouseholdMembers = CursorUtil.getColumnIndexOrThrow(_cursor, "householdMembers");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfElectricityScore = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityScore");
          final int _cursorIndexOfWaterScore = CursorUtil.getColumnIndexOrThrow(_cursor, "waterScore");
          final int _cursorIndexOfFuelScore = CursorUtil.getColumnIndexOrThrow(_cursor, "fuelScore");
          final int _cursorIndexOfFoodScore = CursorUtil.getColumnIndexOrThrow(_cursor, "foodScore");
          final int _cursorIndexOfShoppingScore = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingScore");
          final int _cursorIndexOfTotalScore = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScore");
          final List<CarbonEntry> _result = new ArrayList<CarbonEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CarbonEntry _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final double _tmpElectricityBillRupees;
            _tmpElectricityBillRupees = _cursor.getDouble(_cursorIndexOfElectricityBillRupees);
            final double _tmpElectricityUnitsKwh;
            _tmpElectricityUnitsKwh = _cursor.getDouble(_cursorIndexOfElectricityUnitsKwh);
            final double _tmpWaterBillRupees;
            _tmpWaterBillRupees = _cursor.getDouble(_cursorIndexOfWaterBillRupees);
            final double _tmpWaterUsageLitresPerDay;
            _tmpWaterUsageLitresPerDay = _cursor.getDouble(_cursorIndexOfWaterUsageLitresPerDay);
            final double _tmpPetrolLitres;
            _tmpPetrolLitres = _cursor.getDouble(_cursorIndexOfPetrolLitres);
            final double _tmpDieselLitres;
            _tmpDieselLitres = _cursor.getDouble(_cursorIndexOfDieselLitres);
            final double _tmpCngKg;
            _tmpCngKg = _cursor.getDouble(_cursorIndexOfCngKg);
            final double _tmpEvChargingKwh;
            _tmpEvChargingKwh = _cursor.getDouble(_cursorIndexOfEvChargingKwh);
            final String _tmpFoodType;
            _tmpFoodType = _cursor.getString(_cursorIndexOfFoodType);
            final double _tmpFoodWasteKg;
            _tmpFoodWasteKg = _cursor.getDouble(_cursorIndexOfFoodWasteKg);
            final double _tmpShoppingSpendRupees;
            _tmpShoppingSpendRupees = _cursor.getDouble(_cursorIndexOfShoppingSpendRupees);
            final int _tmpOnlineOrdersCount;
            _tmpOnlineOrdersCount = _cursor.getInt(_cursorIndexOfOnlineOrdersCount);
            final int _tmpHouseholdMembers;
            _tmpHouseholdMembers = _cursor.getInt(_cursorIndexOfHouseholdMembers);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpState;
            _tmpState = _cursor.getString(_cursorIndexOfState);
            final double _tmpElectricityScore;
            _tmpElectricityScore = _cursor.getDouble(_cursorIndexOfElectricityScore);
            final double _tmpWaterScore;
            _tmpWaterScore = _cursor.getDouble(_cursorIndexOfWaterScore);
            final double _tmpFuelScore;
            _tmpFuelScore = _cursor.getDouble(_cursorIndexOfFuelScore);
            final double _tmpFoodScore;
            _tmpFoodScore = _cursor.getDouble(_cursorIndexOfFoodScore);
            final double _tmpShoppingScore;
            _tmpShoppingScore = _cursor.getDouble(_cursorIndexOfShoppingScore);
            final double _tmpTotalScore;
            _tmpTotalScore = _cursor.getDouble(_cursorIndexOfTotalScore);
            _item = new CarbonEntry(_tmpId,_tmpTimestamp,_tmpElectricityBillRupees,_tmpElectricityUnitsKwh,_tmpWaterBillRupees,_tmpWaterUsageLitresPerDay,_tmpPetrolLitres,_tmpDieselLitres,_tmpCngKg,_tmpEvChargingKwh,_tmpFoodType,_tmpFoodWasteKg,_tmpShoppingSpendRupees,_tmpOnlineOrdersCount,_tmpHouseholdMembers,_tmpCity,_tmpState,_tmpElectricityScore,_tmpWaterScore,_tmpFuelScore,_tmpFoodScore,_tmpShoppingScore,_tmpTotalScore);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getEntryById(final long id, final Continuation<? super CarbonEntry> $completion) {
    final String _sql = "SELECT * FROM carbon_entries WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CarbonEntry>() {
      @Override
      @Nullable
      public CarbonEntry call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfElectricityBillRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityBillRupees");
          final int _cursorIndexOfElectricityUnitsKwh = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityUnitsKwh");
          final int _cursorIndexOfWaterBillRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "waterBillRupees");
          final int _cursorIndexOfWaterUsageLitresPerDay = CursorUtil.getColumnIndexOrThrow(_cursor, "waterUsageLitresPerDay");
          final int _cursorIndexOfPetrolLitres = CursorUtil.getColumnIndexOrThrow(_cursor, "petrolLitres");
          final int _cursorIndexOfDieselLitres = CursorUtil.getColumnIndexOrThrow(_cursor, "dieselLitres");
          final int _cursorIndexOfCngKg = CursorUtil.getColumnIndexOrThrow(_cursor, "cngKg");
          final int _cursorIndexOfEvChargingKwh = CursorUtil.getColumnIndexOrThrow(_cursor, "evChargingKwh");
          final int _cursorIndexOfFoodType = CursorUtil.getColumnIndexOrThrow(_cursor, "foodType");
          final int _cursorIndexOfFoodWasteKg = CursorUtil.getColumnIndexOrThrow(_cursor, "foodWasteKg");
          final int _cursorIndexOfShoppingSpendRupees = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingSpendRupees");
          final int _cursorIndexOfOnlineOrdersCount = CursorUtil.getColumnIndexOrThrow(_cursor, "onlineOrdersCount");
          final int _cursorIndexOfHouseholdMembers = CursorUtil.getColumnIndexOrThrow(_cursor, "householdMembers");
          final int _cursorIndexOfCity = CursorUtil.getColumnIndexOrThrow(_cursor, "city");
          final int _cursorIndexOfState = CursorUtil.getColumnIndexOrThrow(_cursor, "state");
          final int _cursorIndexOfElectricityScore = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityScore");
          final int _cursorIndexOfWaterScore = CursorUtil.getColumnIndexOrThrow(_cursor, "waterScore");
          final int _cursorIndexOfFuelScore = CursorUtil.getColumnIndexOrThrow(_cursor, "fuelScore");
          final int _cursorIndexOfFoodScore = CursorUtil.getColumnIndexOrThrow(_cursor, "foodScore");
          final int _cursorIndexOfShoppingScore = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingScore");
          final int _cursorIndexOfTotalScore = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScore");
          final CarbonEntry _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final double _tmpElectricityBillRupees;
            _tmpElectricityBillRupees = _cursor.getDouble(_cursorIndexOfElectricityBillRupees);
            final double _tmpElectricityUnitsKwh;
            _tmpElectricityUnitsKwh = _cursor.getDouble(_cursorIndexOfElectricityUnitsKwh);
            final double _tmpWaterBillRupees;
            _tmpWaterBillRupees = _cursor.getDouble(_cursorIndexOfWaterBillRupees);
            final double _tmpWaterUsageLitresPerDay;
            _tmpWaterUsageLitresPerDay = _cursor.getDouble(_cursorIndexOfWaterUsageLitresPerDay);
            final double _tmpPetrolLitres;
            _tmpPetrolLitres = _cursor.getDouble(_cursorIndexOfPetrolLitres);
            final double _tmpDieselLitres;
            _tmpDieselLitres = _cursor.getDouble(_cursorIndexOfDieselLitres);
            final double _tmpCngKg;
            _tmpCngKg = _cursor.getDouble(_cursorIndexOfCngKg);
            final double _tmpEvChargingKwh;
            _tmpEvChargingKwh = _cursor.getDouble(_cursorIndexOfEvChargingKwh);
            final String _tmpFoodType;
            _tmpFoodType = _cursor.getString(_cursorIndexOfFoodType);
            final double _tmpFoodWasteKg;
            _tmpFoodWasteKg = _cursor.getDouble(_cursorIndexOfFoodWasteKg);
            final double _tmpShoppingSpendRupees;
            _tmpShoppingSpendRupees = _cursor.getDouble(_cursorIndexOfShoppingSpendRupees);
            final int _tmpOnlineOrdersCount;
            _tmpOnlineOrdersCount = _cursor.getInt(_cursorIndexOfOnlineOrdersCount);
            final int _tmpHouseholdMembers;
            _tmpHouseholdMembers = _cursor.getInt(_cursorIndexOfHouseholdMembers);
            final String _tmpCity;
            _tmpCity = _cursor.getString(_cursorIndexOfCity);
            final String _tmpState;
            _tmpState = _cursor.getString(_cursorIndexOfState);
            final double _tmpElectricityScore;
            _tmpElectricityScore = _cursor.getDouble(_cursorIndexOfElectricityScore);
            final double _tmpWaterScore;
            _tmpWaterScore = _cursor.getDouble(_cursorIndexOfWaterScore);
            final double _tmpFuelScore;
            _tmpFuelScore = _cursor.getDouble(_cursorIndexOfFuelScore);
            final double _tmpFoodScore;
            _tmpFoodScore = _cursor.getDouble(_cursorIndexOfFoodScore);
            final double _tmpShoppingScore;
            _tmpShoppingScore = _cursor.getDouble(_cursorIndexOfShoppingScore);
            final double _tmpTotalScore;
            _tmpTotalScore = _cursor.getDouble(_cursorIndexOfTotalScore);
            _result = new CarbonEntry(_tmpId,_tmpTimestamp,_tmpElectricityBillRupees,_tmpElectricityUnitsKwh,_tmpWaterBillRupees,_tmpWaterUsageLitresPerDay,_tmpPetrolLitres,_tmpDieselLitres,_tmpCngKg,_tmpEvChargingKwh,_tmpFoodType,_tmpFoodWasteKg,_tmpShoppingSpendRupees,_tmpOnlineOrdersCount,_tmpHouseholdMembers,_tmpCity,_tmpState,_tmpElectricityScore,_tmpWaterScore,_tmpFuelScore,_tmpFoodScore,_tmpShoppingScore,_tmpTotalScore);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getEntryCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM carbon_entries";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getAverageScore(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(totalScore) FROM carbon_entries";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Double>() {
      @Override
      @Nullable
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final Double _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getDouble(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getBestScore(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT MIN(totalScore) FROM carbon_entries";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Double>() {
      @Override
      @Nullable
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final Double _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getDouble(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
