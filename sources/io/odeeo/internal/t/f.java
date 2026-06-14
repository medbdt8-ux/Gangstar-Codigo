package io.odeeo.internal.t;

import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.t;
import io.odeeo.internal.t.a;
import io.odeeo.internal.t.h;
import io.odeeo.internal.t.n;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements h.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f75049c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f75048b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f75050d = true;

    @Override // io.odeeo.internal.t.h.b
    public h createAdapter(h.a aVar) throws IOException {
        int i10 = this.f75048b;
        if ((i10 != 1 || g0.f74881a < 23) && (i10 != 0 || g0.f74881a < 31)) {
            return new n.c().createAdapter(aVar);
        }
        int trackType = t.getTrackType(aVar.f75058c.f71248l);
        p.i("DefaultMediaCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + g0.getTrackTypeString(trackType));
        return new a.b(trackType, this.f75049c, this.f75050d).createAdapter(aVar);
    }

    public void experimentalSetImmediateCodecStartAfterFlushEnabled(boolean z10) {
        this.f75050d = z10;
    }

    public void experimentalSetSynchronizeCodecInteractionsWithQueueingEnabled(boolean z10) {
        this.f75049c = z10;
    }

    public f forceDisableAsynchronous() {
        this.f75048b = 2;
        return this;
    }

    public f forceEnableAsynchronous() {
        this.f75048b = 1;
        return this;
    }
}
