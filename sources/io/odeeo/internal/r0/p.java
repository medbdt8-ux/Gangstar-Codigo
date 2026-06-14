package io.odeeo.internal.r0;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import io.odeeo.internal.r0.i;
import io.odeeo.internal.r0.q;
import io.odeeo.internal.s0.g0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class p implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f74696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<b0> f74697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f74698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public i f74699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public i f74700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public i f74701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public i f74702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public i f74703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public i f74704i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public i f74705j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public i f74706k;

    public static final class a implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f74707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final i.a f74708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public b0 f74709c;

        public a(Context context) {
            this(context, new q.b());
        }

        public a setTransferListener(@Nullable b0 b0Var) {
            this.f74709c = b0Var;
            return this;
        }

        public a(Context context, i.a aVar) {
            this.f74707a = context.getApplicationContext();
            this.f74708b = aVar;
        }

        @Override // io.odeeo.internal.r0.i.a
        public p createDataSource() {
            p pVar = new p(this.f74707a, this.f74708b.createDataSource());
            b0 b0Var = this.f74709c;
            if (b0Var != null) {
                pVar.addTransferListener(b0Var);
            }
            return pVar;
        }
    }

    public p(Context context, boolean z10) {
        this(context, null, 8000, 8000, z10);
    }

    public final i a() {
        if (this.f74700e == null) {
            c cVar = new c(this.f74696a);
            this.f74700e = cVar;
            a(cVar);
        }
        return this.f74700e;
    }

    @Override // io.odeeo.internal.r0.i
    public void addTransferListener(b0 b0Var) {
        io.odeeo.internal.s0.a.checkNotNull(b0Var);
        this.f74698c.addTransferListener(b0Var);
        this.f74697b.add(b0Var);
        a(this.f74699d, b0Var);
        a(this.f74700e, b0Var);
        a(this.f74701f, b0Var);
        a(this.f74702g, b0Var);
        a(this.f74703h, b0Var);
        a(this.f74704i, b0Var);
        a(this.f74705j, b0Var);
    }

    public final i b() {
        if (this.f74701f == null) {
            f fVar = new f(this.f74696a);
            this.f74701f = fVar;
            a(fVar);
        }
        return this.f74701f;
    }

    public final i c() {
        if (this.f74704i == null) {
            h hVar = new h();
            this.f74704i = hVar;
            a(hVar);
        }
        return this.f74704i;
    }

    @Override // io.odeeo.internal.r0.i
    public void close() throws IOException {
        i iVar = this.f74706k;
        if (iVar != null) {
            try {
                iVar.close();
            } finally {
                this.f74706k = null;
            }
        }
    }

    public final i d() {
        if (this.f74699d == null) {
            s sVar = new s();
            this.f74699d = sVar;
            a(sVar);
        }
        return this.f74699d;
    }

    public final i e() {
        if (this.f74705j == null) {
            y yVar = new y(this.f74696a);
            this.f74705j = yVar;
            a(yVar);
        }
        return this.f74705j;
    }

    public final i f() {
        if (this.f74702g == null) {
            try {
                i iVar = (i) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f74702g = iVar;
                a(iVar);
            } catch (ClassNotFoundException unused) {
                io.odeeo.internal.s0.p.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating RTMP extension", e10);
            }
            if (this.f74702g == null) {
                this.f74702g = this.f74698c;
            }
        }
        return this.f74702g;
    }

    public final i g() {
        if (this.f74703h == null) {
            c0 c0Var = new c0();
            this.f74703h = c0Var;
            a(c0Var);
        }
        return this.f74703h;
    }

    @Override // io.odeeo.internal.r0.i
    public Map<String, List<String>> getResponseHeaders() {
        i iVar = this.f74706k;
        return iVar == null ? Collections.emptyMap() : iVar.getResponseHeaders();
    }

    @Override // io.odeeo.internal.r0.i
    @Nullable
    public Uri getUri() {
        i iVar = this.f74706k;
        if (iVar == null) {
            return null;
        }
        return iVar.getUri();
    }

    @Override // io.odeeo.internal.r0.i
    public long open(m mVar) throws IOException {
        io.odeeo.internal.s0.a.checkState(this.f74706k == null);
        String scheme = mVar.f74640a.getScheme();
        if (g0.isLocalFileUri(mVar.f74640a)) {
            String path = mVar.f74640a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f74706k = d();
            } else {
                this.f74706k = a();
            }
        } else if ("asset".equals(scheme)) {
            this.f74706k = a();
        } else if ("content".equals(scheme)) {
            this.f74706k = b();
        } else if ("rtmp".equals(scheme)) {
            this.f74706k = f();
        } else if ("udp".equals(scheme)) {
            this.f74706k = g();
        } else if ("data".equals(scheme)) {
            this.f74706k = c();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f74706k = e();
        } else {
            this.f74706k = this.f74698c;
        }
        return this.f74706k.open(mVar);
    }

    @Override // io.odeeo.internal.r0.i, io.odeeo.internal.r0.g
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return ((i) io.odeeo.internal.s0.a.checkNotNull(this.f74706k)).read(bArr, i10, i11);
    }

    public p(Context context, @Nullable String str, boolean z10) {
        this(context, str, 8000, 8000, z10);
    }

    public p(Context context, @Nullable String str, int i10, int i11, boolean z10) {
        this(context, new q.b().setUserAgent(str).setConnectTimeoutMs(i10).setReadTimeoutMs(i11).setAllowCrossProtocolRedirects(z10).createDataSource());
    }

    public final void a(i iVar) {
        for (int i10 = 0; i10 < this.f74697b.size(); i10++) {
            iVar.addTransferListener(this.f74697b.get(i10));
        }
    }

    public final void a(@Nullable i iVar, b0 b0Var) {
        if (iVar != null) {
            iVar.addTransferListener(b0Var);
        }
    }

    public p(Context context, i iVar) {
        this.f74696a = context.getApplicationContext();
        this.f74698c = (i) io.odeeo.internal.s0.a.checkNotNull(iVar);
        this.f74697b = new ArrayList();
    }
}
