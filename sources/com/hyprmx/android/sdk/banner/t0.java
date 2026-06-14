package com.hyprmx.android.sdk.banner;

import android.view.View;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
public final class t0 implements u0, kotlinx.coroutines.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.s f31619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Job f31620b;

    public t0(HyprMXBannerView scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f31619a = scope;
    }

    public static final boolean a(t0 t0Var, View view, int i10) {
        t0Var.getClass();
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (((int) (view2.getAlpha() * 100)) < i10) {
                return false;
            }
            parent = view2.getParent();
        }
        return true;
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f31619a.getCoroutineContext();
    }
}
