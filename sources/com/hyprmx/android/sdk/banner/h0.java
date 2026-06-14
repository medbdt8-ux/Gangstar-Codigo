package com.hyprmx.android.sdk.banner;

import android.content.Context;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
public final class h0 extends Lambda implements oc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f31586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXBannerView f31587b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Context context, HyprMXBannerView hyprMXBannerView) {
        super(0);
        this.f31586a = context;
        this.f31587b = hyprMXBannerView;
    }

    @Override // oc.a
    public final Object invoke() {
        return new g0(this.f31586a, this.f31587b);
    }
}
