package io.odeeo.internal.r0;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.download.Command;
import io.odeeo.internal.r0.q;
import io.odeeo.internal.r0.t;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.w0.e3;
import io.odeeo.internal.w0.j1;
import io.odeeo.internal.w0.s0;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes10.dex */
public class q extends e implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f74710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f74711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f74712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f74713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final t.f f74714i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t.f f74715j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f74716k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.v0.v<String> f74717l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public m f74718m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public HttpURLConnection f74719n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public InputStream f74720o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f74721p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f74722q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f74723r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f74724s;

    public static final class b implements t.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public b0 f74726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.v0.v<String> f74727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public String f74728d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f74731g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f74732h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t.f f74725a = new t.f();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f74729e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f74730f = 8000;

        public b setAllowCrossProtocolRedirects(boolean z10) {
            this.f74731g = z10;
            return this;
        }

        public b setConnectTimeoutMs(int i10) {
            this.f74729e = i10;
            return this;
        }

        public b setContentTypePredicate(@Nullable io.odeeo.internal.v0.v<String> vVar) {
            this.f74727c = vVar;
            return this;
        }

        @Override // io.odeeo.internal.r0.t.b
        public /* bridge */ /* synthetic */ t.b setDefaultRequestProperties(Map map) {
            return setDefaultRequestProperties((Map<String, String>) map);
        }

        public b setKeepPostFor302Redirects(boolean z10) {
            this.f74732h = z10;
            return this;
        }

        public b setReadTimeoutMs(int i10) {
            this.f74730f = i10;
            return this;
        }

        public b setTransferListener(@Nullable b0 b0Var) {
            this.f74726b = b0Var;
            return this;
        }

        public b setUserAgent(@Nullable String str) {
            this.f74728d = str;
            return this;
        }

        @Override // io.odeeo.internal.r0.t.b
        public final b setDefaultRequestProperties(Map<String, String> map) {
            this.f74725a.clearAndSet(map);
            return this;
        }

        @Override // io.odeeo.internal.r0.t.b, io.odeeo.internal.r0.i.a
        public q createDataSource() {
            q qVar = new q(this.f74728d, this.f74729e, this.f74730f, this.f74731g, this.f74725a, this.f74727c, this.f74732h);
            b0 b0Var = this.f74726b;
            if (b0Var != null) {
                qVar.addTransferListener(b0Var);
            }
            return qVar;
        }
    }

    public static class c extends s0<String, List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<String, List<String>> f74733a;

        public c(Map<String, List<String>> map) {
            this.f74733a = map;
        }

        public static /* synthetic */ boolean a(String str) {
            return str != null;
        }

        @Override // io.odeeo.internal.w0.s0, java.util.Map
        public boolean containsKey(@Nullable Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // io.odeeo.internal.w0.s0, java.util.Map
        public boolean containsValue(@Nullable Object obj) {
            return super.a(obj);
        }

        @Override // io.odeeo.internal.w0.s0, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return e3.filter(super.entrySet(), new io.odeeo.internal.v0.v() { // from class: xb.g
                @Override // io.odeeo.internal.v0.v
                public final boolean apply(Object obj) {
                    return q.c.a((Map.Entry) obj);
                }
            });
        }

        @Override // io.odeeo.internal.w0.s0, java.util.Map
        public boolean equals(@Nullable Object obj) {
            return obj != null && super.b(obj);
        }

        @Override // io.odeeo.internal.w0.s0, java.util.Map
        public int hashCode() {
            return super.b();
        }

        @Override // io.odeeo.internal.w0.s0, java.util.Map
        public boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey(null);
        }

        @Override // io.odeeo.internal.w0.s0, java.util.Map
        public Set<String> keySet() {
            return e3.filter(super.keySet(), new io.odeeo.internal.v0.v() { // from class: xb.h
                @Override // io.odeeo.internal.v0.v
                public final boolean apply(Object obj) {
                    return q.c.a((String) obj);
                }
            });
        }

        @Override // io.odeeo.internal.w0.s0, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }

        @Override // io.odeeo.internal.w0.s0, io.odeeo.internal.w0.x0
        /* JADX INFO: renamed from: a */
        public Map<String, List<String>> delegate() {
            return this.f74733a;
        }

        @Override // io.odeeo.internal.w0.s0, java.util.Map
        @Nullable
        public List<String> get(@Nullable Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        public static /* synthetic */ boolean a(Map.Entry entry) {
            return entry.getKey() != null;
        }
    }

    public final HttpURLConnection a(URL url, int i10, @Nullable byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionA = a(url);
        httpURLConnectionA.setConnectTimeout(this.f74711f);
        httpURLConnectionA.setReadTimeout(this.f74712g);
        HashMap map2 = new HashMap();
        t.f fVar = this.f74714i;
        if (fVar != null) {
            map2.putAll(fVar.getSnapshot());
        }
        map2.putAll(this.f74715j.getSnapshot());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionA.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strBuildRangeRequestHeader = u.buildRangeRequestHeader(j10, j11);
        if (strBuildRangeRequestHeader != null) {
            httpURLConnectionA.setRequestProperty(Command.HTTP_HEADER_RANGE, strBuildRangeRequestHeader);
        }
        String str = this.f74713h;
        if (str != null) {
            httpURLConnectionA.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, str);
        }
        httpURLConnectionA.setRequestProperty("Accept-Encoding", z10 ? "gzip" : "identity");
        httpURLConnectionA.setInstanceFollowRedirects(z11);
        httpURLConnectionA.setDoOutput(bArr != null);
        httpURLConnectionA.setRequestMethod(m.getStringForHttpMethod(i10));
        if (bArr != null) {
            httpURLConnectionA.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionA.connect();
            OutputStream outputStream = httpURLConnectionA.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionA.connect();
        }
        return httpURLConnectionA;
    }

    public final void b() {
        HttpURLConnection httpURLConnection = this.f74719n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                io.odeeo.internal.s0.p.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
            this.f74719n = null;
        }
    }

    public final HttpURLConnection c(m mVar) throws IOException {
        HttpURLConnection httpURLConnectionA;
        URL url = new URL(mVar.f74640a.toString());
        int i10 = mVar.f74642c;
        byte[] bArr = mVar.f74643d;
        long j10 = mVar.f74646g;
        long j11 = mVar.f74647h;
        boolean zIsFlagSet = mVar.isFlagSet(1);
        if (!this.f74710e && !this.f74716k) {
            return a(url, i10, bArr, j10, j11, zIsFlagSet, true, mVar.f74644e);
        }
        int i11 = 0;
        URL urlA = url;
        int i12 = i10;
        byte[] bArr2 = bArr;
        while (true) {
            int i13 = i11 + 1;
            if (i11 > 20) {
                throw new t.c(new NoRouteToHostException("Too many redirects: " + i13), mVar, 2001, 1);
            }
            long j12 = j10;
            long j13 = j10;
            int i14 = i12;
            URL url2 = urlA;
            long j14 = j11;
            httpURLConnectionA = a(urlA, i12, bArr2, j12, j11, zIsFlagSet, false, mVar.f74644e);
            int responseCode = httpURLConnectionA.getResponseCode();
            String headerField = httpURLConnectionA.getHeaderField("Location");
            if ((i14 == 1 || i14 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionA.disconnect();
                urlA = a(url2, headerField, mVar);
                i12 = i14;
            } else {
                if (i14 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionA.disconnect();
                if (this.f74716k && responseCode == 302) {
                    i12 = i14;
                } else {
                    bArr2 = null;
                    i12 = 1;
                }
                urlA = a(url2, headerField, mVar);
            }
            i11 = i13;
            j10 = j13;
            j11 = j14;
        }
        return httpURLConnectionA;
    }

    @Override // io.odeeo.internal.r0.t
    public void clearAllRequestProperties() {
        this.f74715j.clear();
    }

    @Override // io.odeeo.internal.r0.t
    public void clearRequestProperty(String str) {
        io.odeeo.internal.s0.a.checkNotNull(str);
        this.f74715j.remove(str);
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public void close() throws t.c {
        try {
            InputStream inputStream = this.f74720o;
            if (inputStream != null) {
                long j10 = this.f74723r;
                long j11 = -1;
                if (j10 != -1) {
                    j11 = j10 - this.f74724s;
                }
                a(this.f74719n, j11);
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new t.c(e10, (m) g0.castNonNull(this.f74718m), 2000, 3);
                }
            }
        } finally {
            this.f74720o = null;
            b();
            if (this.f74721p) {
                this.f74721p = false;
                a();
            }
        }
    }

    @Override // io.odeeo.internal.r0.t
    public int getResponseCode() {
        int i10;
        if (this.f74719n == null || (i10 = this.f74722q) <= 0) {
            return -1;
        }
        return i10;
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f74719n;
        return httpURLConnection == null ? j1.of() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    @Nullable
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f74719n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // io.odeeo.internal.r0.e, io.odeeo.internal.r0.i
    public long open(m mVar) throws t.c {
        byte[] byteArray;
        this.f74718m = mVar;
        long j10 = 0;
        this.f74724s = 0L;
        this.f74723r = 0L;
        a(mVar);
        try {
            HttpURLConnection httpURLConnectionC = c(mVar);
            this.f74719n = httpURLConnectionC;
            this.f74722q = httpURLConnectionC.getResponseCode();
            String responseMessage = httpURLConnectionC.getResponseMessage();
            int i10 = this.f74722q;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionC.getHeaderFields();
                if (this.f74722q == 416) {
                    if (mVar.f74646g == u.getDocumentSize(httpURLConnectionC.getHeaderField("Content-Range"))) {
                        this.f74721p = true;
                        b(mVar);
                        long j11 = mVar.f74647h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionC.getErrorStream();
                try {
                    byteArray = errorStream != null ? g0.toByteArray(errorStream) : g0.f74886f;
                } catch (IOException unused) {
                    byteArray = g0.f74886f;
                }
                byte[] bArr = byteArray;
                b();
                throw new t.e(this.f74722q, responseMessage, this.f74722q == 416 ? new j(2008) : null, headerFields, mVar, bArr);
            }
            String contentType = httpURLConnectionC.getContentType();
            io.odeeo.internal.v0.v<String> vVar = this.f74717l;
            if (vVar != null && !vVar.apply(contentType)) {
                b();
                throw new t.d(contentType, mVar);
            }
            if (this.f74722q == 200) {
                long j12 = mVar.f74646g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zA = a(httpURLConnectionC);
            if (zA) {
                this.f74723r = mVar.f74647h;
            } else {
                long j13 = mVar.f74647h;
                if (j13 != -1) {
                    this.f74723r = j13;
                } else {
                    long contentLength = u.getContentLength(httpURLConnectionC.getHeaderField("Content-Length"), httpURLConnectionC.getHeaderField("Content-Range"));
                    this.f74723r = contentLength != -1 ? contentLength - j10 : -1L;
                }
            }
            try {
                this.f74720o = httpURLConnectionC.getInputStream();
                if (zA) {
                    this.f74720o = new GZIPInputStream(this.f74720o);
                }
                this.f74721p = true;
                b(mVar);
                try {
                    a(j10, mVar);
                    return this.f74723r;
                } catch (IOException e10) {
                    b();
                    if (e10 instanceof t.c) {
                        throw ((t.c) e10);
                    }
                    throw new t.c(e10, mVar, 2000, 1);
                }
            } catch (IOException e11) {
                b();
                throw new t.c(e11, mVar, 2000, 1);
            }
        } catch (IOException e12) {
            b();
            throw t.c.createForIOException(e12, mVar, 1);
        }
    }

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws t.c {
        try {
            return a(bArr, i10, i11);
        } catch (IOException e10) {
            throw t.c.createForIOException(e10, (m) g0.castNonNull(this.f74718m), 2);
        }
    }

    @Deprecated
    public void setContentTypePredicate(@Nullable io.odeeo.internal.v0.v<String> vVar) {
        this.f74717l = vVar;
    }

    @Override // io.odeeo.internal.r0.t
    public void setRequestProperty(String str, String str2) {
        io.odeeo.internal.s0.a.checkNotNull(str);
        io.odeeo.internal.s0.a.checkNotNull(str2);
        this.f74715j.set(str, str2);
    }

    @Deprecated
    public q() {
        this(null, 8000, 8000);
    }

    @Deprecated
    public q(@Nullable String str) {
        this(str, 8000, 8000);
    }

    @Deprecated
    public q(@Nullable String str, int i10, int i11) {
        this(str, i10, i11, false, null);
    }

    @Deprecated
    public q(@Nullable String str, int i10, int i11, boolean z10, @Nullable t.f fVar) {
        this(str, i10, i11, z10, fVar, null, false);
    }

    public q(@Nullable String str, int i10, int i11, boolean z10, @Nullable t.f fVar, @Nullable io.odeeo.internal.v0.v<String> vVar, boolean z11) {
        super(true);
        this.f74713h = str;
        this.f74711f = i10;
        this.f74712g = i11;
        this.f74710e = z10;
        this.f74714i = fVar;
        this.f74717l = vVar;
        this.f74715j = new t.f();
        this.f74716k = z11;
    }

    @VisibleForTesting
    public HttpURLConnection a(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    public final URL a(URL url, @Nullable String str, m mVar) throws t.c {
        if (str != null) {
            try {
                URL url2 = new URL(url, str);
                String protocol = url2.getProtocol();
                if (!"https".equals(protocol) && !ProxyConfig.MATCH_HTTP.equals(protocol)) {
                    throw new t.c("Unsupported protocol redirect: " + protocol, mVar, 2001, 1);
                }
                if (this.f74710e || protocol.equals(url.getProtocol())) {
                    return url2;
                }
                throw new t.c("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", mVar, 2001, 1);
            } catch (MalformedURLException e10) {
                throw new t.c(e10, mVar, 2001, 1);
            }
        }
        throw new t.c("Null location redirect", mVar, 2001, 1);
    }

    public final void a(long j10, m mVar) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int i10 = ((InputStream) g0.castNonNull(this.f74720o)).read(bArr, 0, (int) Math.min(j10, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new t.c(new InterruptedIOException(), mVar, 2000, 1);
            }
            if (i10 != -1) {
                j10 -= (long) i10;
                a(i10);
            } else {
                throw new t.c(mVar, 2008, 1);
            }
        }
    }

    public final int a(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f74723r;
        if (j10 != -1) {
            long j11 = j10 - this.f74724s;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) g0.castNonNull(this.f74720o)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f74724s += (long) i12;
        a(i12);
        return i12;
    }

    public static void a(@Nullable HttpURLConnection httpURLConnection, long j10) {
        int i10;
        if (httpURLConnection == null || (i10 = g0.f74881a) < 19 || i10 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j10 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j10 <= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) io.odeeo.internal.s0.a.checkNotNull(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    public static boolean a(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }
}
