package com.hyprmx.android.sdk.overlay;

import androidx.activity.OnBackPressedCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends Lambda implements oc.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXBrowserActivity f32109a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(HyprMXBrowserActivity hyprMXBrowserActivity) {
        super(1);
        this.f32109a = hyprMXBrowserActivity;
    }

    @Override // oc.l
    public final Object invoke(Object obj) {
        OnBackPressedCallback addCallback = (OnBackPressedCallback) obj;
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        j0 j0Var = this.f32109a.f32025d;
        if (j0Var != null && !j0Var.f32077e) {
            j0Var.f32077e = true;
            j0Var.f32074b.b();
        }
        return kotlin.m.f77947a;
    }
}
