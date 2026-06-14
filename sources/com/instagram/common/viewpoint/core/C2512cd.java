package com.instagram.common.viewpoint.core;

import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2512cd extends FrameLayout {
    public final int A00;
    public final RelativeLayout A01;
    public final ViewOnClickListenerC1961Kr A02;
    public static final int A05 = (int) (XX.A02 * 36.0f);
    public static final int A06 = (int) (XX.A02 * 36.0f);
    public static final int A03 = (int) (XX.A02 * 23.0f);
    public static final int A04 = (int) (XX.A02 * 3.0f);
    public static final int A07 = (int) (XX.A02 * 4.0f);

    public C2512cd(C2763gi c2763gi, ViewOnClickListenerC1961Kr viewOnClickListenerC1961Kr, AbstractC2928jd abstractC2928jd, VA va2, InterfaceC2304Yh interfaceC2304Yh, C2708fp c2708fp, Y2 y22, C2021Na c2021Na, InterfaceC2441bU interfaceC2441bU) {
        super(c2763gi);
        this.A00 = c2021Na.A09(true);
        this.A01 = new RelativeLayout(c2763gi);
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        this.A01.setClickable(false);
        A01(c2763gi, abstractC2928jd.A29().A0J().A04());
        if (viewOnClickListenerC1961Kr == null) {
            this.A02 = new ViewOnClickListenerC1961Kr(c2763gi, abstractC2928jd.A0w(), (C2021Na) null, va2, interfaceC2304Yh, c2708fp, y22, abstractC2928jd.A2A());
        } else {
            this.A02 = viewOnClickListenerC1961Kr;
        }
        A03();
        this.A02.setCta(abstractC2928jd.A29().A0J(), abstractC2928jd.A2E(), new HashMap(), interfaceC2441bU);
        this.A02.setIsInAppBrowser(true);
        FrameLayout.LayoutParams ctaButtonParams = new FrameLayout.LayoutParams(-1, -1);
        addView(this.A02, ctaButtonParams);
    }

    private void A00(C2763gi c2763gi, View view) {
        ImageView imageView = new ImageView(c2763gi);
        imageView.setImageBitmap(YN.A01(YM.MINIMIZE_ARROW));
        imageView.setRotation(180.0f);
        imageView.setClickable(false);
        imageView.setColorFilter(this.A00);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A03, A03);
        imageView.setPadding(A04, A04, A04, A04);
        layoutParams.addRule(2, view.getId());
        layoutParams.addRule(14);
        this.A01.addView(imageView, layoutParams);
    }

    private void A01(C2763gi c2763gi, String str) {
        Button button = new Button(c2763gi);
        YB.A0K(button);
        button.setPadding(A06, 0, A06, 0);
        button.setText(str.toUpperCase(Locale.getDefault()));
        button.setTextSize(14.0f);
        button.setTypeface(Typeface.defaultFromStyle(1));
        YB.A0Q(button, this.A00, A07);
        button.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        RelativeLayout.LayoutParams ctaParams = new RelativeLayout.LayoutParams(-2, A05);
        ctaParams.addRule(12);
        ctaParams.addRule(14);
        this.A01.addView(button, ctaParams);
        A00(c2763gi, button);
    }

    public final EnumC2012Mq A02(String str) {
        return this.A02.A0E(str);
    }

    public final void A03() {
        this.A02.setBackgroundColor(0);
        this.A02.setTextColor(0);
    }

    @Override // android.view.View
    public final boolean performClick() {
        return this.A02.performClick();
    }

    public void setAutoClickTime(AbstractC2928jd abstractC2928jd, AbstractC2298Yb abstractC2298Yb) {
        this.A02.A0F(abstractC2928jd, abstractC2298Yb);
    }

    public void setCta(C2023Nc c2023Nc, String str, HashMap<String, String> extras, InterfaceC2441bU interfaceC2441bU) {
        this.A02.setCta(c2023Nc, str, extras, interfaceC2441bU);
    }
}
