package com.instagram.common.viewpoint.core;

import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class ME extends AbstractC2326Zd {
    public static String[] A03 = {"ps9u6Kn8p", "fRCCllxRFm9XYnsS5Nz0CDYYbd8rz98F", "veZY5LUK4HkumILqtvhVtf9OT9QK1Jmh", "8c6Edyt19YE2bwpDp37rWBgdyfN4I4si", "Dgwj6SSLqT", "biYcUlACC5CMDg3zbjwwDR7mq5XP76DA", "rp5V5gFYHfFnaijOqqdMDMWavMrEx7HP", "ycj43TNZcka4uMSCxDz6fuqQ2r9gi3g6"};
    public static final int A04 = (int) (XX.A02 * 8.0f);
    public final RelativeLayout A00;
    public final C2053Og A01;
    public final C2763gi A02;

    public ME(C2763gi c2763gi, VA va2, String str, C2033Nm c2033Nm, InterfaceC2305Yi interfaceC2305Yi, InterfaceC2304Yh interfaceC2304Yh) {
        super(c2763gi, va2, str, c2033Nm, interfaceC2305Yi, interfaceC2304Yh);
        this.A02 = c2763gi;
        this.A01 = AbstractC2054Oh.A00(c2763gi.A02());
        this.A00 = new RelativeLayout(getContext());
        addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
        YB.A0N(this.A00, -1728053248);
        if (C2213Up.A2b(c2763gi)) {
            this.A00.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Zi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.A00.A0T(view);
                }
            });
        }
    }

    public static RelativeLayout.LayoutParams A00(boolean z10) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, z10 ? -1 : -2);
        layoutParams.addRule(12);
        return layoutParams;
    }

    private void A01() {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new ChangeBounds()).addTransition(new Explode());
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2326Zd
    public final void A0O() {
        C2057Ok c2057OkA0A = this.A01.A0A();
        C2341Zs c2341Zs = new C2341Zs(this.A02);
        c2341Zs.setInfo(YM.HIDE_AD, this.A01.A0H(), this.A01.A0G());
        c2341Zs.setOnClickListener(new ViewOnClickListenerC2332Zj(this));
        C2057Ok c2057OkA0B = this.A01.A0B();
        C2341Zs c2341Zs2 = new C2341Zs(this.A02);
        c2341Zs2.setInfo(YM.REPORT_AD, this.A01.A0L(), this.A01.A0K());
        c2341Zs2.setOnClickListener(new ViewOnClickListenerC2333Zk(this));
        C2341Zs c2341Zs3 = new C2341Zs(this.A02);
        c2341Zs3.setInfo(YM.AD_CHOICES_ICON, this.A01.A0M(), "");
        c2341Zs3.setOnClickListener(new ViewOnClickListenerC2334Zl(this));
        LinearLayout.LayoutParams itemParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setClickable(true);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A04 * 2, A04, A04 * 2, A04);
        YB.A0N(linearLayout, -1);
        if (!c2057OkA0A.A05().isEmpty()) {
            linearLayout.addView(c2341Zs, itemParams);
        }
        if (!c2057OkA0B.A05().isEmpty()) {
            linearLayout.addView(c2341Zs2, itemParams);
        }
        linearLayout.addView(c2341Zs3, itemParams);
        A01();
        this.A00.removeAllViews();
        this.A00.addView(linearLayout, A00(false));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2326Zd
    public final void A0P() {
        this.A00.removeAllViews();
        YB.A0J(this);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2326Zd
    public final void A0Q(C2057Ok c2057Ok, EnumC2055Oi enumC2055Oi) {
        String strA0E;
        int i10;
        String strA01;
        if (enumC2055Oi == EnumC2055Oi.A05) {
            return;
        }
        boolean z10 = enumC2055Oi == EnumC2055Oi.A06;
        C2323Za c2323Za = new C2323Za(this.A02, this.A0D);
        if (z10) {
            C2053Og c2053Og = this.A01;
            if (A03[4].length() != 10) {
                throw new RuntimeException();
            }
            A03[6] = "KfE81dulHFmzGO7NxqDM7oaE1pV2dKkX";
            strA0E = c2053Og.A0F();
        } else {
            strA0E = this.A01.A0E();
        }
        C2323Za c2323ZaA0D = c2323Za.A0H(strA0E).A0G(this.A01.A0D()).A0E(c2057Ok.A04()).A0D(z10 ? YM.REPORT_AD : YM.HIDE_AD);
        if (z10) {
            i10 = -552389;
        } else {
            i10 = -13272859;
        }
        C2323Za c2323ZaA0C = c2323ZaA0D.A0C(i10);
        if (this.A0C != null) {
            C2033Nm c2033Nm = this.A0C;
            if (A03[1].charAt(11) != 'X') {
                strA01 = c2033Nm.A01();
            } else {
                A03[0] = "vLdx3pZGf";
                strA01 = c2033Nm.A01();
            }
        } else {
            strA01 = "";
        }
        C2324Zb adHiddenView = c2323ZaA0C.A0F(strA01).A0L();
        YB.A0N(adHiddenView, -1);
        YB.A0W(this);
        this.A00.removeAllViews();
        this.A00.addView(adHiddenView, A00(true));
        super.A0Q(c2057Ok, enumC2055Oi);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2326Zd
    public final void A0R(C2057Ok c2057Ok, EnumC2055Oi enumC2055Oi) {
        String strA0H;
        boolean z10 = enumC2055Oi == EnumC2055Oi.A06;
        C2763gi c2763gi = this.A02;
        InterfaceC2328Zf interfaceC2328Zf = this.A0D;
        if (z10) {
            strA0H = this.A01.A0L();
        } else {
            strA0H = this.A01.A0H();
        }
        C2344Zv c2344Zv = new C2344Zv(c2763gi, c2057Ok, interfaceC2328Zf, strA0H, z10 ? YM.REPORT_AD : YM.HIDE_AD);
        c2344Zv.setClickable(true);
        YB.A0N(c2344Zv, -1);
        c2344Zv.setPadding(A04 * 2, A04, A04 * 2, A04);
        A01();
        this.A00.removeAllViews();
        RelativeLayout relativeLayout = this.A00;
        String[] strArr = A03;
        if (strArr[3].charAt(9) == strArr[5].charAt(9)) {
            throw new RuntimeException();
        }
        A03[1] = "OoQvJ70CiRWXlhIiWSDPNsGTFrOY4nX1";
        relativeLayout.addView(c2344Zv, A00(false));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2326Zd
    public final boolean A0S() {
        return false;
    }

    public final /* synthetic */ void A0T(View view) {
        this.A0D.A54();
    }
}
