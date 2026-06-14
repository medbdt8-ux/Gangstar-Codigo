package com.fyber.inneractive.sdk.player.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.work.WorkRequest;
import com.fyber.inneractive.sdk.player.controller.b0;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements s, com.fyber.inneractive.sdk.player.exoplayer2.extractor.j, com.fyber.inneractive.sdk.player.exoplayer2.upstream.x, com.fyber.inneractive.sdk.player.exoplayer2.extractor.f {
    public boolean A;
    public long C;
    public int E;
    public boolean F;
    public boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f17804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h f17805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f17807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f17808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f17809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.b f17810g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f17813j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r f17819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.q f17820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f17821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f17822s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f17823t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f17824u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f17825v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public z f17826w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f17827x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean[] f17828y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean[] f17829z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f17811h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.b0 f17812i = new com.fyber.inneractive.sdk.player.exoplayer2.upstream.b0("Loader:ExtractorMediaPeriod");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.e f17814k = new com.fyber.inneractive.sdk.player.exoplayer2.util.e();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f17815l = new i(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f17816m = new j(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Handler f17817n = new Handler();
    public long D = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final SparseArray f17818o = new SparseArray();
    public long B = -1;

    public p(Uri uri, com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar, com.fyber.inneractive.sdk.player.exoplayer2.extractor.i[] iVarArr, int i10, Handler handler, b0 b0Var, t tVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.b bVar) {
        this.f17804a = uri;
        this.f17805b = hVar;
        this.f17806c = i10;
        this.f17807d = handler;
        this.f17808e = b0Var;
        this.f17809f = tVar;
        this.f17810g = bVar;
        this.f17813j = new n(iVarArr, this);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.x
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.z zVar, long j10, long j11, boolean z10) {
        m mVar = (m) zVar;
        if (this.B == -1) {
            this.B = mVar.f17797i;
        }
        if (z10 || this.f17825v <= 0) {
            return;
        }
        int size = this.f17818o.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.valueAt(i10)).a(this.f17828y[i10]);
        }
        com.fyber.inneractive.sdk.player.exoplayer2.l lVar = (com.fyber.inneractive.sdk.player.exoplayer2.l) this.f17819p;
        lVar.getClass();
        lVar.f17628f.obtainMessage(9, this).sendToTarget();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.w
    public final boolean b(long j10) {
        boolean z10 = false;
        if (this.F || (this.f17822s && this.f17825v == 0)) {
            return false;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.util.e eVar = this.f17814k;
        synchronized (eVar) {
            if (!eVar.f18039a) {
                eVar.f18039a = true;
                eVar.notifyAll();
                z10 = true;
            }
        }
        if (this.f17812i.a()) {
            return z10;
        }
        i();
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.s
    public final long c() {
        long jMax;
        if (this.F) {
            return Long.MIN_VALUE;
        }
        long j10 = this.D;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        int i10 = 0;
        if (this.A) {
            int size = this.f17818o.size();
            jMax = Long.MAX_VALUE;
            while (i10 < size) {
                if (this.f17829z[i10]) {
                    jMax = Math.min(jMax, ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.valueAt(i10)).d());
                }
                i10++;
            }
        } else {
            int size2 = this.f17818o.size();
            jMax = Long.MIN_VALUE;
            while (i10 < size2) {
                jMax = Math.max(jMax, ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.valueAt(i10)).d());
                i10++;
            }
        }
        return jMax == Long.MIN_VALUE ? this.C : jMax;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.s
    public final void d() throws IOException {
        this.f17812i.b();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.f
    public final void e() {
        this.f17817n.post(this.f17815l);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.w
    public final long f() {
        if (this.f17825v == 0) {
            return Long.MIN_VALUE;
        }
        return c();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.s
    public final long g() {
        if (!this.f17824u) {
            return -9223372036854775807L;
        }
        this.f17824u = false;
        return this.C;
    }

    public final int h() {
        int size = this.f17818o.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.e eVar = ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.valueAt(i11)).f16727c;
            i10 += eVar.f16691j + eVar.f16690i;
        }
        return i10;
    }

    public final void i() {
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.q qVar;
        m mVar = new m(this, this.f17804a, this.f17805b, this.f17813j, this.f17814k);
        if (this.f17822s) {
            long j10 = this.D;
            if (j10 == -9223372036854775807L) {
                throw new IllegalStateException();
            }
            long j11 = this.f17827x;
            if (j11 != -9223372036854775807L && j10 >= j11) {
                this.F = true;
                this.D = -9223372036854775807L;
                return;
            }
            long jA = this.f17820q.a(j10);
            long j12 = this.D;
            mVar.f17793e.f17242a = jA;
            mVar.f17796h = j12;
            mVar.f17795g = true;
            this.D = -9223372036854775807L;
        }
        this.E = h();
        int i10 = this.f17806c;
        if (i10 == -1) {
            i10 = (this.f17822s && this.B == -1 && ((qVar = this.f17820q) == null || qVar.c() == -9223372036854775807L)) ? 6 : 3;
        }
        int i11 = i10;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.b0 b0Var = this.f17812i;
        b0Var.getClass();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException();
        }
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.y yVar = new com.fyber.inneractive.sdk.player.exoplayer2.upstream.y(b0Var, looperMyLooper, mVar, this, i11, SystemClock.elapsedRealtime());
        if (b0Var.f17876b != null) {
            throw new IllegalStateException();
        }
        b0Var.f17876b = yVar;
        yVar.f18027e = null;
        b0Var.f17875a.execute(yVar);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.x
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.z zVar, long j10, long j11) {
        m mVar = (m) zVar;
        if (this.B == -1) {
            this.B = mVar.f17797i;
        }
        this.F = true;
        if (this.f17827x == -9223372036854775807L) {
            int size = this.f17818o.size();
            long jMax = Long.MIN_VALUE;
            for (int i10 = 0; i10 < size; i10++) {
                jMax = Math.max(jMax, ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.valueAt(i10)).d());
            }
            long j12 = jMax == Long.MIN_VALUE ? 0L : WorkRequest.MIN_BACKOFF_MILLIS + jMax;
            this.f17827x = j12;
            this.f17809f.a(new x(j12, j12, 0L, 0L, this.f17820q.a(), false), null);
        }
        com.fyber.inneractive.sdk.player.exoplayer2.l lVar = (com.fyber.inneractive.sdk.player.exoplayer2.l) this.f17819p;
        lVar.getClass();
        lVar.f17628f.obtainMessage(9, this).sendToTarget();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.j
    public final void b() {
        this.f17821r = true;
        this.f17817n.post(this.f17815l);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.x
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.z zVar, long j10, long j11, IOException iOException) {
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.q qVar;
        m mVar = (m) zVar;
        if (this.B == -1) {
            this.B = mVar.f17797i;
        }
        Handler handler = this.f17807d;
        if (handler != null && this.f17808e != null) {
            handler.post(new l(this, iOException));
        }
        if ((iOException instanceof a0) || (iOException instanceof com.fyber.inneractive.sdk.player.exoplayer2.upstream.v) || ((iOException instanceof com.fyber.inneractive.sdk.player.exoplayer2.upstream.u) && iOException.getCause() != null && ((iOException.getCause() instanceof MalformedURLException) || (iOException.getCause() instanceof UnknownHostException)))) {
            return 3;
        }
        int i10 = h() > this.E ? 1 : 0;
        if (this.B == -1 && ((qVar = this.f17820q) == null || qVar.c() == -9223372036854775807L)) {
            this.C = 0L;
            this.f17824u = this.f17822s;
            int size = this.f17818o.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.valueAt(i11)).a(!this.f17822s || this.f17828y[i11]);
            }
            mVar.f17793e.f17242a = 0L;
            mVar.f17796h = 0L;
            mVar.f17795g = true;
        }
        this.E = h();
        return i10;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.s
    public final void a(r rVar) {
        this.f17819p = rVar;
        com.fyber.inneractive.sdk.player.exoplayer2.util.e eVar = this.f17814k;
        synchronized (eVar) {
            if (!eVar.f18039a) {
                eVar.f18039a = true;
                eVar.notifyAll();
            }
        }
        i();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.s
    public final z a() {
        return this.f17826w;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.s
    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b[] bVarArr, boolean[] zArr, v[] vVarArr, boolean[] zArr2, long j10) {
        com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b bVar;
        if (this.f17822s) {
            for (int i10 = 0; i10 < bVarArr.length; i10++) {
                v vVar = vVarArr[i10];
                if (vVar != null && (bVarArr[i10] == null || !zArr[i10])) {
                    int i11 = ((o) vVar).f17802a;
                    boolean[] zArr3 = this.f17828y;
                    if (zArr3[i11]) {
                        this.f17825v--;
                        zArr3[i11] = false;
                        ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.valueAt(i11)).b();
                        vVarArr[i10] = null;
                    } else {
                        throw new IllegalStateException();
                    }
                }
            }
            boolean z10 = false;
            for (int i12 = 0; i12 < bVarArr.length; i12++) {
                if (vVarArr[i12] == null && (bVar = bVarArr[i12]) != null) {
                    int[] iArr = bVar.f17859c;
                    if (iArr.length == 1) {
                        if (iArr[0] == 0) {
                            z zVar = this.f17826w;
                            y yVar = bVar.f17857a;
                            int i13 = 0;
                            while (true) {
                                if (i13 >= zVar.f17849a) {
                                    i13 = -1;
                                    break;
                                }
                                if (zVar.f17850b[i13] == yVar) {
                                    break;
                                }
                                i13++;
                            }
                            boolean[] zArr4 = this.f17828y;
                            if (!zArr4[i13]) {
                                this.f17825v++;
                                zArr4[i13] = true;
                                vVarArr[i12] = new o(this, i13);
                                zArr2[i12] = true;
                                z10 = true;
                            } else {
                                throw new IllegalStateException();
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                }
            }
            if (!this.f17823t) {
                int size = this.f17818o.size();
                for (int i14 = 0; i14 < size; i14++) {
                    if (!this.f17828y[i14]) {
                        ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.valueAt(i14)).b();
                    }
                }
            }
            if (this.f17825v == 0) {
                this.f17824u = false;
                if (this.f17812i.a()) {
                    this.f17812i.f17876b.a(false);
                }
            } else if (!this.f17823t ? j10 != 0 : z10) {
                j10 = a(j10);
                for (int i15 = 0; i15 < vVarArr.length; i15++) {
                    if (vVarArr[i15] != null) {
                        zArr2[i15] = true;
                    }
                }
            }
            this.f17823t = true;
            return j10;
        }
        throw new IllegalStateException();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.s
    public final long a(long j10) {
        if (!this.f17820q.a()) {
            j10 = 0;
        }
        this.C = j10;
        int size = this.f17818o.size();
        boolean zA = !(this.D != -9223372036854775807L);
        for (int i10 = 0; zA && i10 < size; i10++) {
            if (this.f17828y[i10]) {
                zA = ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.valueAt(i10)).a(false, j10);
            }
        }
        if (!zA) {
            this.D = j10;
            this.F = false;
            if (this.f17812i.a()) {
                this.f17812i.f17876b.a(false);
            } else {
                for (int i11 = 0; i11 < size; i11++) {
                    ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.valueAt(i11)).a(this.f17828y[i11]);
                }
            }
        }
        this.f17824u = false;
        return j10;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.j
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.g a(int i10, int i11) {
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVar = (com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f17818o.get(i10);
        if (gVar != null) {
            return gVar;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVar2 = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.g(this.f17810g);
        gVar2.f16738n = this;
        this.f17818o.put(i10, gVar2);
        return gVar2;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.j
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.q qVar) {
        this.f17820q = qVar;
        this.f17817n.post(this.f17815l);
    }
}
