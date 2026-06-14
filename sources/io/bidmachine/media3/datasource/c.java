package io.bidmachine.media3.datasource;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import com.google.common.base.i;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.google.common.collect.h3;
import com.google.common.io.ByteStreams;
import com.mbridge.msdk.foundation.download.Command;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.HttpDataSource;
import io.bidmachine.media3.datasource.c;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes9.dex */
public class c extends p7.a implements HttpDataSource {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f58315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f58316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f58317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f58318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f58319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HttpDataSource.b f58320j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HttpDataSource.b f58321k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i f58322l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f58323m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private DataSpec f58324n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HttpURLConnection f58325o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InputStream f58326p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f58327q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f58328r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f58329s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f58330t;

    public static final class b implements HttpDataSource.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p7.i f58332b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private i f58333c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f58334d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f58337g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f58338h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f58339i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpDataSource.b f58331a = new HttpDataSource.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f58335e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f58336f = 8000;

        public b setAllowCrossProtocolRedirects(boolean z10) {
            this.f58337g = z10;
            return this;
        }

        public b setConnectTimeoutMs(int i10) {
            this.f58335e = i10;
            return this;
        }

        public b setContentTypePredicate(@Nullable i iVar) {
            this.f58333c = iVar;
            return this;
        }

        public b setCrossProtocolRedirectsForceOriginal(boolean z10) {
            this.f58338h = z10;
            return this;
        }

        @Override // io.bidmachine.media3.datasource.HttpDataSource.a
        public /* bridge */ /* synthetic */ HttpDataSource.a setDefaultRequestProperties(Map map) {
            return setDefaultRequestProperties((Map<String, String>) map);
        }

        public b setKeepPostFor302Redirects(boolean z10) {
            this.f58339i = z10;
            return this;
        }

        public b setReadTimeoutMs(int i10) {
            this.f58336f = i10;
            return this;
        }

        public b setTransferListener(@Nullable p7.i iVar) {
            this.f58332b = iVar;
            return this;
        }

        public b setUserAgent(@Nullable String str) {
            this.f58334d = str;
            return this;
        }

        @Override // io.bidmachine.media3.datasource.HttpDataSource.a
        public b setDefaultRequestProperties(Map<String, String> map) {
            this.f58331a.clearAndSet(map);
            return this;
        }

        @Override // io.bidmachine.media3.datasource.HttpDataSource.a, io.bidmachine.media3.datasource.a.InterfaceC0832a
        public c createDataSource() {
            c cVar = new c(this.f58334d, this.f58335e, this.f58336f, this.f58337g, this.f58338h, this.f58331a, this.f58333c, this.f58339i);
            p7.i iVar = this.f58332b;
            if (iVar != null) {
                cVar.addTransferListener(iVar);
            }
            return cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: io.bidmachine.media3.datasource.c$c, reason: collision with other inner class name */
    static class C0833c extends h3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f58340a;

        public C0833c(Map<String, List<String>> map) {
            this.f58340a = map;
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
            return Sets.filter(super.entrySet(), new i() { // from class: io.bidmachine.media3.datasource.d
                @Override // com.google.common.base.i
                public final boolean apply(Object obj) {
                    return c.C0833c.lambda$entrySet$1((Map.Entry) obj);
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
            return Sets.filter(super.keySet(), new i() { // from class: io.bidmachine.media3.datasource.e
                @Override // com.google.common.base.i
                public final boolean apply(Object obj) {
                    return c.C0833c.lambda$keySet$0((String) obj);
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
            return this.f58340a;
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
        HttpURLConnection httpURLConnection = this.f58325o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                Log.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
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
            if (this.f58315e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f58316f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e10) {
                    throw new HttpDataSource.HttpDataSourceException(e10, dataSpec, 2001, 1);
                }
            }
            throw new HttpDataSource.HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", dataSpec, 2001, 1);
        } catch (MalformedURLException e11) {
            throw new HttpDataSource.HttpDataSourceException(e11, dataSpec, 2001, 1);
        }
    }

    private static boolean g(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection h(DataSpec dataSpec) throws IOException {
        HttpURLConnection httpURLConnectionI;
        URL url = new URL(dataSpec.f58256a.toString());
        int i10 = dataSpec.f58258c;
        byte[] bArr = dataSpec.f58259d;
        long j10 = dataSpec.f58262g;
        long j11 = dataSpec.f58263h;
        boolean zIsFlagSet = dataSpec.isFlagSet(1);
        if (!this.f58315e && !this.f58316f && !this.f58323m) {
            return i(url, i10, bArr, j10, j11, zIsFlagSet, true, dataSpec.f58260e);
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
            httpURLConnectionI = i(urlF, i12, bArr2, j12, j11, zIsFlagSet, false, dataSpec.f58260e);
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
                if (this.f58323m && responseCode == 302) {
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
        HttpURLConnection httpURLConnectionJ = j(url);
        httpURLConnectionJ.setConnectTimeout(this.f58317g);
        httpURLConnectionJ.setReadTimeout(this.f58318h);
        HashMap map2 = new HashMap();
        HttpDataSource.b bVar = this.f58320j;
        if (bVar != null) {
            map2.putAll(bVar.getSnapshot());
        }
        map2.putAll(this.f58321k.getSnapshot());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionJ.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strBuildRangeRequestHeader = HttpUtil.buildRangeRequestHeader(j10, j11);
        if (strBuildRangeRequestHeader != null) {
            httpURLConnectionJ.setRequestProperty(Command.HTTP_HEADER_RANGE, strBuildRangeRequestHeader);
        }
        String str = this.f58319i;
        if (str != null) {
            httpURLConnectionJ.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, str);
        }
        httpURLConnectionJ.setRequestProperty("Accept-Encoding", z10 ? "gzip" : "identity");
        httpURLConnectionJ.setInstanceFollowRedirects(z11);
        httpURLConnectionJ.setDoOutput(bArr != null);
        httpURLConnectionJ.setRequestMethod(DataSpec.getStringForHttpMethod(i10));
        if (bArr != null) {
            httpURLConnectionJ.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionJ.connect();
            OutputStream outputStream = httpURLConnectionJ.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionJ.connect();
        }
        return httpURLConnectionJ;
    }

    private int k(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f58329s;
        if (j10 != -1) {
            long j11 = j10 - this.f58330t;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) Util.castNonNull(this.f58326p)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f58330t += (long) i12;
        a(i12);
        return i12;
    }

    private void l(long j10, DataSpec dataSpec) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int i10 = ((InputStream) Util.castNonNull(this.f58326p)).read(bArr, 0, (int) Math.min(j10, 4096));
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

    @Override // io.bidmachine.media3.datasource.HttpDataSource
    public void clearAllRequestProperties() {
        this.f58321k.clear();
    }

    @Override // io.bidmachine.media3.datasource.HttpDataSource
    public void clearRequestProperty(String str) {
        Assertions.checkNotNull(str);
        this.f58321k.remove(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p7.a, io.bidmachine.media3.datasource.a
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            InputStream inputStream = this.f58326p;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new HttpDataSource.HttpDataSourceException(e10, (DataSpec) Util.castNonNull(this.f58324n), 2000, 3);
                }
            }
        } finally {
            this.f58326p = null;
            e();
            if (this.f58327q) {
                this.f58327q = false;
                b();
            }
            this.f58325o = null;
            this.f58324n = null;
        }
    }

    @Override // io.bidmachine.media3.datasource.HttpDataSource
    public int getResponseCode() {
        int i10;
        if (this.f58325o == null || (i10 = this.f58328r) <= 0) {
            return -1;
        }
        return i10;
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f58325o;
        return httpURLConnection == null ? ImmutableMap.of() : new C0833c(httpURLConnection.getHeaderFields());
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f58325o;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        DataSpec dataSpec = this.f58324n;
        if (dataSpec != null) {
            return dataSpec.f58256a;
        }
        return null;
    }

    HttpURLConnection j(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    @Override // p7.a, io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        byte[] byteArray;
        this.f58324n = dataSpec;
        long j10 = 0;
        this.f58330t = 0L;
        this.f58329s = 0L;
        c(dataSpec);
        try {
            HttpURLConnection httpURLConnectionH = h(dataSpec);
            this.f58325o = httpURLConnectionH;
            this.f58328r = httpURLConnectionH.getResponseCode();
            String responseMessage = httpURLConnectionH.getResponseMessage();
            int i10 = this.f58328r;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionH.getHeaderFields();
                if (this.f58328r == 416) {
                    if (dataSpec.f58262g == HttpUtil.getDocumentSize(httpURLConnectionH.getHeaderField("Content-Range"))) {
                        this.f58327q = true;
                        d(dataSpec);
                        long j11 = dataSpec.f58263h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionH.getErrorStream();
                try {
                    byteArray = errorStream != null ? ByteStreams.toByteArray(errorStream) : Util.f58031f;
                } catch (IOException unused) {
                    byteArray = Util.f58031f;
                }
                byte[] bArr = byteArray;
                e();
                throw new HttpDataSource.InvalidResponseCodeException(this.f58328r, responseMessage, this.f58328r == 416 ? new DataSourceException(2008) : null, headerFields, dataSpec, bArr);
            }
            String contentType = httpURLConnectionH.getContentType();
            i iVar = this.f58322l;
            if (iVar != null && !iVar.apply(contentType)) {
                e();
                throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
            }
            if (this.f58328r == 200) {
                long j12 = dataSpec.f58262g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zG = g(httpURLConnectionH);
            if (zG) {
                this.f58329s = dataSpec.f58263h;
            } else {
                long j13 = dataSpec.f58263h;
                if (j13 != -1) {
                    this.f58329s = j13;
                } else {
                    long contentLength = HttpUtil.getContentLength(httpURLConnectionH.getHeaderField("Content-Length"), httpURLConnectionH.getHeaderField("Content-Range"));
                    this.f58329s = contentLength != -1 ? contentLength - j10 : -1L;
                }
            }
            try {
                this.f58326p = httpURLConnectionH.getInputStream();
                if (zG) {
                    this.f58326p = new GZIPInputStream(this.f58326p);
                }
                this.f58327q = true;
                d(dataSpec);
                try {
                    l(j10, dataSpec);
                    return this.f58329s;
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

    @Override // p7.a, io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws HttpDataSource.HttpDataSourceException {
        try {
            return k(bArr, i10, i11);
        } catch (IOException e10) {
            throw HttpDataSource.HttpDataSourceException.createForIOException(e10, (DataSpec) Util.castNonNull(this.f58324n), 2);
        }
    }

    @Override // io.bidmachine.media3.datasource.HttpDataSource
    public void setRequestProperty(String str, String str2) {
        Assertions.checkNotNull(str);
        Assertions.checkNotNull(str2);
        this.f58321k.set(str, str2);
    }

    private c(String str, int i10, int i11, boolean z10, boolean z11, HttpDataSource.b bVar, i iVar, boolean z12) {
        super(true);
        this.f58319i = str;
        this.f58317g = i10;
        this.f58318h = i11;
        this.f58315e = z10;
        this.f58316f = z11;
        if (z10 && z11) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f58320j = bVar;
        this.f58322l = iVar;
        this.f58321k = new HttpDataSource.b();
        this.f58323m = z12;
    }
}
