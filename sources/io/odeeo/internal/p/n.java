package io.odeeo.internal.p;

import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f73786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f73787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f73788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f73789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f73790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f73791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f73792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f73793h;

    public n(k kVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        io.odeeo.internal.s0.a.checkArgument(iArr.length == jArr2.length);
        io.odeeo.internal.s0.a.checkArgument(jArr.length == jArr2.length);
        io.odeeo.internal.s0.a.checkArgument(iArr2.length == jArr2.length);
        this.f73786a = kVar;
        this.f73788c = jArr;
        this.f73789d = iArr;
        this.f73790e = i10;
        this.f73791f = jArr2;
        this.f73792g = iArr2;
        this.f73793h = j10;
        this.f73787b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int getIndexOfEarlierOrEqualSynchronizationSample(long j10) {
        for (int iBinarySearchFloor = g0.binarySearchFloor(this.f73791f, j10, true, false); iBinarySearchFloor >= 0; iBinarySearchFloor--) {
            if ((this.f73792g[iBinarySearchFloor] & 1) != 0) {
                return iBinarySearchFloor;
            }
        }
        return -1;
    }

    public int getIndexOfLaterOrEqualSynchronizationSample(long j10) {
        for (int iBinarySearchCeil = g0.binarySearchCeil(this.f73791f, j10, true, false); iBinarySearchCeil < this.f73791f.length; iBinarySearchCeil++) {
            if ((this.f73792g[iBinarySearchCeil] & 1) != 0) {
                return iBinarySearchCeil;
            }
        }
        return -1;
    }
}
