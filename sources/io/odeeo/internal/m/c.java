package io.odeeo.internal.m;

import io.odeeo.internal.i.i;
import io.odeeo.internal.i.q;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f73324b;

    public c(i iVar, long j10) {
        super(iVar);
        io.odeeo.internal.s0.a.checkArgument(iVar.getPosition() >= j10);
        this.f73324b = j10;
    }

    @Override // io.odeeo.internal.i.q, io.odeeo.internal.i.i
    public long getLength() {
        return super.getLength() - this.f73324b;
    }

    @Override // io.odeeo.internal.i.q, io.odeeo.internal.i.i
    public long getPeekPosition() {
        return super.getPeekPosition() - this.f73324b;
    }

    @Override // io.odeeo.internal.i.q, io.odeeo.internal.i.i
    public long getPosition() {
        return super.getPosition() - this.f73324b;
    }

    @Override // io.odeeo.internal.i.q, io.odeeo.internal.i.i
    public <E extends Throwable> void setRetryPosition(long j10, E e10) throws Throwable {
        super.setRetryPosition(j10 + this.f73324b, e10);
    }
}
