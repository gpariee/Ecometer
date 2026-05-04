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
import com.ecometer.app.data.local.entity.CarbonTarget;
import java.lang.Class;
import java.lang.Exception;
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
public final class CarbonTargetDao_Impl implements CarbonTargetDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CarbonTarget> __insertionAdapterOfCarbonTarget;

  private final EntityDeletionOrUpdateAdapter<CarbonTarget> __updateAdapterOfCarbonTarget;

  private final SharedSQLiteStatement __preparedStmtOfDeactivateAllTargets;

  private final SharedSQLiteStatement __preparedStmtOfUpdateProgress;

  public CarbonTargetDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCarbonTarget = new EntityInsertionAdapter<CarbonTarget>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `carbon_targets` (`id`,`targetScore`,`currentScore`,`weeklyGoal`,`monthlyGoal`,`electricityTarget`,`waterTarget`,`fuelTarget`,`foodTarget`,`shoppingTarget`,`startDate`,`endDate`,`isActive`,`progressPercent`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CarbonTarget entity) {
        statement.bindLong(1, entity.getId());
        statement.bindDouble(2, entity.getTargetScore());
        statement.bindDouble(3, entity.getCurrentScore());
        statement.bindDouble(4, entity.getWeeklyGoal());
        statement.bindDouble(5, entity.getMonthlyGoal());
        statement.bindDouble(6, entity.getElectricityTarget());
        statement.bindDouble(7, entity.getWaterTarget());
        statement.bindDouble(8, entity.getFuelTarget());
        statement.bindDouble(9, entity.getFoodTarget());
        statement.bindDouble(10, entity.getShoppingTarget());
        statement.bindLong(11, entity.getStartDate());
        statement.bindLong(12, entity.getEndDate());
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(13, _tmp);
        statement.bindDouble(14, entity.getProgressPercent());
      }
    };
    this.__updateAdapterOfCarbonTarget = new EntityDeletionOrUpdateAdapter<CarbonTarget>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `carbon_targets` SET `id` = ?,`targetScore` = ?,`currentScore` = ?,`weeklyGoal` = ?,`monthlyGoal` = ?,`electricityTarget` = ?,`waterTarget` = ?,`fuelTarget` = ?,`foodTarget` = ?,`shoppingTarget` = ?,`startDate` = ?,`endDate` = ?,`isActive` = ?,`progressPercent` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CarbonTarget entity) {
        statement.bindLong(1, entity.getId());
        statement.bindDouble(2, entity.getTargetScore());
        statement.bindDouble(3, entity.getCurrentScore());
        statement.bindDouble(4, entity.getWeeklyGoal());
        statement.bindDouble(5, entity.getMonthlyGoal());
        statement.bindDouble(6, entity.getElectricityTarget());
        statement.bindDouble(7, entity.getWaterTarget());
        statement.bindDouble(8, entity.getFuelTarget());
        statement.bindDouble(9, entity.getFoodTarget());
        statement.bindDouble(10, entity.getShoppingTarget());
        statement.bindLong(11, entity.getStartDate());
        statement.bindLong(12, entity.getEndDate());
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(13, _tmp);
        statement.bindDouble(14, entity.getProgressPercent());
        statement.bindLong(15, entity.getId());
      }
    };
    this.__preparedStmtOfDeactivateAllTargets = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE carbon_targets SET isActive = 0";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateProgress = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE carbon_targets SET progressPercent = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final CarbonTarget target, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfCarbonTarget.insertAndReturnId(target);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final CarbonTarget target, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCarbonTarget.handle(target);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deactivateAllTargets(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeactivateAllTargets.acquire();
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
          __preparedStmtOfDeactivateAllTargets.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateProgress(final long id, final float progress,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateProgress.acquire();
        int _argIndex = 1;
        _stmt.bindDouble(_argIndex, progress);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfUpdateProgress.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<CarbonTarget> getActiveTarget() {
    final String _sql = "SELECT * FROM carbon_targets WHERE isActive = 1 ORDER BY startDate DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"carbon_targets"}, new Callable<CarbonTarget>() {
      @Override
      @Nullable
      public CarbonTarget call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTargetScore = CursorUtil.getColumnIndexOrThrow(_cursor, "targetScore");
          final int _cursorIndexOfCurrentScore = CursorUtil.getColumnIndexOrThrow(_cursor, "currentScore");
          final int _cursorIndexOfWeeklyGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoal");
          final int _cursorIndexOfMonthlyGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "monthlyGoal");
          final int _cursorIndexOfElectricityTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityTarget");
          final int _cursorIndexOfWaterTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "waterTarget");
          final int _cursorIndexOfFuelTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "fuelTarget");
          final int _cursorIndexOfFoodTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "foodTarget");
          final int _cursorIndexOfShoppingTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingTarget");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final CarbonTarget _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final double _tmpTargetScore;
            _tmpTargetScore = _cursor.getDouble(_cursorIndexOfTargetScore);
            final double _tmpCurrentScore;
            _tmpCurrentScore = _cursor.getDouble(_cursorIndexOfCurrentScore);
            final double _tmpWeeklyGoal;
            _tmpWeeklyGoal = _cursor.getDouble(_cursorIndexOfWeeklyGoal);
            final double _tmpMonthlyGoal;
            _tmpMonthlyGoal = _cursor.getDouble(_cursorIndexOfMonthlyGoal);
            final double _tmpElectricityTarget;
            _tmpElectricityTarget = _cursor.getDouble(_cursorIndexOfElectricityTarget);
            final double _tmpWaterTarget;
            _tmpWaterTarget = _cursor.getDouble(_cursorIndexOfWaterTarget);
            final double _tmpFuelTarget;
            _tmpFuelTarget = _cursor.getDouble(_cursorIndexOfFuelTarget);
            final double _tmpFoodTarget;
            _tmpFoodTarget = _cursor.getDouble(_cursorIndexOfFoodTarget);
            final double _tmpShoppingTarget;
            _tmpShoppingTarget = _cursor.getDouble(_cursorIndexOfShoppingTarget);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final float _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getFloat(_cursorIndexOfProgressPercent);
            _result = new CarbonTarget(_tmpId,_tmpTargetScore,_tmpCurrentScore,_tmpWeeklyGoal,_tmpMonthlyGoal,_tmpElectricityTarget,_tmpWaterTarget,_tmpFuelTarget,_tmpFoodTarget,_tmpShoppingTarget,_tmpStartDate,_tmpEndDate,_tmpIsActive,_tmpProgressPercent);
          } else {
            _result = null;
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
  public Object getActiveTargetSync(final Continuation<? super CarbonTarget> $completion) {
    final String _sql = "SELECT * FROM carbon_targets WHERE isActive = 1 ORDER BY startDate DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CarbonTarget>() {
      @Override
      @Nullable
      public CarbonTarget call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTargetScore = CursorUtil.getColumnIndexOrThrow(_cursor, "targetScore");
          final int _cursorIndexOfCurrentScore = CursorUtil.getColumnIndexOrThrow(_cursor, "currentScore");
          final int _cursorIndexOfWeeklyGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoal");
          final int _cursorIndexOfMonthlyGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "monthlyGoal");
          final int _cursorIndexOfElectricityTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityTarget");
          final int _cursorIndexOfWaterTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "waterTarget");
          final int _cursorIndexOfFuelTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "fuelTarget");
          final int _cursorIndexOfFoodTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "foodTarget");
          final int _cursorIndexOfShoppingTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingTarget");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final CarbonTarget _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final double _tmpTargetScore;
            _tmpTargetScore = _cursor.getDouble(_cursorIndexOfTargetScore);
            final double _tmpCurrentScore;
            _tmpCurrentScore = _cursor.getDouble(_cursorIndexOfCurrentScore);
            final double _tmpWeeklyGoal;
            _tmpWeeklyGoal = _cursor.getDouble(_cursorIndexOfWeeklyGoal);
            final double _tmpMonthlyGoal;
            _tmpMonthlyGoal = _cursor.getDouble(_cursorIndexOfMonthlyGoal);
            final double _tmpElectricityTarget;
            _tmpElectricityTarget = _cursor.getDouble(_cursorIndexOfElectricityTarget);
            final double _tmpWaterTarget;
            _tmpWaterTarget = _cursor.getDouble(_cursorIndexOfWaterTarget);
            final double _tmpFuelTarget;
            _tmpFuelTarget = _cursor.getDouble(_cursorIndexOfFuelTarget);
            final double _tmpFoodTarget;
            _tmpFoodTarget = _cursor.getDouble(_cursorIndexOfFoodTarget);
            final double _tmpShoppingTarget;
            _tmpShoppingTarget = _cursor.getDouble(_cursorIndexOfShoppingTarget);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final float _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getFloat(_cursorIndexOfProgressPercent);
            _result = new CarbonTarget(_tmpId,_tmpTargetScore,_tmpCurrentScore,_tmpWeeklyGoal,_tmpMonthlyGoal,_tmpElectricityTarget,_tmpWaterTarget,_tmpFuelTarget,_tmpFoodTarget,_tmpShoppingTarget,_tmpStartDate,_tmpEndDate,_tmpIsActive,_tmpProgressPercent);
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
  public Flow<List<CarbonTarget>> getAllTargets() {
    final String _sql = "SELECT * FROM carbon_targets ORDER BY startDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"carbon_targets"}, new Callable<List<CarbonTarget>>() {
      @Override
      @NonNull
      public List<CarbonTarget> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTargetScore = CursorUtil.getColumnIndexOrThrow(_cursor, "targetScore");
          final int _cursorIndexOfCurrentScore = CursorUtil.getColumnIndexOrThrow(_cursor, "currentScore");
          final int _cursorIndexOfWeeklyGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyGoal");
          final int _cursorIndexOfMonthlyGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "monthlyGoal");
          final int _cursorIndexOfElectricityTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "electricityTarget");
          final int _cursorIndexOfWaterTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "waterTarget");
          final int _cursorIndexOfFuelTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "fuelTarget");
          final int _cursorIndexOfFoodTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "foodTarget");
          final int _cursorIndexOfShoppingTarget = CursorUtil.getColumnIndexOrThrow(_cursor, "shoppingTarget");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfEndDate = CursorUtil.getColumnIndexOrThrow(_cursor, "endDate");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfProgressPercent = CursorUtil.getColumnIndexOrThrow(_cursor, "progressPercent");
          final List<CarbonTarget> _result = new ArrayList<CarbonTarget>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CarbonTarget _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final double _tmpTargetScore;
            _tmpTargetScore = _cursor.getDouble(_cursorIndexOfTargetScore);
            final double _tmpCurrentScore;
            _tmpCurrentScore = _cursor.getDouble(_cursorIndexOfCurrentScore);
            final double _tmpWeeklyGoal;
            _tmpWeeklyGoal = _cursor.getDouble(_cursorIndexOfWeeklyGoal);
            final double _tmpMonthlyGoal;
            _tmpMonthlyGoal = _cursor.getDouble(_cursorIndexOfMonthlyGoal);
            final double _tmpElectricityTarget;
            _tmpElectricityTarget = _cursor.getDouble(_cursorIndexOfElectricityTarget);
            final double _tmpWaterTarget;
            _tmpWaterTarget = _cursor.getDouble(_cursorIndexOfWaterTarget);
            final double _tmpFuelTarget;
            _tmpFuelTarget = _cursor.getDouble(_cursorIndexOfFuelTarget);
            final double _tmpFoodTarget;
            _tmpFoodTarget = _cursor.getDouble(_cursorIndexOfFoodTarget);
            final double _tmpShoppingTarget;
            _tmpShoppingTarget = _cursor.getDouble(_cursorIndexOfShoppingTarget);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final long _tmpEndDate;
            _tmpEndDate = _cursor.getLong(_cursorIndexOfEndDate);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final float _tmpProgressPercent;
            _tmpProgressPercent = _cursor.getFloat(_cursorIndexOfProgressPercent);
            _item = new CarbonTarget(_tmpId,_tmpTargetScore,_tmpCurrentScore,_tmpWeeklyGoal,_tmpMonthlyGoal,_tmpElectricityTarget,_tmpWaterTarget,_tmpFuelTarget,_tmpFoodTarget,_tmpShoppingTarget,_tmpStartDate,_tmpEndDate,_tmpIsActive,_tmpProgressPercent);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
