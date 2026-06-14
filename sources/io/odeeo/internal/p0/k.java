package io.odeeo.internal.p0;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.l0;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.n;
import io.odeeo.internal.d.q0;
import io.odeeo.internal.d.y0;

/* JADX INFO: loaded from: classes10.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public a f73943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.r0.d f73944b;

    public interface a {
        void onTrackSelectionsInvalidated();
    }

    public final io.odeeo.internal.r0.d a() {
        return (io.odeeo.internal.r0.d) io.odeeo.internal.s0.a.checkNotNull(this.f73944b);
    }

    public final void b() {
        a aVar = this.f73943a;
        if (aVar != null) {
            aVar.onTrackSelectionsInvalidated();
        }
    }

    public j getParameters() {
        return j.f73893y;
    }

    public final void init(a aVar, io.odeeo.internal.r0.d dVar) {
        this.f73943a = aVar;
        this.f73944b = dVar;
    }

    public boolean isSetParametersSupported() {
        return false;
    }

    public abstract void onSelectionActivated(@Nullable Object obj);

    public abstract l selectTracks(q0[] q0VarArr, l0 l0Var, t.a aVar, y0 y0Var) throws n;

    public void setParameters(j jVar) {
    }
}
