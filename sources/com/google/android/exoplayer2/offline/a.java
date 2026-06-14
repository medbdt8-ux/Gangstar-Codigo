package com.google.android.exoplayer2.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.share.internal.ShareConstants;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.List;
import v2.m;
import v2.p;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f23430e = f(3, 4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f23431f = {"id", "mime_type", ShareConstants.MEDIA_URI, "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f23434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23435d;

    private static final class b implements v2.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Cursor f23436a;

        @Override // v2.b, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f23436a.close();
        }

        @Override // v2.b
        public int getCount() {
            return this.f23436a.getCount();
        }

        @Override // v2.b
        public com.google.android.exoplayer2.offline.b getDownload() {
            return a.e(this.f23436a);
        }

        @Override // v2.b
        public int getPosition() {
            return this.f23436a.getPosition();
        }

        @Override // v2.b
        public /* bridge */ /* synthetic */ boolean isAfterLast() {
            return super.isAfterLast();
        }

        @Override // v2.b
        public /* bridge */ /* synthetic */ boolean isBeforeFirst() {
            return super.isBeforeFirst();
        }

        @Override // v2.b
        public boolean isClosed() {
            return this.f23436a.isClosed();
        }

        @Override // v2.b
        public /* bridge */ /* synthetic */ boolean isFirst() {
            return super.isFirst();
        }

        @Override // v2.b
        public /* bridge */ /* synthetic */ boolean isLast() {
            return super.isLast();
        }

        @Override // v2.b
        public /* bridge */ /* synthetic */ boolean moveToFirst() {
            return super.moveToFirst();
        }

        @Override // v2.b
        public /* bridge */ /* synthetic */ boolean moveToLast() {
            return super.moveToLast();
        }

        @Override // v2.b
        public /* bridge */ /* synthetic */ boolean moveToNext() {
            return super.moveToNext();
        }

        @Override // v2.b
        public boolean moveToPosition(int i10) {
            return this.f23436a.moveToPosition(i10);
        }

        @Override // v2.b
        public /* bridge */ /* synthetic */ boolean moveToPrevious() {
            return super.moveToPrevious();
        }

        private b(Cursor cursor) {
            this.f23436a = cursor;
        }
    }

    public a(j2.a aVar) {
        this(aVar, "");
    }

    private static List b(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : Util.split(str, ",")) {
            String[] strArrSplit = Util.split(str2, "\\.");
            Assertions.checkState(strArrSplit.length == 3);
            arrayList.add(new StreamKey(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2])));
        }
        return arrayList;
    }

    private void c() {
        synchronized (this.f23434c) {
            try {
                if (!this.f23435d) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Cursor d(String str, String[] strArr) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.android.exoplayer2.offline.b e(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        DownloadRequest.b streamKeys = new DownloadRequest.b((String) Assertions.checkNotNull(cursor.getString(0)), Uri.parse((String) Assertions.checkNotNull(cursor.getString(2)))).setMimeType(cursor.getString(1)).setStreamKeys(b(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest downloadRequestBuild = streamKeys.setKeySetId(blob).setCustomCacheKey(cursor.getString(4)).setData(cursor.getBlob(5)).build();
        m mVar = new m();
        mVar.f82835a = cursor.getLong(13);
        mVar.f82836b = cursor.getFloat(12);
        int i10 = cursor.getInt(6);
        return new com.google.android.exoplayer2.offline.b(downloadRequestBuild, i10, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i10 == 4 ? cursor.getInt(11) : 0, mVar);
    }

    private static String f(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("state");
        sb2.append(" IN (");
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            sb2.append(iArr[i10]);
        }
        sb2.append(')');
        return sb2.toString();
    }

    @Override // v2.p, v2.j
    @Nullable
    public com.google.android.exoplayer2.offline.b getDownload(String str) throws DatabaseIOException {
        c();
        try {
            Cursor cursorD = d("id = ?", new String[]{str});
            try {
                if (cursorD.getCount() == 0) {
                    cursorD.close();
                    return null;
                }
                cursorD.moveToNext();
                com.google.android.exoplayer2.offline.b bVarE = e(cursorD);
                cursorD.close();
                return bVarE;
            } finally {
            }
        } catch (SQLiteException e10) {
            throw new DatabaseIOException(e10);
        }
        throw new DatabaseIOException(e10);
    }

    @Override // v2.p, v2.j
    public v2.b getDownloads(int... iArr) throws DatabaseIOException {
        c();
        return new b(d(f(iArr), null));
    }

    @Override // v2.p
    public void putDownload(com.google.android.exoplayer2.offline.b bVar) throws DatabaseIOException {
        c();
        throw null;
    }

    @Override // v2.p
    public void removeDownload(String str) throws DatabaseIOException {
        c();
        throw null;
    }

    @Override // v2.p
    public void setDownloadingStatesToQueued() throws DatabaseIOException {
        c();
        try {
            new ContentValues().put("state", (Integer) 0);
            throw null;
        } catch (SQLException e10) {
            throw new DatabaseIOException(e10);
        }
    }

    @Override // v2.p
    public void setStatesToRemoving() throws DatabaseIOException {
        c();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            throw null;
        } catch (SQLException e10) {
            throw new DatabaseIOException(e10);
        }
    }

    @Override // v2.p
    public void setStopReason(int i10) throws DatabaseIOException {
        c();
        try {
            new ContentValues().put(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, Integer.valueOf(i10));
            throw null;
        } catch (SQLException e10) {
            throw new DatabaseIOException(e10);
        }
    }

    public a(j2.a aVar, String str) {
        this.f23432a = str;
        this.f23433b = "ExoPlayerDownloads" + str;
        this.f23434c = new Object();
    }

    @Override // v2.p
    public void setStopReason(String str, int i10) throws DatabaseIOException {
        c();
        try {
            new ContentValues().put(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, Integer.valueOf(i10));
            throw null;
        } catch (SQLException e10) {
            throw new DatabaseIOException(e10);
        }
    }
}
