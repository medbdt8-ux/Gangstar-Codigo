package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg;

import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements com.fyber.inneractive.sdk.player.exoplayer2.extractor.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f17263a;

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        boolean zA;
        boolean zEquals;
        try {
            g gVar = new g();
            if (gVar.a(bVar, true) && (gVar.f17270a & 2) == 2) {
                int iMin = Math.min(gVar.f17274e, 8);
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(iMin);
                bVar.a(nVar.f18066a, 0, iMin, false);
                nVar.e(0);
                if (nVar.f18068c - nVar.f18067b >= 5 && nVar.j() == 127 && nVar.k() == 1179402563) {
                    this.f17263a = new d();
                } else {
                    nVar.e(0);
                    try {
                        zA = s.a(1, nVar, true);
                    } catch (com.fyber.inneractive.sdk.player.exoplayer2.r unused) {
                        zA = false;
                    }
                    if (zA) {
                        this.f17263a = new o();
                    } else {
                        nVar.e(0);
                        int i10 = i.f17277o;
                        int i11 = nVar.f18068c - nVar.f18067b;
                        byte[] bArr = i.f17278p;
                        if (i11 < bArr.length) {
                            zEquals = false;
                        } else {
                            byte[] bArr2 = new byte[bArr.length];
                            nVar.a(bArr2, 0, bArr.length);
                            zEquals = Arrays.equals(bArr2, bArr);
                        }
                        if (zEquals) {
                            this.f17263a = new i();
                        }
                    }
                }
                return true;
            }
        } catch (com.fyber.inneractive.sdk.player.exoplayer2.r unused2) {
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar) {
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA = jVar.a(0, 1);
        jVar.b();
        l lVar = this.f17263a;
        lVar.f17284c = jVar;
        lVar.f17283b = gVarA;
        lVar.f17282a = new f();
        lVar.a(true);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(long j10, long j11) {
        l lVar = this.f17263a;
        f fVar = lVar.f17282a;
        g gVar = fVar.f17264a;
        gVar.f17270a = 0;
        gVar.f17271b = 0L;
        gVar.f17272c = 0;
        gVar.f17273d = 0;
        gVar.f17274e = 0;
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = fVar.f17265b;
        nVar.f18067b = 0;
        nVar.f18068c = 0;
        fVar.f17266c = -1;
        fVar.f17268e = false;
        if (j10 == 0) {
            lVar.a(!lVar.f17293l);
        } else if (lVar.f17289h != 0) {
            lVar.f17286e = lVar.f17285d.c(j11);
            lVar.f17289h = 2;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, com.fyber.inneractive.sdk.player.exoplayer2.extractor.o oVar) throws InterruptedException, EOFException {
        l lVar = this.f17263a;
        int i10 = lVar.f17289h;
        if (i10 == 0) {
            boolean zA = true;
            while (zA) {
                if (!lVar.f17282a.a(bVar)) {
                    lVar.f17289h = 3;
                    return -1;
                }
                long j10 = bVar.f16673c;
                long j11 = lVar.f17287f;
                lVar.f17292k = j10 - j11;
                zA = lVar.a(lVar.f17282a.f17265b, j11, lVar.f17291j);
                if (zA) {
                    lVar.f17287f = bVar.f16673c;
                }
            }
            com.fyber.inneractive.sdk.player.exoplayer2.o oVar2 = lVar.f17291j.f17280a;
            lVar.f17290i = oVar2.f17738s;
            if (!lVar.f17294m) {
                lVar.f17283b.a(oVar2);
                lVar.f17294m = true;
            }
            c cVar = lVar.f17291j.f17281b;
            if (cVar != null) {
                lVar.f17285d = cVar;
            } else {
                long j12 = bVar.f16672b;
                if (j12 == -1) {
                    lVar.f17285d = new k();
                } else {
                    g gVar = lVar.f17282a.f17264a;
                    lVar.f17285d = new b(lVar.f17287f, j12, lVar, gVar.f17273d + gVar.f17274e, gVar.f17271b);
                }
            }
            lVar.f17291j = null;
            lVar.f17289h = 2;
            lVar.f17282a.a();
        } else if (i10 == 1) {
            bVar.a((int) lVar.f17287f);
            lVar.f17289h = 2;
        } else if (i10 == 2) {
            long jA = lVar.f17285d.a(bVar);
            if (jA >= 0) {
                oVar.f17242a = jA;
                return 1;
            }
            if (jA < -1) {
                lVar.a(-(jA + 2));
            }
            if (!lVar.f17293l) {
                lVar.f17284c.a(lVar.f17285d.b());
                lVar.f17293l = true;
            }
            if (lVar.f17292k <= 0 && !lVar.f17282a.a(bVar)) {
                lVar.f17289h = 3;
                return -1;
            }
            lVar.f17292k = 0L;
            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = lVar.f17282a.f17265b;
            long jA2 = lVar.a(nVar);
            if (jA2 >= 0) {
                long j13 = lVar.f17288g;
                if (j13 + jA2 >= lVar.f17286e) {
                    long j14 = (j13 * 1000000) / ((long) lVar.f17290i);
                    lVar.f17283b.a(nVar.f18068c, nVar);
                    lVar.f17283b.a(j14, 1, nVar.f18068c, 0, null);
                    lVar.f17286e = -1L;
                }
            }
            lVar.f17288g += jA2;
        } else {
            throw new IllegalStateException();
        }
        return 0;
    }
}
