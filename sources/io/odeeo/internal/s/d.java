package io.odeeo.internal.s;

import io.odeeo.internal.i.v;
import io.odeeo.internal.i.w;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f74848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f74849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f74850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f74851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f74852e;

    public d(b bVar, int i10, long j10, long j11) {
        this.f74848a = bVar;
        this.f74849b = i10;
        this.f74850c = j10;
        long j12 = (j11 - j10) / ((long) bVar.f74843e);
        this.f74851d = j12;
        this.f74852e = a(j12);
    }

    public final long a(long j10) {
        return g0.scaleLargeTimestamp(j10 * ((long) this.f74849b), 1000000L, this.f74848a.f74841c);
    }

    @Override // io.odeeo.internal.i.v
    public long getDurationUs() {
        return this.f74852e;
    }

    @Override // io.odeeo.internal.i.v
    public v.a getSeekPoints(long j10) {
        long jConstrainValue = g0.constrainValue((((long) this.f74848a.f74841c) * j10) / (((long) this.f74849b) * 1000000), 0L, this.f74851d - 1);
        long j11 = this.f74850c + (((long) this.f74848a.f74843e) * jConstrainValue);
        long jA = a(jConstrainValue);
        w wVar = new w(jA, j11);
        if (jA >= j10 || jConstrainValue == this.f74851d - 1) {
            return new v.a(wVar);
        }
        long j12 = jConstrainValue + 1;
        return new v.a(wVar, new w(a(j12), this.f74850c + (((long) this.f74848a.f74843e) * j12)));
    }

    @Override // io.odeeo.internal.i.v
    public boolean isSeekable() {
        return true;
    }
}
