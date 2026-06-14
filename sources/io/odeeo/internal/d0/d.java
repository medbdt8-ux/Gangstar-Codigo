package io.odeeo.internal.d0;

import androidx.annotation.VisibleForTesting;
import io.odeeo.internal.c0.l;
import io.odeeo.internal.d.y0;

/* JADX INFO: loaded from: classes10.dex */
@VisibleForTesting(otherwise = 3)
public final class d extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f71524d;

    public d(y0 y0Var, a aVar) {
        super(y0Var);
        io.odeeo.internal.s0.a.checkState(y0Var.getPeriodCount() == 1);
        io.odeeo.internal.s0.a.checkState(y0Var.getWindowCount() == 1);
        this.f71524d = aVar;
    }

    @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
    public y0.b getPeriod(int i10, y0.b bVar, boolean z10) {
        this.f70615c.getPeriod(i10, bVar, z10);
        long j10 = bVar.f71355d;
        if (j10 == -9223372036854775807L) {
            j10 = this.f71524d.f71488d;
        }
        bVar.set(bVar.f71352a, bVar.f71353b, bVar.f71354c, j10, bVar.getPositionInWindowUs(), this.f71524d, bVar.f71357f);
        return bVar;
    }
}
