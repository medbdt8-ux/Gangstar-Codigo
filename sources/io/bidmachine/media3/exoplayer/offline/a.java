package io.bidmachine.media3.exoplayer.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.share.internal.ShareConstants;
import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.database.DatabaseIOException;
import io.bidmachine.media3.exoplayer.offline.DownloadRequest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f60232e = f(3, 4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f60233f = {"id", "mime_type", ShareConstants.MEDIA_URI, "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f60234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f60235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f60236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f60237d;

    private static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Cursor f60238a;

        @Override // io.bidmachine.media3.exoplayer.offline.d, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f60238a.close();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public int getCount() {
            return this.f60238a.getCount();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public c getDownload() {
            return a.e(this.f60238a);
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public int getPosition() {
            return this.f60238a.getPosition();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public /* bridge */ /* synthetic */ boolean isAfterLast() {
            return super.isAfterLast();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public /* bridge */ /* synthetic */ boolean isBeforeFirst() {
            return super.isBeforeFirst();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public boolean isClosed() {
            return this.f60238a.isClosed();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public /* bridge */ /* synthetic */ boolean isFirst() {
            return super.isFirst();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public /* bridge */ /* synthetic */ boolean isLast() {
            return super.isLast();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public /* bridge */ /* synthetic */ boolean moveToFirst() {
            return super.moveToFirst();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public /* bridge */ /* synthetic */ boolean moveToLast() {
            return super.moveToLast();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public /* bridge */ /* synthetic */ boolean moveToNext() {
            return super.moveToNext();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public boolean moveToPosition(int i10) {
            return this.f60238a.moveToPosition(i10);
        }

        @Override // io.bidmachine.media3.exoplayer.offline.d
        public /* bridge */ /* synthetic */ boolean moveToPrevious() {
            return super.moveToPrevious();
        }

        private b(Cursor cursor) {
            this.f60238a = cursor;
        }
    }

    public a(o7.a aVar) {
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
        synchronized (this.f60236c) {
            try {
                if (!this.f60237d) {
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
    public static c e(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        DownloadRequest.b streamKeys = new DownloadRequest.b((String) Assertions.checkNotNull(cursor.getString(0)), Uri.parse((String) Assertions.checkNotNull(cursor.getString(2)))).setMimeType(cursor.getString(1)).setStreamKeys(b(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest downloadRequestBuild = streamKeys.setKeySetId(blob).setCustomCacheKey(cursor.getString(4)).setData(cursor.getBlob(5)).build();
        p pVar = new p();
        pVar.f60301a = cursor.getLong(13);
        pVar.f60302b = cursor.getFloat(12);
        int i10 = cursor.getInt(6);
        return new c(downloadRequestBuild, i10, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i10 == 4 ? cursor.getInt(11) : 0, pVar);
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

    @Override // io.bidmachine.media3.exoplayer.offline.z, io.bidmachine.media3.exoplayer.offline.k
    @Nullable
    public c getDownload(String str) throws DatabaseIOException {
        c();
        try {
            Cursor cursorD = d("id = ?", new String[]{str});
            try {
                if (cursorD.getCount() == 0) {
                    cursorD.close();
                    return null;
                }
                cursorD.moveToNext();
                c cVarE = e(cursorD);
                cursorD.close();
                return cVarE;
            } finally {
            }
        } catch (SQLiteException e10) {
            throw new DatabaseIOException(e10);
        }
        throw new DatabaseIOException(e10);
    }

    @Override // io.bidmachine.media3.exoplayer.offline.z, io.bidmachine.media3.exoplayer.offline.k
    public d getDownloads(int... iArr) throws DatabaseIOException {
        c();
        return new b(d(f(iArr), null));
    }

    @Override // io.bidmachine.media3.exoplayer.offline.z
    public void putDownload(c cVar) throws DatabaseIOException {
        c();
        throw null;
    }

    @Override // io.bidmachine.media3.exoplayer.offline.z
    public void removeDownload(String str) throws DatabaseIOException {
        c();
        throw null;
    }

    @Override // io.bidmachine.media3.exoplayer.offline.z
    public void setDownloadingStatesToQueued() throws DatabaseIOException {
        c();
        try {
            new ContentValues().put("state", (Integer) 0);
            throw null;
        } catch (SQLException e10) {
            throw new DatabaseIOException(e10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.offline.z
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

    @Override // io.bidmachine.media3.exoplayer.offline.z
    public void setStopReason(int i10) throws DatabaseIOException {
        c();
        try {
            new ContentValues().put(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, Integer.valueOf(i10));
            throw null;
        } catch (SQLException e10) {
            throw new DatabaseIOException(e10);
        }
    }

    public a(o7.a aVar, String str) {
        this.f60234a = str;
        this.f60235b = "ExoPlayerDownloads" + str;
        this.f60236c = new Object();
    }

    @Override // io.bidmachine.media3.exoplayer.offline.z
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
