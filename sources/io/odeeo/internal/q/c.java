package io.odeeo.internal.q;

import io.odeeo.internal.d.g0;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.j;
import io.odeeo.internal.i.l;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.x;
import io.odeeo.internal.q.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class c implements io.odeeo.internal.i.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f73976d = new l() { // from class: ub.a
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return c.a();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f73977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f73978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f73979c;

    public static /* synthetic */ io.odeeo.internal.i.h[] a() {
        return new io.odeeo.internal.i.h[]{new c()};
    }

    @Override // io.odeeo.internal.i.h
    public void init(j jVar) {
        this.f73977a = jVar;
    }

    @Override // io.odeeo.internal.i.h
    public int read(io.odeeo.internal.i.i iVar, u uVar) throws IOException {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f73977a);
        if (this.f73978b == null) {
            if (!a(iVar)) {
                throw g0.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            iVar.resetPeekPosition();
        }
        if (!this.f73979c) {
            x xVarTrack = this.f73977a.track(0, 1);
            this.f73977a.endTracks();
            this.f73978b.a(this.f73977a, xVarTrack);
            this.f73979c = true;
        }
        return this.f73978b.a(iVar, uVar);
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        h hVar = this.f73978b;
        if (hVar != null) {
            hVar.a(j10, j11);
        }
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(io.odeeo.internal.i.i iVar) throws IOException {
        try {
            return a(iVar);
        } catch (g0 unused) {
            return false;
        }
    }

    public final boolean a(io.odeeo.internal.i.i iVar) throws IOException {
        e eVar = new e();
        if (eVar.populate(iVar, true) && (eVar.f73986b & 2) == 2) {
            int iMin = Math.min(eVar.f73993i, 8);
            io.odeeo.internal.s0.x xVar = new io.odeeo.internal.s0.x(iMin);
            iVar.peekFully(xVar.getData(), 0, iMin);
            if (b.verifyBitstreamType(a(xVar))) {
                this.f73978b = new b();
            } else if (i.verifyBitstreamType(a(xVar))) {
                this.f73978b = new i();
            } else if (g.verifyBitstreamType(a(xVar))) {
                this.f73978b = new g();
            }
            return true;
        }
        return false;
    }

    public static io.odeeo.internal.s0.x a(io.odeeo.internal.s0.x xVar) {
        xVar.setPosition(0);
        return xVar;
    }
}
