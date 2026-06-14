package com.hyprmx.android.sdk.activity;

import androidx.activity.OnBackPressedCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes7.dex */
public final class p0 extends Lambda implements oc.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXRequiredInformationActivity f31430a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(HyprMXRequiredInformationActivity hyprMXRequiredInformationActivity) {
        super(1);
        this.f31430a = hyprMXRequiredInformationActivity;
    }

    @Override // oc.l
    public final Object invoke(Object obj) {
        k0 k0Var;
        OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        HyprMXRequiredInformationActivity hyprMXRequiredInformationActivity = this.f31430a;
        hyprMXRequiredInformationActivity.f31347o = true;
        k0 k0Var2 = hyprMXRequiredInformationActivity.f31342j;
        if (k0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requiredInfoController");
            k0Var = null;
        } else {
            k0Var = k0Var2;
        }
        k0Var.getClass();
        BuildersKt__Builders_commonKt.launch$default(k0Var, null, null, new i0(k0Var, null), 3, null);
        this.f31430a.finish();
        return kotlin.m.f77947a;
    }
}
