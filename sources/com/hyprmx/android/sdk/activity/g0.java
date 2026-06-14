package com.hyprmx.android.sdk.activity;

import androidx.activity.OnBackPressedCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
public final class g0 extends Lambda implements oc.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXOfferViewerActivity f31392a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(HyprMXOfferViewerActivity hyprMXOfferViewerActivity) {
        super(1);
        this.f31392a = hyprMXOfferViewerActivity;
    }

    @Override // oc.l
    public final Object invoke(Object obj) {
        OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        HyprMXBaseViewController hyprMXBaseViewController = this.f31392a.f31332a;
        if (hyprMXBaseViewController != null) {
            hyprMXBaseViewController.f31318m.b();
        }
        return kotlin.m.f77947a;
    }
}
