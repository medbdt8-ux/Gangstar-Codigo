package com.fyber.inneractive.sdk.player.exoplayer2.extractor.flv;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.i;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.j;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.o;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.q;
import com.fyber.inneractive.sdk.player.exoplayer2.r;
import com.fyber.inneractive.sdk.player.exoplayer2.util.n;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.io.EOFException;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements i, q {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f16704n = z.a("FLV");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f16709e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f16714j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f16715k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f16716l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f16717m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f16705a = new n(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f16706b = new n(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f16707c = new n(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f16708d = new n();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16710f = 1;

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long a(long j10) {
        return 0L;
    }

    public final n b(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) throws InterruptedException, EOFException {
        if (this.f16713i > this.f16708d.a()) {
            n nVar = this.f16708d;
            nVar.f18066a = new byte[Math.max(nVar.a() * 2, this.f16713i)];
            nVar.f18068c = 0;
            nVar.f18067b = 0;
        } else {
            this.f16708d.e(0);
        }
        this.f16708d.d(this.f16713i);
        bVar.b(this.f16708d.f18066a, 0, this.f16713i, false);
        return this.f16708d;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long c() {
        return this.f16717m.f16718b;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final boolean a() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) throws InterruptedException, EOFException {
        bVar.a(this.f16705a.f18066a, 0, 3, false);
        this.f16705a.e(0);
        if (this.f16705a.l() != f16704n) {
            return false;
        }
        bVar.a(this.f16705a.f18066a, 0, 2, false);
        this.f16705a.e(0);
        if ((this.f16705a.o() & ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        bVar.a(this.f16705a.f18066a, 0, 4, false);
        this.f16705a.e(0);
        int iB = this.f16705a.b();
        bVar.f16675e = 0;
        bVar.a(iB, false);
        bVar.a(this.f16705a.f18066a, 0, 4, false);
        this.f16705a.e(0);
        return this.f16705a.b() == 0;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(j jVar) {
        this.f16709e = jVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(long j10, long j11) {
        this.f16710f = 1;
        this.f16711g = 0;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, o oVar) throws InterruptedException, r, EOFException {
        c cVar;
        f fVar;
        a aVar;
        while (true) {
            int i10 = this.f16710f;
            boolean z10 = true;
            if (i10 != 1) {
                if (i10 == 2) {
                    bVar.a(this.f16711g);
                    this.f16711g = 0;
                    this.f16710f = 3;
                } else if (i10 != 3) {
                    if (i10 == 4) {
                        int i11 = this.f16712h;
                        if (i11 == 8 && (aVar = this.f16715k) != null) {
                            n nVarB = b(bVar);
                            long j10 = this.f16714j;
                            aVar.a(nVarB);
                            aVar.a(nVarB, j10);
                        } else if (i11 == 9 && (fVar = this.f16716l) != null) {
                            n nVarB2 = b(bVar);
                            long j11 = this.f16714j;
                            if (fVar.a(nVarB2)) {
                                fVar.a(nVarB2, j11);
                            }
                        } else if (i11 == 18 && (cVar = this.f16717m) != null) {
                            cVar.a(b(bVar), this.f16714j);
                        } else {
                            bVar.a(this.f16713i);
                            z10 = false;
                        }
                        this.f16711g = 4;
                        this.f16710f = 2;
                        if (z10) {
                            return 0;
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (!bVar.b(this.f16707c.f18066a, 0, 11, true)) {
                        return -1;
                    }
                    this.f16707c.e(0);
                    this.f16712h = this.f16707c.j();
                    this.f16713i = this.f16707c.l();
                    this.f16714j = this.f16707c.l();
                    this.f16714j = (((long) (this.f16707c.j() << 24)) | this.f16714j) * 1000;
                    n nVar = this.f16707c;
                    nVar.e(nVar.f18067b + 3);
                    this.f16710f = 4;
                }
            } else {
                if (!bVar.b(this.f16706b.f18066a, 0, 9, true)) {
                    return -1;
                }
                this.f16706b.e(0);
                n nVar2 = this.f16706b;
                nVar2.e(nVar2.f18067b + 4);
                int iJ = this.f16706b.j();
                boolean z11 = (iJ & 4) != 0;
                boolean z12 = (iJ & 1) != 0;
                if (z11 && this.f16715k == null) {
                    this.f16715k = new a(this.f16709e.a(8, 1));
                }
                if (z12 && this.f16716l == null) {
                    this.f16716l = new f(this.f16709e.a(9, 2));
                }
                if (this.f16717m == null) {
                    this.f16717m = new c();
                }
                this.f16709e.b();
                this.f16709e.a(this);
                this.f16711g = this.f16706b.b() - 5;
                this.f16710f = 2;
            }
        }
    }
}
