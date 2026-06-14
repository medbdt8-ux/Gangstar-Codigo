package com.instagram.common.viewpoint.core;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3072m0 implements JY {
    public static byte[] A0C;
    public static String[] A0D = {"jRj2ugi7SPR", "MNKsBNeD8MF1tCUmeU2P5Nj3hkdjoOc", "XMkmXaTlrOCX5lXmL6kh3TwHyWbdiNoj", "CqZnv6WT0ufq4g7hl2oSYE9w8", "bGEXSwT2dmCwLmvORXS7whQ8v", "55313totkqX4mBMXvHmYF6PzdsDv8MD", "C0ywJUyDCeWGQi9DxnjwsD3coqyGffR", "BhHq3twmKlbS1H4hpApJBSGHB"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public final long A08;
    public final long A09;
    public final JX A0A;
    public final AbstractC1919Jb A0B;

    public static String A07(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 83);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0C = new byte[]{-68, -35, -114, -35, -43, -43, -114, -34, -49, -43, -45, -114, -47, -49, -36, -114, -48, -45, -114, -44, -35, -29, -36, -46, -100};
    }

    static {
        A08();
    }

    public C3072m0(AbstractC1919Jb abstractC1919Jb, long j10, long j11, long j12, long j13, boolean z10) {
        AbstractC15473y.A07(j10 >= 0 && j11 > j10);
        this.A0B = abstractC1919Jb;
        this.A09 = j10;
        this.A08 = j11;
        if (j12 == j11 - j10 || z10) {
            this.A07 = j13;
            this.A00 = 4;
        } else {
            this.A00 = 0;
        }
        this.A0A = new JX();
    }

    private long A00(InterfaceC3114ms interfaceC3114ms) throws IOException {
        if (this.A04 == this.A01) {
            return -1L;
        }
        long jA8n = interfaceC3114ms.A8n();
        if (!this.A0A.A04(interfaceC3114ms, this.A01)) {
            if (this.A04 != jA8n) {
                return this.A04;
            }
            throw new IOException(A07(0, 25, 27));
        }
        this.A0A.A05(interfaceC3114ms, false);
        interfaceC3114ms.AIl();
        long currentPosition = this.A06 - this.A0A.A05;
        int i10 = this.A0A.A01 + this.A0A.A00;
        if (0 <= currentPosition && currentPosition < 72000) {
            return -1L;
        }
        if (currentPosition >= 0) {
            this.A04 = interfaceC3114ms.A8n() + ((long) i10);
            this.A05 = this.A0A.A05;
        } else {
            this.A01 = jA8n;
            JX jx = this.A0A;
            String[] strArr = A0D;
            if (strArr[0].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[3] = "rTnMeKP9Ntef56gYj2I82A9Og";
            strArr2[7] = "Ns8cmH2a0bzEbJPPC1zDKlbsv";
            this.A02 = jx.A05;
        }
        if (this.A01 - this.A04 < 100000) {
            this.A01 = this.A04;
            return this.A04;
        }
        long offset = ((long) i10) * (currentPosition <= 0 ? 2L : 1L);
        long jA8n2 = interfaceC3114ms.A8n() - offset;
        long offset2 = this.A01;
        return C5C.A0T(jA8n2 + (((offset2 - this.A04) * currentPosition) / (this.A02 - this.A05)), this.A04, this.A01 - 1);
    }

    private final long A01(InterfaceC3114ms interfaceC3114ms) throws IOException {
        this.A0A.A02();
        if (this.A0A.A03(interfaceC3114ms)) {
            this.A0A.A05(interfaceC3114ms, false);
            interfaceC3114ms.AK3(this.A0A.A01 + this.A0A.A00);
            JX jx = this.A0A;
            String[] strArr = A0D;
            if (strArr[0].length() != strArr[1].length()) {
                String[] strArr2 = A0D;
                strArr2[3] = "I2mhjjmoE8ZJ2Dg0LzbNmT9WC";
                strArr2[7] = "IEpLWq2gVTEx0SVSUh2piystZ";
                long j10 = jx.A05;
                while ((this.A0A.A04 & 4) != 4 && this.A0A.A03(interfaceC3114ms) && interfaceC3114ms.A8n() < this.A08) {
                    if (this.A0A.A05(interfaceC3114ms, true)) {
                        JX jx2 = this.A0A;
                        String[] strArr3 = A0D;
                        if (strArr3[6].length() == strArr3[5].length()) {
                            A0D[2] = "1J9QEDZvjIULKx6bD2w0xEMzJBfvilpU";
                            if (HB.A02(interfaceC3114ms, jx2.A01 + this.A0A.A00)) {
                                j10 = this.A0A.A05;
                            }
                        }
                    }
                    return j10;
                }
                return j10;
            }
            throw new RuntimeException();
        }
        throw new EOFException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.instagram.common.viewpoint.core.JY
    /* JADX INFO: renamed from: A05, reason: merged with bridge method [inline-methods] */
    public final C3073m1 A5Z() {
        JV jv = null;
        if (this.A07 != 0) {
            return new C3073m1(this);
        }
        return null;
    }

    private void A09(InterfaceC3114ms interfaceC3114ms) throws IOException {
        while (true) {
            this.A0A.A03(interfaceC3114ms);
            this.A0A.A05(interfaceC3114ms, false);
            if (this.A0A.A05 > this.A06) {
                interfaceC3114ms.AIl();
                return;
            } else {
                interfaceC3114ms.AK3(this.A0A.A01 + this.A0A.A00);
                this.A04 = interfaceC3114ms.A8n();
                this.A05 = this.A0A.A05;
            }
        }
    }

    @Override // com.instagram.common.viewpoint.core.JY
    public final long AHN(InterfaceC3114ms interfaceC3114ms) throws IOException {
        switch (this.A00) {
            case 0:
                this.A03 = interfaceC3114ms.A8n();
                this.A00 = 1;
                long j10 = this.A08 - 65307;
                if (j10 > this.A03) {
                    return j10;
                }
            case 1:
                long lastPageSearchPosition = A01(interfaceC3114ms);
                this.A07 = lastPageSearchPosition;
                String[] strArr = A0D;
                if (strArr[6].length() != strArr[5].length()) {
                    A0D[4] = "Q";
                    this.A00 = 4;
                    return this.A03;
                }
                A0D[2] = "zPL0M1I0YHefEI7ePcrxVR039vnXiGQX";
                this.A00 = 4;
                return this.A03;
            case 2:
                long position = A00(interfaceC3114ms);
                if (A0D[2].charAt(28) == 'i') {
                    A0D[4] = "EIP7mTXqLgr9aPVawFNgKKAemnhenv";
                    if (position != -1) {
                        return position;
                    }
                    this.A00 = 3;
                    break;
                } else {
                    throw new RuntimeException();
                }
            case 3:
                A09(interfaceC3114ms);
                this.A00 = 4;
                return -(this.A05 + 2);
            case 4:
                return -1L;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.instagram.common.viewpoint.core.JY
    public final void AKC(long j10) {
        this.A06 = C5C.A0T(j10, 0L, this.A07 - 1);
        this.A00 = 2;
        this.A04 = this.A09;
        this.A01 = this.A08;
        this.A05 = 0L;
        this.A02 = this.A07;
    }
}
