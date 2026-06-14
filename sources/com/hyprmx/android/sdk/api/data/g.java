package com.hyprmx.android.sdk.api.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f31506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31507c;

    public g(String type, k allowedOrientation, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(allowedOrientation, "allowedOrientation");
        this.f31505a = type;
        this.f31506b = allowedOrientation;
        this.f31507c = str;
    }

    @Override // com.hyprmx.android.sdk.api.data.a
    public final String a() {
        return this.f31507c;
    }

    @Override // com.hyprmx.android.sdk.api.data.a
    public final k b() {
        return this.f31506b;
    }

    @Override // com.hyprmx.android.sdk.api.data.a
    public final String getType() {
        return this.f31505a;
    }
}
