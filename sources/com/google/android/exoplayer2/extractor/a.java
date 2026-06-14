package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f21987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f21988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f21989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f21990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f21991f;

    public a(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f21987b = iArr;
        this.f21988c = jArr;
        this.f21989d = jArr2;
        this.f21990e = jArr3;
        int length = iArr.length;
        this.f21986a = length;
        if (length > 0) {
            this.f21991f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f21991f = 0L;
        }
    }

    public int getChunkIndex(long j10) {
        return Util.binarySearchFloor(this.f21990e, j10, true, true);
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public long getDurationUs() {
        return this.f21991f;
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public g.a getSeekPoints(long j10) {
        int chunkIndex = getChunkIndex(j10);
        o oVar = new o(this.f21990e[chunkIndex], this.f21988c[chunkIndex]);
        if (oVar.f79717a >= j10 || chunkIndex == this.f21986a - 1) {
            return new g.a(oVar);
        }
        int i10 = chunkIndex + 1;
        return new g.a(oVar, new o(this.f21990e[i10], this.f21988c[i10]));
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public boolean isSeekable() {
        return true;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f21986a + ", sizes=" + Arrays.toString(this.f21987b) + ", offsets=" + Arrays.toString(this.f21988c) + ", timeUs=" + Arrays.toString(this.f21990e) + ", durationsUs=" + Arrays.toString(this.f21989d) + ")";
    }
}
