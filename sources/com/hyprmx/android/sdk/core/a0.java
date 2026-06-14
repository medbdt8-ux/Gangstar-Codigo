package com.hyprmx.android.sdk.core;

import com.hyprmx.android.sdk.core.HyprMXIf;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 implements HyprMXIf.HyprMXInitializationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jc.c f31640a;

    public a0(jc.e eVar) {
        this.f31640a = eVar;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf.HyprMXInitializationListener
    public final void onInitialized(InitResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f31640a.resumeWith(Result.m8231constructorimpl(result));
    }
}
