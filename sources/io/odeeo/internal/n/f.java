package io.odeeo.internal.n;

import io.odeeo.internal.i.i;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f73481d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f73482a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f73483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f73484c;

    public static long assembleVarint(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f73481d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    public static int parseUnsignedVarintLength(int i10) {
        long j10;
        int i11 = 0;
        do {
            long[] jArr = f73481d;
            if (i11 >= jArr.length) {
                return -1;
            }
            j10 = jArr[i11] & ((long) i10);
            i11++;
        } while (j10 == 0);
        return i11;
    }

    public int getLastLength() {
        return this.f73484c;
    }

    public long readUnsignedVarint(i iVar, boolean z10, boolean z11, int i10) throws IOException {
        if (this.f73483b == 0) {
            if (!iVar.readFully(this.f73482a, 0, 1, z10)) {
                return -1L;
            }
            int unsignedVarintLength = parseUnsignedVarintLength(this.f73482a[0] & 255);
            this.f73484c = unsignedVarintLength;
            if (unsignedVarintLength == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f73483b = 1;
        }
        int i11 = this.f73484c;
        if (i11 > i10) {
            this.f73483b = 0;
            return -2L;
        }
        if (i11 != 1) {
            iVar.readFully(this.f73482a, 1, i11 - 1);
        }
        this.f73483b = 0;
        return assembleVarint(this.f73482a, this.f73484c, z11);
    }

    public void reset() {
        this.f73483b = 0;
        this.f73484c = 0;
    }
}
