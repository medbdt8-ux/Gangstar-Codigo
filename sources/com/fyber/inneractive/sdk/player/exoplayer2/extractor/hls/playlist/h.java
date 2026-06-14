package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist;

import android.os.Looper;
import android.os.SystemClock;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.n;
import com.fyber.inneractive.sdk.player.exoplayer2.l;
import com.fyber.inneractive.sdk.player.exoplayer2.r;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.b0;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.d0;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.v;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.x;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.y;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.z;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements x, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f16901b = new b0("HlsPlaylistTracker:MediaPlaylist");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f16902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f16903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f16905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f16906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f16907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IOException f16909j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ k f16910k;

    public h(k kVar, a aVar, long j10) {
        this.f16910k = kVar;
        this.f16900a = aVar;
        this.f16906g = j10;
        this.f16902c = new d0(kVar.f16911a.f16743a.a(), com.fyber.inneractive.sdk.player.exoplayer2.util.x.a(kVar.f16920j.f16874a, aVar.f16844a), kVar.f16912b);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.x
    public final void a(z zVar, long j10, long j11, boolean z10) {
        d0 d0Var = (d0) zVar;
        com.fyber.inneractive.sdk.player.exoplayer2.source.f fVar = this.f16910k.f16919i;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar = d0Var.f17946a;
        long j12 = d0Var.f17951f;
        if (fVar.f17781b != null) {
            fVar.f17780a.post(new com.fyber.inneractive.sdk.player.exoplayer2.source.c(fVar, kVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j10, j11, j12));
        }
    }

    public final void b() {
        this.f16907h = 0L;
        if (this.f16908i || this.f16901b.a()) {
            return;
        }
        b0 b0Var = this.f16901b;
        d0 d0Var = this.f16902c;
        int i10 = this.f16910k.f16913c;
        b0Var.getClass();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException();
        }
        y yVar = new y(b0Var, looperMyLooper, d0Var, this, i10, SystemClock.elapsedRealtime());
        if (b0Var.f17876b != null) {
            throw new IllegalStateException();
        }
        b0Var.f17876b = yVar;
        yVar.f18027e = null;
        b0Var.f17875a.execute(yVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16908i = false;
        b();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.x
    public final void a(z zVar, long j10, long j11) {
        d0 d0Var = (d0) zVar;
        e eVar = d0Var.f17949d;
        if (eVar instanceof d) {
            a((d) eVar);
            com.fyber.inneractive.sdk.player.exoplayer2.source.f fVar = this.f16910k.f16919i;
            com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar = d0Var.f17946a;
            long j12 = d0Var.f17951f;
            if (fVar.f17781b != null) {
                fVar.f17780a.post(new com.fyber.inneractive.sdk.player.exoplayer2.source.b(fVar, kVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j10, j11, j12));
                return;
            }
            return;
        }
        this.f16909j = new r("Loaded playlist has unexpected type.");
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.x
    public final int a(z zVar, long j10, long j11, IOException iOException) {
        boolean z10;
        int i10;
        d0 d0Var = (d0) zVar;
        boolean z11 = iOException instanceof r;
        com.fyber.inneractive.sdk.player.exoplayer2.source.f fVar = this.f16910k.f16919i;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.k kVar = d0Var.f17946a;
        long j12 = d0Var.f17951f;
        if (fVar.f17781b != null) {
            z10 = z11;
            fVar.f17780a.post(new com.fyber.inneractive.sdk.player.exoplayer2.source.d(fVar, kVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, iOException, z10));
        } else {
            z10 = z11;
        }
        if (z10) {
            return 3;
        }
        if ((iOException instanceof v) && ((i10 = ((v) iOException).f18020a) == 404 || i10 == 410)) {
            a();
            k kVar2 = this.f16910k;
            if (kVar2.f16921k == this.f16900a) {
                List list = kVar2.f16920j.f16846b;
                int size = list.size();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                for (int i11 = 0; i11 < size; i11++) {
                    h hVar = (h) kVar2.f16914d.get(list.get(i11));
                    if (jElapsedRealtime > hVar.f16907h) {
                        kVar2.f16921k = hVar.f16900a;
                        hVar.b();
                    }
                }
            }
            return 2;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.d r29) {
        /*
            Method dump skipped, instruction units count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.h.a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.d):void");
    }

    public final void a() {
        this.f16907h = SystemClock.elapsedRealtime() + 60000;
        k kVar = this.f16910k;
        a aVar = this.f16900a;
        int size = kVar.f16917g.size();
        for (int i10 = 0; i10 < size; i10++) {
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.i iVar = (com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.i) kVar.f16917g.get(i10);
            for (n nVar : iVar.f16799n) {
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.f fVar = nVar.f16812c;
                int iA = fVar.f16758f.a(aVar.f16845b);
                if (iA != -1) {
                    com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b bVar = fVar.f16768p;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= bVar.f17858b) {
                            i11 = -1;
                            break;
                        } else if (bVar.f17859c[i11] == iA) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    if (i11 != -1) {
                        fVar.f16768p.a(i11);
                    }
                }
            }
            if (iVar.f16798m != null) {
                l lVar = (l) iVar.f16795j;
                lVar.getClass();
                lVar.f17628f.obtainMessage(9, iVar).sendToTarget();
            } else {
                for (n nVar2 : iVar.f16799n) {
                    if (!nVar2.f16824o) {
                        nVar2.b(nVar2.f16832w);
                    }
                }
            }
        }
    }
}
