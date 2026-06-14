package io.odeeo.internal.u;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.q0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.d.u;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.u.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class f extends io.odeeo.internal.d.e implements Handler.Callback {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c f75281n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f75282o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final Handler f75283p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f75284q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public b f75285r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f75286s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f75287t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f75288u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f75289v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public a f75290w;

    public f(e eVar, @Nullable Looper looper) {
        this(eVar, looper, c.f75279a);
    }

    @Override // io.odeeo.internal.d.e
    public void a(t[] tVarArr, long j10, long j11) {
        this.f75285r = this.f75281n.createDecoder(tVarArr[0]);
    }

    public final boolean b(long j10) {
        boolean z10;
        a aVar = this.f75290w;
        if (aVar == null || this.f75289v > j10) {
            z10 = false;
        } else {
            a(aVar);
            this.f75290w = null;
            this.f75289v = -9223372036854775807L;
            z10 = true;
        }
        if (this.f75286s && this.f75290w == null) {
            this.f75287t = true;
        }
        return z10;
    }

    @Override // io.odeeo.internal.d.e
    public void f() {
        this.f75290w = null;
        this.f75289v = -9223372036854775807L;
        this.f75285r = null;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0, io.odeeo.internal.d.q0
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        b((a) message.obj);
        return true;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isEnded() {
        return this.f75287t;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isReady() {
        return true;
    }

    public final void j() {
        if (this.f75286s || this.f75290w != null) {
            return;
        }
        this.f75284q.clear();
        u uVarB = b();
        int iA = a(uVarB, this.f75284q, 0);
        if (iA != -4) {
            if (iA == -5) {
                this.f75288u = ((t) io.odeeo.internal.s0.a.checkNotNull(uVarB.f71297b)).f71252p;
                return;
            }
            return;
        }
        if (this.f75284q.isEndOfStream()) {
            this.f75286s = true;
            return;
        }
        d dVar = this.f75284q;
        dVar.f75280i = this.f75288u;
        dVar.flip();
        a aVarDecode = ((b) g0.castNonNull(this.f75285r)).decode(this.f75284q);
        if (aVarDecode != null) {
            ArrayList arrayList = new ArrayList(aVarDecode.length());
            a(aVarDecode, arrayList);
            if (arrayList.isEmpty()) {
                return;
            }
            this.f75290w = new a(arrayList);
            this.f75289v = this.f75284q.f72048e;
        }
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public void render(long j10, long j11) {
        boolean zB = true;
        while (zB) {
            j();
            zB = b(j10);
        }
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.q0
    public int supportsFormat(t tVar) {
        if (this.f75281n.supportsFormat(tVar)) {
            return q0.create(tVar.E == 0 ? 4 : 2);
        }
        return q0.create(0);
    }

    public f(e eVar, @Nullable Looper looper, c cVar) {
        super(5);
        this.f75282o = (e) io.odeeo.internal.s0.a.checkNotNull(eVar);
        this.f75283p = looper == null ? null : g0.createHandler(looper, this);
        this.f75281n = (c) io.odeeo.internal.s0.a.checkNotNull(cVar);
        this.f75284q = new d();
        this.f75289v = -9223372036854775807L;
    }

    @Override // io.odeeo.internal.d.e
    public void a(long j10, boolean z10) {
        this.f75290w = null;
        this.f75289v = -9223372036854775807L;
        this.f75286s = false;
        this.f75287t = false;
    }

    public final void a(a aVar, List<a.b> list) {
        for (int i10 = 0; i10 < aVar.length(); i10++) {
            t wrappedMetadataFormat = aVar.get(i10).getWrappedMetadataFormat();
            if (wrappedMetadataFormat != null && this.f75281n.supportsFormat(wrappedMetadataFormat)) {
                b bVarCreateDecoder = this.f75281n.createDecoder(wrappedMetadataFormat);
                byte[] bArr = (byte[]) io.odeeo.internal.s0.a.checkNotNull(aVar.get(i10).getWrappedMetadataBytes());
                this.f75284q.clear();
                this.f75284q.ensureSpaceForWrite(bArr.length);
                ((ByteBuffer) g0.castNonNull(this.f75284q.f72046c)).put(bArr);
                this.f75284q.flip();
                a aVarDecode = bVarCreateDecoder.decode(this.f75284q);
                if (aVarDecode != null) {
                    a(aVarDecode, list);
                }
            } else {
                list.add(aVar.get(i10));
            }
        }
    }

    public final void b(a aVar) {
        this.f75282o.onMetadata(aVar);
    }

    public final void a(a aVar) {
        Handler handler = this.f75283p;
        if (handler != null) {
            handler.obtainMessage(0, aVar).sendToTarget();
        } else {
            b(aVar);
        }
    }
}
