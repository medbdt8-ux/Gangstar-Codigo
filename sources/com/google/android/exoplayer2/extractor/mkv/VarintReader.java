package com.google.android.exoplayer2.extractor.mkv;

import java.io.IOException;
import l2.g;

/* JADX INFO: loaded from: classes5.dex */
final class VarintReader {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f22135d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f22136a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22138c;

    public static long assembleVarint(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f22135d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    public static int parseUnsignedVarintLength(int i10) {
        int i11 = 0;
        while (true) {
            long[] jArr = f22135d;
            if (i11 >= jArr.length) {
                return -1;
            }
            if ((jArr[i11] & ((long) i10)) != 0) {
                return i11 + 1;
            }
            i11++;
        }
    }

    public int getLastLength() {
        return this.f22138c;
    }

    public long readUnsignedVarint(g gVar, boolean z10, boolean z11, int i10) throws IOException {
        if (this.f22137b == 0) {
            if (!gVar.readFully(this.f22136a, 0, 1, z10)) {
                return -1L;
            }
            int unsignedVarintLength = parseUnsignedVarintLength(this.f22136a[0] & 255);
            this.f22138c = unsignedVarintLength;
            if (unsignedVarintLength == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f22137b = 1;
        }
        int i11 = this.f22138c;
        if (i11 > i10) {
            this.f22137b = 0;
            return -2L;
        }
        if (i11 != 1) {
            gVar.readFully(this.f22136a, 1, i11 - 1);
        }
        this.f22137b = 0;
        return assembleVarint(this.f22136a, this.f22138c, z11);
    }

    public void reset() {
        this.f22137b = 0;
        this.f22138c = 0;
    }
}
