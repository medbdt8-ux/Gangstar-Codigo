package com.hyprmx.android.sdk.network;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32009b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String errorMessage, int i10) {
        super(0);
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.f32008a = i10;
        this.f32009b = errorMessage;
    }

    @Override // com.hyprmx.android.sdk.network.q
    public final int a() {
        return this.f32008a;
    }
}
