package com.hyprmx.android.sdk.analytics;

import com.hyprmx.android.sdk.utility.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f31475a;

    public a(com.hyprmx.android.sdk.core.js.a jsEngine) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        this.f31475a = jsEngine;
    }

    public final void a(t hyprMXErrorType, String errorMessage, int i10) {
        Intrinsics.checkNotNullParameter(hyprMXErrorType, "hyprMXErrorType");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        String strName = hyprMXErrorType.name();
        ((com.hyprmx.android.sdk.core.js.c) this.f31475a).b("dispatchCEC({ message:'" + errorMessage + "', type:'" + strName + "', severity:" + i10 + " })");
    }
}
