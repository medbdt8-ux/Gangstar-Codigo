package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r f17390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.o f17395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f17397k;

    public f(String str) {
        byte[] bArr = new byte[15];
        this.f17387a = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(bArr);
        bArr[0] = 127;
        bArr[1] = -2;
        bArr[2] = -128;
        bArr[3] = 1;
        this.f17391e = 0;
        this.f17388b = str;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a() {
        this.f17391e = 0;
        this.f17392f = 0;
        this.f17393g = 0;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar, e0 e0Var) {
        e0Var.a();
        e0Var.b();
        this.f17389c = e0Var.f17386e;
        e0Var.b();
        this.f17390d = jVar.a(e0Var.f17385d, 1);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(boolean z10, long j10) {
        this.f17397k = j10;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        while (true) {
            int i10 = nVar.f18068c - nVar.f18067b;
            if (i10 <= 0) {
                return;
            }
            int i11 = this.f17391e;
            if (i11 == 0) {
                while (true) {
                    if (nVar.f18068c - nVar.f18067b > 0) {
                        int i12 = this.f17393g << 8;
                        this.f17393g = i12;
                        int iJ = i12 | nVar.j();
                        this.f17393g = iJ;
                        if (iJ == 2147385345) {
                            this.f17393g = 0;
                            this.f17392f = 4;
                            this.f17391e = 1;
                            break;
                        }
                    }
                }
            } else if (i11 == 1) {
                byte[] bArr = this.f17387a.f18066a;
                int iMin = Math.min(i10, 15 - this.f17392f);
                nVar.a(bArr, this.f17392f, iMin);
                int i13 = this.f17392f + iMin;
                this.f17392f = i13;
                if (i13 == 15) {
                    byte[] bArr2 = this.f17387a.f18066a;
                    if (this.f17395i == null) {
                        String str = this.f17389c;
                        String str2 = this.f17388b;
                        com.fyber.inneractive.sdk.player.exoplayer2.util.m mVar = new com.fyber.inneractive.sdk.player.exoplayer2.util.m(bArr2);
                        mVar.c(60);
                        int i14 = com.fyber.inneractive.sdk.player.exoplayer2.audio.t.f16590a[mVar.a(6)];
                        int i15 = com.fyber.inneractive.sdk.player.exoplayer2.audio.t.f16591b[mVar.a(4)];
                        int iA = mVar.a(5);
                        int i16 = iA >= 29 ? -1 : (com.fyber.inneractive.sdk.player.exoplayer2.audio.t.f16592c[iA] * 1000) / 2;
                        mVar.c(10);
                        com.fyber.inneractive.sdk.player.exoplayer2.o oVarA = com.fyber.inneractive.sdk.player.exoplayer2.o.a(str, "audio/vnd.dts", i16, -1, i14 + (mVar.a(2) > 0 ? 1 : 0), i15, null, null, str2);
                        this.f17395i = oVarA;
                        this.f17390d.a(oVarA);
                    }
                    this.f17396j = (((bArr2[5] & 2) << 12) | ((bArr2[6] & 255) << 4) | ((bArr2[7] & 240) >> 4)) + 1;
                    this.f17394h = (int) ((((long) (((((bArr2[4] & 1) << 6) | ((r3 & 252) >> 2)) + 1) * 32)) * 1000000) / ((long) this.f17395i.f17738s));
                    this.f17387a.e(0);
                    this.f17390d.a(15, this.f17387a);
                    this.f17391e = 2;
                }
            } else if (i11 == 2) {
                int iMin2 = Math.min(i10, this.f17396j - this.f17392f);
                this.f17390d.a(iMin2, nVar);
                int i17 = this.f17392f + iMin2;
                this.f17392f = i17;
                int i18 = this.f17396j;
                if (i17 == i18) {
                    this.f17390d.a(this.f17397k, 1, i18, 0, null);
                    this.f17397k += this.f17394h;
                    this.f17391e = 0;
                }
            }
        }
    }
}
