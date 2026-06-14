package com.hyprmx.android.sdk.activity;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.presentation.a f31369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.hyprmx.android.sdk.utility.k0 f31370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.hyprmx.android.sdk.api.data.s f31371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f31372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.s f31373e;

    public d(com.hyprmx.android.sdk.presentation.j activityResultListener, com.hyprmx.android.sdk.utility.k0 imageCacheManager, com.hyprmx.android.sdk.api.data.s uiComponents, List requiredInformation, kotlinx.coroutines.s scope) {
        Intrinsics.checkNotNullParameter(activityResultListener, "activityResultListener");
        Intrinsics.checkNotNullParameter(imageCacheManager, "imageCacheManager");
        Intrinsics.checkNotNullParameter(uiComponents, "uiComponents");
        Intrinsics.checkNotNullParameter(requiredInformation, "requiredInformation");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f31369a = activityResultListener;
        this.f31370b = imageCacheManager;
        this.f31371c = uiComponents;
        this.f31372d = requiredInformation;
        this.f31373e = scope;
    }
}
