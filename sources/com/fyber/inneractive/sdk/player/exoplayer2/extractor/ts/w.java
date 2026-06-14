package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

import androidx.core.view.InputDeviceCompat;

/* JADX INFO: loaded from: classes5.dex */
public final class w implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f17546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17547b = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17551f;

    public w(v vVar) {
        this.f17546a = vVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.f0
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.util.v vVar, com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar, e0 e0Var) {
        this.f17546a.a(vVar, jVar, e0Var);
        this.f17551f = true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.f0
    public final void a() {
        this.f17551f = true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.f0
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar, boolean z10) {
        int iJ = z10 ? nVar.f18067b + nVar.j() : -1;
        if (this.f17551f) {
            if (!z10) {
                return;
            }
            this.f17551f = false;
            nVar.e(iJ);
            this.f17549d = 0;
        }
        while (true) {
            int i10 = nVar.f18068c - nVar.f18067b;
            if (i10 <= 0) {
                return;
            }
            int i11 = this.f17549d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iJ2 = nVar.j();
                    nVar.e(nVar.f18067b - 1);
                    if (iJ2 == 255) {
                        this.f17551f = true;
                        return;
                    }
                }
                int iMin = Math.min(nVar.f18068c - nVar.f18067b, 3 - this.f17549d);
                nVar.a(this.f17547b.f18066a, this.f17549d, iMin);
                int i12 = this.f17549d + iMin;
                this.f17549d = i12;
                if (i12 == 3) {
                    this.f17547b.c(3);
                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.f17547b;
                    nVar2.e(nVar2.f18067b + 1);
                    int iJ3 = this.f17547b.j();
                    int iJ4 = this.f17547b.j();
                    this.f17550e = (iJ3 & 128) != 0;
                    this.f17548c = (((iJ3 & 15) << 8) | iJ4) + 3;
                    int iA = this.f17547b.a();
                    int i13 = this.f17548c;
                    if (iA < i13) {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = this.f17547b;
                        byte[] bArr = nVar3.f18066a;
                        nVar3.c(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(i13, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.f17547b.f18066a, 0, 3);
                    }
                }
            } else {
                int iMin2 = Math.min(i10, this.f17548c - i11);
                nVar.a(this.f17547b.f18066a, this.f17549d, iMin2);
                int i14 = this.f17549d + iMin2;
                this.f17549d = i14;
                int i15 = this.f17548c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (this.f17550e) {
                        byte[] bArr2 = this.f17547b.f18066a;
                        int i16 = -1;
                        for (int i17 = 0; i17 < i15; i17++) {
                            i16 = com.fyber.inneractive.sdk.player.exoplayer2.util.z.f18101h[((i16 >>> 24) ^ (bArr2[i17] & 255)) & 255] ^ (i16 << 8);
                        }
                        int i18 = com.fyber.inneractive.sdk.player.exoplayer2.util.z.f18094a;
                        if (i16 != 0) {
                            this.f17551f = true;
                            return;
                        }
                        this.f17547b.c(this.f17548c - 4);
                    } else {
                        this.f17547b.c(i15);
                    }
                    this.f17546a.a(this.f17547b);
                    this.f17549d = 0;
                }
            }
        }
    }
}
