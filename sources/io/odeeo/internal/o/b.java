package io.odeeo.internal.o;

import io.odeeo.internal.i.v;
import io.odeeo.internal.i.w;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.q;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f73494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f73495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f73496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f73497d;

    public b(long j10, long j11, long j12) {
        this.f73497d = j10;
        this.f73494a = j12;
        q qVar = new q();
        this.f73495b = qVar;
        q qVar2 = new q();
        this.f73496c = qVar2;
        qVar.add(0L);
        qVar2.add(j11);
    }

    public void a(long j10) {
        this.f73497d = j10;
    }

    @Override // io.odeeo.internal.o.e
    public long getDataEndPosition() {
        return this.f73494a;
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public long getDurationUs() {
        return this.f73497d;
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public v.a getSeekPoints(long j10) {
        int iBinarySearchFloor = g0.binarySearchFloor(this.f73495b, j10, true, true);
        w wVar = new w(this.f73495b.get(iBinarySearchFloor), this.f73496c.get(iBinarySearchFloor));
        if (wVar.f72571a == j10 || iBinarySearchFloor == this.f73495b.size() - 1) {
            return new v.a(wVar);
        }
        int i10 = iBinarySearchFloor + 1;
        return new v.a(wVar, new w(this.f73495b.get(i10), this.f73496c.get(i10)));
    }

    @Override // io.odeeo.internal.o.e
    public long getTimeUs(long j10) {
        return this.f73495b.get(g0.binarySearchFloor(this.f73496c, j10, true, true));
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public boolean isSeekable() {
        return true;
    }

    public boolean isTimeUsInIndex(long j10) {
        q qVar = this.f73495b;
        return j10 - qVar.get(qVar.size() - 1) < 100000;
    }

    public void maybeAddSeekPoint(long j10, long j11) {
        if (isTimeUsInIndex(j10)) {
            return;
        }
        this.f73495b.add(j10);
        this.f73496c.add(j11);
    }
}
