package com.abanoublotfy.bebocutpro.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.abanoublotfy.bebocutpro.model.AudioTrack;
import com.abanoublotfy.bebocutpro.model.CaptionSegment;
import com.abanoublotfy.bebocutpro.model.CaptionStyle;
import com.abanoublotfy.bebocutpro.model.VideoClip;
import com.abanoublotfy.bebocutpro.model.VideoProject;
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
public final class ProjectDao_Impl implements ProjectDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<VideoProject> __insertionAdapterOfVideoProject;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<VideoProject> __deletionAdapterOfVideoProject;

  private final EntityDeletionOrUpdateAdapter<VideoProject> __updateAdapterOfVideoProject;

  public ProjectDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVideoProject = new EntityInsertionAdapter<VideoProject>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `projects` (`id`,`name`,`dateCreated`,`lastModified`,`durationMs`,`thumbnailPath`,`clips`,`audioTracks`,`captionSegments`,`captionStyle`,`ratio`,`backgroundColor`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VideoProject entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        statement.bindLong(3, entity.getDateCreated());
        statement.bindLong(4, entity.getLastModified());
        statement.bindLong(5, entity.getDurationMs());
        if (entity.getThumbnailPath() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getThumbnailPath());
        }
        final String _tmp = __converters.fromClipList(entity.getClips());
        if (_tmp == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, _tmp);
        }
        final String _tmp_1 = __converters.fromAudioTrackList(entity.getAudioTracks());
        if (_tmp_1 == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, _tmp_1);
        }
        final String _tmp_2 = __converters.fromCaptionSegmentList(entity.getCaptionSegments());
        if (_tmp_2 == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, _tmp_2);
        }
        final String _tmp_3 = __converters.fromCaptionStyle(entity.getCaptionStyle());
        if (_tmp_3 == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, _tmp_3);
        }
        if (entity.getRatio() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getRatio());
        }
        if (entity.getBackgroundColor() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getBackgroundColor());
        }
      }
    };
    this.__deletionAdapterOfVideoProject = new EntityDeletionOrUpdateAdapter<VideoProject>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `projects` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VideoProject entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfVideoProject = new EntityDeletionOrUpdateAdapter<VideoProject>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `projects` SET `id` = ?,`name` = ?,`dateCreated` = ?,`lastModified` = ?,`durationMs` = ?,`thumbnailPath` = ?,`clips` = ?,`audioTracks` = ?,`captionSegments` = ?,`captionStyle` = ?,`ratio` = ?,`backgroundColor` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VideoProject entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        statement.bindLong(3, entity.getDateCreated());
        statement.bindLong(4, entity.getLastModified());
        statement.bindLong(5, entity.getDurationMs());
        if (entity.getThumbnailPath() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getThumbnailPath());
        }
        final String _tmp = __converters.fromClipList(entity.getClips());
        if (_tmp == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, _tmp);
        }
        final String _tmp_1 = __converters.fromAudioTrackList(entity.getAudioTracks());
        if (_tmp_1 == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, _tmp_1);
        }
        final String _tmp_2 = __converters.fromCaptionSegmentList(entity.getCaptionSegments());
        if (_tmp_2 == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, _tmp_2);
        }
        final String _tmp_3 = __converters.fromCaptionStyle(entity.getCaptionStyle());
        if (_tmp_3 == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, _tmp_3);
        }
        if (entity.getRatio() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getRatio());
        }
        if (entity.getBackgroundColor() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getBackgroundColor());
        }
        if (entity.getId() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getId());
        }
      }
    };
  }

  @Override
  public Object insertProject(final VideoProject project,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfVideoProject.insert(project);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteProject(final VideoProject project,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfVideoProject.handle(project);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateProject(final VideoProject project,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfVideoProject.handle(project);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<VideoProject>> getAllProjectsFlow() {
    final String _sql = "SELECT * FROM projects ORDER BY lastModified DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"projects"}, new Callable<List<VideoProject>>() {
      @Override
      @NonNull
      public List<VideoProject> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDateCreated = CursorUtil.getColumnIndexOrThrow(_cursor, "dateCreated");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMs");
          final int _cursorIndexOfThumbnailPath = CursorUtil.getColumnIndexOrThrow(_cursor, "thumbnailPath");
          final int _cursorIndexOfClips = CursorUtil.getColumnIndexOrThrow(_cursor, "clips");
          final int _cursorIndexOfAudioTracks = CursorUtil.getColumnIndexOrThrow(_cursor, "audioTracks");
          final int _cursorIndexOfCaptionSegments = CursorUtil.getColumnIndexOrThrow(_cursor, "captionSegments");
          final int _cursorIndexOfCaptionStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "captionStyle");
          final int _cursorIndexOfRatio = CursorUtil.getColumnIndexOrThrow(_cursor, "ratio");
          final int _cursorIndexOfBackgroundColor = CursorUtil.getColumnIndexOrThrow(_cursor, "backgroundColor");
          final List<VideoProject> _result = new ArrayList<VideoProject>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VideoProject _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final long _tmpDateCreated;
            _tmpDateCreated = _cursor.getLong(_cursorIndexOfDateCreated);
            final long _tmpLastModified;
            _tmpLastModified = _cursor.getLong(_cursorIndexOfLastModified);
            final long _tmpDurationMs;
            _tmpDurationMs = _cursor.getLong(_cursorIndexOfDurationMs);
            final String _tmpThumbnailPath;
            if (_cursor.isNull(_cursorIndexOfThumbnailPath)) {
              _tmpThumbnailPath = null;
            } else {
              _tmpThumbnailPath = _cursor.getString(_cursorIndexOfThumbnailPath);
            }
            final List<VideoClip> _tmpClips;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfClips)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfClips);
            }
            _tmpClips = __converters.toClipList(_tmp);
            final List<AudioTrack> _tmpAudioTracks;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfAudioTracks)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfAudioTracks);
            }
            _tmpAudioTracks = __converters.toAudioTrackList(_tmp_1);
            final List<CaptionSegment> _tmpCaptionSegments;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfCaptionSegments)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfCaptionSegments);
            }
            _tmpCaptionSegments = __converters.toCaptionSegmentList(_tmp_2);
            final CaptionStyle _tmpCaptionStyle;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfCaptionStyle)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfCaptionStyle);
            }
            _tmpCaptionStyle = __converters.toCaptionStyle(_tmp_3);
            final String _tmpRatio;
            if (_cursor.isNull(_cursorIndexOfRatio)) {
              _tmpRatio = null;
            } else {
              _tmpRatio = _cursor.getString(_cursorIndexOfRatio);
            }
            final String _tmpBackgroundColor;
            if (_cursor.isNull(_cursorIndexOfBackgroundColor)) {
              _tmpBackgroundColor = null;
            } else {
              _tmpBackgroundColor = _cursor.getString(_cursorIndexOfBackgroundColor);
            }
            _item = new VideoProject(_tmpId,_tmpName,_tmpDateCreated,_tmpLastModified,_tmpDurationMs,_tmpThumbnailPath,_tmpClips,_tmpAudioTracks,_tmpCaptionSegments,_tmpCaptionStyle,_tmpRatio,_tmpBackgroundColor);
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
  public Object getProjectById(final String projectId,
      final Continuation<? super VideoProject> $completion) {
    final String _sql = "SELECT * FROM projects WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (projectId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, projectId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<VideoProject>() {
      @Override
      @Nullable
      public VideoProject call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDateCreated = CursorUtil.getColumnIndexOrThrow(_cursor, "dateCreated");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfDurationMs = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMs");
          final int _cursorIndexOfThumbnailPath = CursorUtil.getColumnIndexOrThrow(_cursor, "thumbnailPath");
          final int _cursorIndexOfClips = CursorUtil.getColumnIndexOrThrow(_cursor, "clips");
          final int _cursorIndexOfAudioTracks = CursorUtil.getColumnIndexOrThrow(_cursor, "audioTracks");
          final int _cursorIndexOfCaptionSegments = CursorUtil.getColumnIndexOrThrow(_cursor, "captionSegments");
          final int _cursorIndexOfCaptionStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "captionStyle");
          final int _cursorIndexOfRatio = CursorUtil.getColumnIndexOrThrow(_cursor, "ratio");
          final int _cursorIndexOfBackgroundColor = CursorUtil.getColumnIndexOrThrow(_cursor, "backgroundColor");
          final VideoProject _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final long _tmpDateCreated;
            _tmpDateCreated = _cursor.getLong(_cursorIndexOfDateCreated);
            final long _tmpLastModified;
            _tmpLastModified = _cursor.getLong(_cursorIndexOfLastModified);
            final long _tmpDurationMs;
            _tmpDurationMs = _cursor.getLong(_cursorIndexOfDurationMs);
            final String _tmpThumbnailPath;
            if (_cursor.isNull(_cursorIndexOfThumbnailPath)) {
              _tmpThumbnailPath = null;
            } else {
              _tmpThumbnailPath = _cursor.getString(_cursorIndexOfThumbnailPath);
            }
            final List<VideoClip> _tmpClips;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfClips)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfClips);
            }
            _tmpClips = __converters.toClipList(_tmp);
            final List<AudioTrack> _tmpAudioTracks;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfAudioTracks)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfAudioTracks);
            }
            _tmpAudioTracks = __converters.toAudioTrackList(_tmp_1);
            final List<CaptionSegment> _tmpCaptionSegments;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfCaptionSegments)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfCaptionSegments);
            }
            _tmpCaptionSegments = __converters.toCaptionSegmentList(_tmp_2);
            final CaptionStyle _tmpCaptionStyle;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfCaptionStyle)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfCaptionStyle);
            }
            _tmpCaptionStyle = __converters.toCaptionStyle(_tmp_3);
            final String _tmpRatio;
            if (_cursor.isNull(_cursorIndexOfRatio)) {
              _tmpRatio = null;
            } else {
              _tmpRatio = _cursor.getString(_cursorIndexOfRatio);
            }
            final String _tmpBackgroundColor;
            if (_cursor.isNull(_cursorIndexOfBackgroundColor)) {
              _tmpBackgroundColor = null;
            } else {
              _tmpBackgroundColor = _cursor.getString(_cursorIndexOfBackgroundColor);
            }
            _result = new VideoProject(_tmpId,_tmpName,_tmpDateCreated,_tmpLastModified,_tmpDurationMs,_tmpThumbnailPath,_tmpClips,_tmpAudioTracks,_tmpCaptionSegments,_tmpCaptionStyle,_tmpRatio,_tmpBackgroundColor);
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
