package io.bidmachine.media3.extractor.jpeg;

import e8.g;
import e8.o;
import io.bidmachine.media3.extractor.f;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.k;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f61742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f61743b;

    class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f61744b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h hVar, h hVar2) {
            super(hVar);
            this.f61744b = hVar2;
        }

        @Override // io.bidmachine.media3.extractor.f, io.bidmachine.media3.extractor.h
        public h.a getSeekPoints(long j10) {
            h.a seekPoints = this.f61744b.getSeekPoints(j10);
            o oVar = seekPoints.f61708a;
            o oVar2 = new o(oVar.f54619a, oVar.f54620b + e.this.f61742a);
            o oVar3 = seekPoints.f61709b;
            return new h.a(oVar2, new o(oVar3.f54619a, oVar3.f54620b + e.this.f61742a));
        }
    }

    public e(long j10, g gVar) {
        this.f61742a = j10;
        this.f61743b = gVar;
    }

    @Override // e8.g
    public void endTracks() {
        this.f61743b.endTracks();
    }

    @Override // e8.g
    public void seekMap(h hVar) {
        this.f61743b.seekMap(new a(hVar, hVar));
    }

    @Override // e8.g
    public k track(int i10, int i11) {
        return this.f61743b.track(i10, i11);
    }
}
