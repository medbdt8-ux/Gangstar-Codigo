package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls;

import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.q;
import com.fyber.inneractive.sdk.player.exoplayer2.source.w;
import com.fyber.inneractive.sdk.player.exoplayer2.source.y;
import com.fyber.inneractive.sdk.player.exoplayer2.source.z;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.b0;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.x;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements x, w, com.fyber.inneractive.sdk.player.exoplayer2.extractor.j, com.fyber.inneractive.sdk.player.exoplayer2.extractor.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f16811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f16812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.b f16813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.o f16814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16815f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.source.f f16817h;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16823n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16824o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16825p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.o f16826q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16827r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16828s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public z f16829t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16830u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean[] f16831v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f16832w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f16833x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f16834y;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b0 f16816g = new b0("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f16818i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SparseArray f16819j = new SparseArray();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedList f16820k = new LinkedList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m f16821l = new m(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f16822m = new Handler();

    public n(int i10, i iVar, f fVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.b bVar, long j10, com.fyber.inneractive.sdk.player.exoplayer2.o oVar, int i11, com.fyber.inneractive.sdk.player.exoplayer2.source.f fVar2) {
        this.f16810a = i10;
        this.f16811b = iVar;
        this.f16812c = fVar;
        this.f16813d = bVar;
        this.f16814e = oVar;
        this.f16815f = i11;
        this.f16817h = fVar2;
        this.f16832w = j10;
        this.f16833x = j10;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.j
    public final void a(q qVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0140  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(long r41) {
        /*
            Method dump skipped, instruction units count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.n.b(long):boolean");
    }

    public final void c(long j10) {
        this.f16832w = j10;
        this.f16833x = j10;
        this.f16834y = false;
        this.f16820k.clear();
        if (this.f16816g.a()) {
            this.f16816g.f17876b.a(false);
            return;
        }
        int size = this.f16819j.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f16819j.valueAt(i10)).a(this.f16831v[i10]);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.f
    public final void e() {
        this.f16822m.post(this.f16821l);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.w
    public final long f() {
        long j10 = this.f16833x;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        if (this.f16834y) {
            return Long.MIN_VALUE;
        }
        return ((h) this.f16820k.getLast()).f17769g;
    }

    public final void h() {
        if (this.f16828s || this.f16824o || !this.f16823n) {
            return;
        }
        int size = this.f16819j.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f16819j.valueAt(i10)).e() == null) {
                return;
            }
        }
        int size2 = this.f16819j.size();
        int i11 = 0;
        char c10 = 0;
        int i12 = -1;
        while (true) {
            if (i11 >= size2) {
                break;
            }
            String str = ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f16819j.valueAt(i11)).e().f17725f;
            char c11 = "video".equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(str)) ? (char) 3 : "audio".equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(str)) ? (char) 2 : "text".equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(str)) ? (char) 1 : (char) 0;
            if (c11 > c10) {
                i12 = i11;
                c10 = c11;
            } else if (c11 == c10 && i12 != -1) {
                i12 = -1;
            }
            i11++;
        }
        y yVar = this.f16812c.f16758f;
        int i13 = yVar.f17845a;
        this.f16830u = -1;
        this.f16831v = new boolean[size2];
        y[] yVarArr = new y[size2];
        for (int i14 = 0; i14 < size2; i14++) {
            com.fyber.inneractive.sdk.player.exoplayer2.o oVarE = ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f16819j.valueAt(i14)).e();
            if (i14 == i12) {
                com.fyber.inneractive.sdk.player.exoplayer2.o[] oVarArr = new com.fyber.inneractive.sdk.player.exoplayer2.o[i13];
                for (int i15 = 0; i15 < i13; i15++) {
                    oVarArr[i15] = a(yVar.f17846b[i15], oVarE);
                }
                yVarArr[i14] = new y(oVarArr);
                this.f16830u = i14;
            } else {
                yVarArr[i14] = new y(a((c10 == 3 && "audio".equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(oVarE.f17725f))) ? this.f16814e : null, oVarE));
            }
        }
        this.f16829t = new z(yVarArr);
        this.f16824o = true;
        i iVar = this.f16811b;
        int i16 = iVar.f16796k - 1;
        iVar.f16796k = i16;
        if (i16 > 0) {
            return;
        }
        int i17 = 0;
        for (n nVar : iVar.f16799n) {
            i17 += nVar.f16829t.f17849a;
        }
        y[] yVarArr2 = new y[i17];
        int i18 = 0;
        for (n nVar2 : iVar.f16799n) {
            int i19 = nVar2.f16829t.f17849a;
            int i20 = 0;
            while (i20 < i19) {
                yVarArr2[i18] = nVar2.f16829t.f17850b[i20];
                i20++;
                i18++;
            }
        }
        iVar.f16798m = new z(yVarArr2);
        ((com.fyber.inneractive.sdk.player.exoplayer2.l) iVar.f16795j).f17628f.obtainMessage(8, iVar).sendToTarget();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.x
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.z zVar, long j10, long j11, boolean z10) {
        com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a aVar = (com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) zVar;
        com.fyber.inneractive.sdk.player.exoplayer2.source.f fVar = this.f16817h;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar = aVar.f17763a;
        int i10 = aVar.f17764b;
        int i11 = this.f16810a;
        com.fyber.inneractive.sdk.player.exoplayer2.o oVar = aVar.f17765c;
        int i12 = aVar.f17766d;
        Object obj = aVar.f17767e;
        long j12 = aVar.f17768f;
        long j13 = aVar.f17769g;
        long jC = aVar.c();
        if (fVar.f17781b != null) {
            fVar.f17780a.post(new com.fyber.inneractive.sdk.player.exoplayer2.source.c(fVar, kVar, i10, i11, oVar, i12, obj, j12, j13, j10, j11, jC));
        }
        if (z10) {
            return;
        }
        int size = this.f16819j.size();
        for (int i13 = 0; i13 < size; i13++) {
            ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f16819j.valueAt(i13)).a(this.f16831v[i13]);
        }
        i iVar = this.f16811b;
        iVar.getClass();
        if (iVar.f16798m == null) {
            return;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.l lVar = (com.fyber.inneractive.sdk.player.exoplayer2.l) iVar.f16795j;
        lVar.getClass();
        lVar.f17628f.obtainMessage(9, iVar).sendToTarget();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.x
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.z zVar, long j10, long j11) {
        com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a aVar = (com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a) zVar;
        f fVar = this.f16812c;
        fVar.getClass();
        if (aVar instanceof c) {
            c cVar = (c) aVar;
            fVar.f16761i = cVar.f16744i;
            fVar.a(cVar.f17763a.f17968a, cVar.f16747l, cVar.f16748m);
        }
        com.fyber.inneractive.sdk.player.exoplayer2.source.f fVar2 = this.f16817h;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar = aVar.f17763a;
        int i10 = aVar.f17764b;
        int i11 = this.f16810a;
        com.fyber.inneractive.sdk.player.exoplayer2.o oVar = aVar.f17765c;
        int i12 = aVar.f17766d;
        Object obj = aVar.f17767e;
        long j12 = aVar.f17768f;
        long j13 = aVar.f17769g;
        long jC = aVar.c();
        if (fVar2.f17781b != null) {
            fVar2.f17780a.post(new com.fyber.inneractive.sdk.player.exoplayer2.source.b(fVar2, kVar, i10, i11, oVar, i12, obj, j12, j13, j10, j11, jC));
        }
        if (!this.f16824o) {
            b(this.f16832w);
            return;
        }
        i iVar = this.f16811b;
        iVar.getClass();
        if (iVar.f16798m == null) {
            return;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.l lVar = (com.fyber.inneractive.sdk.player.exoplayer2.l) iVar.f16795j;
        lVar.getClass();
        lVar.f17628f.obtainMessage(9, iVar).sendToTarget();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011a  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.z r25, long r26, long r28, java.io.IOException r30) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.n.a(com.fyber.inneractive.sdk.player.exoplayer2.upstream.z, long, long, java.io.IOException):int");
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.j
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.g a(int i10, int i11) {
        if (this.f16819j.indexOfKey(i10) >= 0) {
            return (com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) this.f16819j.get(i10);
        }
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.g(this.f16813d);
        gVar.f16738n = this;
        gVar.f16727c.f16699r = this.f16827r;
        this.f16819j.put(i10, gVar);
        return gVar;
    }

    public static com.fyber.inneractive.sdk.player.exoplayer2.o a(com.fyber.inneractive.sdk.player.exoplayer2.o oVar, com.fyber.inneractive.sdk.player.exoplayer2.o oVar2) {
        String strA;
        if (oVar == null) {
            return oVar2;
        }
        int iC = com.fyber.inneractive.sdk.player.exoplayer2.util.i.c(oVar2.f17725f);
        if (iC == 1) {
            strA = a(oVar.f17722c, 1);
        } else {
            strA = iC == 2 ? a(oVar.f17722c, 2) : null;
        }
        return new com.fyber.inneractive.sdk.player.exoplayer2.o(oVar.f17720a, oVar2.f17724e, oVar2.f17725f, strA, oVar.f17721b, oVar2.f17726g, oVar.f17729j, oVar.f17730k, oVar2.f17731l, oVar2.f17732m, oVar2.f17733n, oVar2.f17735p, oVar2.f17734o, oVar2.f17736q, oVar2.f17737r, oVar2.f17738s, oVar2.f17739t, oVar2.f17740u, oVar2.f17741v, oVar.f17743x, oVar.f17744y, oVar2.f17745z, oVar2.f17742w, oVar2.f17727h, oVar2.f17728i, oVar2.f17723d);
    }

    public static String a(String str, int i10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("(\\s*,\\s*)|(\\s*$)");
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArrSplit) {
            if (i10 == com.fyber.inneractive.sdk.player.exoplayer2.util.i.c(com.fyber.inneractive.sdk.player.exoplayer2.util.i.a(str2))) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
        }
        if (sb2.length() > 0) {
            return sb2.toString();
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.j
    public final void b() {
        this.f16823n = true;
        this.f16822m.post(this.f16821l);
    }
}
