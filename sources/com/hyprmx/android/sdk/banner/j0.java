package com.hyprmx.android.sdk.banner;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 extends Lambda implements oc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXBannerView f31595a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(HyprMXBannerView hyprMXBannerView) {
        super(0);
        this.f31595a = hyprMXBannerView;
    }

    @Override // oc.a
    public final Object invoke() {
        return new i0(this.f31595a);
    }
}
