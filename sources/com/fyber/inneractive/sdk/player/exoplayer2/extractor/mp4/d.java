package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17084i;

    public d(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar, com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2, boolean z10) {
        this.f17082g = nVar;
        this.f17081f = nVar2;
        this.f17080e = z10;
        nVar2.e(12);
        this.f17076a = nVar2.m();
        nVar.e(12);
        this.f17084i = nVar.m();
        if (!(nVar.b() == 1)) {
            throw new IllegalStateException("first_chunk must be 1");
        }
        this.f17077b = -1;
    }

    public final boolean a() {
        int i10 = this.f17077b + 1;
        this.f17077b = i10;
        if (i10 == this.f17076a) {
            return false;
        }
        this.f17079d = this.f17080e ? this.f17081f.n() : this.f17081f.k();
        if (this.f17077b == this.f17083h) {
            this.f17078c = this.f17082g.m();
            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.f17082g;
            nVar.e(nVar.f18067b + 4);
            int i11 = this.f17084i - 1;
            this.f17084i = i11;
            this.f17083h = i11 > 0 ? this.f17082g.m() - 1 : -1;
        }
        return true;
    }
}
