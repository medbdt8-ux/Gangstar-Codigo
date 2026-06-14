package io.odeeo.internal.i;

import io.odeeo.internal.i.v;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f72500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f72501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f72502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f72503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f72504f;

    public c(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f72500b = iArr;
        this.f72501c = jArr;
        this.f72502d = jArr2;
        this.f72503e = jArr3;
        int length = iArr.length;
        this.f72499a = length;
        if (length <= 0) {
            this.f72504f = 0L;
        } else {
            int i10 = length - 1;
            this.f72504f = jArr2[i10] + jArr3[i10];
        }
    }

    public int getChunkIndex(long j10) {
        return g0.binarySearchFloor(this.f72503e, j10, true, true);
    }

    @Override // io.odeeo.internal.i.v
    public long getDurationUs() {
        return this.f72504f;
    }

    @Override // io.odeeo.internal.i.v
    public v.a getSeekPoints(long j10) {
        int chunkIndex = getChunkIndex(j10);
        w wVar = new w(this.f72503e[chunkIndex], this.f72501c[chunkIndex]);
        if (wVar.f72571a >= j10 || chunkIndex == this.f72499a - 1) {
            return new v.a(wVar);
        }
        int i10 = chunkIndex + 1;
        return new v.a(wVar, new w(this.f72503e[i10], this.f72501c[i10]));
    }

    @Override // io.odeeo.internal.i.v
    public boolean isSeekable() {
        return true;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f72499a + ", sizes=" + Arrays.toString(this.f72500b) + ", offsets=" + Arrays.toString(this.f72501c) + ", timeUs=" + Arrays.toString(this.f72503e) + ", durationsUs=" + Arrays.toString(this.f72502d) + ")";
    }
}
