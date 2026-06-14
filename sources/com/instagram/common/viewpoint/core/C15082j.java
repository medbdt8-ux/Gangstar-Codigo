package com.instagram.common.viewpoint.core;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C15082j extends Q9<C2708fp> implements T4 {
    public C2763gi A00;
    public boolean A01;

    public C15082j(C2708fp c2708fp, C2763gi c2763gi) {
        super(c2708fp);
        this.A00 = c2763gi;
        this.A01 = false;
    }

    private void A00(int i10) {
        if (!this.A01) {
            this.A00.A0F().A3v(i10);
        }
        this.A01 = true;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC2250Wc
    public final void A07() {
        C2708fp c2708fpA08 = A08();
        int iIntValue = 0;
        if (c2708fpA08 == null) {
            A00(0);
            return;
        }
        View view = c2708fpA08.A0C;
        AbstractC2707fo abstractC2707fo = (AbstractC2707fo) c2708fpA08.A0E.get();
        int i10 = 1;
        boolean z10 = view == null;
        if (!z10 && abstractC2707fo != null) {
            C2709fq c2709fqA0E = C2708fp.A0E(view, c2708fpA08.A0A, this.A00);
            if (c2709fqA0E.A04()) {
                C2708fp.A05(c2708fpA08);
            } else {
                c2708fpA08.A00 = 0;
            }
            boolean z11 = c2708fpA08.A00 > c2708fpA08.A09;
            boolean wasViewable = c2708fpA08.A05 != null && c2708fpA08.A05.A04();
            if (z11 || !c2709fqA0E.A04()) {
                c2708fpA08.A05 = c2709fqA0E;
            }
            String strValueOf = String.valueOf(c2709fqA0E.A01());
            synchronized (c2708fpA08) {
                if (c2708fpA08.A06.containsKey(strValueOf)) {
                    iIntValue = ((Integer) c2708fpA08.A06.get(strValueOf)).intValue();
                }
                c2708fpA08.A06.put(strValueOf, Integer.valueOf(iIntValue + 1));
            }
            if (z11 && !wasViewable) {
                this.A01 = true;
                c2708fpA08.A03 = System.currentTimeMillis();
                if (c2708fpA08.A07) {
                    this.A00.A0F().A3w();
                }
                abstractC2707fo.A03();
                if (BuildConfigApi.isDebug() && AdInternalSettings.isVisibleAnimation()) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    view.startAnimation(alphaAnimation);
                }
                if (!c2708fpA08.A0F) {
                    return;
                }
            } else if (!z11 && wasViewable) {
                this.A01 = true;
                if (c2708fpA08.A07) {
                    this.A00.A0F().A3S(c2709fqA0E.A02());
                }
                abstractC2707fo.A00();
            } else {
                abstractC2707fo.A02();
                if (!this.A01 && c2708fpA08.A07) {
                    this.A00.A0F().A3u(c2709fqA0E.A02());
                }
                this.A01 = true;
            }
            if (!c2708fpA08.A08 && c2708fpA08.A04 != null) {
                c2708fpA08.A0B.postDelayed(c2708fpA08.A04, c2708fpA08.A02);
                return;
            }
            return;
        }
        if (c2708fpA08.A07) {
            if (!z10) {
                i10 = 2;
            }
            A00(i10);
        }
    }

    @Override // com.instagram.common.viewpoint.core.T4
    public final C2763gi A6m() {
        return this.A00;
    }
}
