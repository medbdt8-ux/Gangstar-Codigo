package com.instagram.common.viewpoint.core;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.e8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2604e8 extends FrameLayout {
    public static final int A08 = XV.A0b;
    public C16056e A00;
    public C1810Eu A01;
    public C4L A02;
    public C1769Df A03;
    public C3S A04;
    public AnonymousClass34 A05;
    public final C2763gi A06;
    public final VI A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A04(VA va2, String str, Map<String, String> map) {
        A02();
        this.A02 = new C4L(this.A06, va2, this.A00, str, null, map);
        if (C2213Up.A20(this.A06)) {
            this.A01 = new C1810Eu(this.A06, va2, this.A00, str, false, this.A02, map);
        } else {
            this.A01 = null;
        }
    }

    public C2604e8(C2763gi c2763gi, VI vi) {
        super(c2763gi);
        this.A07 = vi;
        this.A06 = c2763gi;
        setUpView(c2763gi);
    }

    public final void A01() {
        A0i(true, 10);
    }

    public final void A02() {
        if (this.A01 != null) {
            this.A01.A07();
            this.A01 = null;
        }
        if (this.A02 != null) {
            this.A02.A0p();
            this.A02 = null;
        }
    }

    public final void A03(UN un) {
        getEventBus().A05(un);
    }

    public final void A05(EnumC2650et enumC2650et) {
        A0e(enumC2650et, 13);
    }

    public final boolean A06() {
        return A0p();
    }

    public C1800Ek getSimpleVideoView() {
        return this.A00;
    }

    public float getVolume() {
        return getVolume();
    }

    public void setPlaceholderUrl(String str) {
        this.A04.setImage(str);
    }

    private void setUpPlugins(C2763gi c2763gi) {
        A0Y();
        this.A04 = new C3S(c2763gi);
        A0f(this.A04);
        this.A03 = new C1769Df(c2763gi, this.A07);
        A0f(new C15393q(c2763gi));
        A0f(this.A03);
        this.A05 = new AnonymousClass34(c2763gi, true, this.A07);
        A0f(this.A05);
        A0f(new C1771Dh(this.A05, EnumC2666f9.A02, true, true));
        if (!A0k()) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        layoutParams.setMargins(A08, A08, A08, A08);
        this.A03.setLayoutParams(layoutParams);
        addView(this.A03);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.6e] */
    private void setUpVideo(final C2763gi c2763gi) {
        this.A00 = new C1800Ek(c2763gi) { // from class: com.facebook.ads.redexgen.X.6e
            @Override // android.widget.RelativeLayout, android.view.View
            public final void onMeasure(int i10, int i11) {
                int newWidthSpec = View.MeasureSpec.getMode(i10);
                if (newWidthSpec == 1073741824) {
                    i11 = i10;
                } else {
                    int newWidthSpec2 = View.MeasureSpec.getMode(i11);
                    if (newWidthSpec2 == 1073741824) {
                        i10 = i11;
                    }
                }
                super.onMeasure(i10, i11);
            }
        };
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        YB.A0K(this.A00);
        addView(this.A00);
        setOnClickListener(new ViewOnClickListenerC2603e7(this));
    }

    private void setUpView(C2763gi c2763gi) {
        setUpVideo(c2763gi);
        setUpPlugins(c2763gi);
    }

    public void setVideoURI(String str) {
        setVideoURI(str);
    }

    public void setVolume(float f10) {
        setVolume(f10);
        this.A03.A09();
    }
}
