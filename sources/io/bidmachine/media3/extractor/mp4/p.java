package io.bidmachine.media3.extractor.mp4;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f62089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f62090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f62091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f62092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f62093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f62094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f62095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f62096h;

    public p(m mVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        Assertions.checkArgument(iArr.length == jArr2.length);
        Assertions.checkArgument(jArr.length == jArr2.length);
        Assertions.checkArgument(iArr2.length == jArr2.length);
        this.f62089a = mVar;
        this.f62091c = jArr;
        this.f62092d = iArr;
        this.f62093e = i10;
        this.f62094f = jArr2;
        this.f62095g = iArr2;
        this.f62096h = j10;
        this.f62090b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int getIndexOfEarlierOrEqualSynchronizationSample(long j10) {
        for (int iBinarySearchFloor = Util.binarySearchFloor(this.f62094f, j10, true, false); iBinarySearchFloor >= 0; iBinarySearchFloor--) {
            if ((this.f62095g[iBinarySearchFloor] & 1) != 0) {
                return iBinarySearchFloor;
            }
        }
        return -1;
    }

    public int getIndexOfLaterOrEqualSynchronizationSample(long j10) {
        for (int iBinarySearchCeil = Util.binarySearchCeil(this.f62094f, j10, true, false); iBinarySearchCeil < this.f62094f.length; iBinarySearchCeil++) {
            if ((this.f62095g[iBinarySearchCeil] & 1) != 0) {
                return iBinarySearchCeil;
            }
        }
        return -1;
    }
}
