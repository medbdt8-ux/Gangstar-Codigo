package io.odeeo.internal.r;

import io.odeeo.internal.d.t;
import io.odeeo.internal.r.d0;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<io.odeeo.internal.d.t> f74593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.i.x[] f74594b;

    public z(List<io.odeeo.internal.d.t> list) {
        this.f74593a = list;
        this.f74594b = new io.odeeo.internal.i.x[list.size()];
    }

    public void consume(long j10, io.odeeo.internal.s0.x xVar) {
        io.odeeo.internal.i.b.consume(j10, xVar, this.f74594b);
    }

    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        for (int i10 = 0; i10 < this.f74594b.length; i10++) {
            dVar.generateNewId();
            io.odeeo.internal.i.x xVarTrack = jVar.track(dVar.getTrackId(), 3);
            io.odeeo.internal.d.t tVar = this.f74593a.get(i10);
            String str = tVar.f71248l;
            io.odeeo.internal.s0.a.checkArgument("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption mime type provided: " + str);
            String formatId = tVar.f71237a;
            if (formatId == null) {
                formatId = dVar.getFormatId();
            }
            xVarTrack.format(new t.b().setId(formatId).setSampleMimeType(str).setSelectionFlags(tVar.f71240d).setLanguage(tVar.f71239c).setAccessibilityChannel(tVar.D).setInitializationData(tVar.f71250n).build());
            this.f74594b[i10] = xVarTrack;
        }
    }
}
