package io.odeeo.internal.r;

import io.odeeo.internal.d.t;
import io.odeeo.internal.r.d0;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class s implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public io.odeeo.internal.d.t f74542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.odeeo.internal.s0.e0 f74543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.odeeo.internal.i.x f74544c;

    public s(String str) {
        this.f74542a = new t.b().setSampleMimeType(str).build();
    }

    public final void a() {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74543b);
        g0.castNonNull(this.f74544c);
    }

    @Override // io.odeeo.internal.r.x
    public void consume(io.odeeo.internal.s0.x xVar) {
        a();
        long lastAdjustedTimestampUs = this.f74543b.getLastAdjustedTimestampUs();
        long timestampOffsetUs = this.f74543b.getTimestampOffsetUs();
        if (lastAdjustedTimestampUs == -9223372036854775807L || timestampOffsetUs == -9223372036854775807L) {
            return;
        }
        io.odeeo.internal.d.t tVar = this.f74542a;
        if (timestampOffsetUs != tVar.f71252p) {
            io.odeeo.internal.d.t tVarBuild = tVar.buildUpon().setSubsampleOffsetUs(timestampOffsetUs).build();
            this.f74542a = tVarBuild;
            this.f74544c.format(tVarBuild);
        }
        int iBytesLeft = xVar.bytesLeft();
        this.f74544c.sampleData(xVar, iBytesLeft);
        this.f74544c.sampleMetadata(lastAdjustedTimestampUs, 1, iBytesLeft, 0, null);
    }

    @Override // io.odeeo.internal.r.x
    public void init(io.odeeo.internal.s0.e0 e0Var, io.odeeo.internal.i.j jVar, d0.d dVar) {
        this.f74543b = e0Var;
        dVar.generateNewId();
        io.odeeo.internal.i.x xVarTrack = jVar.track(dVar.getTrackId(), 5);
        this.f74544c = xVarTrack;
        xVarTrack.format(this.f74542a);
    }
}
