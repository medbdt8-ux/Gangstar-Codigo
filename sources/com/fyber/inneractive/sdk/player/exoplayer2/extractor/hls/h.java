package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls;

import com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.q;
import com.fyber.inneractive.sdk.player.exoplayer2.util.v;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.b {
    public static final AtomicInteger G = new AtomicInteger();
    public int A;
    public int B;
    public boolean C;
    public n D;
    public volatile boolean E;
    public volatile boolean F;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f16769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f16770k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a f16771l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h f16772m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.k f16773n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f16774o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f16775p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final v f16776q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f16777r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.i f16778s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f16779t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f16780u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final List f16781v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f16782w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n f16783x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f16784y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.i f16785z;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar, com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar2, com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a aVar, List list, int i10, Object obj, long j10, long j11, int i11, int i12, boolean z10, v vVar, h hVar2, byte[] bArr, byte[] bArr2) {
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.h aVar2 = (bArr == null || bArr2 == null) ? hVar : new a(hVar, bArr, bArr2);
        super(i10, i11, j10, j11, aVar.f16845b, aVar2, kVar, obj);
        this.f16770k = i12;
        this.f16773n = kVar2;
        this.f16771l = aVar;
        this.f16781v = list;
        this.f16775p = z10;
        this.f16776q = vVar;
        this.f16774o = aVar2 instanceof a;
        String lastPathSegment = kVar.f17968a.getLastPathSegment();
        this.f16777r = lastPathSegment;
        boolean z11 = true;
        boolean z12 = lastPathSegment.endsWith(".aac") || lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3") || lastPathSegment.endsWith(".mp3");
        this.f16782w = z12;
        if (hVar2 != null) {
            this.f16783x = hVar2.f16783x;
            this.f16784y = hVar2.f16784y;
            this.f16778s = hVar2.f16785z;
            boolean z13 = hVar2.f16771l != aVar;
            this.f16779t = z13;
            if (hVar2.f16770k == i12 && !z13) {
                z11 = false;
            }
            this.f16780u = z11;
        } else {
            this.f16783x = z12 ? new com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n() : null;
            this.f16784y = z12 ? new com.fyber.inneractive.sdk.player.exoplayer2.util.n(10) : null;
            this.f16778s = null;
            this.f16779t = false;
            this.f16780u = true;
        }
        this.f16772m = hVar;
        this.f16769j = G.getAndIncrement();
    }

    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.b bVarA;
        bVar.f16675e = 0;
        if (!bVar.a(this.f16784y.f18066a, 0, 10, true)) {
            return -9223372036854775807L;
        }
        this.f16784y.c(10);
        if (this.f16784y.l() != com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.n.f17711b) {
            return -9223372036854775807L;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.f16784y;
        nVar.e(nVar.f18067b + 3);
        int i10 = this.f16784y.i();
        int i11 = i10 + 10;
        if (i11 > this.f16784y.a()) {
            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.f16784y;
            byte[] bArr = nVar2.f18066a;
            nVar2.c(i11);
            System.arraycopy(bArr, 0, this.f16784y.f18066a, 0, 10);
        }
        if (!bVar.a(this.f16784y.f18066a, 10, i10, true) || (bVarA = this.f16783x.a(i10, this.f16784y.f18066a)) == null) {
            return -9223372036854775807L;
        }
        int length = bVarA.f17684a.length;
        for (int i12 = 0; i12 < length; i12++) {
            com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.o oVar = bVarA.f17684a[i12];
            if (oVar instanceof q) {
                q qVar = (q) oVar;
                if ("com.apple.streaming.transportStreamTimestamp".equals(qVar.f17714b)) {
                    System.arraycopy(qVar.f17715c, 0, this.f16784y.f18066a, 0, 8);
                    this.f16784y.c(8);
                    return this.f16784y.g();
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final void b() {
        this.E = true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.chunk.a
    public final long c() {
        return this.B;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f4 A[Catch: all -> 0x0203, TryCatch #2 {all -> 0x0203, blocks: (B:128:0x01e2, B:130:0x01f4, B:132:0x01fc, B:136:0x0207, B:135:0x0205, B:138:0x020f, B:147:0x022d, B:145:0x0222, B:146:0x022c, B:140:0x0216, B:142:0x021a), top: B:156:0x01e2, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x020f A[Catch: all -> 0x0203, TRY_LEAVE, TryCatch #2 {all -> 0x0203, blocks: (B:128:0x01e2, B:130:0x01f4, B:132:0x01fc, B:136:0x0207, B:135:0x0205, B:138:0x020f, B:147:0x022d, B:145:0x0222, B:146:0x022c, B:140:0x0216, B:142:0x021a), top: B:156:0x01e2, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0216 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f1  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void load() {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.h.load():void");
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final boolean a() {
        return this.E;
    }

    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.i a(long j10) {
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.i aVar;
        if (this.f16777r.endsWith(".aac")) {
            aVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.c(j10);
        } else if (!this.f16777r.endsWith(".ac3") && !this.f16777r.endsWith(".ec3")) {
            if (this.f16777r.endsWith(".mp3")) {
                aVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3.c(j10);
            } else {
                throw new IllegalArgumentException("Unkown extension for audio file: " + this.f16777r);
            }
        } else {
            aVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.a(j10);
        }
        aVar.a(this.D);
        return aVar;
    }
}
