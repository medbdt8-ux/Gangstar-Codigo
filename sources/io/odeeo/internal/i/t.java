package io.odeeo.internal.i;

import io.odeeo.internal.i.v;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class t implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f72561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f72562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f72563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f72564d;

    public t(long[] jArr, long[] jArr2, long j10) {
        io.odeeo.internal.s0.a.checkArgument(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z10 = length > 0;
        this.f72564d = z10;
        if (!z10 || jArr2[0] <= 0) {
            this.f72561a = jArr;
            this.f72562b = jArr2;
        } else {
            int i10 = length + 1;
            long[] jArr3 = new long[i10];
            this.f72561a = jArr3;
            long[] jArr4 = new long[i10];
            this.f72562b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f72563c = j10;
    }

    @Override // io.odeeo.internal.i.v
    public long getDurationUs() {
        return this.f72563c;
    }

    @Override // io.odeeo.internal.i.v
    public v.a getSeekPoints(long j10) {
        if (!this.f72564d) {
            return new v.a(w.f72570c);
        }
        int iBinarySearchFloor = g0.binarySearchFloor(this.f72562b, j10, true, true);
        w wVar = new w(this.f72562b[iBinarySearchFloor], this.f72561a[iBinarySearchFloor]);
        if (wVar.f72571a == j10 || iBinarySearchFloor == this.f72562b.length - 1) {
            return new v.a(wVar);
        }
        int i10 = iBinarySearchFloor + 1;
        return new v.a(wVar, new w(this.f72562b[i10], this.f72561a[i10]));
    }

    @Override // io.odeeo.internal.i.v
    public boolean isSeekable() {
        return this.f72564d;
    }
}
