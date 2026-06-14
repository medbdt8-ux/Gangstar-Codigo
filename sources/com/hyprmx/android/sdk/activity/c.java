package com.hyprmx.android.sdk.activity;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.presentation.a f31362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.hyprmx.android.sdk.api.data.s f31363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.s f31364c;

    public c(com.hyprmx.android.sdk.presentation.j activityResultListener, com.hyprmx.android.sdk.api.data.s uiComponents, kotlinx.coroutines.s scope) {
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(uiComponents, "uiComponents");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f31362a = activityResultListener;
        this.f31363b = uiComponents;
        this.f31364c = scope;
    }
}
