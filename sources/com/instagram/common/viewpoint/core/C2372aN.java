package com.instagram.common.viewpoint.core;

import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2372aN extends LinearLayout {
    public static byte[] A05;
    public static String[] A06 = {"4iYy1NiEXPr50pSHLe", "HBHFKoag", "wA4Ui03I", "2gIO3BT", "OrT35hYFj4GxiCS6J9xeeeUbe1P", "nGPsLdYcSrB888UHIbwtZyr3qehde", "KYwyCcQkvGwH5Y", "JT6Ig6jVa1kb71ozaZw7zaiPm8CFCh"};
    public Bitmap A00;
    public ImageView A01;
    public final Bitmap A02;
    public final AbstractC2928jd A03;
    public final C2763gi A04;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{-34, -19, -32, -33, -28, -17, -38, -25, -28, -23, -32};
    }

    static {
        A03();
    }

    public C2372aN(C2763gi c2763gi, EnumC2371aM enumC2371aM, AbstractC2928jd abstractC2928jd) {
        super(c2763gi);
        this.A02 = YN.A01(YM.CREDIT_LINE_DETAIL_ICON);
        this.A04 = c2763gi;
        this.A03 = abstractC2928jd;
        AbstractC2370aL.A03(c2763gi, enumC2371aM);
        A02();
    }

    private void A01() {
        this.A01 = new ImageView(getContext());
        YB.A0K(this.A01);
        this.A01.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.A01.setAdjustViewBounds(true);
        int i10 = XV.A02;
        int i11 = -2;
        if (this.A00 != null) {
            AbstractC2928jd abstractC2928jd = this.A03;
            String[] strArr = A06;
            String str = strArr[4];
            String str2 = strArr[7];
            int width = str.length();
            int height = str2.length();
            if (width == height) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[4] = "x8xY3MB01JBdxcqqDL0wMDWxAwS";
            strArr2[7] = "xOuUcUrUHCCBixtYHxFt84BQtGsdzP";
            if (abstractC2928jd != null && this.A03.A0t() != null) {
                int height2 = this.A03.A0t().A04();
                if (height2 > 0) {
                    int height3 = this.A03.A0t().A04();
                    i11 = (int) (height3 * XX.A02);
                    i10 = -2;
                }
            }
        }
        LinearLayout.LayoutParams creditLineLayoutParams = new LinearLayout.LayoutParams(i11, i10);
        if (this.A00 != null) {
            this.A01.setImageBitmap(this.A00);
        } else {
            this.A01.setImageBitmap(this.A02);
        }
        addView(this.A01, creditLineLayoutParams);
        String[] strArr3 = A06;
        String str3 = strArr3[1];
        String str4 = strArr3[2];
        int width2 = str3.length();
        int height4 = str4.length();
        if (width2 != height4) {
            A06[3] = "pXE18ZtALSro7";
            return;
        }
        String[] strArr4 = A06;
        strArr4[6] = "iRqRQPIdY5QAhD";
        strArr4[5] = "IqpqjnSjtnqm1TdvzBeDXrY2K4YMi";
    }

    private void A02() {
        setOrientation(0);
        setPadding(XV.A0S, XV.A0I, XV.A0S, XV.A0I);
        setClipToPadding(false);
        setGravity(17);
        YB.A0N(this, 452984831);
        YB.A0E(XV.A0C, this);
        getDownloadedBitmap();
        A01();
    }

    public final void A04() {
        getDownloadedBitmap();
        if (this.A01 == null || this.A00 == null) {
            return;
        }
        AbstractC2928jd abstractC2928jd = this.A03;
        if (A06[3].length() == 27) {
            throw new RuntimeException();
        }
        A06[3] = "jEdvzIR";
        if (abstractC2928jd != null && this.A03.A0t() != null && this.A03.A0t().A04() > 0) {
            LinearLayout.LayoutParams creditLineLayoutParams = new LinearLayout.LayoutParams((int) (this.A03.A0t().A04() * XX.A02), -2);
            this.A01.setLayoutParams(creditLineLayoutParams);
            this.A01.setImageBitmap(null);
            this.A01.setImageBitmap(this.A00);
        }
    }

    private void getDownloadedBitmap() {
        if (this.A03 != null && this.A03.A0t() != null && this.A03.A0t().A05() != null && this.A03.A0t().A04() > 0 && this.A03.A0t().A03() > 0) {
            try {
                this.A00 = new C2169Sx(this.A04).A0O(this.A03.A0t().A05(), (int) (this.A03.A0t().A03() * XX.A02), (int) (this.A03.A0t().A04() * XX.A02));
            } catch (Exception e10) {
                this.A04.A08().ABC(A00(0, 11, 27), 3900, new C2176Te(e10));
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        YB.A0N(this, i10);
    }
}
