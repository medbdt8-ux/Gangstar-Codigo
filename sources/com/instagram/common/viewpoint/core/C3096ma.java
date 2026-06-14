package com.instagram.common.viewpoint.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3096ma extends AbstractC1887Hu {
    public static byte[] A06;
    public static String[] A07 = {"k0wYTkKie1JHeFYg", "DKl7H6qsoN4MQmGVFxhVfc9YoKR", "eOp5RF4DxMr8YboQGZKTl4GQk1b", "2gSlciuhxyUpZq2z", "EzoVAngWIMXE2t797gVmsxYwwugMTqE8", "YSwU3mnkrzPmwh4w8hA9Gpc9iPzLacTq", "wmfh6", "T9R7fvqNl5WyvyD6SUGUJNeU84vDYmq7"};
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final C15704v A04;
    public final C15704v A05;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{68, 123, 118, 119, 125, 50, 116, 125, 96, 127, 115, 102, 50, 124, 125, 102, 50, 97, 103, 98, 98, 125, 96, 102, 119, 118, 40, 50, 43, 52, 57, 56, 50, 114, 60, 43, 62};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.instagram.common.viewpoint.core.AbstractC1887Hu
    public final boolean A0C(C15704v c15704v, long j10) throws C3K {
        int iA0I = c15704v.A0I();
        long jA0D = j10 + (((long) c15704v.A0D()) * 1000);
        if (iA0I == 0 && !this.A02) {
            C15704v c15704v2 = new C15704v(new byte[c15704v.A07()]);
            c15704v.A0k(c15704v2.A0l(), 0, c15704v.A07());
            C1862Gv c1862GvA00 = C1862Gv.A00(c15704v2);
            this.A01 = c1862GvA00.A02;
            super.A00.A6e(new C15142p().A11(A00(28, 9, 29)).A0w(c1862GvA00.A04).A0r(c1862GvA00.A03).A0f(c1862GvA00.A01).A0Y(c1862GvA00.A00).A12(c1862GvA00.A05).A14());
            this.A02 = true;
            return false;
        }
        if (iA0I != 1 || !this.A02) {
            return false;
        }
        int i10 = this.A00;
        if (A07[1].length() != 27) {
            throw new RuntimeException();
        }
        A07[5] = "ywa4QqUhdtSZ68DIQ13xWUOznnvwilgI";
        boolean z10 = i10 == 1;
        if (A07[2].length() == 28) {
            throw new RuntimeException();
        }
        String[] strArr = A07;
        strArr[6] = "IIAwH";
        strArr[0] = "qu1M6PwQ9kLePSP6";
        if (!this.A03 && !z10) {
            return false;
        }
        byte[] bArrA0l = this.A04.A0l();
        bArrA0l[0] = 0;
        bArrA0l[1] = 0;
        bArrA0l[2] = 0;
        int i11 = 4 - this.A01;
        int i12 = 0;
        while (c15704v.A07() > 0) {
            c15704v.A0k(this.A04.A0l(), i11, this.A01);
            this.A04.A0f(0);
            int iA0L = this.A04.A0L();
            this.A05.A0f(0);
            super.A00.AIr(this.A05, 4);
            super.A00.AIr(c15704v, iA0L);
            i12 = i12 + 4 + iA0L;
        }
        super.A00.AIu(jA0D, z10 ? 1 : 0, i12, 0, null);
        this.A03 = true;
        return true;
    }

    static {
        A01();
    }

    public C3096ma(InterfaceC1870Hd interfaceC1870Hd) {
        super(interfaceC1870Hd);
        this.A05 = new C15704v(HS.A03);
        this.A04 = new C15704v(4);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1887Hu
    public final boolean A0B(C15704v c15704v) throws C3097mb {
        int iA0I = c15704v.A0I();
        int header = iA0I >> 4;
        int frameType = header & 15;
        int i10 = iA0I & 15;
        if (i10 == 7) {
            this.A00 = frameType;
            return frameType != 5;
        }
        throw new C3097mb(A00(0, 28, 82) + i10);
    }
}
