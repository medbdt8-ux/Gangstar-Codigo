package com.instagram.common.viewpoint.core;

import android.util.Pair;
import com.facebook.ads.androidx.media3.common.Timeline;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7E, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C7E {
    public static String[] A0B = {"ytES6GjYCCZeLRsctY", "", "JAF1Tg0UjyffIggj5BNMmxVlRkgdhjMr", "rlk3ZCySajOx3", "MCGN0v", "", "6TmcGiXQ57FFOBCo2j", "Z1k2a4cknNke6aCh8ssxRFJ66FmodiBm"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C7A A04;
    public C7A A05;
    public C7A A06;
    public Object A07;
    public boolean A08;
    public final C3290pl A09 = new C3290pl();
    public final C3288pj A0A = new C3288pj();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3171no A06(Timeline timeline, Object obj, long j10, long j11, C3290pl c3290pl) {
        timeline.A0J(obj, c3290pl);
        int iA08 = c3290pl.A08(j10);
        return iA08 == -1 ? new C3171no(obj, j11) : new C3171no(obj, iA08, c3290pl.A05(iA08), j11);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final C7B A0I(Timeline timeline, C7B c7b) {
        long j10 = c7b.A01;
        boolean zA08 = A08(timeline, c7b.A04, j10);
        boolean zA09 = A09(timeline, c7b.A04, zA08);
        timeline.A0J(c7b.A04.A04, this.A09);
        return new C7B(c7b.A04, c7b.A03, j10, c7b.A02, c7b.A04.A00() ? this.A09.A0E(c7b.A04.A00, c7b.A04.A01) : j10 == Long.MIN_VALUE ? this.A09.A0A() : j10, zA08, zA09);
    }

    private long A00(Timeline timeline, Object obj) {
        int oldFrontPeriodIndex;
        int holderWindowIndex = timeline.A0J(obj, this.A09).A00;
        if (this.A07 != null && (oldFrontPeriodIndex = timeline.A0A(this.A07)) != -1) {
            int windowIndex = timeline.A0H(oldFrontPeriodIndex, this.A09).A00;
            if (windowIndex == holderWindowIndex) {
                return this.A03;
            }
        }
        for (C7A mediaPeriodHolder = A0D(); mediaPeriodHolder != null; mediaPeriodHolder = mediaPeriodHolder.A0I()) {
            if (mediaPeriodHolder.A08.equals(obj)) {
                return mediaPeriodHolder.A00.A04.A03;
            }
        }
        for (C7A c7aA0D = A0D(); c7aA0D != null; c7aA0D = c7aA0D.A0I()) {
            int iA0A = timeline.A0A(c7aA0D.A08);
            if (iA0A != -1) {
                int windowIndex2 = timeline.A0H(iA0A, this.A09).A00;
                if (windowIndex2 == holderWindowIndex) {
                    return c7aA0D.A00.A04.A03;
                }
            }
        }
        long j10 = this.A02;
        this.A02 = 1 + j10;
        return j10;
    }

    private C7B A01(Timeline timeline, C7A c7a, long j10) {
        long jLongValue;
        C7E c7e = this;
        C7B c7b = c7a.A00;
        if (c7b.A07) {
            int iA0A = timeline.A0A(c7b.A04.A04);
            C3290pl c3290pl = c7e.A09;
            C3288pj c3288pj = c7e.A0A;
            int currentPeriodIndex = c7e.A01;
            int iA09 = timeline.A09(iA0A, c3290pl, c3288pj, currentPeriodIndex, c7e.A08);
            if (iA09 == -1) {
                return null;
            }
            int i10 = timeline.A0I(iA09, c7e.A09, true).A00;
            Object obj = c7e.A09.A04;
            long j11 = c7b.A04.A03;
            if (timeline.A0K(i10, c7e.A0A).A00 == iA09) {
                Pair<Object, Long> defaultPosition = timeline.A0F(c7e.A0A, c7e.A09, i10, -9223372036854775807L, Math.max(0L, (c7a.A0B() + c7b.A00) - j10));
                if (defaultPosition == null) {
                    return null;
                }
                obj = defaultPosition.first;
                jLongValue = ((Long) defaultPosition.second).longValue();
                C7A c7aA0I = c7a.A0I();
                if (c7aA0I != null && c7aA0I.A08.equals(obj)) {
                    j11 = c7aA0I.A00.A04.A03;
                    c7e = this;
                } else {
                    c7e = this;
                    j11 = c7e.A02;
                    long startPositionUs = 1 + j11;
                    String[] strArr = A0B;
                    if (strArr[6].length() == strArr[4].length()) {
                        throw new RuntimeException();
                    }
                    A0B[0] = "5yy5YdDharfiXP";
                    c7e.A02 = startPositionUs;
                }
            } else {
                jLongValue = 0;
            }
            return A02(timeline, A06(timeline, obj, jLongValue, j11, c7e.A09), jLongValue, jLongValue);
        }
        C3171no c3171no = c7b.A04;
        timeline.A0J(c3171no.A04, c7e.A09);
        if (c3171no.A00()) {
            int i11 = c3171no.A00;
            int iA04 = c7e.A09.A04(i11);
            if (iA04 != -1) {
                int iA06 = c7e.A09.A06(i11, c3171no.A01);
                if (iA06 < iA04) {
                    if (!c7e.A09.A0I(i11, iA06)) {
                        return null;
                    }
                    return A03(timeline, c3171no.A04, i11, iA06, c7b.A02, c3171no.A03);
                }
                return A04(timeline, c3171no.A04, c7b.A02, c3171no.A03);
            }
            String[] strArr2 = A0B;
            if (strArr2[5].length() != strArr2[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr3 = A0B;
            strArr3[5] = "";
            strArr3[1] = "";
            return null;
        }
        if (c7b.A01 != Long.MIN_VALUE) {
            int iA08 = c7e.A09.A08(c7b.A01);
            if (iA08 == -1) {
                return A04(timeline, c3171no.A04, c7b.A01, c3171no.A03);
            }
            int iA05 = c7e.A09.A05(iA08);
            if (!c7e.A09.A0I(iA08, iA05)) {
                return null;
            }
            return A03(timeline, c3171no.A04, iA08, iA05, c7b.A01, c3171no.A03);
        }
        int iA03 = c7e.A09.A03();
        if (iA03 == 0) {
            return null;
        }
        int i12 = iA03 - 1;
        if (A0B[7].charAt(7) == 'k') {
            A0B[0] = "u0JZC9rSowd61rcMlDOlOE";
            if (c7e.A09.A0D(i12) != Long.MIN_VALUE) {
                return null;
            }
        } else if (c7e.A09.A0D(i12) != Long.MIN_VALUE) {
            return null;
        }
        if (c7e.A09.A0H(i12)) {
            return null;
        }
        int iA052 = c7e.A09.A05(i12);
        if (!c7e.A09.A0I(i12, iA052)) {
            return null;
        }
        return A03(timeline, c3171no.A04, i12, iA052, c7e.A09.A0A(), c3171no.A03);
    }

    private C7B A02(Timeline timeline, C3171no c3171no, long j10, long j11) {
        timeline.A0J(c3171no.A04, this.A09);
        if (c3171no.A00()) {
            if (!this.A09.A0I(c3171no.A00, c3171no.A01)) {
                return null;
            }
            return A03(timeline, c3171no.A04, c3171no.A00, c3171no.A01, j10, c3171no.A03);
        }
        return A04(timeline, c3171no.A04, j11, c3171no.A03);
    }

    private C7B A03(Timeline timeline, Object obj, int i10, int i11, long startPositionUs, long j10) {
        long jA09;
        C3171no c3171no = new C3171no(obj, i10, i11, j10);
        boolean zA08 = A08(timeline, c3171no, Long.MIN_VALUE);
        boolean zA09 = A09(timeline, c3171no, zA08);
        long jA0E = timeline.A0J(c3171no.A04, this.A09).A0E(c3171no.A00, c3171no.A01);
        if (i11 == this.A09.A05(i10)) {
            C3290pl c3290pl = this.A09;
            if (A0B[0].length() == 8) {
                throw new RuntimeException();
            }
            String[] strArr = A0B;
            strArr[6] = "btiW32P1CxlKUaykVb";
            strArr[4] = "aD0NnH";
            jA09 = c3290pl.A09();
        } else {
            jA09 = 0;
        }
        return new C7B(c3171no, jA09, Long.MIN_VALUE, startPositionUs, jA0E, zA08, zA09);
    }

    private C7B A04(Timeline timeline, Object obj, long j10, long j11) {
        long jA0D;
        long jA0A;
        C3171no c3171no = new C3171no(obj, j11);
        timeline.A0J(c3171no.A04, this.A09);
        int iA07 = this.A09.A07(j10);
        if (iA07 == -1) {
            jA0D = Long.MIN_VALUE;
        } else {
            C3290pl c3290pl = this.A09;
            String[] strArr = A0B;
            if (strArr[6].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[6] = "hcjC8Oe5bspAHclLrN";
            strArr2[4] = "7U4c4Z";
            jA0D = c3290pl.A0D(iA07);
        }
        boolean isLastInTimeline = A08(timeline, c3171no, jA0D);
        boolean zA09 = A09(timeline, c3171no, isLastInTimeline);
        if (jA0D == Long.MIN_VALUE) {
            jA0A = this.A09.A0A();
        } else {
            jA0A = jA0D;
        }
        return new C7B(c3171no, j10, jA0D, -9223372036854775807L, jA0A, isLastInTimeline, zA09);
    }

    private C7B A05(C7Z c7z) {
        return A02(c7z.A03, c7z.A05, c7z.A01, c7z.A02);
    }

    /* JADX WARN: Incorrect condition in loop: B:10:0x0033 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A07(com.facebook.ads.androidx.media3.common.Timeline r13) {
        /*
            r12 = this;
            com.facebook.ads.redexgen.X.7A r3 = r12.A0D()
            r5 = 1
            if (r3 != 0) goto L8
            return r5
        L8:
            java.lang.Object r0 = r3.A08
            r6 = r13
            int r7 = r6.A0A(r0)
            java.lang.String[] r1 = com.instagram.common.viewpoint.core.C7E.A0B
            r0 = 3
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 26
            if (r1 == r0) goto La1
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C7E.A0B
            java.lang.String r1 = "XXauRi"
            r0 = 0
            r2[r0] = r1
        L23:
            com.facebook.ads.redexgen.X.pl r8 = r12.A09
            com.facebook.ads.redexgen.X.pj r9 = r12.A0A
            int r10 = r12.A01
            boolean r11 = r12.A08
            int r7 = r6.A09(r7, r8, r9, r10, r11)
        L2f:
            com.facebook.ads.redexgen.X.7A r0 = r3.A0I()
            if (r0 == 0) goto L40
            com.facebook.ads.redexgen.X.7B r0 = r3.A00
            boolean r0 = r0.A07
            if (r0 != 0) goto L40
            com.facebook.ads.redexgen.X.7A r3 = r3.A0I()
            goto L2f
        L40:
            com.facebook.ads.redexgen.X.7A r1 = r3.A0I()
            r0 = -1
            if (r7 == r0) goto L49
            if (r1 != 0) goto L89
        L49:
            boolean r4 = r12.A0S(r3)
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C7E.A0B
            r0 = 5
            r1 = r2[r0]
            r0 = 1
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L72
            com.facebook.ads.redexgen.X.7B r0 = r3.A00
            com.facebook.ads.redexgen.X.7B r0 = r12.A0I(r6, r0)
            r3.A00 = r0
            if (r4 == 0) goto L6f
        L69:
            boolean r0 = r12.A0N()
            if (r0 != 0) goto L70
        L6f:
            return r5
        L70:
            r5 = 0
            goto L6f
        L72:
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C7E.A0B
            java.lang.String r1 = "90zfs8gzmg4UDoZfId"
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "a4jnrj"
            r0 = 4
            r2[r0] = r1
            com.facebook.ads.redexgen.X.7B r0 = r3.A00
            com.facebook.ads.redexgen.X.7B r0 = r12.A0I(r6, r0)
            r3.A00 = r0
            if (r4 == 0) goto L6f
            goto L69
        L89:
            java.lang.Object r0 = r1.A08
            int r0 = r6.A0A(r0)
            if (r0 == r7) goto L92
            goto L49
        L92:
            r3 = r1
            java.lang.String[] r1 = com.instagram.common.viewpoint.core.C7E.A0B
            r0 = 7
            r1 = r1[r0]
            r0 = 7
            char r1 = r1.charAt(r0)
            r0 = 107(0x6b, float:1.5E-43)
            if (r1 == r0) goto La7
        La1:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        La7:
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C7E.A0B
            java.lang.String r1 = "Cr1P4n0WQ70sIc2hdXVlmIoPdJb3W1mn"
            r0 = 2
            r2[r0] = r1
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.C7E.A07(com.facebook.ads.androidx.media3.common.Timeline):boolean");
    }

    private boolean A08(Timeline timeline, C3171no c3171no, long j10) {
        int adGroupCount = timeline.A0J(c3171no.A04, this.A09).A03();
        if (adGroupCount == 0) {
            return true;
        }
        int i10 = adGroupCount - 1;
        boolean zA00 = c3171no.A00();
        if (this.A09.A0D(i10) != Long.MIN_VALUE) {
            return !zA00 && j10 == Long.MIN_VALUE;
        }
        int lastAdGroupIndex = this.A09.A04(i10);
        if (lastAdGroupIndex == -1) {
            return false;
        }
        if (((zA00 && c3171no.A00 == i10 && c3171no.A01 == lastAdGroupIndex + (-1)) ? 1 : 0) == 0) {
            return !zA00 && this.A09.A05(i10) == lastAdGroupIndex;
        }
        return true;
    }

    private boolean A09(Timeline timeline, C3171no c3171no, boolean z10) {
        int iA0A = timeline.A0A(c3171no.A04);
        return !timeline.A0K(timeline.A0H(iA0A, this.A09).A00, this.A0A).A0D && timeline.A0O(iA0A, this.A09, this.A0A, this.A01, this.A08) && z10;
    }

    private boolean A0A(C7A c7a, C7B c7b) {
        C7B c7b2 = c7a.A00;
        return c7b2.A03 == c7b.A03 && c7b2.A01 == c7b.A01 && c7b2.A04.equals(c7b.A04);
    }

    public final C7A A0B() {
        if (this.A05 != null) {
            if (this.A05 == this.A06) {
                C7A c7a = this.A05;
                if (A0B[3].length() == 26) {
                    throw new RuntimeException();
                }
                A0B[2] = "cSlSOVjTMxyZvCYIIsIM7Z4RVriFSMIi";
                this.A06 = c7a.A0I();
            }
            this.A05.A0M();
            this.A05 = this.A05.A0I();
            this.A00--;
            if (this.A00 == 0) {
                this.A04 = null;
            }
        } else {
            this.A05 = this.A04;
            this.A06 = this.A04;
        }
        C7A c7a2 = this.A05;
        if (A0B[0].length() != 8) {
            A0B[7] = "hdbErrckm1X5j4dXkt1ObCB8O8NcABpS";
            return c7a2;
        }
        A0B[3] = "prScRK6qkOjWt";
        return c7a2;
    }

    public final C7A A0C() {
        AbstractC15473y.A08((this.A06 == null || this.A06.A0I() == null) ? false : true);
        this.A06 = this.A06.A0I();
        return this.A06;
    }

    public final C7A A0D() {
        return A0N() ? this.A05 : this.A04;
    }

    public final C7A A0E() {
        return this.A04;
    }

    public final C7A A0F() {
        return this.A05;
    }

    public final C7A A0G() {
        return this.A06;
    }

    public final C7B A0H(long j10, C7Z c7z) {
        if (this.A04 == null) {
            return A05(c7z);
        }
        return A01(c7z.A03, this.A04, j10);
    }

    public final InterfaceC3172np A0J(InterfaceC16427p[] interfaceC16427pArr, long j10, AbstractC1812Ew abstractC1812Ew, F0 f02, InterfaceC1761Cx interfaceC1761Cx, C7B c7b, C1813Ex c1813Ex) {
        long jA0B;
        if (this.A04 != null) {
            jA0B = this.A04.A0B() + this.A04.A00.A00;
        } else {
            jA0B = c7b.A03 + j10;
        }
        C7A c7a = new C7A(interfaceC16427pArr, jA0B, abstractC1812Ew, f02, interfaceC1761Cx, c7b, c1813Ex);
        if (this.A04 != null) {
            AbstractC15473y.A08(A0N());
            this.A04.A0Q(c7a);
        }
        this.A07 = null;
        this.A04 = c7a;
        this.A00++;
        return c7a.A07;
    }

    public final C3171no A0K(Timeline timeline, Object obj, long j10) {
        return A06(timeline, obj, j10, A00(timeline, obj), this.A09);
    }

    public final void A0L(long j10) {
        if (this.A04 != null) {
            this.A04.A0P(j10);
        }
    }

    public final void A0M(boolean z10) {
        C7A c7aA0D = A0D();
        if (c7aA0D != null) {
            this.A07 = z10 ? c7aA0D.A08 : null;
            this.A03 = c7aA0D.A00.A04.A03;
            c7aA0D.A0M();
            A0S(c7aA0D);
        } else if (!z10) {
            this.A07 = null;
        }
        this.A05 = null;
        this.A04 = null;
        this.A06 = null;
        this.A00 = 0;
    }

    public final boolean A0N() {
        return this.A05 != null;
    }

    public final boolean A0O() {
        if (this.A04 != null) {
            if (!this.A04.A00.A05 && this.A04.A0R()) {
                long j10 = this.A04.A00.A00;
                if (A0B[2].charAt(6) == 'F') {
                    throw new RuntimeException();
                }
                A0B[3] = "WQJhcBpqvfFlde6mvMcdcISTeYvrM";
                if (j10 == -9223372036854775807L || this.A00 >= 100) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean A0P(Timeline timeline, int i10) {
        this.A01 = i10;
        return A07(timeline);
    }

    public final boolean A0Q(Timeline timeline, C3171no c3171no, long j10) {
        int iA0A = timeline.A0A(c3171no.A04);
        C7A c7a = null;
        for (C7A c7aA0D = A0D(); c7aA0D != null; c7aA0D = c7aA0D.A0I()) {
            if (c7a == null) {
                c7aA0D.A00 = A0I(timeline, c7aA0D.A00);
            } else {
                if (iA0A != -1) {
                    boolean zEquals = c7aA0D.A08.equals(timeline.A0M(iA0A));
                    if (A0B[3].length() == 26) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0B;
                    strArr[6] = "ytUDxXblB5dYuzkyb9";
                    strArr[4] = "n5GR8r";
                    if (zEquals) {
                        C7B c7bA01 = A01(timeline, c7a, j10);
                        if (c7bA01 == null) {
                            return true ^ A0S(c7a);
                        }
                        c7aA0D.A00 = A0I(timeline, c7aA0D.A00);
                        if (!A0A(c7aA0D, c7bA01)) {
                            return true ^ A0S(c7a);
                        }
                    }
                }
                return true ^ A0S(c7a);
            }
            if (c7aA0D.A00.A07) {
                iA0A = timeline.A09(iA0A, this.A09, this.A0A, this.A01, this.A08);
            }
            c7a = c7aA0D;
        }
        return true;
    }

    public final boolean A0R(Timeline timeline, boolean z10) {
        this.A08 = z10;
        return A07(timeline);
    }

    public final boolean A0S(C7A c7a) {
        AbstractC15473y.A08(c7a != null);
        boolean z10 = false;
        this.A04 = c7a;
        while (c7a.A0I() != null) {
            c7a = c7a.A0I();
            if (c7a == this.A06) {
                this.A06 = this.A05;
                z10 = true;
            }
            c7a.A0M();
            this.A00--;
        }
        this.A04.A0Q(null);
        return z10;
    }

    public final boolean A0T(InterfaceC3172np interfaceC3172np) {
        return this.A04 != null && this.A04.A07 == interfaceC3172np;
    }
}
