package io.odeeo.internal.r0;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.odeeo.internal.r0.i;
import io.odeeo.internal.s0.g0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public interface t extends i {

    public static final class a extends c {
        public a(IOException iOException, m mVar) {
            super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, mVar, 2007, 1);
        }
    }

    public interface b extends i.a {
        @Override // io.odeeo.internal.r0.i.a
        t createDataSource();

        b setDefaultRequestProperties(Map<String, String> map);
    }

    public static class c extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m f74739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f74740c;

        @Deprecated
        public c(m mVar, int i10) {
            this(mVar, 2000, i10);
        }

        public static int a(int i10, int i11) {
            if (i10 == 2000 && i11 == 1) {
                return 2001;
            }
            return i10;
        }

        public static c createForIOException(IOException iOException, m mVar, int i10) {
            String message = iOException.getMessage();
            int i11 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !io.odeeo.internal.v0.c.toLowerCase(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
            return i11 == 2007 ? new a(iOException, mVar) : new c(iOException, mVar, i11, i10);
        }

        public c(m mVar, int i10, int i11) {
            super(a(i10, i11));
            this.f74739b = mVar;
            this.f74740c = i11;
        }

        @Deprecated
        public c(String str, m mVar, int i10) {
            this(str, mVar, 2000, i10);
        }

        public c(String str, m mVar, int i10, int i11) {
            super(str, a(i10, i11));
            this.f74739b = mVar;
            this.f74740c = i11;
        }

        @Deprecated
        public c(IOException iOException, m mVar, int i10) {
            this(iOException, mVar, 2000, i10);
        }

        public c(IOException iOException, m mVar, int i10, int i11) {
            super(iOException, a(i10, i11));
            this.f74739b = mVar;
            this.f74740c = i11;
        }

        @Deprecated
        public c(String str, IOException iOException, m mVar, int i10) {
            this(str, iOException, mVar, 2000, i10);
        }

        public c(String str, @Nullable IOException iOException, m mVar, int i10, int i11) {
            super(str, iOException, a(i10, i11));
            this.f74739b = mVar;
            this.f74740c = i11;
        }
    }

    public static final class d extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f74741d;

        public d(String str, m mVar) {
            super("Invalid content type: " + str, mVar, 2003, 1);
            this.f74741d = str;
        }
    }

    public static final class e extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f74742d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final String f74743e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Map<String, List<String>> f74744f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f74745g;

        @Deprecated
        public e(int i10, Map<String, List<String>> map, m mVar) {
            this(i10, null, null, map, mVar, g0.f74886f);
        }

        @Deprecated
        public e(int i10, @Nullable String str, Map<String, List<String>> map, m mVar) {
            this(i10, str, null, map, mVar, g0.f74886f);
        }

        public e(int i10, @Nullable String str, @Nullable IOException iOException, Map<String, List<String>> map, m mVar, byte[] bArr) {
            super("Response code: " + i10, iOException, mVar, 2004, 1);
            this.f74742d = i10;
            this.f74743e = str;
            this.f74744f = map;
            this.f74745g = bArr;
        }
    }

    @Override // io.odeeo.internal.r0.i
    /* synthetic */ void addTransferListener(b0 b0Var);

    void clearAllRequestProperties();

    void clearRequestProperty(String str);

    @Override // io.odeeo.internal.r0.i
    void close() throws c;

    int getResponseCode();

    @Override // io.odeeo.internal.r0.i
    Map<String, List<String>> getResponseHeaders();

    @Override // io.odeeo.internal.r0.i
    @Nullable
    /* synthetic */ Uri getUri();

    @Override // io.odeeo.internal.r0.i
    long open(m mVar) throws c;

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    int read(byte[] bArr, int i10, int i11) throws c;

    void setRequestProperty(String str, String str2);

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<String, String> f74746a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Map<String, String> f74747b;

        public synchronized void clear() {
            this.f74747b = null;
            this.f74746a.clear();
        }

        public synchronized void clearAndSet(Map<String, String> map) {
            this.f74747b = null;
            this.f74746a.clear();
            this.f74746a.putAll(map);
        }

        public synchronized Map<String, String> getSnapshot() {
            try {
                if (this.f74747b == null) {
                    this.f74747b = Collections.unmodifiableMap(new HashMap(this.f74746a));
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f74747b;
        }

        public synchronized void remove(String str) {
            this.f74747b = null;
            this.f74746a.remove(str);
        }

        public synchronized void set(String str, String str2) {
            this.f74747b = null;
            this.f74746a.put(str, str2);
        }

        public synchronized void set(Map<String, String> map) {
            this.f74747b = null;
            this.f74746a.putAll(map);
        }
    }
}
