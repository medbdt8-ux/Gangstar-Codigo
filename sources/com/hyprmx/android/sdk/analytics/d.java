package com.hyprmx.android.sdk.analytics;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public static final b a(com.hyprmx.android.sdk.core.js.a jsEngine, a clientErrorController, com.hyprmx.android.sdk.network.f networkController) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(clientErrorController, "clientErrorController");
        Intrinsics.checkNotNullParameter(networkController, "networkController");
        return new b(jsEngine, clientErrorController, networkController);
    }
}
