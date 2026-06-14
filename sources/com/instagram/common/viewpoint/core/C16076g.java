package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C16076g extends AbstractC2063Oq {
    public static String[] A0E = {"vPMRmT88mgqFEke8ATcV4DjUXhfKSOnR", "vcxzG3inNeckkmEQerBRT2lbis8VS7m7", "eUyvpit7R4E8S", "81xoNnBskiL3NHuExK0jouL0xNUbAz24", "9rRUUXnOqMhF40SMgnak6Kzhg0roR6HI", "NGPySEd1uSK0pWi3", "38FqFi34P3eGFZ4PzNWUjtJ56H9UGtdy", "zzAANKTeXLAH5LLCmw3IQOJWh4jGOg5d"};
    public C4L A00;
    public boolean A01;
    public boolean A02;
    public final ViewGroup A03;
    public final C2169Sx A04;
    public final VA A05;
    public final C1800Ek A06;
    public final EA A07;
    public final E8 A08;
    public final C1773Dj A09;
    public final ViewOnClickListenerC1770Dg A0A;
    public final C1769Df A0B;
    public final AbstractC2707fo A0C;
    public final C2708fp A0D;

    public C16076g(C2763gi c2763gi, VA va2, C2169Sx c2169Sx, VI vi, View.OnClickListener onClickListener, AbstractC2928jd abstractC2928jd) {
        super(c2763gi, onClickListener, vi, abstractC2928jd);
        this.A02 = false;
        this.A01 = false;
        this.A07 = new EA() { // from class: com.facebook.ads.redexgen.X.6p
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.instagram.common.viewpoint.core.UN
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4K c4k) {
                if (C2213Up.A1T(((AbstractC2063Oq) this.A00).A08)) {
                    this.A00.A06.A0e(EnumC2650et.A02, 30);
                }
            }
        };
        this.A08 = new C16156o(this);
        this.A05 = va2;
        this.A04 = c2169Sx;
        this.A0C = A00();
        this.A0D = A07();
        this.A03 = new FrameLayout(c2763gi);
        addView(this.A03, new RelativeLayout.LayoutParams(-1, -1));
        this.A06 = A01(vi);
        this.A0A = A04();
        this.A09 = A03();
        this.A0B = A06(vi);
        YB.A0K(this.A0B);
        A0F();
    }

    private C2062Op A00() {
        return new C2062Op(this);
    }

    private C1800Ek A01(VI vi) {
        C1800Ek c1800Ek = new C1800Ek(super.A08);
        YB.A0K(c1800Ek);
        c1800Ek.setFunnelLoggingHandler(vi);
        c1800Ek.getEventBus().A03(this.A07, this.A08);
        if (C2213Up.A1V(super.A08)) {
            c1800Ek.setVolume(0.0f);
        }
        if (!C2213Up.A1Q(super.A08)) {
            c1800Ek.setOnClickListener(new ViewOnClickListenerC2321Yy(this));
        }
        RelativeLayout.LayoutParams videoLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        videoLayoutParams.addRule(13);
        addView(c1800Ek, videoLayoutParams);
        return c1800Ek;
    }

    private C1773Dj A03() {
        C1773Dj c1773Dj = new C1773Dj(super.A08);
        c1773Dj.setTextColor(-1);
        YB.A0a(c1773Dj, false, 12);
        c1773Dj.setGravity(17);
        this.A06.A0f(c1773Dj);
        return c1773Dj;
    }

    private ViewOnClickListenerC1770Dg A04() {
        ViewOnClickListenerC1770Dg viewOnClickListenerC1770Dg = new ViewOnClickListenerC1770Dg(super.A08);
        this.A06.A0f(viewOnClickListenerC1770Dg);
        return viewOnClickListenerC1770Dg;
    }

    private C1769Df A06(VI vi) {
        C1769Df c1769Df = new C1769Df(super.A08, vi, true);
        c1769Df.setBackgroundPaintColor(855638016);
        this.A06.A0f(c1769Df);
        return c1769Df;
    }

    private C2708fp A07() {
        return new C2708fp(this, 50, true, new WeakReference(this.A0C), super.A08);
    }

    private void A08() {
        if (getVisibility() == 0 && this.A01 && hasWindowFocus()) {
            this.A0D.A0U();
            return;
        }
        if (super.A05 != null) {
            super.A05.A0P();
        }
        this.A0D.A0V();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2063Oq
    public final void A0D() {
        this.A0D.A0V();
        this.A06.getEventBus().A04(this.A07, this.A08);
        this.A06.A0W();
        if (super.A05 != null) {
            super.A05.A0O();
        }
        YB.A0J(this.A06);
        if (this.A00 != null) {
            C4L c4l = this.A00;
            if (A0E[1].charAt(6) != 'i') {
                throw new RuntimeException();
            }
            A0E[6] = "QSSPJpdXUUt8XbGqouva3DO5ILergMU2";
            c4l.A0p();
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2063Oq
    public final void A0E() {
        super.A0E();
        this.A0B.A09();
        this.A02 = true;
        this.A0D.A0U();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2063Oq
    public final void A0F() {
        super.A0F();
        if (C2213Up.A1W(super.A08)) {
            YB.A0J(this.A0A);
            this.A0A.setLayoutParams(A0C(true, false));
            addView(this.A0A);
        }
        if (C2213Up.A1S(super.A08)) {
            YB.A0J(this.A09);
            this.A09.setLayoutParams(A0C(true, true));
            addView(this.A09);
        }
        if (C2213Up.A1U(super.A08)) {
            YB.A0J(this.A0B);
            this.A0B.setLayoutParams(A0C(false, false));
            addView(this.A0B);
        }
        C2354a5 c2354a5 = super.A04;
        if (A0E[6].charAt(23) != '5') {
            throw new RuntimeException();
        }
        String[] strArr = A0E;
        strArr[5] = "QWCSfSUWuFerXIpv";
        strArr[2] = "7tLHnRgEmKXMN";
        if (c2354a5 != null) {
            YB.A0J(super.A04);
            if (C2213Up.A1U(super.A08)) {
                super.A04.setLayoutParams(AbstractC2063Oq.A0A(this.A0B));
            } else {
                super.A04.setLayoutParams(AbstractC2063Oq.A0A(null));
            }
            addView(super.A04);
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2063Oq
    public final boolean A0G() {
        return this.A06.A0l();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2063Oq
    public final boolean A0H() {
        if (getMeasuredWidth() <= 0 || this.A06.getMeasuredWidth() <= 0) {
            return true;
        }
        int measuredWidth = (int) (((double) (getMeasuredWidth() - this.A06.getMeasuredWidth())) / 2.0d);
        int i10 = AbstractC2063Oq.A0D;
        int widthGap = AbstractC2063Oq.A0C;
        return measuredWidth > i10 + (widthGap * 2);
    }

    public final C16076g A0I(String str, String str2, String str3, String str4, String str5) {
        this.A06.setVideoURI(this.A04.A0T(str2));
        this.A00 = new C4L(super.A08, this.A05, this.A06, str);
        if (str3 != null && !TextUtils.isEmpty(str3)) {
            new LM(this.A03, super.A08).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new C2061Oo(this)).A07(str3);
        }
        if (str5 != null) {
            this.A0A.setPlayAccessibilityLabel(str4);
        }
        if (str5 != null) {
            this.A0A.setPauseAccessibilityLabel(str5);
        }
        return this;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2063Oq
    public int getMediaViewId() {
        return this.A06.getId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A01 = true;
        A08();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A01 = false;
        A08();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        A08();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        A08();
    }
}
