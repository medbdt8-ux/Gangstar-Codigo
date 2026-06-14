package io.bidmachine.media3.datasource;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.datasource.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p7.i;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements io.bidmachine.media3.datasource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f58301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f58302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f58303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.bidmachine.media3.datasource.a f58304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.bidmachine.media3.datasource.a f58305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.bidmachine.media3.datasource.a f58306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.bidmachine.media3.datasource.a f58307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private io.bidmachine.media3.datasource.a f58308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.bidmachine.media3.datasource.a f58309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.bidmachine.media3.datasource.a f58310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.bidmachine.media3.datasource.a f58311k;

    public static final class a implements a.InterfaceC0832a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f58312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a.InterfaceC0832a f58313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private i f58314c;

        public a(Context context) {
            this(context, new c.b());
        }

        public a setTransferListener(@Nullable i iVar) {
            this.f58314c = iVar;
            return this;
        }

        public a(Context context, a.InterfaceC0832a interfaceC0832a) {
            this.f58312a = context.getApplicationContext();
            this.f58313b = (a.InterfaceC0832a) Assertions.checkNotNull(interfaceC0832a);
        }

        @Override // io.bidmachine.media3.datasource.a.InterfaceC0832a
        public b createDataSource() {
            b bVar = new b(this.f58312a, this.f58313b.createDataSource());
            i iVar = this.f58314c;
            if (iVar != null) {
                bVar.addTransferListener(iVar);
            }
            return bVar;
        }
    }

    public b(Context context, boolean z10) {
        this(context, null, 8000, 8000, z10);
    }

    private void a(io.bidmachine.media3.datasource.a aVar) {
        for (int i10 = 0; i10 < this.f58302b.size(); i10++) {
            aVar.addTransferListener((i) this.f58302b.get(i10));
        }
    }

    private io.bidmachine.media3.datasource.a b() {
        if (this.f58305e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f58301a);
            this.f58305e = assetDataSource;
            a(assetDataSource);
        }
        return this.f58305e;
    }

    private io.bidmachine.media3.datasource.a c() {
        if (this.f58306f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f58301a);
            this.f58306f = contentDataSource;
            a(contentDataSource);
        }
        return this.f58306f;
    }

    private io.bidmachine.media3.datasource.a d() {
        if (this.f58309i == null) {
            p7.b bVar = new p7.b();
            this.f58309i = bVar;
            a(bVar);
        }
        return this.f58309i;
    }

    private io.bidmachine.media3.datasource.a e() {
        if (this.f58304d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.f58304d = fileDataSource;
            a(fileDataSource);
        }
        return this.f58304d;
    }

    private io.bidmachine.media3.datasource.a f() {
        if (this.f58310j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f58301a);
            this.f58310j = rawResourceDataSource;
            a(rawResourceDataSource);
        }
        return this.f58310j;
    }

    private io.bidmachine.media3.datasource.a g() {
        if (this.f58307g == null) {
            try {
                io.bidmachine.media3.datasource.a aVar = (io.bidmachine.media3.datasource.a) Class.forName("io.bidmachine.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f58307g = aVar;
                a(aVar);
            } catch (ClassNotFoundException unused) {
                Log.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating RTMP extension", e10);
            }
            if (this.f58307g == null) {
                this.f58307g = this.f58303c;
            }
        }
        return this.f58307g;
    }

    private io.bidmachine.media3.datasource.a h() {
        if (this.f58308h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f58308h = udpDataSource;
            a(udpDataSource);
        }
        return this.f58308h;
    }

    private void i(io.bidmachine.media3.datasource.a aVar, i iVar) {
        if (aVar != null) {
            aVar.addTransferListener(iVar);
        }
    }

    @Override // io.bidmachine.media3.datasource.a
    public void addTransferListener(i iVar) {
        Assertions.checkNotNull(iVar);
        this.f58303c.addTransferListener(iVar);
        this.f58302b.add(iVar);
        i(this.f58304d, iVar);
        i(this.f58305e, iVar);
        i(this.f58306f, iVar);
        i(this.f58307g, iVar);
        i(this.f58308h, iVar);
        i(this.f58309i, iVar);
        i(this.f58310j, iVar);
    }

    @Override // io.bidmachine.media3.datasource.a
    public void close() throws IOException {
        io.bidmachine.media3.datasource.a aVar = this.f58311k;
        if (aVar != null) {
            try {
                aVar.close();
            } finally {
                this.f58311k = null;
            }
        }
    }

    @Override // io.bidmachine.media3.datasource.a
    public Map<String, List<String>> getResponseHeaders() {
        io.bidmachine.media3.datasource.a aVar = this.f58311k;
        return aVar == null ? Collections.emptyMap() : aVar.getResponseHeaders();
    }

    @Override // io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        io.bidmachine.media3.datasource.a aVar = this.f58311k;
        if (aVar == null) {
            return null;
        }
        return aVar.getUri();
    }

    @Override // io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws IOException {
        Assertions.checkState(this.f58311k == null);
        String scheme = dataSpec.f58256a.getScheme();
        if (Util.isLocalFileUri(dataSpec.f58256a)) {
            String path = dataSpec.f58256a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f58311k = e();
            } else {
                this.f58311k = b();
            }
        } else if ("asset".equals(scheme)) {
            this.f58311k = b();
        } else if ("content".equals(scheme)) {
            this.f58311k = c();
        } else if ("rtmp".equals(scheme)) {
            this.f58311k = g();
        } else if ("udp".equals(scheme)) {
            this.f58311k = h();
        } else if ("data".equals(scheme)) {
            this.f58311k = d();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f58311k = f();
        } else {
            this.f58311k = this.f58303c;
        }
        return this.f58311k.open(dataSpec);
    }

    @Override // io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return ((io.bidmachine.media3.datasource.a) Assertions.checkNotNull(this.f58311k)).read(bArr, i10, i11);
    }

    public b(Context context, @Nullable String str, boolean z10) {
        this(context, str, 8000, 8000, z10);
    }

    public b(Context context, @Nullable String str, int i10, int i11, boolean z10) {
        this(context, new c.b().setUserAgent(str).setConnectTimeoutMs(i10).setReadTimeoutMs(i11).setAllowCrossProtocolRedirects(z10).createDataSource());
    }

    public b(Context context, io.bidmachine.media3.datasource.a aVar) {
        this.f58301a = context.getApplicationContext();
        this.f58303c = (io.bidmachine.media3.datasource.a) Assertions.checkNotNull(aVar);
        this.f58302b = new ArrayList();
    }
}
