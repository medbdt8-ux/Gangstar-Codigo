package com.instagram.common.viewpoint.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3136nF extends AbstractC1797Eh<C3136nF> {
    public static String[] A0H = {"VuHjt8oOpq8N7C214wGoSA1AvoAEOrJ7", "uFvhlxS5lUy9ksGg6O4Xt3y9x", "z2gekC5V6p56SAeTbAO0jRL35", "AJl44cd0wjf7yp80NhOEfrZac9uQkeAm", "fvb2kSFN69PWkoJ4Ln26XpHSuOzso8Xv", "xYIwGH1EqCgaa9qjZOqbWgZcWwFFG4Ev", "iW7gA0b6LPVcA0KpSRoleRmfzjbkINez", "mxsnKoNumrVzSuMZZmY48wO5LDc3OokM"};
    public final int A00;
    public final int A01;
    public final int A02;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public final int A03;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final C16819i A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public C3136nF(int i10, C3286pg c3286pg, int i11, C16819i c16819i, int i12, String str, int i13, boolean z10) {
        int requiredAdaptiveSupport;
        super(i10, c3286pg, i11);
        this.A09 = c16819i;
        if (c16819i.A07) {
            requiredAdaptiveSupport = 24;
        } else {
            requiredAdaptiveSupport = 16;
        }
        this.A0A = c16819i.A06 && (i13 & requiredAdaptiveSupport) != 0;
        this.A0C = z10 && (super.A02.A0L == -1 || super.A02.A0L <= ((C3282pc) c16819i).A06) && ((super.A02.A0A == -1 || super.A02.A0A <= ((C3282pc) c16819i).A05) && ((super.A02.A01 == -1.0f || super.A02.A01 <= ((float) ((C3282pc) c16819i).A04)) && (super.A02.A05 == -1 || super.A02.A05 <= ((C3282pc) c16819i).A03)));
        this.A0D = z10 && (super.A02.A0L == -1 || super.A02.A0L >= ((C3282pc) c16819i).A0A) && ((super.A02.A0A == -1 || super.A02.A0A >= ((C3282pc) c16819i).A09) && ((super.A02.A01 == -1.0f || super.A02.A01 >= ((float) ((C3282pc) c16819i).A08)) && (super.A02.A05 == -1 || super.A02.A05 >= ((C3282pc) c16819i).A07)));
        this.A0E = C16809h.A0S(i12, false);
        int bestLanguageIndex = 0;
        int i14 = Integer.MAX_VALUE;
        int i15 = 0;
        while (true) {
            if (i15 >= c16819i.A0L.size()) {
                break;
            }
            int iA02 = C16809h.A02(super.A02, c16819i.A0L.get(i15), false);
            if (iA02 > 0) {
                i14 = i15;
                bestLanguageIndex = iA02;
                break;
            }
            i15++;
        }
        this.A03 = i14;
        this.A04 = bestLanguageIndex;
        this.A00 = super.A02.A05;
        this.A02 = super.A02.A06();
        this.A06 = C16809h.A00(super.A02.A0E, ((C3282pc) c16819i).A0D);
        this.A0B = super.A02.A0E == 0 || (super.A02.A0E & 1) != 0;
        this.A07 = C16809h.A02(super.A02, str, C16809h.A0K(str) == null);
        int i16 = Integer.MAX_VALUE;
        int i17 = 0;
        while (true) {
            if (i17 < c16819i.A0M.size()) {
                if (super.A02.A0W != null && super.A02.A0W.equals(c16819i.A0M.get(i17))) {
                    i16 = i17;
                    break;
                }
                i17++;
            } else {
                break;
            }
        }
        this.A05 = i16;
        this.A0G = AbstractC16357i.A02(i12) == 128;
        this.A0F = AbstractC16357i.A04(i12) == 64;
        this.A01 = C16809h.A07(super.A02.A0W);
        this.A08 = A00(i12, requiredAdaptiveSupport);
    }

    private int A00(int i10, int i11) {
        if ((super.A02.A0E & 16384) != 0 || !C16809h.A0S(i10, this.A09.A0B)) {
            return 0;
        }
        if (!this.A0C && !this.A09.A0C) {
            return 0;
        }
        if (C16809h.A0S(i10, false) && this.A0D && this.A0C && super.A02.A05 != -1 && !this.A09.A0N && !this.A09.A0O && (i10 & i11) != 0) {
            return 2;
        }
        return 1;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public static int A01(C3136nF c3136nF, C3136nF c3136nF2) {
        AbstractC3175ns abstractC3175nsA09 = AbstractC3175ns.A01().A09(c3136nF.A0E, c3136nF2.A0E).A08(Integer.valueOf(c3136nF.A03), Integer.valueOf(c3136nF2.A03), AbstractC3325qK.A03().A06()).A06(c3136nF.A04, c3136nF2.A04).A06(c3136nF.A06, c3136nF2.A06).A09(c3136nF.A0B, c3136nF2.A0B).A06(c3136nF.A07, c3136nF2.A07).A09(c3136nF.A0C, c3136nF2.A0C).A09(c3136nF.A0D, c3136nF2.A0D).A08(Integer.valueOf(c3136nF.A05), Integer.valueOf(c3136nF2.A05), AbstractC3325qK.A03().A06()).A09(c3136nF.A0G, c3136nF2.A0G).A09(c3136nF.A0F, c3136nF2.A0F);
        if (c3136nF.A0G && c3136nF.A0F) {
            int i10 = c3136nF.A01;
            int i11 = c3136nF2.A01;
            if (A0H[4].charAt(7) == 'c') {
                throw new RuntimeException();
            }
            A0H[4] = "L7q4oO3o2NLjefqLZehpujqtxzeKbA5O";
            abstractC3175nsA09 = abstractC3175nsA09.A06(i10, i11);
        }
        int iA05 = abstractC3175nsA09.A05();
        if (A0H[7].charAt(14) != 'M') {
            return iA05;
        }
        A0H[0] = "TVm4CsN40i91TfwfawYUT3UYECpWhhhJ";
        return iA05;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.qK != com.google.common.collect.Ordering<java.lang.Integer> */
    public static int A02(C3136nF c3136nF, C3136nF c3136nF2) {
        AbstractC3325qK abstractC3325qKA06;
        AbstractC3325qK abstractC3325qKA062 = (c3136nF.A0C && c3136nF.A0E) ? C16809h.A09 : C16809h.A09.A06();
        AbstractC3175ns abstractC3175nsA01 = AbstractC3175ns.A01();
        Integer numValueOf = Integer.valueOf(c3136nF.A00);
        Integer numValueOf2 = Integer.valueOf(c3136nF2.A00);
        boolean z10 = c3136nF.A09.A0O;
        String[] strArr = A0H;
        if (strArr[6].charAt(5) == strArr[5].charAt(5)) {
            throw new RuntimeException();
        }
        A0H[4] = "07GlML0JAKsk4TXVd5GQtUxHkz6E2kCF";
        if (z10) {
            abstractC3325qKA06 = C16809h.A09.A06();
        } else {
            abstractC3325qKA06 = C16809h.A0A;
        }
        return abstractC3175nsA01.A08(numValueOf, numValueOf2, abstractC3325qKA06).A08(Integer.valueOf(c3136nF.A02), Integer.valueOf(c3136nF2.A02), abstractC3325qKA062).A08(Integer.valueOf(c3136nF.A00), Integer.valueOf(c3136nF2.A00), abstractC3325qKA062).A05();
    }

    public static int A05(List<C3136nF> list, List<C3136nF> list2) {
        return AbstractC3175ns.A01().A08((C3136nF) Collections.max(list, new Comparator() { // from class: com.facebook.ads.redexgen.X.Ei
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3136nF.A01((C3136nF) obj, (C3136nF) obj2);
            }
        }), (C3136nF) Collections.max(list2, new Comparator() { // from class: com.facebook.ads.redexgen.X.Ei
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3136nF.A01((C3136nF) obj, (C3136nF) obj2);
            }
        }), new Comparator() { // from class: com.facebook.ads.redexgen.X.Ei
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3136nF.A01((C3136nF) obj, (C3136nF) obj2);
            }
        }).A06(list.size(), list2.size()).A08((C3136nF) Collections.max(list, new Comparator() { // from class: com.facebook.ads.redexgen.X.Ej
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3136nF.A02((C3136nF) obj, (C3136nF) obj2);
            }
        }), (C3136nF) Collections.max(list2, new Comparator() { // from class: com.facebook.ads.redexgen.X.Ej
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3136nF.A02((C3136nF) obj, (C3136nF) obj2);
            }
        }), new Comparator() { // from class: com.facebook.ads.redexgen.X.Ej
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3136nF.A02((C3136nF) obj, (C3136nF) obj2);
            }
        }).A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2K != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo> */
    public static BP<C3136nF> A06(int pixelCount, C3286pg c3286pg, C16819i c16819i, int[] iArr, String str, int i10) {
        int iA03 = C16809h.A03(c3286pg, ((C3282pc) c16819i).A0F, ((C3282pc) c16819i).A0E, c16819i.A0Q);
        C2K c2kA01 = BP.A01();
        int i11 = 0;
        while (true) {
            int i12 = c3286pg.A01;
            String[] strArr = A0H;
            if (strArr[1].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0H;
            strArr2[6] = "2BgCu4KRvJ20zb7ljNDccj45OL5WeAVY";
            strArr2[5] = "2mW0v3SSZTDHEKi4uYotr9FneqRXRzcE";
            if (i11 < i12) {
                int iA06 = c3286pg.A08(i11).A06();
                c2kA01.A04(new C3136nF(pixelCount, c3286pg, i11, c16819i, iArr[i11], str, i10, iA03 == Integer.MAX_VALUE || (iA06 != -1 && iA06 <= iA03)));
                i11++;
            } else {
                return c2kA01.A05();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.instagram.common.viewpoint.core.AbstractC1797Eh
    /* JADX INFO: renamed from: A07, reason: merged with bridge method [inline-methods] */
    public final boolean A09(C3136nF c3136nF) {
        if (this.A0A || C5C.A1E(super.A02.A0W, ((AbstractC1797Eh) c3136nF).A02.A0W)) {
            if (!this.A09.A05) {
                if (this.A0G == c3136nF.A0G) {
                    boolean z10 = this.A0F;
                    if (A0H[7].charAt(14) != 'M') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0H;
                    strArr[1] = "O482IHGDjbokfcz29RQKjL9l7";
                    strArr[2] = "cI8rqKrS6U71hTMAagWNF9taj";
                    if (z10 == c3136nF.A0F) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1797Eh
    public final int A08() {
        return this.A08;
    }
}
