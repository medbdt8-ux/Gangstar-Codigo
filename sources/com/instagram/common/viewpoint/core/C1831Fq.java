package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1831Fq extends RK implements InterfaceC2311Yo {
    public static String[] A08 = {"biNTtjxa0xULALtZEUOcP", "rMVpYr4hwZgX", "y0rebd1hOaNR", "snwXdVXwO66aPvNuuMD2", "jxkMgVVp1g5", "Dcah1JX", "lglxOXHbCZFpcLf1TWQPAMUDis4zLCZx", "n80A5ryznQOlcAJIvKv7FeLq2ck19EHB"};
    public C2027Ng A00;
    public AbstractC2707fo A01;
    public C2708fp A02;
    public C2708fp A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final C2763gi A06;
    public final C6M A07;

    public C1831Fq(C6M c6m, SparseBooleanArray sparseBooleanArray, C2708fp c2708fp, int i10, C2763gi c2763gi, C2027Ng c2027Ng) {
        super(c6m);
        this.A06 = c2763gi;
        this.A07 = c6m;
        this.A05 = sparseBooleanArray;
        this.A02 = c2708fp;
        this.A04 = i10;
        this.A00 = c2027Ng;
    }

    private void A05(VA va2, Y2 y22, String str, C2601e5 c2601e5) {
        if (this.A05.get(c2601e5.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            String[] strArr = A08;
            if (strArr[1].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "sEemyGdXpNnP2WRBMWcD";
            strArr2[0] = "kawPFcVLuq3VyedHvbBIc";
            this.A03 = null;
        }
        this.A01 = new C1833Fs(this, str, c2601e5, va2, c2601e5.A04(), y22);
        this.A03 = new C2708fp(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new C1832Fr(this, c2601e5));
    }

    public final void A0p(C2601e5 c2601e5, VA va2, C2169Sx c2169Sx, Y2 y22, String str, int i10, int i11, int i12) {
        int iA02 = c2601e5.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(iA02));
        this.A07.setupNativeCtaExtension(c2601e5);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i10, -2);
        int rightMargin = iA02 == 0 ? i12 : i11;
        if (iA02 < this.A04 - 1) {
            i12 = i11;
        }
        String[] strArr = A08;
        if (strArr[1].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[1] = "ng4t5bAKqCWK";
        strArr2[2] = "n9xBZs9SEWUc";
        marginLayoutParams.setMargins(rightMargin, 0, i12, 0);
        String strA08 = c2601e5.A03().A0H().A08();
        String strA09 = c2601e5.A03().A0H().A09();
        this.A07.setIsVideo(!TextUtils.isEmpty(strA09));
        if (this.A07.A1V()) {
            this.A07.setVideoPlaceholderUrl(strA08);
            this.A07.setVideoUrl(c2169Sx.A0T(strA09));
        } else {
            this.A07.setImageUrl(strA08);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(c2601e5.A03().A0J(), c2601e5.A04());
        this.A07.A1W(c2601e5.A04());
        A05(va2, y22, str, c2601e5);
    }

    public final void A0q(C2708fp c2708fp) {
        this.A02 = c2708fp;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2311Yo
    public final void AJF() {
        this.A07.A1Q();
    }
}
