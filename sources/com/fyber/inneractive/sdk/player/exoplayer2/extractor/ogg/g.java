package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg;

import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.io.EOFException;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f17269h = z.a("OggS");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f17275f = new int[255];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17276g = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(255);

    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, boolean z10) throws com.fyber.inneractive.sdk.player.exoplayer2.r, EOFException {
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.f17276g;
        nVar.f18067b = 0;
        nVar.f18068c = 0;
        this.f17270a = 0;
        this.f17271b = 0L;
        this.f17272c = 0;
        this.f17273d = 0;
        this.f17274e = 0;
        long j10 = bVar.f16672b;
        if ((j10 != -1 && j10 - (bVar.f16673c + ((long) bVar.f16675e)) < 27) || !bVar.a(nVar.f18066a, 0, 27, true)) {
            if (z10) {
                return false;
            }
            throw new EOFException();
        }
        if (this.f17276g.k() != f17269h) {
            if (z10) {
                return false;
            }
            throw new com.fyber.inneractive.sdk.player.exoplayer2.r("expected OggS capture pattern at begin of page");
        }
        if (this.f17276g.j() != 0) {
            if (z10) {
                return false;
            }
            throw new com.fyber.inneractive.sdk.player.exoplayer2.r("unsupported bit stream revision");
        }
        this.f17270a = this.f17276g.j();
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.f17276g;
        byte[] bArr = nVar2.f18066a;
        int i10 = nVar2.f18067b;
        int i11 = i10 + 1;
        nVar2.f18067b = i11;
        long j11 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        nVar2.f18067b = i12;
        long j12 = j11 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        nVar2.f18067b = i13;
        long j13 = j12 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        nVar2.f18067b = i14;
        long j14 = j13 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        nVar2.f18067b = i15;
        long j15 = j14 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        nVar2.f18067b = i16;
        long j16 = j15 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        nVar2.f18067b = i17;
        long j17 = j16 | ((((long) bArr[i16]) & 255) << 48);
        nVar2.f18067b = i10 + 8;
        this.f17271b = j17 | ((255 & ((long) bArr[i17])) << 56);
        nVar2.e();
        this.f17276g.e();
        this.f17276g.e();
        int iJ = this.f17276g.j();
        this.f17272c = iJ;
        this.f17273d = iJ + 27;
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = this.f17276g;
        nVar3.f18067b = 0;
        nVar3.f18068c = 0;
        bVar.a(nVar3.f18066a, 0, iJ, false);
        for (int i18 = 0; i18 < this.f17272c; i18++) {
            this.f17275f[i18] = this.f17276g.j();
            this.f17274e += this.f17275f[i18];
        }
        return true;
    }
}
