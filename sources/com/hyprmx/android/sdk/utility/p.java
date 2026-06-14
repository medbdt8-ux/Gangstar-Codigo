package com.hyprmx.android.sdk.utility;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32272b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(boolean z10, String googleAdId) {
        super(0);
        Intrinsics.checkNotNullParameter(googleAdId, "googleAdId");
        this.f32271a = googleAdId;
        this.f32272b = z10;
    }
}
