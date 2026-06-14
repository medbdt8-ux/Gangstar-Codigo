package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import f3.r;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface HttpDataSource extends c {

    public static final class CleartextNotPermittedException extends HttpDataSourceException {
        public CleartextNotPermittedException(IOException iOException, DataSpec dataSpec) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, dataSpec, 2007, 1);
        }
    }

    public static class HttpDataSourceException extends DataSourceException {
        public final DataSpec dataSpec;
        public final int type;

        @Deprecated
        public HttpDataSourceException(DataSpec dataSpec, int i10) {
            this(dataSpec, 2000, i10);
        }

        private static int a(int i10, int i11) {
            if (i10 == 2000 && i11 == 1) {
                return 2001;
            }
            return i10;
        }

        public static HttpDataSourceException createForIOException(IOException iOException, DataSpec dataSpec, int i10) {
            String message = iOException.getMessage();
            int i11 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !Ascii.toLowerCase(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
            return i11 == 2007 ? new CleartextNotPermittedException(iOException, dataSpec) : new HttpDataSourceException(iOException, dataSpec, i11, i10);
        }

        public HttpDataSourceException(DataSpec dataSpec, int i10, int i11) {
            super(a(i10, i11));
            this.dataSpec = dataSpec;
            this.type = i11;
        }

        @Deprecated
        public HttpDataSourceException(String str, DataSpec dataSpec, int i10) {
            this(str, dataSpec, 2000, i10);
        }

        public HttpDataSourceException(String str, DataSpec dataSpec, int i10, int i11) {
            super(str, a(i10, i11));
            this.dataSpec = dataSpec;
            this.type = i11;
        }

        @Deprecated
        public HttpDataSourceException(IOException iOException, DataSpec dataSpec, int i10) {
            this(iOException, dataSpec, 2000, i10);
        }

        public HttpDataSourceException(IOException iOException, DataSpec dataSpec, int i10, int i11) {
            super(iOException, a(i10, i11));
            this.dataSpec = dataSpec;
            this.type = i11;
        }

        @Deprecated
        public HttpDataSourceException(String str, IOException iOException, DataSpec dataSpec, int i10) {
            this(str, iOException, dataSpec, 2000, i10);
        }

        public HttpDataSourceException(String str, @Nullable IOException iOException, DataSpec dataSpec, int i10, int i11) {
            super(str, iOException, a(i10, i11));
            this.dataSpec = dataSpec;
            this.type = i11;
        }
    }

    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        public InvalidContentTypeException(String str, DataSpec dataSpec) {
            super("Invalid content type: " + str, dataSpec, 2003, 1);
            this.contentType = str;
        }
    }

    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map<String, List<String>> headerFields;
        public final byte[] responseBody;
        public final int responseCode;

        @Nullable
        public final String responseMessage;

        @Deprecated
        public InvalidResponseCodeException(int i10, Map<String, List<String>> map, DataSpec dataSpec) {
            this(i10, null, null, map, dataSpec, Util.f25292f);
        }

        @Deprecated
        public InvalidResponseCodeException(int i10, @Nullable String str, Map<String, List<String>> map, DataSpec dataSpec) {
            this(i10, str, null, map, dataSpec, Util.f25292f);
        }

        public InvalidResponseCodeException(int i10, @Nullable String str, @Nullable IOException iOException, Map<String, List<String>> map, DataSpec dataSpec, byte[] bArr) {
            super("Response code: " + i10, iOException, dataSpec, 2004, 1);
            this.responseCode = i10;
            this.responseMessage = str;
            this.headerFields = map;
            this.responseBody = bArr;
        }
    }

    public interface a extends c.a {
        @Override // com.google.android.exoplayer2.upstream.c.a
        HttpDataSource createDataSource();

        a setDefaultRequestProperties(Map<String, String> map);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    /* synthetic */ void addTransferListener(r rVar);

    void clearAllRequestProperties();

    void clearRequestProperty(String str);

    @Override // com.google.android.exoplayer2.upstream.c
    void close() throws HttpDataSourceException;

    int getResponseCode();

    @Override // com.google.android.exoplayer2.upstream.c
    Map<String, List<String>> getResponseHeaders();

    @Override // com.google.android.exoplayer2.upstream.c
    @Nullable
    /* synthetic */ Uri getUri();

    @Override // com.google.android.exoplayer2.upstream.c
    long open(DataSpec dataSpec) throws HttpDataSourceException;

    @Override // com.google.android.exoplayer2.upstream.c, f3.d
    int read(byte[] bArr, int i10, int i11) throws HttpDataSourceException;

    void setRequestProperty(String str, String str2);

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f24984a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f24985b;

        public synchronized void clear() {
            this.f24985b = null;
            this.f24984a.clear();
        }

        public synchronized void clearAndSet(Map<String, String> map) {
            this.f24985b = null;
            this.f24984a.clear();
            this.f24984a.putAll(map);
        }

        public synchronized Map<String, String> getSnapshot() {
            try {
                if (this.f24985b == null) {
                    this.f24985b = Collections.unmodifiableMap(new HashMap(this.f24984a));
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f24985b;
        }

        public synchronized void remove(String str) {
            this.f24985b = null;
            this.f24984a.remove(str);
        }

        public synchronized void set(String str, String str2) {
            this.f24985b = null;
            this.f24984a.put(str, str2);
        }

        public synchronized void set(Map<String, String> map) {
            this.f24985b = null;
            this.f24984a.putAll(map);
        }
    }
}
