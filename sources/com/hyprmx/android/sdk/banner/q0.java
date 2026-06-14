package com.hyprmx.android.sdk.banner;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 extends kotlin.properties.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXBannerView f31609a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(Boolean bool, HyprMXBannerView hyprMXBannerView) {
        super(bool);
        this.f31609a = hyprMXBannerView;
    }

    @Override // kotlin.properties.c
    public final void afterChange(KProperty property, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ((Boolean) obj).booleanValue();
        u presenter$HyprMX_Mobile_Android_SDK_release = this.f31609a.getPresenter$HyprMX_Mobile_Android_SDK_release();
        if (presenter$HyprMX_Mobile_Android_SDK_release != null) {
            ((d0) presenter$HyprMX_Mobile_Android_SDK_release).f31566b.b(zBooleanValue);
        }
    }
}
