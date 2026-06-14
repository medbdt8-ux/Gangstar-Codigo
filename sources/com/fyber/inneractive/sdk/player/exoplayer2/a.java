package com.fyber.inneractive.sdk.player.exoplayer2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f16506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.source.v f16508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16510f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16511g;

    public a(int i10) {
        this.f16505a = i10;
    }

    public abstract void a(int i10, Object obj);

    public abstract void a(long j10, long j11);

    public abstract void a(boolean z10, long j10);

    public void a(o[] oVarArr) {
    }

    public final void c() {
        if (this.f16507c != 1) {
            throw new IllegalStateException();
        }
        this.f16507c = 0;
        this.f16508d = null;
        this.f16511g = false;
        g();
    }

    public com.fyber.inneractive.sdk.player.exoplayer2.util.h d() {
        return null;
    }

    public abstract boolean e();

    public abstract boolean f();

    public abstract void g();

    public abstract void h();

    public abstract void i();

    public abstract void j();

    public final int a(p pVar, com.fyber.inneractive.sdk.player.exoplayer2.decoder.c cVar, boolean z10) {
        int iA = this.f16508d.a(pVar, cVar, z10);
        if (iA == -4) {
            if (cVar.b(4)) {
                this.f16510f = true;
                return this.f16511g ? -4 : -3;
            }
            cVar.f16654d += this.f16509e;
        } else if (iA == -5) {
            o oVar = pVar.f17746a;
            long j10 = oVar.f17742w;
            if (j10 != Long.MAX_VALUE) {
                pVar.f17746a = new o(oVar.f17720a, oVar.f17724e, oVar.f17725f, oVar.f17722c, oVar.f17721b, oVar.f17726g, oVar.f17729j, oVar.f17730k, oVar.f17731l, oVar.f17732m, oVar.f17733n, oVar.f17735p, oVar.f17734o, oVar.f17736q, oVar.f17737r, oVar.f17738s, oVar.f17739t, oVar.f17740u, oVar.f17741v, oVar.f17743x, oVar.f17744y, oVar.f17745z, j10 + this.f16509e, oVar.f17727h, oVar.f17728i, oVar.f17723d);
            }
        }
        return iA;
    }
}
