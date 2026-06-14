package io.odeeo.internal.v0;

import androidx.collection.ScatterMapKt;
import io.odeeo.internal.v0.d;
import java.util.BitSet;

/* JADX INFO: loaded from: classes10.dex */
public final class y extends d.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f75518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f75519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f75520d;

    public y(char[] cArr, long j10, boolean z10, String str) {
        super(str);
        this.f75518b = cArr;
        this.f75520d = j10;
        this.f75519c = z10;
    }

    public static int b(int i10) {
        if (i10 == 1) {
            return 2;
        }
        int iHighestOneBit = Integer.highestOneBit(i10 - 1) << 1;
        while (((double) iHighestOneBit) * 0.5d < i10) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static int c(int i10) {
        return Integer.rotateLeft(i10 * ScatterMapKt.MurmurHashC1, 15) * 461845907;
    }

    public final boolean a(int i10) {
        return 1 == ((this.f75520d >> i10) & 1);
    }

    @Override // io.odeeo.internal.v0.d
    public boolean matches(char c10) {
        if (c10 == 0) {
            return this.f75519c;
        }
        if (!a((int) c10)) {
            return false;
        }
        int length = this.f75518b.length - 1;
        int iC = c(c10) & length;
        int i10 = iC;
        do {
            char c11 = this.f75518b[i10];
            if (c11 == 0) {
                return false;
            }
            if (c11 == c10) {
                return true;
            }
            i10 = (i10 + 1) & length;
        } while (i10 != iC);
        return false;
    }

    public static d a(BitSet bitSet, String str) {
        int i10;
        int iCardinality = bitSet.cardinality();
        boolean z10 = bitSet.get(0);
        int iB = b(iCardinality);
        char[] cArr = new char[iB];
        int i11 = iB - 1;
        int iNextSetBit = bitSet.nextSetBit(0);
        long j10 = 0;
        while (iNextSetBit != -1) {
            long j11 = (1 << iNextSetBit) | j10;
            int iC = c(iNextSetBit);
            while (true) {
                i10 = iC & i11;
                if (cArr[i10] == 0) {
                    break;
                }
                iC = i10 + 1;
            }
            cArr[i10] = (char) iNextSetBit;
            iNextSetBit = bitSet.nextSetBit(iNextSetBit + 1);
            j10 = j11;
        }
        return new y(cArr, j10, z10, str);
    }

    @Override // io.odeeo.internal.v0.d
    public void a(BitSet bitSet) {
        if (this.f75519c) {
            bitSet.set(0);
        }
        for (char c10 : this.f75518b) {
            if (c10 != 0) {
                bitSet.set(c10);
            }
        }
    }
}
