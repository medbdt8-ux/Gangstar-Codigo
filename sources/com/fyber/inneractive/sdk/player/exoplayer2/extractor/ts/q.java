package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

/* JADX INFO: loaded from: classes5.dex */
public final class q implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.n f17504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r f17507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17508f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17514l;

    public q(String str) {
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(4);
        this.f17503a = nVar;
        nVar.f18066a[0] = -1;
        this.f17504b = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.n();
        this.f17505c = str;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a() {
        this.f17508f = 0;
        this.f17509g = 0;
        this.f17511i = false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar, e0 e0Var) {
        e0Var.a();
        e0Var.b();
        this.f17506d = e0Var.f17386e;
        e0Var.b();
        this.f17507e = jVar.a(e0Var.f17385d, 1);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(boolean z10, long j10) {
        this.f17514l = j10;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        while (true) {
            int i10 = nVar.f18068c;
            int i11 = nVar.f18067b;
            int i12 = i10 - i11;
            if (i12 <= 0) {
                return;
            }
            int i13 = this.f17508f;
            if (i13 == 0) {
                byte[] bArr = nVar.f18066a;
                while (true) {
                    if (i11 < i10) {
                        byte b10 = bArr[i11];
                        boolean z10 = (b10 & 255) == 255;
                        boolean z11 = this.f17511i && (b10 & 224) == 224;
                        this.f17511i = z10;
                        if (z11) {
                            nVar.e(i11 + 1);
                            this.f17511i = false;
                            this.f17503a.f18066a[1] = bArr[i11];
                            this.f17509g = 2;
                            this.f17508f = 1;
                            break;
                        }
                        i11++;
                    } else {
                        nVar.e(i10);
                        break;
                    }
                }
            } else if (i13 == 1) {
                int iMin = Math.min(i12, 4 - this.f17509g);
                nVar.a(this.f17503a.f18066a, this.f17509g, iMin);
                int i14 = this.f17509g + iMin;
                this.f17509g = i14;
                if (i14 >= 4) {
                    this.f17503a.e(0);
                    if (!com.fyber.inneractive.sdk.player.exoplayer2.extractor.n.a(this.f17503a.b(), this.f17504b)) {
                        this.f17509g = 0;
                        this.f17508f = 1;
                    } else {
                        com.fyber.inneractive.sdk.player.exoplayer2.extractor.n nVar2 = this.f17504b;
                        this.f17513k = nVar2.f17237c;
                        if (!this.f17510h) {
                            long j10 = ((long) nVar2.f17241g) * 1000000;
                            int i15 = nVar2.f17238d;
                            this.f17512j = j10 / ((long) i15);
                            this.f17507e.a(com.fyber.inneractive.sdk.player.exoplayer2.o.a(this.f17506d, nVar2.f17236b, -1, 4096, nVar2.f17239e, i15, null, null, this.f17505c));
                            this.f17510h = true;
                        }
                        this.f17503a.e(0);
                        this.f17507e.a(4, this.f17503a);
                        this.f17508f = 2;
                    }
                }
            } else if (i13 == 2) {
                int iMin2 = Math.min(i12, this.f17513k - this.f17509g);
                this.f17507e.a(iMin2, nVar);
                int i16 = this.f17509g + iMin2;
                this.f17509g = i16;
                int i17 = this.f17513k;
                if (i16 >= i17) {
                    this.f17507e.a(this.f17514l, 1, i17, 0, null);
                    this.f17514l += this.f17512j;
                    this.f17509g = 0;
                    this.f17508f = 0;
                }
            }
        }
    }
}
