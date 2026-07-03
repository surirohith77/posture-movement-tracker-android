package com.rohith.posturetracker.data.local.database;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.rohith.posturetracker.data.local.database.entity.PostureEntity;
import java.lang.Class;
import java.lang.Exception;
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
public final class PostureDao_Impl implements PostureDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PostureEntity> __insertionAdapterOfPostureEntity;

  private final SharedSQLiteStatement __preparedStmtOfClearPostures;

  public PostureDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPostureEntity = new EntityInsertionAdapter<PostureEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `postures` (`id`,`timestamp`,`posture`,`deviationScore`,`recommendation`,`sessionId`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PostureEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindString(3, entity.getPosture());
        statement.bindDouble(4, entity.getDeviationScore());
        statement.bindString(5, entity.getRecommendation());
        statement.bindString(6, entity.getSessionId());
      }
    };
    this.__preparedStmtOfClearPostures = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM postures";
        return _query;
      }
    };
  }

  @Override
  public Object insertPosture(final PostureEntity posture,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPostureEntity.insert(posture);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearPostures(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearPostures.acquire();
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
          __preparedStmtOfClearPostures.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PostureEntity>> getPostures() {
    final String _sql = "SELECT * FROM postures ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"postures"}, new Callable<List<PostureEntity>>() {
      @Override
      @NonNull
      public List<PostureEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfPosture = CursorUtil.getColumnIndexOrThrow(_cursor, "posture");
          final int _cursorIndexOfDeviationScore = CursorUtil.getColumnIndexOrThrow(_cursor, "deviationScore");
          final int _cursorIndexOfRecommendation = CursorUtil.getColumnIndexOrThrow(_cursor, "recommendation");
          final int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionId");
          final List<PostureEntity> _result = new ArrayList<PostureEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PostureEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpPosture;
            _tmpPosture = _cursor.getString(_cursorIndexOfPosture);
            final float _tmpDeviationScore;
            _tmpDeviationScore = _cursor.getFloat(_cursorIndexOfDeviationScore);
            final String _tmpRecommendation;
            _tmpRecommendation = _cursor.getString(_cursorIndexOfRecommendation);
            final String _tmpSessionId;
            _tmpSessionId = _cursor.getString(_cursorIndexOfSessionId);
            _item = new PostureEntity(_tmpId,_tmpTimestamp,_tmpPosture,_tmpDeviationScore,_tmpRecommendation,_tmpSessionId);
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
  public Flow<List<PostureEntity>> getPosturesBySession(final String sessionId) {
    final String _sql = "SELECT * FROM postures WHERE sessionId = ? ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, sessionId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"postures"}, new Callable<List<PostureEntity>>() {
      @Override
      @NonNull
      public List<PostureEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfPosture = CursorUtil.getColumnIndexOrThrow(_cursor, "posture");
          final int _cursorIndexOfDeviationScore = CursorUtil.getColumnIndexOrThrow(_cursor, "deviationScore");
          final int _cursorIndexOfRecommendation = CursorUtil.getColumnIndexOrThrow(_cursor, "recommendation");
          final int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionId");
          final List<PostureEntity> _result = new ArrayList<PostureEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PostureEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final String _tmpPosture;
            _tmpPosture = _cursor.getString(_cursorIndexOfPosture);
            final float _tmpDeviationScore;
            _tmpDeviationScore = _cursor.getFloat(_cursorIndexOfDeviationScore);
            final String _tmpRecommendation;
            _tmpRecommendation = _cursor.getString(_cursorIndexOfRecommendation);
            final String _tmpSessionId;
            _tmpSessionId = _cursor.getString(_cursorIndexOfSessionId);
            _item = new PostureEntity(_tmpId,_tmpTimestamp,_tmpPosture,_tmpDeviationScore,_tmpRecommendation,_tmpSessionId);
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
