package io.odeeo.internal.m;

import io.odeeo.internal.i.j;
import io.odeeo.internal.i.v;
import io.odeeo.internal.i.w;
import io.odeeo.internal.i.x;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f73325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f73326b;

    public class a implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v f73327a;

        public a(v vVar) {
            this.f73327a = vVar;
        }

        @Override // io.odeeo.internal.i.v
        public long getDurationUs() {
            return this.f73327a.getDurationUs();
        }

        @Override // io.odeeo.internal.i.v
        public v.a getSeekPoints(long j10) {
            v.a seekPoints = this.f73327a.getSeekPoints(j10);
            w wVar = seekPoints.f72566a;
            w wVar2 = new w(wVar.f72571a, wVar.f72572b + d.this.f73325a);
            w wVar3 = seekPoints.f72567b;
            return new v.a(wVar2, new w(wVar3.f72571a, wVar3.f72572b + d.this.f73325a));
        }

        @Override // io.odeeo.internal.i.v
        public boolean isSeekable() {
            return this.f73327a.isSeekable();
        }
    }

    public d(long j10, j jVar) {
        this.f73325a = j10;
        this.f73326b = jVar;
    }

    @Override // io.odeeo.internal.i.j
    public void endTracks() {
        this.f73326b.endTracks();
    }

    @Override // io.odeeo.internal.i.j
    public void seekMap(v vVar) {
        this.f73326b.seekMap(new a(vVar));
    }

    @Override // io.odeeo.internal.i.j
    public x track(int i10, int i11) {
        return this.f73326b.track(i10, i11);
    }
}
