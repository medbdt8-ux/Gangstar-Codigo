package com.gameloft.android.ANMP.GloftGGHM;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.gameloft.olplatform.KeyDatabase;

/* JADX INFO: loaded from: classes5.dex */
public class KeyProviderGangstar extends ContentProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f19355b = Uri.parse("content://com.gameloft.android.ANMP.GloftGGHM.KeyProviderGangstar/key");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final UriMatcher f19356c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f19357a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f19356c = uriMatcher;
        uriMatcher.addURI("com.gameloft.android.ANMP.GloftGGHM.KeyProviderGangstar", "key", 1);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        int iMatch = f19356c.match(uri);
        SQLiteDatabase writableDatabase = this.f19357a.getWritableDatabase();
        if (1 == iMatch) {
            int iDelete = writableDatabase.delete(KeyDatabase.TABLE_SHARE, str, strArr);
            getContext().getContentResolver().notifyChange(uri, null);
            return iDelete;
        }
        throw new IllegalArgumentException("Unknown or Invalid URI " + uri);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        if (f19356c.match(uri) != 1) {
            return null;
        }
        return com.gameloft.olplatform.KeyProvider.CONTENT_TYPE;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (f19356c.match(uri) != 1) {
            throw new IllegalArgumentException("Invalid URI for insert");
        }
        long jInsert = this.f19357a.getWritableDatabase().insert(KeyDatabase.TABLE_SHARE, null, contentValues);
        if (jInsert > 0) {
            Uri uriWithAppendedId = ContentUris.withAppendedId(uri, jInsert);
            getContext().getContentResolver().notifyChange(uri, null);
            return uriWithAppendedId;
        }
        throw new SQLException("Failed to insert row into " + uri);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f19357a = new e(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(KeyDatabase.TABLE_SHARE);
        if (1 != f19356c.match(uri)) {
            throw new IllegalArgumentException("Unknown URI");
        }
        Cursor cursorQuery = sQLiteQueryBuilder.query(this.f19357a.getReadableDatabase(), strArr, str, strArr2, null, null, str2);
        cursorQuery.setNotificationUri(getContext().getContentResolver(), uri);
        return cursorQuery;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int iMatch = f19356c.match(uri);
        SQLiteDatabase writableDatabase = this.f19357a.getWritableDatabase();
        if (1 != iMatch) {
            throw new IllegalArgumentException("Unknown URI");
        }
        int iUpdate = writableDatabase.update(KeyDatabase.TABLE_SHARE, contentValues, str, strArr);
        getContext().getContentResolver().notifyChange(uri, null);
        return iUpdate;
    }
}
