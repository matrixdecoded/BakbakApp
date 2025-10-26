package com.bakbak.app.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bakbak.app.data.database.Converters;
import com.bakbak.app.data.entity.SoundType;
import com.bakbak.app.data.entity.Timer;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TimerDao_Impl implements TimerDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Timer> __insertionAdapterOfTimer;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<Timer> __deletionAdapterOfTimer;

  private final EntityDeletionOrUpdateAdapter<Timer> __updateAdapterOfTimer;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTimerRunning;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTimerPaused;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTimerRemaining;

  public TimerDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTimer = new EntityInsertionAdapter<Timer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `timers` (`id`,`label`,`hours`,`minutes`,`seconds`,`totalDurationMs`,`remainingMs`,`isRunning`,`isPaused`,`soundUri`,`soundType`,`vibrate`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Timer entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getLabel());
        statement.bindLong(3, entity.getHours());
        statement.bindLong(4, entity.getMinutes());
        statement.bindLong(5, entity.getSeconds());
        statement.bindLong(6, entity.getTotalDurationMs());
        statement.bindLong(7, entity.getRemainingMs());
        final int _tmp = entity.isRunning() ? 1 : 0;
        statement.bindLong(8, _tmp);
        final int _tmp_1 = entity.isPaused() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        if (entity.getSoundUri() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getSoundUri());
        }
        final String _tmp_2 = __converters.fromSoundType(entity.getSoundType());
        statement.bindString(11, _tmp_2);
        final int _tmp_3 = entity.getVibrate() ? 1 : 0;
        statement.bindLong(12, _tmp_3);
        statement.bindLong(13, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfTimer = new EntityDeletionOrUpdateAdapter<Timer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `timers` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Timer entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfTimer = new EntityDeletionOrUpdateAdapter<Timer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `timers` SET `id` = ?,`label` = ?,`hours` = ?,`minutes` = ?,`seconds` = ?,`totalDurationMs` = ?,`remainingMs` = ?,`isRunning` = ?,`isPaused` = ?,`soundUri` = ?,`soundType` = ?,`vibrate` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Timer entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getLabel());
        statement.bindLong(3, entity.getHours());
        statement.bindLong(4, entity.getMinutes());
        statement.bindLong(5, entity.getSeconds());
        statement.bindLong(6, entity.getTotalDurationMs());
        statement.bindLong(7, entity.getRemainingMs());
        final int _tmp = entity.isRunning() ? 1 : 0;
        statement.bindLong(8, _tmp);
        final int _tmp_1 = entity.isPaused() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        if (entity.getSoundUri() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getSoundUri());
        }
        final String _tmp_2 = __converters.fromSoundType(entity.getSoundType());
        statement.bindString(11, _tmp_2);
        final int _tmp_3 = entity.getVibrate() ? 1 : 0;
        statement.bindLong(12, _tmp_3);
        statement.bindLong(13, entity.getCreatedAt());
        statement.bindLong(14, entity.getId());
      }
    };
    this.__preparedStmtOfUpdateTimerRunning = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE timers SET isRunning = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateTimerPaused = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE timers SET isPaused = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateTimerRemaining = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE timers SET remainingMs = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertTimer(final Timer timer, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfTimer.insertAndReturnId(timer);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTimer(final Timer timer, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfTimer.handle(timer);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTimer(final Timer timer, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfTimer.handle(timer);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTimerRunning(final long id, final boolean isRunning,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTimerRunning.acquire();
        int _argIndex = 1;
        final int _tmp = isRunning ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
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
          __preparedStmtOfUpdateTimerRunning.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTimerPaused(final long id, final boolean isPaused,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTimerPaused.acquire();
        int _argIndex = 1;
        final int _tmp = isPaused ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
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
          __preparedStmtOfUpdateTimerPaused.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTimerRemaining(final long id, final long remainingMs,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTimerRemaining.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, remainingMs);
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
          __preparedStmtOfUpdateTimerRemaining.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<Timer>> getAllTimers() {
    final String _sql = "SELECT * FROM timers ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"timers"}, false, new Callable<List<Timer>>() {
      @Override
      @Nullable
      public List<Timer> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final int _cursorIndexOfHours = CursorUtil.getColumnIndexOrThrow(_cursor, "hours");
          final int _cursorIndexOfMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "minutes");
          final int _cursorIndexOfSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "seconds");
          final int _cursorIndexOfTotalDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "totalDurationMs");
          final int _cursorIndexOfRemainingMs = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingMs");
          final int _cursorIndexOfIsRunning = CursorUtil.getColumnIndexOrThrow(_cursor, "isRunning");
          final int _cursorIndexOfIsPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaused");
          final int _cursorIndexOfSoundUri = CursorUtil.getColumnIndexOrThrow(_cursor, "soundUri");
          final int _cursorIndexOfSoundType = CursorUtil.getColumnIndexOrThrow(_cursor, "soundType");
          final int _cursorIndexOfVibrate = CursorUtil.getColumnIndexOrThrow(_cursor, "vibrate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Timer> _result = new ArrayList<Timer>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Timer _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpLabel;
            _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            final int _tmpHours;
            _tmpHours = _cursor.getInt(_cursorIndexOfHours);
            final int _tmpMinutes;
            _tmpMinutes = _cursor.getInt(_cursorIndexOfMinutes);
            final int _tmpSeconds;
            _tmpSeconds = _cursor.getInt(_cursorIndexOfSeconds);
            final long _tmpTotalDurationMs;
            _tmpTotalDurationMs = _cursor.getLong(_cursorIndexOfTotalDurationMs);
            final long _tmpRemainingMs;
            _tmpRemainingMs = _cursor.getLong(_cursorIndexOfRemainingMs);
            final boolean _tmpIsRunning;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRunning);
            _tmpIsRunning = _tmp != 0;
            final boolean _tmpIsPaused;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsPaused);
            _tmpIsPaused = _tmp_1 != 0;
            final String _tmpSoundUri;
            if (_cursor.isNull(_cursorIndexOfSoundUri)) {
              _tmpSoundUri = null;
            } else {
              _tmpSoundUri = _cursor.getString(_cursorIndexOfSoundUri);
            }
            final SoundType _tmpSoundType;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfSoundType);
            _tmpSoundType = __converters.toSoundType(_tmp_2);
            final boolean _tmpVibrate;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfVibrate);
            _tmpVibrate = _tmp_3 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Timer(_tmpId,_tmpLabel,_tmpHours,_tmpMinutes,_tmpSeconds,_tmpTotalDurationMs,_tmpRemainingMs,_tmpIsRunning,_tmpIsPaused,_tmpSoundUri,_tmpSoundType,_tmpVibrate,_tmpCreatedAt);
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
  public Object getTimerById(final long id, final Continuation<? super Timer> $completion) {
    final String _sql = "SELECT * FROM timers WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Timer>() {
      @Override
      @Nullable
      public Timer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final int _cursorIndexOfHours = CursorUtil.getColumnIndexOrThrow(_cursor, "hours");
          final int _cursorIndexOfMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "minutes");
          final int _cursorIndexOfSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "seconds");
          final int _cursorIndexOfTotalDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "totalDurationMs");
          final int _cursorIndexOfRemainingMs = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingMs");
          final int _cursorIndexOfIsRunning = CursorUtil.getColumnIndexOrThrow(_cursor, "isRunning");
          final int _cursorIndexOfIsPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaused");
          final int _cursorIndexOfSoundUri = CursorUtil.getColumnIndexOrThrow(_cursor, "soundUri");
          final int _cursorIndexOfSoundType = CursorUtil.getColumnIndexOrThrow(_cursor, "soundType");
          final int _cursorIndexOfVibrate = CursorUtil.getColumnIndexOrThrow(_cursor, "vibrate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final Timer _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpLabel;
            _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            final int _tmpHours;
            _tmpHours = _cursor.getInt(_cursorIndexOfHours);
            final int _tmpMinutes;
            _tmpMinutes = _cursor.getInt(_cursorIndexOfMinutes);
            final int _tmpSeconds;
            _tmpSeconds = _cursor.getInt(_cursorIndexOfSeconds);
            final long _tmpTotalDurationMs;
            _tmpTotalDurationMs = _cursor.getLong(_cursorIndexOfTotalDurationMs);
            final long _tmpRemainingMs;
            _tmpRemainingMs = _cursor.getLong(_cursorIndexOfRemainingMs);
            final boolean _tmpIsRunning;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRunning);
            _tmpIsRunning = _tmp != 0;
            final boolean _tmpIsPaused;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsPaused);
            _tmpIsPaused = _tmp_1 != 0;
            final String _tmpSoundUri;
            if (_cursor.isNull(_cursorIndexOfSoundUri)) {
              _tmpSoundUri = null;
            } else {
              _tmpSoundUri = _cursor.getString(_cursorIndexOfSoundUri);
            }
            final SoundType _tmpSoundType;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfSoundType);
            _tmpSoundType = __converters.toSoundType(_tmp_2);
            final boolean _tmpVibrate;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfVibrate);
            _tmpVibrate = _tmp_3 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new Timer(_tmpId,_tmpLabel,_tmpHours,_tmpMinutes,_tmpSeconds,_tmpTotalDurationMs,_tmpRemainingMs,_tmpIsRunning,_tmpIsPaused,_tmpSoundUri,_tmpSoundType,_tmpVibrate,_tmpCreatedAt);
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
  public Object getRunningTimers(final Continuation<? super List<Timer>> $completion) {
    final String _sql = "SELECT * FROM timers WHERE isRunning = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Timer>>() {
      @Override
      @NonNull
      public List<Timer> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final int _cursorIndexOfHours = CursorUtil.getColumnIndexOrThrow(_cursor, "hours");
          final int _cursorIndexOfMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "minutes");
          final int _cursorIndexOfSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "seconds");
          final int _cursorIndexOfTotalDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "totalDurationMs");
          final int _cursorIndexOfRemainingMs = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingMs");
          final int _cursorIndexOfIsRunning = CursorUtil.getColumnIndexOrThrow(_cursor, "isRunning");
          final int _cursorIndexOfIsPaused = CursorUtil.getColumnIndexOrThrow(_cursor, "isPaused");
          final int _cursorIndexOfSoundUri = CursorUtil.getColumnIndexOrThrow(_cursor, "soundUri");
          final int _cursorIndexOfSoundType = CursorUtil.getColumnIndexOrThrow(_cursor, "soundType");
          final int _cursorIndexOfVibrate = CursorUtil.getColumnIndexOrThrow(_cursor, "vibrate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<Timer> _result = new ArrayList<Timer>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Timer _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpLabel;
            _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            final int _tmpHours;
            _tmpHours = _cursor.getInt(_cursorIndexOfHours);
            final int _tmpMinutes;
            _tmpMinutes = _cursor.getInt(_cursorIndexOfMinutes);
            final int _tmpSeconds;
            _tmpSeconds = _cursor.getInt(_cursorIndexOfSeconds);
            final long _tmpTotalDurationMs;
            _tmpTotalDurationMs = _cursor.getLong(_cursorIndexOfTotalDurationMs);
            final long _tmpRemainingMs;
            _tmpRemainingMs = _cursor.getLong(_cursorIndexOfRemainingMs);
            final boolean _tmpIsRunning;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRunning);
            _tmpIsRunning = _tmp != 0;
            final boolean _tmpIsPaused;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsPaused);
            _tmpIsPaused = _tmp_1 != 0;
            final String _tmpSoundUri;
            if (_cursor.isNull(_cursorIndexOfSoundUri)) {
              _tmpSoundUri = null;
            } else {
              _tmpSoundUri = _cursor.getString(_cursorIndexOfSoundUri);
            }
            final SoundType _tmpSoundType;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfSoundType);
            _tmpSoundType = __converters.toSoundType(_tmp_2);
            final boolean _tmpVibrate;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfVibrate);
            _tmpVibrate = _tmp_3 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new Timer(_tmpId,_tmpLabel,_tmpHours,_tmpMinutes,_tmpSeconds,_tmpTotalDurationMs,_tmpRemainingMs,_tmpIsRunning,_tmpIsPaused,_tmpSoundUri,_tmpSoundType,_tmpVibrate,_tmpCreatedAt);
            _result.add(_item);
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
