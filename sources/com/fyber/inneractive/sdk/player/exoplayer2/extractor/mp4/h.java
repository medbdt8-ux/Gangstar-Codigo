package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17096e;

    public h(b bVar) {
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = bVar.P0;
        this.f17092a = nVar;
        nVar.e(12);
        this.f17094c = nVar.m() & 255;
        this.f17093b = nVar.m();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4.e
    public final int a() {
        return this.f17093b;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4.e
    public final int b() {
        int i10 = this.f17094c;
        if (i10 == 8) {
            return this.f17092a.j();
        }
        if (i10 == 16) {
            return this.f17092a.o();
        }
        int i11 = this.f17095d;
        this.f17095d = i11 + 1;
        if (i11 % 2 != 0) {
            return this.f17096e & 15;
        }
        int iJ = this.f17092a.j();
        this.f17096e = iJ;
        return (iJ & 240) >> 4;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4.e
    public final boolean c() {
        return false;
    }
}
