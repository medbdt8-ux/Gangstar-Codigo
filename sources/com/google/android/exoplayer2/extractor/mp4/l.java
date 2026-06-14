package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f22414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f22416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f22417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f22419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f22420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f22421h;

    public l(i iVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        Assertions.checkArgument(iArr.length == jArr2.length);
        Assertions.checkArgument(jArr.length == jArr2.length);
        Assertions.checkArgument(iArr2.length == jArr2.length);
        this.f22414a = iVar;
        this.f22416c = jArr;
        this.f22417d = iArr;
        this.f22418e = i10;
        this.f22419f = jArr2;
        this.f22420g = iArr2;
        this.f22421h = j10;
        this.f22415b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int getIndexOfEarlierOrEqualSynchronizationSample(long j10) {
        for (int iBinarySearchFloor = Util.binarySearchFloor(this.f22419f, j10, true, false); iBinarySearchFloor >= 0; iBinarySearchFloor--) {
            if ((this.f22420g[iBinarySearchFloor] & 1) != 0) {
                return iBinarySearchFloor;
            }
        }
        return -1;
    }

    public int getIndexOfLaterOrEqualSynchronizationSample(long j10) {
        for (int iBinarySearchCeil = Util.binarySearchCeil(this.f22419f, j10, true, false); iBinarySearchCeil < this.f22419f.length; iBinarySearchCeil++) {
            if ((this.f22420g[iBinarySearchCeil] & 1) != 0) {
                return iBinarySearchCeil;
            }
        }
        return -1;
    }
}
