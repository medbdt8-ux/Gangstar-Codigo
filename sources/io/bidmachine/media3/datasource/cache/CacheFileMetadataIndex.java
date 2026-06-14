package io.bidmachine.media3.datasource.cache;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.WorkerThread;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.database.DatabaseIOException;
import io.bidmachine.media3.database.VersionTable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
final class CacheFileMetadataIndex {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f58354b = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f58355a;

    public CacheFileMetadataIndex(o7.a aVar) {
    }

    private static void a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    private Cursor b() {
        Assertions.checkNotNull(this.f58355a);
        throw null;
    }

    private static String c(String str) {
        return "ExoPlayerCacheFileMetadata" + str;
    }

    @WorkerThread
    public static void delete(o7.a aVar, long j10) throws DatabaseIOException {
        String hexString = Long.toHexString(j10);
        try {
            String strC = c(hexString);
            SQLiteDatabase writableDatabase = aVar.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                VersionTable.removeVersion(writableDatabase, 2, hexString);
                a(writableDatabase, strC);
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e10) {
            throw new DatabaseIOException(e10);
        }
    }

    @WorkerThread
    public Map<String, c> getAll() throws DatabaseIOException {
        try {
            Cursor cursorB = b();
            try {
                HashMap map = new HashMap(cursorB.getCount());
                while (cursorB.moveToNext()) {
                    map.put((String) Assertions.checkNotNull(cursorB.getString(0)), new c(cursorB.getLong(1), cursorB.getLong(2)));
                }
                cursorB.close();
                return map;
            } finally {
            }
        } catch (SQLException e10) {
            throw new DatabaseIOException(e10);
        }
    }

    @WorkerThread
    public void initialize(long j10) throws DatabaseIOException {
        try {
            this.f58355a = c(Long.toHexString(j10));
            throw null;
        } catch (SQLException e10) {
            throw new DatabaseIOException(e10);
        }
    }

    @WorkerThread
    public void remove(String str) throws DatabaseIOException {
        Assertions.checkNotNull(this.f58355a);
        throw null;
    }

    @WorkerThread
    public void removeAll(Set<String> set) throws DatabaseIOException {
        Assertions.checkNotNull(this.f58355a);
        throw null;
    }

    @WorkerThread
    public void set(String str, long j10, long j11) throws DatabaseIOException {
        Assertions.checkNotNull(this.f58355a);
        throw null;
    }
}
