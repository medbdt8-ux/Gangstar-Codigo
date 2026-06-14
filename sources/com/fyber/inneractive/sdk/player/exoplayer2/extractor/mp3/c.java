package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3;

import com.fyber.inneractive.sdk.player.exoplayer2.extractor.i;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.j;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.m;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.r;
import com.fyber.inneractive.sdk.player.exoplayer2.util.n;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.io.EOFException;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f17000m = z.a("Xing");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f17001n = z.a("Info");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f17002o = z.a("VBRI");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17003a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f17007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r f17008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.metadata.b f17010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f17011i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f17013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17014l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f17004b = new n(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.n f17005c = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.n();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f17006d = new m();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17012j = -9223372036854775807L;

    public c(long j10) {
        this.f17003a = j10;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        return a(bVar, true);
    }

    public final a b(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        bVar.a(this.f17004b.f18066a, 0, 4, false);
        this.f17004b.e(0);
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.n.a(this.f17004b.b(), this.f17005c);
        return new a(this.f17005c.f17240f, bVar.f16673c, bVar.f16672b);
    }

    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, boolean z10) throws InterruptedException, com.fyber.inneractive.sdk.player.exoplayer2.r, EOFException {
        int i10;
        int i11;
        int iA;
        int i12 = z10 ? 16384 : 131072;
        bVar.f16675e = 0;
        if (bVar.f16673c == 0) {
            int i13 = 0;
            while (true) {
                bVar.a(this.f17004b.f18066a, 0, 10, false);
                this.f17004b.e(0);
                if (this.f17004b.l() != com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n.f17711b) {
                    break;
                }
                n nVar = this.f17004b;
                nVar.e(nVar.f18067b + 3);
                int i14 = this.f17004b.i();
                int i15 = i14 + 10;
                if (this.f17010h == null) {
                    byte[] bArr = new byte[i15];
                    System.arraycopy(this.f17004b.f18066a, 0, bArr, 0, 10);
                    bVar.a(bArr, 10, i14, false);
                    com.fyber.inneractive.sdk.player.exoplayer2.metadata.b bVarA = new com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n(null).a(i15, bArr);
                    this.f17010h = bVarA;
                    if (bVarA != null) {
                        this.f17006d.a(bVarA);
                    }
                } else {
                    bVar.a(i14, false);
                }
                i13 += i15;
            }
            bVar.f16675e = 0;
            bVar.a(i13, false);
            i10 = (int) (bVar.f16673c + ((long) bVar.f16675e));
            if (!z10) {
                bVar.a(i10);
            }
            i11 = 0;
        } else {
            i10 = 0;
            i11 = 0;
        }
        int i16 = i11;
        int i17 = i16;
        while (true) {
            if (!bVar.a(this.f17004b.f18066a, 0, 4, i11 > 0)) {
                break;
            }
            this.f17004b.e(0);
            int iB = this.f17004b.b();
            if ((i16 == 0 || ((-128000) & iB) == (((long) i16) & (-128000))) && (iA = com.fyber.inneractive.sdk.player.exoplayer2.extractor.n.a(iB)) != -1) {
                i11++;
                if (i11 != 1) {
                    if (i11 == 4) {
                        break;
                    }
                } else {
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.n.a(iB, this.f17005c);
                    i16 = iB;
                }
                bVar.a(iA - 4, false);
            } else {
                int i18 = i17 + 1;
                if (i17 == i12) {
                    if (z10) {
                        return false;
                    }
                    throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Searched too many bytes.");
                }
                if (z10) {
                    bVar.f16675e = 0;
                    bVar.a(i10 + i18, false);
                } else {
                    bVar.a(1);
                }
                i16 = 0;
                i17 = i18;
                i11 = 0;
            }
        }
        if (z10) {
            bVar.a(i10 + i17);
        } else {
            bVar.f16675e = 0;
        }
        this.f17009g = i16;
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(j jVar) {
        this.f17007e = jVar;
        this.f17008f = jVar.a(0, 1);
        this.f17007e.b();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(long j10, long j11) {
        this.f17009g = 0;
        this.f17012j = -9223372036854775807L;
        this.f17013k = 0L;
        this.f17014l = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b r40, com.fyber.inneractive.sdk.player.exoplayer2.extractor.o r41) throws java.lang.InterruptedException, com.fyber.inneractive.sdk.player.exoplayer2.r, java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3.c.a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b, com.fyber.inneractive.sdk.player.exoplayer2.extractor.o):int");
    }
}
