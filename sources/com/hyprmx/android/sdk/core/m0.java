package com.hyprmx.android.sdk.core;

import com.hyprmx.android.sdk.core.HyprMXIf;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m0 implements HyprMXIf.HyprMXInitializationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oc.l f31709a;

    public m0(oc.l lVar) {
        this.f31709a = lVar;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf.HyprMXInitializationListener
    public final void onInitialized(InitResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f31709a.invoke(result);
    }
}
