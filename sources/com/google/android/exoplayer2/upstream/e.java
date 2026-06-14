package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.e;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.google.common.collect.h3;
import com.mbridge.msdk.foundation.download.Command;
import f3.r;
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

/* JADX INFO: loaded from: classes5.dex */
public class e extends f3.c implements HttpDataSource {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f25160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f25161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f25162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f25163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HttpDataSource.b f25164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HttpDataSource.b f25165j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f25166k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.common.base.i f25167l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private DataSpec f25168m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private HttpURLConnection f25169n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private InputStream f25170o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f25171p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f25172q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f25173r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f25174s;

    public static final class b implements HttpDataSource.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private r f25176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.common.base.i f25177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f25178d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f25181g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f25182h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpDataSource.b f25175a = new HttpDataSource.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f25179e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f25180f = 8000;

        public b setAllowCrossProtocolRedirects(boolean z10) {
            this.f25181g = z10;
            return this;
        }

        public b setConnectTimeoutMs(int i10) {
            this.f25179e = i10;
            return this;
        }

        public b setContentTypePredicate(@Nullable com.google.common.base.i iVar) {
            this.f25177c = iVar;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.a
        public /* bridge */ /* synthetic */ HttpDataSource.a setDefaultRequestProperties(Map map) {
            return setDefaultRequestProperties((Map<String, String>) map);
        }

        public b setKeepPostFor302Redirects(boolean z10) {
            this.f25182h = z10;
            return this;
        }

        public b setReadTimeoutMs(int i10) {
            this.f25180f = i10;
            return this;
        }

        public b setTransferListener(@Nullable r rVar) {
            this.f25176b = rVar;
            return this;
        }

        public b setUserAgent(@Nullable String str) {
            this.f25178d = str;
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.a
        public final b setDefaultRequestProperties(Map<String, String> map) {
            this.f25175a.clearAndSet(map);
            return this;
        }

        @Override // com.google.android.exoplayer2.upstream.HttpDataSource.a, com.google.android.exoplayer2.upstream.c.a
        public e createDataSource() {
            e eVar = new e(this.f25178d, this.f25179e, this.f25180f, this.f25181g, this.f25175a, this.f25177c, this.f25182h);
            r rVar = this.f25176b;
            if (rVar != null) {
                eVar.addTransferListener(rVar);
            }
            return eVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends h3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f25183a;

        public c(Map<String, List<String>> map) {
            this.f25183a = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$entrySet$1(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$keySet$0(String str) {
            return str != null;
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public boolean containsKey(@Nullable Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public boolean containsValue(@Nullable Object obj) {
            return super.standardContainsValue(obj);
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return Sets.filter(super.entrySet(), new com.google.common.base.i() { // from class: com.google.android.exoplayer2.upstream.g
                @Override // com.google.common.base.i
                public final boolean apply(Object obj) {
                    return e.c.lambda$entrySet$1((Map.Entry) obj);
                }
            });
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public boolean equals(@Nullable Object obj) {
            return obj != null && super.standardEquals(obj);
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public int hashCode() {
            return super.standardHashCode();
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey(null);
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public Set<String> keySet() {
            return Sets.filter(super.keySet(), new com.google.common.base.i() { // from class: com.google.android.exoplayer2.upstream.f
                @Override // com.google.common.base.i
                public final boolean apply(Object obj) {
                    return e.c.lambda$keySet$0((String) obj);
                }
            });
        }

        @Override // com.google.common.collect.h3, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: delegate */
        public Map d() {
            return this.f25183a;
        }

        @Override // com.google.common.collect.h3, java.util.Map
        @Nullable
        public List<String> get(@Nullable Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }
    }

    private void e() {
        HttpURLConnection httpURLConnection = this.f25169n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                Log.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
            this.f25169n = null;
        }
    }

    private URL f(URL url, String str, DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource.HttpDataSourceException("Null location redirect", dataSpec, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !ProxyConfig.MATCH_HTTP.equals(protocol)) {
                throw new HttpDataSource.HttpDataSourceException("Unsupported protocol redirect: " + protocol, dataSpec, 2001, 1);
            }
            if (this.f25160e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new HttpDataSource.HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", dataSpec, 2001, 1);
        } catch (MalformedURLException e10) {
            throw new HttpDataSource.HttpDataSourceException(e10, dataSpec, 2001, 1);
        }
    }

    private static boolean g(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection h(DataSpec dataSpec) throws IOException {
        HttpURLConnection httpURLConnectionI;
        URL url = new URL(dataSpec.f24931a.toString());
        int i10 = dataSpec.f24933c;
        byte[] bArr = dataSpec.f24934d;
        long j10 = dataSpec.f24937g;
        long j11 = dataSpec.f24938h;
        boolean zIsFlagSet = dataSpec.isFlagSet(1);
        if (!this.f25160e && !this.f25166k) {
            return i(url, i10, bArr, j10, j11, zIsFlagSet, true, dataSpec.f24935e);
        }
        int i11 = 0;
        URL urlF = url;
        int i12 = i10;
        byte[] bArr2 = bArr;
        while (true) {
            int i13 = i11 + 1;
            if (i11 > 20) {
                throw new HttpDataSource.HttpDataSourceException(new NoRouteToHostException("Too many redirects: " + i13), dataSpec, 2001, 1);
            }
            long j12 = j10;
            long j13 = j10;
            int i14 = i12;
            URL url2 = urlF;
            long j14 = j11;
            httpURLConnectionI = i(urlF, i12, bArr2, j12, j11, zIsFlagSet, false, dataSpec.f24935e);
            int responseCode = httpURLConnectionI.getResponseCode();
            String headerField = httpURLConnectionI.getHeaderField("Location");
            if ((i14 == 1 || i14 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionI.disconnect();
                urlF = f(url2, headerField, dataSpec);
                i12 = i14;
            } else {
                if (i14 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionI.disconnect();
                if (this.f25166k && responseCode == 302) {
                    i12 = i14;
                } else {
                    bArr2 = null;
                    i12 = 1;
                }
                urlF = f(url2, headerField, dataSpec);
            }
            i11 = i13;
            j10 = j13;
            j11 = j14;
        }
        return httpURLConnectionI;
    }

    private HttpURLConnection i(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map map) throws IOException {
        HttpURLConnection httpURLConnectionK = k(url);
        httpURLConnectionK.setConnectTimeout(this.f25161f);
        httpURLConnectionK.setReadTimeout(this.f25162g);
        HashMap map2 = new HashMap();
        HttpDataSource.b bVar = this.f25164i;
        if (bVar != null) {
            map2.putAll(bVar.getSnapshot());
        }
        map2.putAll(this.f25165j.getSnapshot());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionK.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strBuildRangeRequestHeader = HttpUtil.buildRangeRequestHeader(j10, j11);
        if (strBuildRangeRequestHeader != null) {
            httpURLConnectionK.setRequestProperty(Command.HTTP_HEADER_RANGE, strBuildRangeRequestHeader);
        }
        String str = this.f25163h;
        if (str != null) {
            httpURLConnectionK.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, str);
        }
        httpURLConnectionK.setRequestProperty("Accept-Encoding", z10 ? "gzip" : "identity");
        httpURLConnectionK.setInstanceFollowRedirects(z11);
        httpURLConnectionK.setDoOutput(bArr != null);
        httpURLConnectionK.setRequestMethod(DataSpec.getStringForHttpMethod(i10));
        if (bArr != null) {
            httpURLConnectionK.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionK.connect();
            OutputStream outputStream = httpURLConnectionK.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionK.connect();
        }
        return httpURLConnectionK;
    }

    private static void j(HttpURLConnection httpURLConnection, long j10) {
        int i10;
        if (httpURLConnection == null || (i10 = Util.f25287a) < 19 || i10 > 20) {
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
                Method declaredMethod = ((Class) Assertions.checkNotNull(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    private int l(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f25173r;
        if (j10 != -1) {
            long j11 = j10 - this.f25174s;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) Util.castNonNull(this.f25170o)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f25174s += (long) i12;
        a(i12);
        return i12;
    }

    private void m(long j10, DataSpec dataSpec) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int i10 = ((InputStream) Util.castNonNull(this.f25170o)).read(bArr, 0, (int) Math.min(j10, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource.HttpDataSourceException(new InterruptedIOException(), dataSpec, 2000, 1);
            }
            if (i10 == -1) {
                throw new HttpDataSource.HttpDataSourceException(dataSpec, 2008, 1);
            }
            j10 -= (long) i10;
            a(i10);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void clearAllRequestProperties() {
        this.f25165j.clear();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void clearRequestProperty(String str) {
        Assertions.checkNotNull(str);
        this.f25165j.remove(str);
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            InputStream inputStream = this.f25170o;
            if (inputStream != null) {
                long j10 = this.f25173r;
                long j11 = -1;
                if (j10 != -1) {
                    j11 = j10 - this.f25174s;
                }
                j(this.f25169n, j11);
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new HttpDataSource.HttpDataSourceException(e10, (DataSpec) Util.castNonNull(this.f25168m), 2000, 3);
                }
            }
        } finally {
            this.f25170o = null;
            e();
            if (this.f25171p) {
                this.f25171p = false;
                b();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public int getResponseCode() {
        int i10;
        if (this.f25169n == null || (i10 = this.f25172q) <= 0) {
            return -1;
        }
        return i10;
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f25169n;
        return httpURLConnection == null ? ImmutableMap.of() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f25169n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    HttpURLConnection k(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        byte[] byteArray;
        this.f25168m = dataSpec;
        long j10 = 0;
        this.f25174s = 0L;
        this.f25173r = 0L;
        c(dataSpec);
        try {
            HttpURLConnection httpURLConnectionH = h(dataSpec);
            this.f25169n = httpURLConnectionH;
            this.f25172q = httpURLConnectionH.getResponseCode();
            String responseMessage = httpURLConnectionH.getResponseMessage();
            int i10 = this.f25172q;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionH.getHeaderFields();
                if (this.f25172q == 416) {
                    if (dataSpec.f24937g == HttpUtil.getDocumentSize(httpURLConnectionH.getHeaderField("Content-Range"))) {
                        this.f25171p = true;
                        d(dataSpec);
                        long j11 = dataSpec.f24938h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionH.getErrorStream();
                try {
                    byteArray = errorStream != null ? Util.toByteArray(errorStream) : Util.f25292f;
                } catch (IOException unused) {
                    byteArray = Util.f25292f;
                }
                byte[] bArr = byteArray;
                e();
                throw new HttpDataSource.InvalidResponseCodeException(this.f25172q, responseMessage, this.f25172q == 416 ? new DataSourceException(2008) : null, headerFields, dataSpec, bArr);
            }
            String contentType = httpURLConnectionH.getContentType();
            com.google.common.base.i iVar = this.f25167l;
            if (iVar != null && !iVar.apply(contentType)) {
                e();
                throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
            }
            if (this.f25172q == 200) {
                long j12 = dataSpec.f24937g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zG = g(httpURLConnectionH);
            if (zG) {
                this.f25173r = dataSpec.f24938h;
            } else {
                long j13 = dataSpec.f24938h;
                if (j13 != -1) {
                    this.f25173r = j13;
                } else {
                    long contentLength = HttpUtil.getContentLength(httpURLConnectionH.getHeaderField("Content-Length"), httpURLConnectionH.getHeaderField("Content-Range"));
                    this.f25173r = contentLength != -1 ? contentLength - j10 : -1L;
                }
            }
            try {
                this.f25170o = httpURLConnectionH.getInputStream();
                if (zG) {
                    this.f25170o = new GZIPInputStream(this.f25170o);
                }
                this.f25171p = true;
                d(dataSpec);
                try {
                    m(j10, dataSpec);
                    return this.f25173r;
                } catch (IOException e10) {
                    e();
                    if (e10 instanceof HttpDataSource.HttpDataSourceException) {
                        throw ((HttpDataSource.HttpDataSourceException) e10);
                    }
                    throw new HttpDataSource.HttpDataSourceException(e10, dataSpec, 2000, 1);
                }
            } catch (IOException e11) {
                e();
                throw new HttpDataSource.HttpDataSourceException(e11, dataSpec, 2000, 1);
            }
        } catch (IOException e12) {
            e();
            throw HttpDataSource.HttpDataSourceException.createForIOException(e12, dataSpec, 1);
        }
    }

    @Override // f3.c, com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws HttpDataSource.HttpDataSourceException {
        try {
            return l(bArr, i10, i11);
        } catch (IOException e10) {
            throw HttpDataSource.HttpDataSourceException.createForIOException(e10, (DataSpec) Util.castNonNull(this.f25168m), 2);
        }
    }

    @Deprecated
    public void setContentTypePredicate(@Nullable com.google.common.base.i iVar) {
        this.f25167l = iVar;
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void setRequestProperty(String str, String str2) {
        Assertions.checkNotNull(str);
        Assertions.checkNotNull(str2);
        this.f25165j.set(str, str2);
    }

    @Deprecated
    public e() {
        this(null, 8000, 8000);
    }

    @Deprecated
    public e(@Nullable String str) {
        this(str, 8000, 8000);
    }

    @Deprecated
    public e(@Nullable String str, int i10, int i11) {
        this(str, i10, i11, false, null);
    }

    @Deprecated
    public e(@Nullable String str, int i10, int i11, boolean z10, @Nullable HttpDataSource.b bVar) {
        this(str, i10, i11, z10, bVar, null, false);
    }

    private e(String str, int i10, int i11, boolean z10, HttpDataSource.b bVar, com.google.common.base.i iVar, boolean z11) {
        super(true);
        this.f25163h = str;
        this.f25161f = i10;
        this.f25162g = i11;
        this.f25160e = z10;
        this.f25164i = bVar;
        this.f25167l = iVar;
        this.f25165j = new HttpDataSource.b();
        this.f25166k = z11;
    }
}
