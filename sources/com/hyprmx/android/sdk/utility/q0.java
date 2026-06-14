package com.hyprmx.android.sdk.utility;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 extends r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32274b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(String url) {
        super("NAVIGATION_REDIRECTED", 0);
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32274b = url;
    }
}
