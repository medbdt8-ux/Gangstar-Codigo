package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls;

import com.fyber.inneractive.sdk.player.exoplayer2.source.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f16808b;

    public k(n nVar, int i10) {
        this.f16808b = nVar;
        this.f16807a = i10;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.v
    public final void a() throws IOException {
        n nVar = this.f16808b;
        nVar.f16816g.b();
        f fVar = nVar.f16812c;
        com.fyber.inneractive.sdk.player.exoplayer2.source.g gVar = fVar.f16762j;
        if (gVar != null) {
            throw gVar;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a aVar = fVar.f16763k;
        if (aVar != null) {
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.h hVar = (com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.h) fVar.f16757e.f16914d.get(aVar);
            hVar.f16901b.b();
            IOException iOException = hVar.f16909j;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.v
    public final boolean isReady() {
        boolean z10;
        n nVar = this.f16808b;
        int i10 = this.f16807a;
        if (nVar.f16834y) {
            return true;
        }
        if (nVar.f16833x == -9223372036854775807L) {
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.e eVar = ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) nVar.f16819j.valueAt(i10)).f16727c;
            synchronized (eVar) {
                z10 = eVar.f16690i == 0;
            }
            if (!z10) {
                return true;
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.v
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.p pVar, com.fyber.inneractive.sdk.player.exoplayer2.decoder.c cVar, boolean z10) {
        n nVar = this.f16808b;
        int i10 = this.f16807a;
        if (nVar.f16833x != -9223372036854775807L) {
            return -3;
        }
        loop0: while (nVar.f16820k.size() > 1) {
            int i11 = ((h) nVar.f16820k.getFirst()).f16769j;
            for (int i12 = 0; i12 < nVar.f16819j.size(); i12++) {
                if (nVar.f16831v[i12]) {
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.e eVar = ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) nVar.f16819j.valueAt(i12)).f16727c;
                    if ((eVar.f16690i == 0 ? eVar.f16699r : eVar.f16683b[eVar.f16692k]) == i11) {
                        break loop0;
                    }
                }
            }
            nVar.f16820k.removeFirst();
        }
        h hVar = (h) nVar.f16820k.getFirst();
        com.fyber.inneractive.sdk.player.exoplayer2.o oVar = hVar.f17765c;
        if (!oVar.equals(nVar.f16826q)) {
            com.fyber.inneractive.sdk.player.exoplayer2.source.f fVar = nVar.f16817h;
            int i13 = nVar.f16810a;
            int i14 = hVar.f17766d;
            Object obj = hVar.f17767e;
            long j10 = hVar.f17768f;
            if (fVar.f17781b != null) {
                fVar.f17780a.post(new com.fyber.inneractive.sdk.player.exoplayer2.source.e(fVar, i13, oVar, i14, obj, j10));
            }
        }
        nVar.f16826q = oVar;
        return ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) nVar.f16819j.valueAt(i10)).a(pVar, cVar, z10, nVar.f16834y, nVar.f16832w);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.v
    public final void a(long j10) {
        n nVar = this.f16808b;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVar = (com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) nVar.f16819j.valueAt(this.f16807a);
        if (nVar.f16834y && j10 > gVar.d()) {
            gVar.f();
        } else {
            gVar.a(true, j10);
        }
    }
}
