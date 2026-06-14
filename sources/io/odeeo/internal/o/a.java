package io.odeeo.internal.o;

import io.odeeo.internal.f.r;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends io.odeeo.internal.i.d implements e {
    public a(long j10, long j11, r.a aVar, boolean z10) {
        super(j10, j11, aVar.f71817f, aVar.f71814c, z10);
    }

    @Override // io.odeeo.internal.o.e
    public long getDataEndPosition() {
        return -1L;
    }

    @Override // io.odeeo.internal.o.e
    public long getTimeUs(long j10) {
        return getTimeUsAtPosition(j10);
    }
}
