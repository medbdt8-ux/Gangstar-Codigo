package com.instagram.common.viewpoint.core;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3137nG extends AbstractC1797Eh<C3137nG> implements Comparable<C3137nG> {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A01(List<C3137nG> list, List<C3137nG> list2) {
        return list.get(0).compareTo(list2.get(0));
    }

    public C3137nG(int i10, C3286pg c3286pg, int i11, C16819i c16819i, int i12, String str) {
        List<String> listA03;
        super(i10, c3286pg, i11);
        int i13 = 0;
        this.A08 = C16809h.A0S(i12, false);
        int i14 = super.A02.A0H & (~((C3282pc) c16819i).A00);
        this.A06 = (i14 & 1) != 0;
        this.A07 = (i14 & 2) != 0;
        int i15 = Integer.MAX_VALUE;
        int bestLanguageScore = 0;
        if (c16819i.A0K.isEmpty()) {
            listA03 = MetaExoPlayerCustomizedCollections.A03("");
        } else {
            listA03 = c16819i.A0K;
        }
        int bestLanguageIndex = 0;
        while (true) {
            if (bestLanguageIndex >= listA03.size()) {
                break;
            }
            int iA02 = C16809h.A02(super.A02, listA03.get(bestLanguageIndex), c16819i.A0P);
            if (iA02 > 0) {
                i15 = bestLanguageIndex;
                bestLanguageScore = iA02;
                break;
            }
            bestLanguageIndex++;
        }
        this.A00 = i15;
        this.A01 = bestLanguageScore;
        this.A02 = C16809h.A00(super.A02.A0E, ((C3282pc) c16819i).A0C);
        this.A05 = (super.A02.A0E & 1088) != 0;
        this.A03 = C16809h.A02(super.A02, str, C16809h.A0K(str) == null);
        boolean z10 = this.A01 > 0 || (c16819i.A0K.isEmpty() && this.A02 > 0) || this.A06 || (this.A07 && this.A03 > 0);
        if (C16809h.A0S(i12, c16819i.A0B) && z10) {
            i13 = 1;
        }
        this.A04 = i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C3137nG c3137nG) {
        AbstractC3175ns abstractC3175nsA06 = AbstractC3175ns.A01().A09(this.A08, c3137nG.A08).A08(Integer.valueOf(this.A00), Integer.valueOf(c3137nG.A00), AbstractC3325qK.A03().A06()).A06(this.A01, c3137nG.A01).A06(this.A02, c3137nG.A02).A09(this.A06, c3137nG.A06).A08(Boolean.valueOf(this.A07), Boolean.valueOf(c3137nG.A07), this.A01 == 0 ? AbstractC3325qK.A03() : AbstractC3325qK.A03().A06()).A06(this.A03, c3137nG.A03);
        if (this.A02 == 0) {
            abstractC3175nsA06 = abstractC3175nsA06.A0A(this.A05, c3137nG.A05);
        }
        return abstractC3175nsA06.A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2K != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TextTrackInfo> */
    public static BP<C3137nG> A02(int i10, C3286pg c3286pg, C16819i c16819i, int[] iArr, String str) {
        C2K c2kA01 = BP.A01();
        for (int i11 = 0; i11 < c3286pg.A01; i11++) {
            c2kA01.A04(new C3137nG(i10, c3286pg, i11, c16819i, iArr[i11], str));
        }
        return c2kA01.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.instagram.common.viewpoint.core.AbstractC1797Eh
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final boolean A09(C3137nG c3137nG) {
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1797Eh
    public final int A08() {
        return this.A04;
    }
}
