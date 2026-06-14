package com.hyprmx.android.sdk.preload;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f32177a;

    public f(com.hyprmx.android.sdk.core.js.a jsEngine) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        this.f32177a = jsEngine;
    }

    @Override // com.hyprmx.android.sdk.preload.g
    public final void a(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        ((com.hyprmx.android.sdk.core.js.c) this.f32177a).a("HYPRCacheListener", obj);
    }

    @Override // com.hyprmx.android.sdk.preload.g
    public final void a(String viewModelIdentifier) {
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        ((com.hyprmx.android.sdk.core.js.c) this.f32177a).a("HYPRPreloadController.nativePreloadDidRemove('" + viewModelIdentifier + "')");
    }
}
