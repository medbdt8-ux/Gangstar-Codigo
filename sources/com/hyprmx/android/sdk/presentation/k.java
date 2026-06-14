package com.hyprmx.android.sdk.presentation;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f32205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.s f32206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f32207c;

    public k(com.hyprmx.android.sdk.core.js.a jsEngine, kotlinx.coroutines.s coroutineScope) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f32205a = jsEngine;
        this.f32206b = coroutineScope;
        new LinkedHashMap();
        this.f32207c = new LinkedHashMap();
    }
}
