package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.m f17326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r f17330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17331f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.o f17335j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17336k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17337l;

    public b(String str) {
        byte[] bArr = new byte[8];
        this.f17326a = new com.fyber.inneractive.sdk.player.exoplayer2.util.m(bArr);
        this.f17327b = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(bArr);
        this.f17328c = str;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a() {
        this.f17331f = 0;
        this.f17332g = 0;
        this.f17333h = false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar, e0 e0Var) {
        e0Var.a();
        e0Var.b();
        this.f17329d = e0Var.f17386e;
        e0Var.b();
        this.f17330e = jVar.a(e0Var.f17385d, 1);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(boolean z10, long j10) {
        this.f17337l = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        int iA;
        int i10;
        String str;
        int iA2;
        int i11;
        int i12;
        while (true) {
            int i13 = nVar.f18068c - nVar.f18067b;
            if (i13 <= 0) {
                return;
            }
            int i14 = this.f17331f;
            if (i14 == 0) {
                while (true) {
                    if (nVar.f18068c - nVar.f18067b <= 0) {
                        break;
                    }
                    if (!this.f17333h) {
                        this.f17333h = nVar.j() == 11;
                    } else {
                        int iJ = nVar.j();
                        if (iJ == 119) {
                            this.f17333h = false;
                            this.f17331f = 1;
                            byte[] bArr = this.f17327b.f18066a;
                            bArr[0] = 11;
                            bArr[1] = 119;
                            this.f17332g = 2;
                            break;
                        }
                        this.f17333h = iJ == 11;
                    }
                }
            } else if (i14 == 1) {
                byte[] bArr2 = this.f17327b.f18066a;
                int iMin = Math.min(i13, 8 - this.f17332g);
                nVar.a(bArr2, this.f17332g, iMin);
                int i15 = this.f17332g + iMin;
                this.f17332g = i15;
                if (i15 == 8) {
                    this.f17326a.b(0);
                    com.fyber.inneractive.sdk.player.exoplayer2.util.m mVar = this.f17326a;
                    int i16 = (mVar.f18063b * 8) + mVar.f18064c;
                    mVar.c(40);
                    Object[] objArr = mVar.a(5) == 16;
                    mVar.b(i16);
                    int i17 = 6;
                    if (objArr != false) {
                        mVar.c(21);
                        iA2 = (mVar.a(11) + 1) * 2;
                        int iA3 = mVar.a(2);
                        if (iA3 == 3) {
                            i12 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.f16514c[mVar.a(2)];
                        } else {
                            i17 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.f16512a[mVar.a(2)];
                            i12 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.f16513b[iA3];
                        }
                        i11 = i17 * 256;
                        iA = mVar.a(3);
                        i10 = i12;
                        str = "audio/eac3";
                    } else {
                        mVar.c(32);
                        int iA4 = mVar.a(2);
                        int iA5 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.a(iA4, mVar.a(6));
                        mVar.c(8);
                        iA = mVar.a(3);
                        if ((iA & 1) != 0 && iA != 1) {
                            mVar.c(2);
                        }
                        if ((iA & 4) != 0) {
                            mVar.c(2);
                        }
                        if (iA == 2) {
                            mVar.c(2);
                        }
                        i10 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.f16513b[iA4];
                        str = "audio/ac3";
                        iA2 = iA5;
                        i11 = 1536;
                    }
                    int i18 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.f16515d[iA] + (mVar.b() ? 1 : 0);
                    com.fyber.inneractive.sdk.player.exoplayer2.o oVar = this.f17335j;
                    if (oVar == null || i18 != oVar.f17737r || i10 != oVar.f17738s || str != oVar.f17725f) {
                        com.fyber.inneractive.sdk.player.exoplayer2.o oVarA = com.fyber.inneractive.sdk.player.exoplayer2.o.a(this.f17329d, str, -1, -1, i18, i10, null, null, this.f17328c);
                        this.f17335j = oVarA;
                        this.f17330e.a(oVarA);
                    }
                    this.f17336k = iA2;
                    this.f17334i = (((long) i11) * 1000000) / ((long) this.f17335j.f17738s);
                    this.f17327b.e(0);
                    this.f17330e.a(8, this.f17327b);
                    this.f17331f = 2;
                }
            } else if (i14 == 2) {
                int iMin2 = Math.min(i13, this.f17336k - this.f17332g);
                this.f17330e.a(iMin2, nVar);
                int i19 = this.f17332g + iMin2;
                this.f17332g = i19;
                int i20 = this.f17336k;
                if (i19 == i20) {
                    this.f17330e.a(this.f17337l, 1, i20, 0, null);
                    this.f17337l += this.f17334i;
                    this.f17331f = 0;
                }
            }
        }
    }
}
