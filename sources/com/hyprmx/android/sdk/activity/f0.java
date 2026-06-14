package com.hyprmx.android.sdk.activity;

import androidx.activity.OnBackPressedCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 extends Lambda implements oc.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXNoOffersActivity f31387a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(HyprMXNoOffersActivity hyprMXNoOffersActivity) {
        super(1);
        this.f31387a = hyprMXNoOffersActivity;
    }

    @Override // oc.l
    public final Object invoke(Object obj) {
        OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        HyprMXNoOffersActivity hyprMXNoOffersActivity = this.f31387a;
        hyprMXNoOffersActivity.f31331c = true;
        e0 e0Var = hyprMXNoOffersActivity.f31329a;
        if (e0Var != null) {
            BuildersKt__Builders_commonKt.launch$default(e0Var, null, null, new d0(e0Var, false, null), 3, null);
        }
        this.f31387a.finish();
        return kotlin.m.f77947a;
    }
}
