package io.odeeo.internal.c0;

import io.odeeo.internal.d.y0;

/* JADX INFO: loaded from: classes10.dex */
public abstract class l extends y0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0 f70615c;

    public l(y0 y0Var) {
        this.f70615c = y0Var;
    }

    @Override // io.odeeo.internal.d.y0
    public int getFirstWindowIndex(boolean z10) {
        return this.f70615c.getFirstWindowIndex(z10);
    }

    @Override // io.odeeo.internal.d.y0
    public int getIndexOfPeriod(Object obj) {
        return this.f70615c.getIndexOfPeriod(obj);
    }

    @Override // io.odeeo.internal.d.y0
    public int getLastWindowIndex(boolean z10) {
        return this.f70615c.getLastWindowIndex(z10);
    }

    @Override // io.odeeo.internal.d.y0
    public int getNextWindowIndex(int i10, int i11, boolean z10) {
        return this.f70615c.getNextWindowIndex(i10, i11, z10);
    }

    @Override // io.odeeo.internal.d.y0
    public y0.b getPeriod(int i10, y0.b bVar, boolean z10) {
        return this.f70615c.getPeriod(i10, bVar, z10);
    }

    @Override // io.odeeo.internal.d.y0
    public int getPeriodCount() {
        return this.f70615c.getPeriodCount();
    }

    @Override // io.odeeo.internal.d.y0
    public int getPreviousWindowIndex(int i10, int i11, boolean z10) {
        return this.f70615c.getPreviousWindowIndex(i10, i11, z10);
    }

    @Override // io.odeeo.internal.d.y0
    public Object getUidOfPeriod(int i10) {
        return this.f70615c.getUidOfPeriod(i10);
    }

    @Override // io.odeeo.internal.d.y0
    public y0.d getWindow(int i10, y0.d dVar, long j10) {
        return this.f70615c.getWindow(i10, dVar, j10);
    }

    @Override // io.odeeo.internal.d.y0
    public int getWindowCount() {
        return this.f70615c.getWindowCount();
    }
}
