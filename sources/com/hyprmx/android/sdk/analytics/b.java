package com.hyprmx.android.sdk.analytics;

import com.hyprmx.android.sdk.utility.HyprMXProperties;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f31476a;

    public b(com.hyprmx.android.sdk.core.js.a jsEngine, a clientErrorController, com.hyprmx.android.sdk.network.f networkController) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(clientErrorController, "clientErrorController");
        Intrinsics.checkNotNullParameter(networkController, "networkController");
        this.f31476a = clientErrorController;
        HyprMXProperties.INSTANCE.getBaseUrl();
    }
}
