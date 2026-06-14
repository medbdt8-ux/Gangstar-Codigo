package io.odeeo.internal.r;

import io.odeeo.internal.d.t;
import io.odeeo.internal.r.d0;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<io.odeeo.internal.d.t> f74353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.i.x[] f74354b;

    public f0(List<io.odeeo.internal.d.t> list) {
        this.f74353a = list;
        this.f74354b = new io.odeeo.internal.i.x[list.size()];
    }

    public void consume(long j10, io.odeeo.internal.s0.x xVar) {
        if (xVar.bytesLeft() < 9) {
            return;
        }
        int i10 = xVar.readInt();
        int i11 = xVar.readInt();
        int unsignedByte = xVar.readUnsignedByte();
        if (i10 == 434 && i11 == 1195456820 && unsignedByte == 3) {
            io.odeeo.internal.i.b.consumeCcData(j10, xVar, this.f74354b);
        }
    }

    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        for (int i10 = 0; i10 < this.f74354b.length; i10++) {
            dVar.generateNewId();
            io.odeeo.internal.i.x xVarTrack = jVar.track(dVar.getTrackId(), 3);
            io.odeeo.internal.d.t tVar = this.f74353a.get(i10);
            String str = tVar.f71248l;
            io.odeeo.internal.s0.a.checkArgument("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            xVarTrack.format(new t.b().setId(dVar.getFormatId()).setSampleMimeType(str).setSelectionFlags(tVar.f71240d).setLanguage(tVar.f71239c).setAccessibilityChannel(tVar.D).setInitializationData(tVar.f71250n).build());
            this.f74354b[i10] = xVarTrack;
        }
    }
}
