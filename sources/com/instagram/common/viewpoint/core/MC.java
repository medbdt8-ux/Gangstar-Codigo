package com.instagram.common.viewpoint.core;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class MC extends AbstractC2326Zd {
    public static byte[] A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public final ImageView A00;
    public final LinearLayout A01;
    public final ScrollView A02;
    public final C2053Og A03;
    public final C2763gi A04;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 24);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{-52, -21, -19, -11, 120, -95, -92, -88, -102, 85, 118, -103, 85, -121, -102, -91, -92, -89, -87, -98, -93, -100};
    }

    static {
        A01();
        A08 = (int) (XX.A02 * 8.0f);
        A07 = (int) (XX.A02 * 10.0f);
        A06 = (int) (XX.A02 * 44.0f);
    }

    public MC(C2763gi c2763gi, VA va2, String str) {
        super(c2763gi, va2, str);
        this.A04 = c2763gi;
        this.A03 = AbstractC2054Oh.A00(this.A04.A02());
        this.A00 = new ImageView(getContext());
        this.A00.setPadding(A07, A07, A07, A07);
        this.A00.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A06, A06);
        layoutParams.gravity = 3;
        this.A00.setLayoutParams(layoutParams);
        this.A02 = new ScrollView(getContext());
        this.A02.setFillViewport(true);
        YB.A0N(this.A02, -218103809);
        this.A01 = new LinearLayout(getContext());
        this.A01.setOrientation(1);
        this.A01.setPadding(A08, A08, A08, A08);
        this.A02.addView(this.A01, new FrameLayout.LayoutParams(-1, -2));
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2326Zd
    public final void A0O() {
        this.A00.setImageBitmap(YN.A01(YM.CROSS));
        this.A00.setOnClickListener(new ViewOnClickListenerC2345Zw(this));
        this.A00.setContentDescription(A00(4, 18, 29));
        C2330Zh c2330Zh = new C2330Zh(this.A04);
        c2330Zh.setData(this.A03.A0H(), YM.HIDE_AD);
        c2330Zh.setOnClickListener(new ViewOnClickListenerC2346Zx(this, c2330Zh));
        C2330Zh c2330Zh2 = new C2330Zh(this.A04);
        c2330Zh2.setData(this.A03.A0L(), YM.REPORT_AD);
        c2330Zh2.setOnClickListener(new ViewOnClickListenerC2347Zy(this, c2330Zh2));
        C2330Zh c2330Zh3 = new C2330Zh(this.A04);
        c2330Zh3.setData(this.A03.A0M(), YM.AD_CHOICES_ICON);
        c2330Zh3.setOnClickListener(new ViewOnClickListenerC2348Zz(this, c2330Zh3));
        LinearLayout.LayoutParams menuParams = new LinearLayout.LayoutParams(-2, -2);
        menuParams.setMargins(A08, A08, A08, A08);
        menuParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        YB.A0W(this.A01);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(linearLayout, layoutParams);
        linearLayout.addView(c2330Zh, menuParams);
        linearLayout.addView(c2330Zh2, menuParams);
        linearLayout.addView(c2330Zh3, menuParams);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2326Zd
    public final void A0P() {
        YB.A0I(this);
        YB.A0J(this);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2326Zd
    public final void A0Q(C2057Ok c2057Ok, EnumC2055Oi enumC2055Oi) {
        String strA0H;
        YM ym;
        int i10;
        this.A00.setOnClickListener(null);
        if (enumC2055Oi == EnumC2055Oi.A06) {
            strA0H = this.A03.A0F();
            ym = YM.REPORT_AD;
            i10 = -552389;
        } else {
            strA0H = this.A03.A0H();
            ym = YM.HIDE_AD;
            i10 = -13272859;
        }
        C2323Za c2323ZaA0H = new C2323Za(this.A04, this.A0D).A0H(strA0H);
        String title = this.A03.A0D();
        C2323Za c2323ZaA0G = c2323ZaA0H.A0G(title);
        String title2 = c2057Ok.A04();
        C2324Zb adHiddenView = c2323ZaA0G.A0E(title2).A0J(false).A0D(ym).A0C(i10).A0K(false).A0I(false).A0L();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        YB.A0W(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(adHiddenView, layoutParams);
        super.A0Q(c2057Ok, enumC2055Oi);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2326Zd
    public final void A0R(C2057Ok c2057Ok, EnumC2055Oi enumC2055Oi) {
        boolean isReportFlow = enumC2055Oi == EnumC2055Oi.A06;
        C2344Zv c2344Zv = new C2344Zv(this.A04, c2057Ok, this.A0D, isReportFlow ? YM.REPORT_AD : YM.HIDE_AD);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        this.A00.setImageBitmap(YN.A01(YM.BACK_ARROW));
        this.A00.setOnClickListener(new ViewOnClickListenerC2349a0(this));
        this.A00.setContentDescription(A00(0, 4, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE));
        YB.A0W(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(c2344Zv, layoutParams);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2326Zd
    public final boolean A0S() {
        return true;
    }
}
