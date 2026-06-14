package com.gameloft.olplatform;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;

/* JADX INFO: loaded from: classes5.dex */
public class KeyProvider extends ContentProvider {
    private static String AUTHORITY = null;
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/mt-key";
    public static Uri CONTENT_URI = null;
    public static final int KEY = 1;
    private static final String KEY_BASE_PATH = "key";
    private static UriMatcher sURIMatcher;
    private KeyDatabase mDB;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        int iMatch = sURIMatcher.match(uri);
        SQLiteDatabase writableDatabase = this.mDB.getWritableDatabase();
        if (1 == iMatch) {
            int iDelete = writableDatabase.delete(KeyDatabase.TABLE_SHARE, str, strArr);
            getContext().getContentResolver().notifyChange(uri, null);
            return iDelete;
        }
        throw new IllegalArgumentException("Unknown or Invalid URI " + uri);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        if (sURIMatcher.match(uri) != 1) {
            return null;
        }
        return CONTENT_TYPE;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (sURIMatcher.match(uri) != 1) {
            throw new IllegalArgumentException("Invalid URI for insert");
        }
        long jInsert = this.mDB.getWritableDatabase().insert(KeyDatabase.TABLE_SHARE, null, contentValues);
        if (jInsert > 0) {
            Uri uriWithAppendedId = ContentUris.withAppendedId(uri, jInsert);
            getContext().getContentResolver().notifyChange(uri, null);
            return uriWithAppendedId;
        }
        throw new SQLException("Failed to insert row into " + uri);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        AUTHORITY = getContext().getPackageName() + ".KeyProvider";
        CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/key");
        UriMatcher uriMatcher = new UriMatcher(-1);
        sURIMatcher = uriMatcher;
        uriMatcher.addURI(AUTHORITY, "key", 1);
        this.mDB = new KeyDatabase(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(KeyDatabase.TABLE_SHARE);
        if (1 != sURIMatcher.match(uri)) {
            throw new IllegalArgumentException("Unknown URI");
        }
        Cursor cursorQuery = sQLiteQueryBuilder.query(this.mDB.getReadableDatabase(), strArr, str, strArr2, null, null, str2);
        cursorQuery.setNotificationUri(getContext().getContentResolver(), uri);
        return cursorQuery;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int iMatch = sURIMatcher.match(uri);
        SQLiteDatabase writableDatabase = this.mDB.getWritableDatabase();
        if (1 != iMatch) {
            throw new IllegalArgumentException("Unknown URI");
        }
        int iUpdate = writableDatabase.update(KeyDatabase.TABLE_SHARE, contentValues, str, strArr);
        getContext().getContentResolver().notifyChange(uri, null);
        return iUpdate;
    }
}
