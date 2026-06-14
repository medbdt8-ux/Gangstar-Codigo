package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.download.Command;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f17993o = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AtomicReference f17994p = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f17999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f18000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f18001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HttpURLConnection f18002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InputStream f18003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f18004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f18005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f18006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f18007m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f18008n;

    public p(String str, m mVar, int i10, int i11, boolean z10, w wVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f17998d = str;
        this.f18001g = mVar;
        this.f18000f = new w();
        this.f17996b = i10;
        this.f17997c = i11;
        this.f17995a = z10;
        this.f17999e = wVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final Uri a() {
        HttpURLConnection httpURLConnection = this.f18002h;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final HttpURLConnection b(k kVar) throws IOException {
        URL url = new URL(kVar.f17968a.toString());
        long j10 = kVar.f17970c;
        long j11 = kVar.f17971d;
        int i10 = 0;
        boolean z10 = (kVar.f17973f & 1) == 1;
        if (!this.f17995a) {
            return a(url, null, j10, j11, z10, true);
        }
        while (true) {
            int i11 = i10 + 1;
            if (i10 > 20) {
                throw new NoRouteToHostException(com.fyber.inneractive.sdk.player.exoplayer2.m.a("Too many redirects: ", i11));
            }
            HttpURLConnection httpURLConnectionA = a(url, null, j10, j11, z10, false);
            int responseCode = httpURLConnectionA.getResponseCode();
            if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                return httpURLConnectionA;
            }
            String headerField = httpURLConnectionA.getHeaderField("Location");
            httpURLConnectionA.disconnect();
            if (headerField == null) {
                throw new ProtocolException("Null location redirect");
            }
            URL url2 = new URL(url, headerField);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !ProxyConfig.MATCH_HTTP.equals(protocol)) {
                throw new ProtocolException("Unsupported protocol redirect: " + protocol);
            }
            i10 = i11;
            url = url2;
        }
    }

    public final void c() throws IOException {
        if (this.f18007m == this.f18005k) {
            return;
        }
        byte[] bArr = (byte[]) f17994p.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[4096];
        }
        while (true) {
            long j10 = this.f18007m;
            long j11 = this.f18005k;
            if (j10 == j11) {
                f17994p.set(bArr);
                return;
            }
            int i10 = this.f18003i.read(bArr, 0, (int) Math.min(j11 - j10, bArr.length));
            if (Thread.interrupted()) {
                throw new InterruptedIOException();
            }
            if (i10 == -1) {
                throw new EOFException();
            }
            long j12 = i10;
            this.f18007m += j12;
            m mVar = this.f18001g;
            if (mVar != null) {
                synchronized (mVar) {
                    mVar.f17982d += j12;
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final void close() {
        try {
            if (this.f18003i != null) {
                HttpURLConnection httpURLConnection = this.f18002h;
                long j10 = this.f18006l;
                if (j10 != -1) {
                    j10 -= this.f18008n;
                }
                a(httpURLConnection, j10);
                try {
                    this.f18003i.close();
                } catch (IOException e10) {
                    throw new u(e10);
                }
            }
        } finally {
            this.f18003i = null;
            b();
            if (this.f18004j) {
                this.f18004j = false;
                m mVar = this.f18001g;
                if (mVar != null) {
                    mVar.a();
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    public final int read(byte[] bArr, int i10, int i11) throws u {
        try {
            c();
            return a(bArr, i10, i11);
        } catch (IOException e10) {
            throw new u(e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.k r15) throws com.fyber.inneractive.sdk.player.exoplayer2.upstream.u {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.upstream.p.a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.k):long");
    }

    public final void b() {
        HttpURLConnection httpURLConnection = this.f18002h;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                Log.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
            this.f18002h = null;
        }
    }

    public final HttpURLConnection a(URL url, byte[] bArr, long j10, long j11, boolean z10, boolean z11) throws IOException {
        Map map;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f17996b);
        httpURLConnection.setReadTimeout(this.f17997c);
        w wVar = this.f17999e;
        if (wVar != null) {
            synchronized (wVar) {
                try {
                    if (wVar.f18022b == null) {
                        wVar.f18022b = Collections.unmodifiableMap(new HashMap(wVar.f18021a));
                    }
                    map = wVar.f18022b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        for (Map.Entry entry2 : this.f18000f.a().entrySet()) {
            httpURLConnection.setRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
        }
        if (j10 != 0 || j11 != -1) {
            String str = "bytes=" + j10 + "-";
            if (j11 != -1) {
                str = str + ((j10 + j11) - 1);
            }
            httpURLConnection.setRequestProperty(Command.HTTP_HEADER_RANGE, str);
        }
        httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, this.f17998d);
        if (!z10) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(z11);
        httpURLConnection.setDoOutput(bArr != null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod("POST");
            if (bArr.length == 0) {
                httpURLConnection.connect();
            } else {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.close();
            }
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    public final int a(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f18006l;
        if (j10 != -1) {
            long j11 = j10 - this.f18008n;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = this.f18003i.read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.f18006l == -1) {
                return -1;
            }
            throw new EOFException();
        }
        long j12 = i12;
        this.f18008n += j12;
        m mVar = this.f18001g;
        if (mVar != null) {
            synchronized (mVar) {
                mVar.f17982d += j12;
            }
        }
        return i12;
    }

    public static void a(HttpURLConnection httpURLConnection, long j10) {
        int i10 = com.fyber.inneractive.sdk.player.exoplayer2.util.z.f18094a;
        if (i10 == 19 || i10 == 20) {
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
                if (name.equals("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream") || name.equals("com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream")) {
                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", null);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, null);
                }
            } catch (Exception unused) {
            }
        }
    }
}
