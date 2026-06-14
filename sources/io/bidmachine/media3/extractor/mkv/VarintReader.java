package io.bidmachine.media3.extractor.mkv;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class VarintReader {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f61838d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f61839a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f61840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f61841c;

    public static long assembleVarint(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f61838d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    public static int parseUnsignedVarintLength(int i10) {
        int i11 = 0;
        while (true) {
            long[] jArr = f61838d;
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
        return this.f61841c;
    }

    public long readUnsignedVarint(e8.f fVar, boolean z10, boolean z11, int i10) throws IOException {
        if (this.f61840b == 0) {
            if (!fVar.readFully(this.f61839a, 0, 1, z10)) {
                return -1L;
            }
            int unsignedVarintLength = parseUnsignedVarintLength(this.f61839a[0] & 255);
            this.f61841c = unsignedVarintLength;
            if (unsignedVarintLength == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f61840b = 1;
        }
        int i11 = this.f61841c;
        if (i11 > i10) {
            this.f61840b = 0;
            return -2L;
        }
        if (i11 != 1) {
            fVar.readFully(this.f61839a, 1, i11 - 1);
        }
        this.f61840b = 0;
        return assembleVarint(this.f61839a, this.f61841c, z11);
    }

    public void reset() {
        this.f61840b = 0;
        this.f61841c = 0;
    }
}
