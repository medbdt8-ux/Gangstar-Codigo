package com.instagram.common.viewpoint.core;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C7C extends C2792hB {
    public InterfaceC2635ee A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A08(NativeAdLayout nativeAdLayout, C2763gi c2763gi, NativeAd nativeAd, C2227Vd c2227Vd) {
        C2457bk c2457bk = new C2457bk(c2763gi);
        MediaView mediaView = new MediaView(c2763gi);
        AdOptionsView adOptionsView = new AdOptionsView(c2763gi, nativeAd, nativeAdLayout);
        c2227Vd.A09(adOptionsView, 28);
        this.A00 = new F2(c2763gi, nativeAd, c2227Vd, UK.A0L(nativeAd.getInternalNativeAd()).A1C(), c2457bk, mediaView, adOptionsView);
        YB.A0N(nativeAdLayout, c2227Vd.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, c2457bk, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.instagram.common.viewpoint.core.C2133Rm, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
