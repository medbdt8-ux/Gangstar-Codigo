package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.extractor.ts.TsExtractor;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements com.fyber.inneractive.sdk.player.exoplayer2.extractor.i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f17338l = com.fyber.inneractive.sdk.player.exoplayer2.util.z.a("AC-3");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f17339m = com.fyber.inneractive.sdk.player.exoplayer2.util.z.a("EAC3");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f17340n = com.fyber.inneractive.sdk.player.exoplayer2.util.z.a("HEVC");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f17342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f17344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f17345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SparseArray f17346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseBooleanArray f17347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.j f17348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f0 f17351k;

    public b0(int i10, com.fyber.inneractive.sdk.player.exoplayer2.util.v vVar, e eVar) {
        this.f17345e = eVar;
        this.f17341a = i10;
        if (i10 == 1 || i10 == 2) {
            this.f17342b = Collections.singletonList(vVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f17342b = arrayList;
            arrayList.add(vVar);
        }
        this.f17343c = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(940);
        this.f17347g = new SparseBooleanArray();
        this.f17346f = new SparseArray();
        this.f17344d = new SparseIntArray();
        a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
    
        r1 = r1 + 1;
     */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b r7) throws java.lang.InterruptedException, java.io.EOFException {
        /*
            r6 = this;
            com.fyber.inneractive.sdk.player.exoplayer2.util.n r0 = r6.f17343c
            byte[] r0 = r0.f18066a
            r1 = 940(0x3ac, float:1.317E-42)
            r2 = 0
            r7.a(r0, r2, r1, r2)
            r1 = r2
        Lb:
            r3 = 188(0xbc, float:2.63E-43)
            if (r1 >= r3) goto L27
            r3 = r2
        L10:
            r4 = 5
            if (r3 != r4) goto L18
            r7.a(r1)
            r7 = 1
            return r7
        L18:
            int r4 = r3 * 188
            int r4 = r4 + r1
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L24
            int r1 = r1 + 1
            goto Lb
        L24:
            int r3 = r3 + 1
            goto L10
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.b0.a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b):boolean");
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar) {
        this.f17348h = jVar;
        jVar.a(new com.fyber.inneractive.sdk.player.exoplayer2.extractor.p(-9223372036854775807L));
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(long j10, long j11) {
        int size = this.f17342b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((com.fyber.inneractive.sdk.player.exoplayer2.util.v) this.f17342b.get(i10)).f18092c = -9223372036854775807L;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.f17343c;
        nVar.f18067b = 0;
        nVar.f18068c = 0;
        this.f17344d.clear();
        a();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, com.fyber.inneractive.sdk.player.exoplayer2.extractor.o oVar) throws InterruptedException, EOFException {
        f0 f0Var;
        int iMin;
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.f17343c;
        byte[] bArr = nVar.f18066a;
        int i10 = nVar.f18067b;
        if (940 - i10 < 188) {
            int i11 = nVar.f18068c - i10;
            if (i11 > 0) {
                System.arraycopy(bArr, i10, bArr, 0, i11);
            }
            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.f17343c;
            nVar2.f18066a = bArr;
            nVar2.f18068c = i11;
            nVar2.f18067b = 0;
        }
        while (true) {
            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = this.f17343c;
            int i12 = nVar3.f18068c;
            int i13 = nVar3.f18067b;
            if (i12 - i13 < 188) {
                int i14 = 940 - i12;
                int i15 = bVar.f16676f;
                if (i15 == 0) {
                    iMin = 0;
                } else {
                    iMin = Math.min(i15, i14);
                    System.arraycopy(bVar.f16674d, 0, bArr, i12, iMin);
                    bVar.b(iMin);
                }
                if (iMin == 0) {
                    iMin = bVar.a(bArr, i12, i14, 0, true);
                }
                if (iMin != -1) {
                    bVar.f16673c += (long) iMin;
                }
                if (iMin == -1) {
                    return -1;
                }
                this.f17343c.d(i12 + iMin);
            } else {
                while (i13 < i12 && bArr[i13] != 71) {
                    i13++;
                }
                this.f17343c.e(i13);
                int i16 = i13 + TsExtractor.TS_PACKET_SIZE;
                if (i16 > i12) {
                    return 0;
                }
                int iB = this.f17343c.b();
                if ((8388608 & iB) != 0) {
                    this.f17343c.e(i16);
                    return 0;
                }
                boolean z10 = true;
                boolean z11 = (4194304 & iB) != 0;
                int i17 = (2096896 & iB) >> 8;
                boolean z12 = (iB & 32) != 0;
                boolean z13 = (iB & 16) != 0;
                if (this.f17341a != 2) {
                    int i18 = iB & 15;
                    int i19 = this.f17344d.get(i17, i18 - 1);
                    this.f17344d.put(i17, i18);
                    if (i19 == i18) {
                        if (z13) {
                            this.f17343c.e(i16);
                            return 0;
                        }
                    } else if (i18 == ((i19 + 1) & 15)) {
                    }
                    z10 = false;
                } else {
                    z10 = false;
                }
                if (z12) {
                    int iJ = this.f17343c.j();
                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar4 = this.f17343c;
                    nVar4.e(nVar4.f18067b + iJ);
                }
                if (z13 && (f0Var = (f0) this.f17346f.get(i17)) != null) {
                    if (z10) {
                        f0Var.a();
                    }
                    this.f17343c.d(i16);
                    f0Var.a(this.f17343c, z11);
                    this.f17343c.d(i12);
                }
                this.f17343c.e(i16);
                return 0;
            }
        }
    }

    public final void a() {
        this.f17347g.clear();
        this.f17346f.clear();
        this.f17345e.getClass();
        SparseArray sparseArray = new SparseArray();
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f17346f.put(sparseArray.keyAt(i10), (f0) sparseArray.valueAt(i10));
        }
        this.f17346f.put(0, new w(new z(this)));
        this.f17351k = null;
    }
}
