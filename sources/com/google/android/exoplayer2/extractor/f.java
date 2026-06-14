package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f22061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f22062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f22064d;

    public f(long[] jArr, long[] jArr2, long j10) {
        Assertions.checkArgument(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z10 = length > 0;
        this.f22064d = z10;
        if (!z10 || jArr2[0] <= 0) {
            this.f22061a = jArr;
            this.f22062b = jArr2;
        } else {
            int i10 = length + 1;
            long[] jArr3 = new long[i10];
            this.f22061a = jArr3;
            long[] jArr4 = new long[i10];
            this.f22062b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f22063c = j10;
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public long getDurationUs() {
        return this.f22063c;
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public g.a getSeekPoints(long j10) {
        if (!this.f22064d) {
            return new g.a(o.f79716c);
        }
        int iBinarySearchFloor = Util.binarySearchFloor(this.f22062b, j10, true, true);
        o oVar = new o(this.f22062b[iBinarySearchFloor], this.f22061a[iBinarySearchFloor]);
        if (oVar.f79717a == j10 || iBinarySearchFloor == this.f22062b.length - 1) {
            return new g.a(oVar);
        }
        int i10 = iBinarySearchFloor + 1;
        return new g.a(oVar, new o(this.f22062b[i10], this.f22061a[i10]));
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public boolean isSeekable() {
        return this.f22064d;
    }
}
