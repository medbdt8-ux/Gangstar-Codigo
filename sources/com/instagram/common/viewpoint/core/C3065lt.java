package com.instagram.common.viewpoint.core;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3065lt extends AbstractC1919Jb {
    public static byte[] A05;
    public static String[] A06 = {"uV3egKqPt", "vbtXlOI", "gip2ILD7nBGTUOP5yb7zSULibNYEk", "ypzju5tbq0Qdtgd67o3qNaulkzBfCJSX", "gCa1Tkio4U0hXnRqOcWVPONwWAtrpMS5", "m", "OXoEHzgO5FTzqO33f", "i"};
    public int A00;
    public C1874Hh A01;
    public C1876Hj A02;
    public C1920Jc A03;
    public boolean A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final C1920Jc A02(C15704v c15704v) throws IOException {
        if (this.A02 == null) {
            this.A02 = AbstractC1877Hk.A06(c15704v);
            return null;
        }
        if (this.A01 == null) {
            this.A01 = AbstractC1877Hk.A04(c15704v);
            return null;
        }
        C1876Hj c1876Hj = this.A02;
        C1874Hh c1874Hh = this.A01;
        byte[] bArr = new byte[c15704v.A0A()];
        System.arraycopy(c15704v.A0l(), 0, bArr, 0, c15704v.A0A());
        return new C1920Jc(c1876Hj, c1874Hh, bArr, AbstractC1877Hk.A0D(c15704v, c1876Hj.A05), AbstractC1877Hk.A00(r6.length - 1));
    }

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{-108, -88, -105, -100, -94, 98, -87, -94, -91, -107, -100, -90};
    }

    static {
        A04();
    }

    public static int A00(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    public static int A01(byte b10, C1920Jc c1920Jc) {
        if (!c1920Jc.A04[A00(b10, c1920Jc.A00, 1)].A03) {
            int modeNumber = c1920Jc.A02.A03;
            return modeNumber;
        }
        int modeNumber2 = c1920Jc.A02.A04;
        return modeNumber2;
    }

    public static void A05(C15704v c15704v, long j10) {
        if (c15704v.A08() < c15704v.A0A() + 4) {
            c15704v.A0i(Arrays.copyOf(c15704v.A0l(), c15704v.A0A() + 4));
        } else {
            c15704v.A0e(c15704v.A0A() + 4);
        }
        byte[] bArrA0l = c15704v.A0l();
        bArrA0l[c15704v.A0A() - 4] = (byte) (j10 & 255);
        bArrA0l[c15704v.A0A() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrA0l[c15704v.A0A() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrA0l[c15704v.A0A() - 1] = (byte) (255 & (j10 >>> 24));
    }

    public static boolean A06(C15704v c15704v) {
        try {
            return AbstractC1877Hk.A0C(1, c15704v, true);
        } catch (C3K unused) {
            return false;
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1919Jb
    public final long A09(C15704v c15704v) {
        int i10 = 0;
        if ((c15704v.A0l()[0] & 1) == 1) {
            return -1L;
        }
        byte b10 = c15704v.A0l()[0];
        if (A06[4].charAt(1) != 'C') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[0] = "17tCp0Qcd";
        strArr[6] = "uqZ30DdcDRhFwj0kQ";
        int samplesInPacket = A01(b10, (C1920Jc) AbstractC15473y.A02(this.A03));
        if (this.A04) {
            int packetBlockSize = this.A00;
            i10 = (packetBlockSize + samplesInPacket) / 4;
        }
        A05(c15704v, i10);
        this.A04 = true;
        this.A00 = samplesInPacket;
        return i10;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1919Jb
    public final void A0A(long j10) {
        super.A0A(j10);
        this.A04 = j10 != 0;
        this.A00 = this.A02 != null ? this.A02.A03 : 0;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1919Jb
    public final void A0B(boolean z10) {
        super.A0B(z10);
        if (z10) {
            this.A03 = null;
            this.A02 = null;
            this.A01 = null;
        }
        this.A00 = 0;
        this.A04 = false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1919Jb
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean A0C(C15704v c15704v, long j10, C1918Ja c1918Ja) throws IOException {
        if (this.A03 != null) {
            AbstractC15473y.A01(c1918Ja.A00);
            return false;
        }
        this.A03 = A02(c15704v);
        if (this.A03 == null) {
            return true;
        }
        C1920Jc c1920Jc = this.A03;
        C1876Hj c1876Hj = c1920Jc.A02;
        ArrayList<byte[]> codecInitializationData = new ArrayList<>();
        codecInitializationData.add(c1876Hj.A09);
        codecInitializationData.add(c1920Jc.A03);
        c1918Ja.A00 = new C15142p().A11(A03(0, 12, 22)).A0a(c1876Hj.A02).A0j(c1876Hj.A00).A0b(c1876Hj.A05).A0m(c1876Hj.A06).A12(codecInitializationData).A0v(AbstractC1877Hk.A02(MetaExoPlayerCustomizedCollections.A02(c1920Jc.A01.A02))).A14();
        return true;
    }
}
