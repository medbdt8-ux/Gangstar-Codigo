package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.upstream.e;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import f3.r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f25147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f25148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f25149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f25150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f25151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f25152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f25153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f25154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f25155j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f25156k;

    public static final class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f25157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c.a f25158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r f25159c;

        public a(Context context) {
            this(context, new e.b());
        }

        public a setTransferListener(@Nullable r rVar) {
            this.f25159c = rVar;
            return this;
        }

        public a(Context context, c.a aVar) {
            this.f25157a = context.getApplicationContext();
            this.f25158b = aVar;
        }

        @Override // com.google.android.exoplayer2.upstream.c.a
        public d createDataSource() {
            d dVar = new d(this.f25157a, this.f25158b.createDataSource());
            r rVar = this.f25159c;
            if (rVar != null) {
                dVar.addTransferListener(rVar);
            }
            return dVar;
        }
    }

    public d(Context context, boolean z10) {
        this(context, null, 8000, 8000, z10);
    }

    private void a(c cVar) {
        for (int i10 = 0; i10 < this.f25147b.size(); i10++) {
            cVar.addTransferListener((r) this.f25147b.get(i10));
        }
    }

    private c b() {
        if (this.f25150e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f25146a);
            this.f25150e = assetDataSource;
            a(assetDataSource);
        }
        return this.f25150e;
    }

    private c c() {
        if (this.f25151f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f25146a);
            this.f25151f = contentDataSource;
            a(contentDataSource);
        }
        return this.f25151f;
    }

    private c d() {
        if (this.f25154i == null) {
            f3.e eVar = new f3.e();
            this.f25154i = eVar;
            a(eVar);
        }
        return this.f25154i;
    }

    private c e() {
        if (this.f25149d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.f25149d = fileDataSource;
            a(fileDataSource);
        }
        return this.f25149d;
    }

    private c f() {
        if (this.f25155j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f25146a);
            this.f25155j = rawResourceDataSource;
            a(rawResourceDataSource);
        }
        return this.f25155j;
    }

    private c g() {
        if (this.f25152g == null) {
            try {
                c cVar = (c) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f25152g = cVar;
                a(cVar);
            } catch (ClassNotFoundException unused) {
                Log.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating RTMP extension", e10);
            }
            if (this.f25152g == null) {
                this.f25152g = this.f25148c;
            }
        }
        return this.f25152g;
    }

    private c h() {
        if (this.f25153h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f25153h = udpDataSource;
            a(udpDataSource);
        }
        return this.f25153h;
    }

    private void i(c cVar, r rVar) {
        if (cVar != null) {
            cVar.addTransferListener(rVar);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void addTransferListener(r rVar) {
        Assertions.checkNotNull(rVar);
        this.f25148c.addTransferListener(rVar);
        this.f25147b.add(rVar);
        i(this.f25149d, rVar);
        i(this.f25150e, rVar);
        i(this.f25151f, rVar);
        i(this.f25152g, rVar);
        i(this.f25153h, rVar);
        i(this.f25154i, rVar);
        i(this.f25155j, rVar);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void close() throws IOException {
        c cVar = this.f25156k;
        if (cVar != null) {
            try {
                cVar.close();
            } finally {
                this.f25156k = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public Map<String, List<String>> getResponseHeaders() {
        c cVar = this.f25156k;
        return cVar == null ? Collections.emptyMap() : cVar.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        c cVar = this.f25156k;
        if (cVar == null) {
            return null;
        }
        return cVar.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws IOException {
        Assertions.checkState(this.f25156k == null);
        String scheme = dataSpec.f24931a.getScheme();
        if (Util.isLocalFileUri(dataSpec.f24931a)) {
            String path = dataSpec.f24931a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f25156k = e();
            } else {
                this.f25156k = b();
            }
        } else if ("asset".equals(scheme)) {
            this.f25156k = b();
        } else if ("content".equals(scheme)) {
            this.f25156k = c();
        } else if ("rtmp".equals(scheme)) {
            this.f25156k = g();
        } else if ("udp".equals(scheme)) {
            this.f25156k = h();
        } else if ("data".equals(scheme)) {
            this.f25156k = d();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f25156k = f();
        } else {
            this.f25156k = this.f25148c;
        }
        return this.f25156k.open(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return ((c) Assertions.checkNotNull(this.f25156k)).read(bArr, i10, i11);
    }

    public d(Context context, @Nullable String str, boolean z10) {
        this(context, str, 8000, 8000, z10);
    }

    public d(Context context, @Nullable String str, int i10, int i11, boolean z10) {
        this(context, new e.b().setUserAgent(str).setConnectTimeoutMs(i10).setReadTimeoutMs(i11).setAllowCrossProtocolRedirects(z10).createDataSource());
    }

    public d(Context context, c cVar) {
        this.f25146a = context.getApplicationContext();
        this.f25148c = (c) Assertions.checkNotNull(cVar);
        this.f25147b = new ArrayList();
    }
}
