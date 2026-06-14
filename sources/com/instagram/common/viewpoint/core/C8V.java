package com.instagram.common.viewpoint.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8V, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C8V implements InterfaceC3087mF {
    public static byte[] A04;
    public final long A00;
    public final long A01;
    public final long[] A02;
    public final long[] A03;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C8V A00(long j10, long j11, HN hn, C15704v c15704v) {
        int iA0I;
        long j12 = j11;
        c15704v.A0g(10);
        int iA0C = c15704v.A0C();
        if (iA0C <= 0) {
            return null;
        }
        int i10 = hn.A03;
        long jA0U = C5C.A0U(iA0C, ((long) (i10 >= 32000 ? 1152 : 576)) * 1000000, i10);
        int iA0M = c15704v.A0M();
        int iA0M2 = c15704v.A0M();
        int iA0M3 = c15704v.A0M();
        c15704v.A0g(2);
        long j13 = j12 + ((long) hn.A02);
        long[] jArr = new long[iA0M];
        long[] jArr2 = new long[iA0M];
        for (int i11 = 0; i11 < iA0M; i11++) {
            jArr[i11] = (((long) i11) * jA0U) / ((long) iA0M);
            jArr2[i11] = Math.max(j12, j13);
            switch (iA0M3) {
                case 1:
                    iA0I = c15704v.A0I();
                    break;
                case 2:
                    iA0I = c15704v.A0M();
                    break;
                case 3:
                    iA0I = c15704v.A0K();
                    break;
                case 4:
                    iA0I = c15704v.A0L();
                    break;
                default:
                    return null;
            }
            j12 += ((long) iA0I) * ((long) iA0M2);
        }
        if (j10 != -1 && j10 != j12) {
            AbstractC15554g.A07(A01(27, 10, 89), A01(2, 25, 50) + j10 + A01(0, 2, 80) + j12);
        }
        return new C8V(jArr, jArr2, jA0U, j12);
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 43);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-89, -101, -77, -97, -81, -90, 125, -63, -66, -47, -66, 125, -48, -58, -41, -62, 125, -54, -58, -48, -54, -66, -47, -64, -59, -105, 125, -38, -26, -10, -19, -41, -23, -23, -17, -23, -10};
    }

    public C8V(long[] jArr, long[] jArr2, long j10, long j11) {
        this.A03 = jArr;
        this.A02 = jArr2;
        this.A01 = j10;
        this.A00 = j11;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3087mF
    public final long A7j() {
        return this.A00;
    }

    @Override // com.instagram.common.viewpoint.core.HY
    public final long A7t() {
        return this.A01;
    }

    @Override // com.instagram.common.viewpoint.core.HY
    public final HX A91(long j10) {
        int iA0L = C5C.A0L(this.A03, j10, true, true);
        HZ hz = new HZ(this.A03[iA0L], this.A02[iA0L]);
        if (hz.A01 < j10) {
            int tableIndex = this.A03.length;
            if (iA0L != tableIndex - 1) {
                int tableIndex2 = iA0L + 1;
                long j11 = this.A03[tableIndex2];
                int tableIndex3 = iA0L + 1;
                HZ nextSeekPoint = new HZ(j11, this.A02[tableIndex3]);
                return new HX(hz, nextSeekPoint);
            }
        }
        return new HX(hz);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3087mF
    public final long A9H(long j10) {
        return this.A03[C5C.A0L(this.A02, j10, true, true)];
    }

    @Override // com.instagram.common.viewpoint.core.HY
    public final boolean AAj() {
        return true;
    }
}
