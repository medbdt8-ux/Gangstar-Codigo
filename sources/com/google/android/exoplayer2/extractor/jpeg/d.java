package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.extractor.g;
import l2.h;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f22131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f22132b;

    class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f22133a;

        a(g gVar) {
            this.f22133a = gVar;
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public long getDurationUs() {
            return this.f22133a.getDurationUs();
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public g.a getSeekPoints(long j10) {
            g.a seekPoints = this.f22133a.getSeekPoints(j10);
            o oVar = seekPoints.f22096a;
            o oVar2 = new o(oVar.f79717a, oVar.f79718b + d.this.f22131a);
            o oVar3 = seekPoints.f22097b;
            return new g.a(oVar2, new o(oVar3.f79717a, oVar3.f79718b + d.this.f22131a));
        }

        @Override // com.google.android.exoplayer2.extractor.g
        public boolean isSeekable() {
            return this.f22133a.isSeekable();
        }
    }

    public d(long j10, h hVar) {
        this.f22131a = j10;
        this.f22132b = hVar;
    }

    @Override // l2.h
    public void endTracks() {
        this.f22132b.endTracks();
    }

    @Override // l2.h
    public void seekMap(g gVar) {
        this.f22132b.seekMap(new a(gVar));
    }

    @Override // l2.h
    public com.google.android.exoplayer2.extractor.h track(int i10, int i11) {
        return this.f22132b.track(i10, i11);
    }
}
