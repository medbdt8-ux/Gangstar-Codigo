package io.bidmachine.media3.extractor;

import e8.o;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.h;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f61594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f61595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f61596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f61597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f61598f;

    public a(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f61594b = iArr;
        this.f61595c = jArr;
        this.f61596d = jArr2;
        this.f61597e = jArr3;
        int length = iArr.length;
        this.f61593a = length;
        if (length > 0) {
            this.f61598f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f61598f = 0L;
        }
    }

    public int getChunkIndex(long j10) {
        return Util.binarySearchFloor(this.f61597e, j10, true, true);
    }

    @Override // io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f61598f;
    }

    @Override // io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        int chunkIndex = getChunkIndex(j10);
        o oVar = new o(this.f61597e[chunkIndex], this.f61595c[chunkIndex]);
        if (oVar.f54619a >= j10 || chunkIndex == this.f61593a - 1) {
            return new h.a(oVar);
        }
        int i10 = chunkIndex + 1;
        return new h.a(oVar, new o(this.f61597e[i10], this.f61595c[i10]));
    }

    @Override // io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return true;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f61593a + ", sizes=" + Arrays.toString(this.f61594b) + ", offsets=" + Arrays.toString(this.f61595c) + ", timeUs=" + Arrays.toString(this.f61597e) + ", durationsUs=" + Arrays.toString(this.f61596d) + ")";
    }
}
