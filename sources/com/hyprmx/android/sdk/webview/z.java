package com.hyprmx.android.sdk.webview;

import android.content.Context;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.hyprmx.android.sdk.preload.e f32370b;

    public z(Context appContext, com.hyprmx.android.sdk.preload.e preloadController) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(preloadController, "preloadController");
        this.f32369a = appContext;
        this.f32370b = preloadController;
    }

    public final d a(String viewModelIdentifier, String str) {
        d dVar;
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        com.hyprmx.android.sdk.preload.d dVar2 = (com.hyprmx.android.sdk.preload.d) this.f32370b;
        dVar2.getClass();
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        HyprMXLog.d("getPreloadedWebView for " + viewModelIdentifier);
        if (dVar2.f32174c.containsKey(viewModelIdentifier)) {
            HyprMXLog.d("Preloaded WebView found for " + viewModelIdentifier);
            dVar = (d) dVar2.f32174c.get(viewModelIdentifier);
            dVar2.removeInstance(viewModelIdentifier);
        } else {
            dVar = null;
        }
        return dVar == null ? new d(this.f32369a, str, null, 22) : dVar;
    }
}
