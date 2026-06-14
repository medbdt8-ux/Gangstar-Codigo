package com.hyprmx.android.sdk.presentation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class q {
    public static final l a(com.hyprmx.android.sdk.core.js.a jsEngine, String placementName) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        com.hyprmx.android.sdk.core.js.c cVar = (com.hyprmx.android.sdk.core.js.c) jsEngine;
        String str = (String) cVar.b("HYPRPresentationController.bindBannerViewModel('" + placementName + "');");
        if (str == null) {
            str = "";
        }
        return new l(cVar, str, "ViewModelController.removeViewModel");
    }

    public static final l b(com.hyprmx.android.sdk.core.js.a jsEngine, String viewModelIdentifier) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        return new l(jsEngine, viewModelIdentifier, "ViewModelController.removeViewModel");
    }

    public static final l c(com.hyprmx.android.sdk.core.js.a jsEngine, String viewModelIdentifier) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        return new l(jsEngine, viewModelIdentifier, "ViewModelController.removeViewModel");
    }
}
