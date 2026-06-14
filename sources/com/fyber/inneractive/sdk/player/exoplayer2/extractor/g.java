package com.fyber.inneractive.sdk.player.exoplayer2.extractor;

import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.b f16725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f16727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedBlockingDeque f16728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f16729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f16730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicInteger f16731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f16732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.o f16733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f16734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.upstream.a f16735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16737m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f f16738n;

    public g(com.fyber.inneractive.sdk.player.exoplayer2.upstream.b bVar) {
        this.f16725a = bVar;
        ((com.fyber.inneractive.sdk.player.exoplayer2.upstream.l) bVar).getClass();
        this.f16726b = 65536;
        this.f16727c = new e();
        this.f16728d = new LinkedBlockingDeque();
        this.f16729e = new d();
        this.f16730f = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(32);
        this.f16731g = new AtomicInteger();
        this.f16736l = 65536;
    }

    public final void a(boolean z10) {
        int andSet = this.f16731g.getAndSet(z10 ? 0 : 2);
        a();
        e eVar = this.f16727c;
        eVar.f16694m = Long.MIN_VALUE;
        eVar.f16695n = Long.MIN_VALUE;
        if (andSet == 2) {
            this.f16733i = null;
        }
    }

    public final void b() {
        if (this.f16731g.getAndSet(2) == 0) {
            a();
        }
    }

    public final void c() {
        if (this.f16731g.compareAndSet(1, 0)) {
            return;
        }
        a();
    }

    public final long d() {
        long jMax;
        e eVar = this.f16727c;
        synchronized (eVar) {
            jMax = Math.max(eVar.f16694m, eVar.f16695n);
        }
        return jMax;
    }

    public final com.fyber.inneractive.sdk.player.exoplayer2.o e() {
        com.fyber.inneractive.sdk.player.exoplayer2.o oVar;
        e eVar = this.f16727c;
        synchronized (eVar) {
            oVar = eVar.f16697p ? null : eVar.f16698q;
        }
        return oVar;
    }

    public final void f() {
        long j10;
        e eVar = this.f16727c;
        synchronized (eVar) {
            int i10 = eVar.f16690i;
            if (i10 == 0) {
                j10 = -1;
            } else {
                int i11 = eVar.f16692k + i10;
                int i12 = eVar.f16682a;
                int i13 = (i11 - 1) % i12;
                eVar.f16692k = i11 % i12;
                eVar.f16691j += i10;
                eVar.f16690i = 0;
                j10 = eVar.f16684c[i13] + ((long) eVar.f16685d[i13]);
            }
        }
        if (j10 != -1) {
            a(j10);
        }
    }

    public final boolean a(boolean z10, long j10) {
        long j11;
        e eVar = this.f16727c;
        synchronized (eVar) {
            if (eVar.f16690i != 0) {
                long[] jArr = eVar.f16687f;
                int i10 = eVar.f16692k;
                if (j10 < jArr[i10]) {
                    j11 = -1;
                } else {
                    if (j10 <= eVar.f16695n || z10) {
                        int i11 = -1;
                        int i12 = 0;
                        while (i10 != eVar.f16693l && eVar.f16687f[i10] <= j10) {
                            if ((eVar.f16686e[i10] & 1) != 0) {
                                i11 = i12;
                            }
                            i10 = (i10 + 1) % eVar.f16682a;
                            i12++;
                        }
                        if (i11 != -1) {
                            int i13 = (eVar.f16692k + i11) % eVar.f16682a;
                            eVar.f16692k = i13;
                            eVar.f16691j += i11;
                            eVar.f16690i -= i11;
                            j11 = eVar.f16684c[i13];
                        }
                    }
                    j11 = -1;
                }
            } else {
                j11 = -1;
            }
        }
        if (j11 == -1) {
            return false;
        }
        a(j11);
        return true;
    }

    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.p pVar, com.fyber.inneractive.sdk.player.exoplayer2.decoder.c cVar, boolean z10, boolean z11, long j10) {
        int iO;
        long j11;
        byte b10;
        e eVar = this.f16727c;
        com.fyber.inneractive.sdk.player.exoplayer2.o oVar = this.f16733i;
        d dVar = this.f16729e;
        synchronized (eVar) {
            iO = 1;
            if (eVar.f16690i != 0) {
                if (!z10) {
                    com.fyber.inneractive.sdk.player.exoplayer2.o[] oVarArr = eVar.f16689h;
                    int i10 = eVar.f16692k;
                    if (oVarArr[i10] == oVar) {
                        if (cVar.f16653c == null && cVar.f16655e == 0) {
                            b10 = -3;
                        } else {
                            long j12 = eVar.f16687f[i10];
                            cVar.f16654d = j12;
                            cVar.f16651a = eVar.f16686e[i10];
                            dVar.f16678a = eVar.f16685d[i10];
                            dVar.f16679b = eVar.f16684c[i10];
                            dVar.f16681d = eVar.f16688g[i10];
                            eVar.f16694m = Math.max(eVar.f16694m, j12);
                            int i11 = eVar.f16690i - 1;
                            eVar.f16690i = i11;
                            int i12 = eVar.f16692k + 1;
                            eVar.f16692k = i12;
                            eVar.f16691j++;
                            if (i12 == eVar.f16682a) {
                                eVar.f16692k = 0;
                            }
                            if (i11 > 0) {
                                j11 = eVar.f16684c[eVar.f16692k];
                            } else {
                                j11 = dVar.f16679b + ((long) dVar.f16678a);
                            }
                            dVar.f16680c = j11;
                            b10 = -4;
                        }
                    }
                }
                pVar.f17746a = eVar.f16689h[eVar.f16692k];
                b10 = -5;
            } else if (z11) {
                cVar.f16651a = 4;
                b10 = -4;
            } else {
                com.fyber.inneractive.sdk.player.exoplayer2.o oVar2 = eVar.f16698q;
                if (oVar2 == null || (!z10 && oVar2 == oVar)) {
                    b10 = -3;
                } else {
                    pVar.f17746a = oVar2;
                    b10 = -5;
                }
            }
        }
        if (b10 == -5) {
            this.f16733i = pVar.f17746a;
            return -5;
        }
        if (b10 != -4) {
            if (b10 == -3) {
                return -3;
            }
            throw new IllegalStateException();
        }
        if (!cVar.b(4)) {
            if (cVar.f16654d < j10) {
                cVar.f16651a = Integer.MIN_VALUE | cVar.f16651a;
            }
            if (cVar.b(1073741824)) {
                d dVar2 = this.f16729e;
                long j13 = dVar2.f16679b;
                this.f16730f.c(1);
                a(j13, this.f16730f.f18066a, 1);
                long j14 = j13 + 1;
                byte b11 = this.f16730f.f18066a[0];
                boolean z12 = (b11 & 128) != 0;
                int i13 = b11 & 127;
                com.fyber.inneractive.sdk.player.exoplayer2.decoder.b bVar = cVar.f16652b;
                if (bVar.f16646a == null) {
                    bVar.f16646a = new byte[16];
                }
                a(j14, bVar.f16646a, i13);
                long j15 = j14 + ((long) i13);
                if (z12) {
                    this.f16730f.c(2);
                    a(j15, this.f16730f.f18066a, 2);
                    j15 += 2;
                    iO = this.f16730f.o();
                }
                int i14 = iO;
                com.fyber.inneractive.sdk.player.exoplayer2.decoder.b bVar2 = cVar.f16652b;
                int[] iArr = bVar2.f16647b;
                if (iArr == null || iArr.length < i14) {
                    iArr = new int[i14];
                }
                int[] iArr2 = iArr;
                int[] iArr3 = bVar2.f16648c;
                if (iArr3 == null || iArr3.length < i14) {
                    iArr3 = new int[i14];
                }
                int[] iArr4 = iArr3;
                if (z12) {
                    int i15 = i14 * 6;
                    this.f16730f.c(i15);
                    a(j15, this.f16730f.f18066a, i15);
                    j15 += (long) i15;
                    this.f16730f.e(0);
                    for (int i16 = 0; i16 < i14; i16++) {
                        iArr2[i16] = this.f16730f.o();
                        iArr4[i16] = this.f16730f.m();
                    }
                } else {
                    iArr2[0] = 0;
                    iArr4[0] = dVar2.f16678a - ((int) (j15 - dVar2.f16679b));
                }
                com.fyber.inneractive.sdk.player.exoplayer2.decoder.b bVar3 = cVar.f16652b;
                bVar3.a(i14, iArr2, iArr4, dVar2.f16681d, bVar3.f16646a);
                long j16 = dVar2.f16679b;
                int i17 = (int) (j15 - j16);
                dVar2.f16679b = j16 + ((long) i17);
                dVar2.f16678a -= i17;
            }
            int i18 = this.f16729e.f16678a;
            ByteBuffer byteBuffer = cVar.f16653c;
            if (byteBuffer == null) {
                cVar.f16653c = cVar.a(i18);
            } else {
                int iCapacity = byteBuffer.capacity();
                int iPosition = cVar.f16653c.position();
                int i19 = i18 + iPosition;
                if (iCapacity < i19) {
                    ByteBuffer byteBufferA = cVar.a(i19);
                    if (iPosition > 0) {
                        cVar.f16653c.position(0);
                        cVar.f16653c.limit(iPosition);
                        byteBufferA.put(cVar.f16653c);
                    }
                    cVar.f16653c = byteBufferA;
                }
            }
            d dVar3 = this.f16729e;
            long j17 = dVar3.f16679b;
            ByteBuffer byteBuffer2 = cVar.f16653c;
            int i20 = dVar3.f16678a;
            while (i20 > 0) {
                a(j17);
                int i21 = (int) (j17 - this.f16732h);
                int iMin = Math.min(i20, this.f16726b - i21);
                com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar = (com.fyber.inneractive.sdk.player.exoplayer2.upstream.a) this.f16728d.peek();
                byteBuffer2.put(aVar.f17873a, aVar.f17874b + i21, iMin);
                j17 += (long) iMin;
                i20 -= iMin;
            }
            a(this.f16729e.f16680c);
        }
        return -4;
    }

    public final void a(long j10, byte[] bArr, int i10) {
        int i11 = 0;
        while (i11 < i10) {
            a(j10);
            int i12 = (int) (j10 - this.f16732h);
            int iMin = Math.min(i10 - i11, this.f16726b - i12);
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar = (com.fyber.inneractive.sdk.player.exoplayer2.upstream.a) this.f16728d.peek();
            System.arraycopy(aVar.f17873a, aVar.f17874b + i12, bArr, i11, iMin);
            j10 += (long) iMin;
            i11 += iMin;
        }
    }

    public final void a(long j10) {
        int i10 = ((int) (j10 - this.f16732h)) / this.f16726b;
        for (int i11 = 0; i11 < i10; i11++) {
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.b bVar = this.f16725a;
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar = (com.fyber.inneractive.sdk.player.exoplayer2.upstream.a) this.f16728d.remove();
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.l lVar = (com.fyber.inneractive.sdk.player.exoplayer2.upstream.l) bVar;
            synchronized (lVar) {
                com.fyber.inneractive.sdk.player.exoplayer2.upstream.a[] aVarArr = lVar.f17974a;
                aVarArr[0] = aVar;
                lVar.a(aVarArr);
            }
            this.f16732h += (long) this.f16726b;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.o oVar) {
        boolean z10;
        if (oVar == null) {
            oVar = null;
        }
        e eVar = this.f16727c;
        synchronized (eVar) {
            z10 = true;
            if (oVar == null) {
                eVar.f16697p = true;
            } else {
                eVar.f16697p = false;
                com.fyber.inneractive.sdk.player.exoplayer2.o oVar2 = eVar.f16698q;
                int i10 = z.f18094a;
                if (!oVar.equals(oVar2)) {
                    eVar.f16698q = oVar;
                }
            }
            z10 = false;
        }
        f fVar = this.f16738n;
        if (fVar == null || !z10) {
            return;
        }
        fVar.e();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final int a(b bVar, int i10, boolean z10) throws InterruptedException, EOFException {
        int iA = 0;
        if (!this.f16731g.compareAndSet(0, 1)) {
            int iMin = Math.min(bVar.f16676f, i10);
            bVar.b(iMin);
            if (iMin == 0) {
                iMin = bVar.a(b.f16670g, 0, Math.min(i10, 4096), 0, true);
            }
            if (iMin != -1) {
                bVar.f16673c += (long) iMin;
            }
            if (iMin != -1) {
                return iMin;
            }
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        try {
            int iA2 = a(i10);
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar = this.f16735k;
            byte[] bArr = aVar.f17873a;
            int i11 = aVar.f17874b + this.f16736l;
            int i12 = bVar.f16676f;
            if (i12 != 0) {
                int iMin2 = Math.min(i12, iA2);
                System.arraycopy(bVar.f16674d, 0, bArr, i11, iMin2);
                bVar.b(iMin2);
                iA = iMin2;
            }
            if (iA == 0) {
                iA = bVar.a(bArr, i11, iA2, 0, true);
            }
            if (iA != -1) {
                bVar.f16673c += (long) iA;
            }
            if (iA == -1) {
                if (z10) {
                    c();
                    return -1;
                }
                throw new EOFException();
            }
            this.f16736l += iA;
            this.f16734j += (long) iA;
            c();
            return iA;
        } catch (Throwable th) {
            c();
            throw th;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final void a(int i10, com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        if (!this.f16731g.compareAndSet(0, 1)) {
            nVar.e(nVar.f18067b + i10);
            return;
        }
        while (i10 > 0) {
            int iA = a(i10);
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar = this.f16735k;
            nVar.a(aVar.f17873a, aVar.f17874b + this.f16736l, iA);
            this.f16736l += iA;
            this.f16734j += (long) iA;
            i10 -= iA;
        }
        c();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.r
    public final void a(long j10, int i10, int i11, int i12, byte[] bArr) {
        if (!this.f16731g.compareAndSet(0, 1)) {
            e eVar = this.f16727c;
            synchronized (eVar) {
                eVar.f16695n = Math.max(eVar.f16695n, j10);
            }
            return;
        }
        try {
            if (this.f16737m) {
                if ((i10 & 1) != 0 && this.f16727c.a(j10)) {
                    this.f16737m = false;
                }
                return;
            }
            this.f16727c.a(j10, i10, (this.f16734j - ((long) i11)) - ((long) i12), i11, bArr);
        } finally {
            c();
        }
    }

    public final void a() {
        e eVar = this.f16727c;
        eVar.f16691j = 0;
        eVar.f16692k = 0;
        eVar.f16693l = 0;
        eVar.f16690i = 0;
        eVar.f16696o = true;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.b bVar = this.f16725a;
        LinkedBlockingDeque linkedBlockingDeque = this.f16728d;
        ((com.fyber.inneractive.sdk.player.exoplayer2.upstream.l) bVar).a((com.fyber.inneractive.sdk.player.exoplayer2.upstream.a[]) linkedBlockingDeque.toArray(new com.fyber.inneractive.sdk.player.exoplayer2.upstream.a[linkedBlockingDeque.size()]));
        this.f16728d.clear();
        ((com.fyber.inneractive.sdk.player.exoplayer2.upstream.l) this.f16725a).a();
        this.f16732h = 0L;
        this.f16734j = 0L;
        this.f16735k = null;
        this.f16736l = this.f16726b;
    }

    public final int a(int i10) {
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.a aVar;
        if (this.f16736l == this.f16726b) {
            this.f16736l = 0;
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.l lVar = (com.fyber.inneractive.sdk.player.exoplayer2.upstream.l) this.f16725a;
            synchronized (lVar) {
                try {
                    lVar.f17976c++;
                    int i11 = lVar.f17977d;
                    if (i11 > 0) {
                        com.fyber.inneractive.sdk.player.exoplayer2.upstream.a[] aVarArr = lVar.f17978e;
                        int i12 = i11 - 1;
                        lVar.f17977d = i12;
                        aVar = aVarArr[i12];
                        aVarArr[i12] = null;
                    } else {
                        aVar = new com.fyber.inneractive.sdk.player.exoplayer2.upstream.a(0, new byte[65536]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f16735k = aVar;
            this.f16728d.add(aVar);
        }
        return Math.min(i10, this.f16726b - this.f16736l);
    }
}
