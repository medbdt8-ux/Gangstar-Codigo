package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2618eM {
    public ViewOnClickListenerC1961Kr A00;
    public final NN A01;
    public final NY A02;
    public final C2024Nd A03;
    public final C2033Nm A04;
    public final C2763gi A05;
    public final VI A06;
    public static final int A09 = (int) (XX.A02 * 4.0f);
    public static final int A07 = (int) (XX.A02 * 72.0f);
    public static final int A08 = (int) (XX.A02 * 8.0f);

    public C2618eM(C2763gi c2763gi, VA va2, AbstractC2928jd abstractC2928jd) {
        this.A05 = c2763gi;
        this.A06 = new VI(abstractC2928jd.A2E(), va2);
        this.A01 = abstractC2928jd.A28();
        this.A02 = abstractC2928jd.A29().A0I();
        this.A04 = abstractC2928jd.A2C();
        this.A03 = abstractC2928jd.A29().A0K();
    }

    private View A00(ViewOnClickListenerC1961Kr viewOnClickListenerC1961Kr) {
        C2463bq c2463bq = new C2463bq(this.A05, this.A01.A01(), true, false, false);
        c2463bq.A04(this.A02.A0G(), this.A02.A04(), null, false, true);
        c2463bq.setAlignment(17);
        C2457bk c2457bk = new C2457bk(this.A05);
        YB.A0N(c2457bk, 0);
        c2457bk.setRadius(50);
        new LM(c2457bk, this.A05).A04().A07(this.A04.A01());
        LinearLayout linearLayout = new LinearLayout(this.A05);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(c2457bk, new LinearLayout.LayoutParams(A07, A07));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A08, 0, A08);
        linearLayout.addView(c2463bq, layoutParams);
        if (viewOnClickListenerC1961Kr != null) {
            YB.A0J(viewOnClickListenerC1961Kr);
            linearLayout.addView(viewOnClickListenerC1961Kr, layoutParams);
            viewOnClickListenerC1961Kr.setPadding(XV.A0Z, 0, XV.A0Z, 0);
            if (TextUtils.isEmpty(viewOnClickListenerC1961Kr.getText())) {
                YB.A0H(viewOnClickListenerC1961Kr);
            }
        }
        return linearLayout;
    }

    private C7M A01() {
        C7M c7m = new C7M(this.A05);
        c7m.setLayoutManager(new C2833hr(this.A05, 0, false));
        c7m.setAdapter(new FH(this.A05, this.A03.A02(), A09, this.A00));
        return c7m;
    }

    private final EnumC2617eL A02() {
        if (!this.A03.A02().isEmpty()) {
            return EnumC2617eL.A03;
        }
        return EnumC2617eL.A02;
    }

    public final Pair<EnumC2617eL, View> A03(ViewOnClickListenerC1961Kr viewOnClickListenerC1961Kr) {
        View viewA01;
        this.A00 = viewOnClickListenerC1961Kr;
        EnumC2617eL enumC2617eLA02 = A02();
        switch (enumC2617eLA02) {
            case A03:
                viewA01 = A01();
                break;
            default:
                viewA01 = A00(this.A00);
                break;
        }
        VK.A04(viewA01, this.A06, VH.A0S);
        return new Pair<>(enumC2617eLA02, viewA01);
    }
}
