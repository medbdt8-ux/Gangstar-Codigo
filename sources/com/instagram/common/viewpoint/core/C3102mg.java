package com.instagram.common.viewpoint.core;

import android.net.Uri;
import com.facebook.ads.androidx.media3.common.Metadata;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3102mg implements H9 {
    public static String[] A0E = {"CA5tgyD1ft6jPQScHcEKxijdDn8CpaAj", "rrvFpoycxrr9C", "qEVAWkTuIpwlYdd7u09", "zGu", "r98", "bvJEUCblPMa4rVVBIUxYNVrIzXUNKtA9", "0YPJWJVAuNzanCV2KA", "Ww61LKXhC9Y0aL9N3LYwjUph3RiaOuui"};
    public static final HD A0F = new HD() { // from class: com.facebook.ads.redexgen.X.mh
        @Override // com.instagram.common.viewpoint.core.HD
        public final H9[] A5N() {
            return C3102mg.A09();
        }

        @Override // com.instagram.common.viewpoint.core.HD
        public final /* synthetic */ H9[] A5O(Uri uri, Map map) {
            return HC.A01(this, uri, map);
        }
    };
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public Metadata A05;
    public HA A06;
    public HJ A07;
    public InterfaceC1870Hd A08;
    public C3104mi A09;
    public final C15704v A0A;
    public final HE A0B;
    public final boolean A0C;
    public final byte[] A0D;

    public C3102mg() {
        this(0);
    }

    public C3102mg(int i10) {
        this.A0D = new byte[42];
        this.A0A = new C15704v(new byte[32768], 0);
        this.A0C = (i10 & 1) != 0;
        this.A0B = new HE();
        this.A03 = 0;
    }

    private int A00(InterfaceC3114ms interfaceC3114ms, HV hv) throws IOException {
        AbstractC15473y.A01(this.A08);
        AbstractC15473y.A01(this.A07);
        if (this.A09 != null && this.A09.A09()) {
            return this.A09.A06(interfaceC3114ms, hv);
        }
        long j10 = this.A04;
        if (A0E[2].length() == 19) {
            A0E[2] = "5vsaEOzV8f26KwvJg69";
            if (j10 == -1) {
                this.A04 = HF.A01(interfaceC3114ms, this.A07);
                return 0;
            }
            int iA0A = this.A0A.A0A();
            String[] strArr = A0E;
            if (strArr[6].length() != strArr[1].length()) {
                String[] strArr2 = A0E;
                strArr2[6] = "dF6ALNUNBXQAeyaZgj";
                strArr2[1] = "WrJkmBjBZcK3S";
                boolean z10 = false;
                if (iA0A < 32768) {
                    int currentLimit = 32768 - iA0A;
                    int i10 = interfaceC3114ms.read(this.A0A.A0l(), iA0A, currentLimit);
                    z10 = i10 == -1;
                    if (!z10) {
                        this.A0A.A0e(iA0A + i10);
                    } else {
                        int currentLimit2 = this.A0A.A07();
                        if (currentLimit2 == 0) {
                            A03();
                            return -1;
                        }
                    }
                }
                int iA09 = this.A0A.A09();
                int i11 = this.A00;
                int currentLimit3 = this.A02;
                if (i11 < currentLimit3) {
                    C15704v c15704v = this.A0A;
                    int i12 = this.A02;
                    int currentLimit4 = this.A00;
                    int i13 = i12 - currentLimit4;
                    int currentLimit5 = this.A0A.A07();
                    c15704v.A0g(Math.min(i13, currentLimit5));
                }
                long jA01 = A01(this.A0A, z10);
                int iA092 = this.A0A.A09() - iA09;
                this.A0A.A0f(iA09);
                this.A08.AIr(this.A0A, iA092);
                int currentLimit6 = this.A00;
                this.A00 = currentLimit6 + iA092;
                if (jA01 != -1) {
                    A03();
                    String[] strArr3 = A0E;
                    String str = strArr3[6];
                    String str2 = strArr3[1];
                    int length = str.length();
                    int currentLimit7 = str2.length();
                    if (length != currentLimit7) {
                        String[] strArr4 = A0E;
                        strArr4[3] = "m1G";
                        strArr4[4] = "pgV";
                        this.A00 = 0;
                        this.A04 = jA01;
                    }
                }
                if (this.A0A.A07() < 16) {
                    int iA07 = this.A0A.A07();
                    System.arraycopy(this.A0A.A0l(), this.A0A.A09(), this.A0A.A0l(), 0, iA07);
                    this.A0A.A0f(0);
                    this.A0A.A0e(iA07);
                }
                return 0;
            }
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Incorrect condition in loop: B:12:0x0034 */
    /* JADX WARN: Incorrect condition in loop: B:4:0x000f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private long A01(com.instagram.common.viewpoint.core.C15704v r6, boolean r7) {
        /*
            r5 = this;
            com.facebook.ads.redexgen.X.HJ r0 = r5.A07
            com.instagram.common.viewpoint.core.AbstractC15473y.A01(r0)
            int r3 = r6.A09()
        L9:
            int r0 = r6.A0A()
            int r0 = r0 + (-16)
            if (r3 > r0) goto L2b
            r6.A0f(r3)
            com.facebook.ads.redexgen.X.HJ r2 = r5.A07
            int r1 = r5.A01
            com.facebook.ads.redexgen.X.HE r0 = r5.A0B
            boolean r0 = com.instagram.common.viewpoint.core.HF.A07(r6, r2, r1, r0)
            if (r0 == 0) goto L28
            r6.A0f(r3)
            com.facebook.ads.redexgen.X.HE r0 = r5.A0B
            long r0 = r0.A00
            return r0
        L28:
            int r3 = r3 + 1
            goto L9
        L2b:
            if (r7 == 0) goto L65
        L2d:
            int r1 = r6.A0A()
            int r0 = r5.A02
            int r1 = r1 - r0
            if (r3 > r1) goto L5d
            r6.A0f(r3)
            com.facebook.ads.redexgen.X.HJ r2 = r5.A07     // Catch: java.lang.IndexOutOfBoundsException -> L44
            int r1 = r5.A01     // Catch: java.lang.IndexOutOfBoundsException -> L44
            com.facebook.ads.redexgen.X.HE r0 = r5.A0B     // Catch: java.lang.IndexOutOfBoundsException -> L44
            boolean r2 = com.instagram.common.viewpoint.core.HF.A07(r6, r2, r1, r0)     // Catch: java.lang.IndexOutOfBoundsException -> L44
            goto L45
        L44:
            r2 = 0
        L45:
            int r1 = r6.A09()
            int r0 = r6.A0A()
            if (r1 <= r0) goto L50
            r2 = 0
        L50:
            if (r2 == 0) goto L5a
            r6.A0f(r3)
            com.facebook.ads.redexgen.X.HE r0 = r5.A0B
            long r0 = r0.A00
            return r0
        L5a:
            int r3 = r3 + 1
            goto L2d
        L5d:
            int r0 = r6.A0A()
            r6.A0f(r0)
            goto L68
        L65:
            r6.A0f(r3)
        L68:
            r3 = -1
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C3102mg.A0E
            r0 = 3
            r1 = r2[r0]
            r0 = 4
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L82
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L82:
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C3102mg.A0E
            java.lang.String r1 = "ocsB3wUrjHvCq2LiV7qRqPCVLxbY4c1N"
            r0 = 7
            r2[r0] = r1
            java.lang.String r1 = "pwt2z55mSaXVkRisABTZleFgLF4gxvRK"
            r0 = 5
            r2[r0] = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.C3102mg.A01(com.facebook.ads.redexgen.X.4v, boolean):long");
    }

    private HY A02(long j10, long j11) {
        AbstractC15473y.A01(this.A07);
        if (this.A07.A0A != null) {
            return new C3111mp(this.A07, j10);
        }
        if (j11 != -1 && this.A07.A09 > 0) {
            this.A09 = new C3104mi(this.A07, this.A01, j10, j11);
            return this.A09.A07();
        }
        return new C3109mn(this.A07.A06());
    }

    private void A03() {
        ((InterfaceC1870Hd) C5C.A0f(this.A08)).AIu((this.A04 * 1000000) / ((long) ((HJ) C5C.A0f(this.A07)).A07), 1, this.A00, 0, null);
    }

    private void A04(InterfaceC3114ms interfaceC3114ms) throws IOException {
        this.A01 = HH.A00(interfaceC3114ms);
        ((HA) C5C.A0f(this.A06)).AJ7(A02(interfaceC3114ms.A8n(), interfaceC3114ms.A8O()));
        this.A03 = 5;
    }

    private void A05(InterfaceC3114ms interfaceC3114ms) throws IOException {
        interfaceC3114ms.AGt(this.A0D, 0, this.A0D.length);
        interfaceC3114ms.AIl();
        this.A03 = 2;
    }

    private void A06(InterfaceC3114ms interfaceC3114ms) throws IOException {
        this.A05 = HH.A02(interfaceC3114ms, !this.A0C);
        this.A03 = 1;
    }

    private void A07(InterfaceC3114ms interfaceC3114ms) throws IOException {
        boolean zA0B = false;
        HG metadataHolder = new HG(this.A07);
        while (!zA0B) {
            zA0B = HH.A0B(interfaceC3114ms, metadataHolder);
            this.A07 = (HJ) C5C.A0f(metadataHolder.A00);
        }
        AbstractC15473y.A01(this.A07);
        this.A02 = Math.max(this.A07.A06, 6);
        ((InterfaceC1870Hd) C5C.A0f(this.A08)).A6e(this.A07.A08(this.A0D, this.A05));
        this.A03 = 4;
    }

    private void A08(InterfaceC3114ms interfaceC3114ms) throws IOException {
        HH.A09(interfaceC3114ms);
        this.A03 = 3;
    }

    public static /* synthetic */ H9[] A09() {
        return new H9[]{new C3102mg()};
    }

    @Override // com.instagram.common.viewpoint.core.H9
    public final void AAC(HA ha2) {
        this.A06 = ha2;
        this.A08 = ha2.AKS(0, 1);
        ha2.A6O();
    }

    @Override // com.instagram.common.viewpoint.core.H9
    public final int AHL(InterfaceC3114ms interfaceC3114ms, HV hv) throws IOException {
        switch (this.A03) {
            case 0:
                A06(interfaceC3114ms);
                return 0;
            case 1:
                A05(interfaceC3114ms);
                return 0;
            case 2:
                A08(interfaceC3114ms);
                return 0;
            case 3:
                A07(interfaceC3114ms);
                return 0;
            case 4:
                A04(interfaceC3114ms);
                return 0;
            case 5:
                return A00(interfaceC3114ms, hv);
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.instagram.common.viewpoint.core.H9
    public final void AHb() {
    }

    @Override // com.instagram.common.viewpoint.core.H9
    public final void AJ6(long j10, long j11) {
        if (j10 == 0) {
            this.A03 = 0;
        } else {
            C3104mi c3104mi = this.A09;
            if (A0E[2].length() != 19) {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[3] = "FHi";
            strArr[4] = "3pT";
            if (c3104mi != null) {
                this.A09.A08(j11);
            }
        }
        this.A04 = j11 != 0 ? -1L : 0L;
        this.A00 = 0;
        this.A0A.A0d(0);
    }

    @Override // com.instagram.common.viewpoint.core.H9
    public final boolean AK5(InterfaceC3114ms interfaceC3114ms) throws IOException {
        HH.A01(interfaceC3114ms, false);
        return HH.A0A(interfaceC3114ms);
    }
}
