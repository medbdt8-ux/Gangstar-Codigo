package com.instagram.common.viewpoint.core;

import android.view.View;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC2373aO {
    public static C2368aJ A00(C2763gi c2763gi, boolean z10, AbstractC2928jd abstractC2928jd, VI vi, InterfaceC2304Yh interfaceC2304Yh, EnumC2371aM enumC2371aM, InterfaceC2369aK interfaceC2369aK, EnumC2374aP enumC2374aP) {
        return new C2368aJ(c2763gi, z10, abstractC2928jd, vi, interfaceC2304Yh, enumC2371aM, interfaceC2369aK, enumC2374aP);
    }

    public static C2368aJ A01(C2763gi c2763gi, boolean z10, AbstractC2928jd abstractC2928jd, VI vi, InterfaceC2304Yh interfaceC2304Yh, EnumC2371aM enumC2371aM, EnumC2374aP enumC2374aP) {
        return new C2368aJ(c2763gi, z10, abstractC2928jd, vi, interfaceC2304Yh, enumC2371aM, enumC2374aP);
    }

    public static C2372aN A02(C2763gi c2763gi, EnumC2371aM enumC2371aM, AbstractC2928jd abstractC2928jd) {
        return new C2372aN(c2763gi, enumC2371aM, abstractC2928jd);
    }

    public static C2381aW A03(C2763gi c2763gi, EnumC2371aM enumC2371aM, AbstractC2928jd abstractC2928jd, View view, YM ym, NativeAdLayout nativeAdLayout, InterfaceC2369aK interfaceC2369aK) {
        return new C2381aW(c2763gi, enumC2371aM, abstractC2928jd, view, ym, nativeAdLayout, interfaceC2369aK);
    }
}
