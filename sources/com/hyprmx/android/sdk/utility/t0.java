package com.hyprmx.android.sdk.utility;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class t0 extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f32286c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(String message, int i10, Throwable th) {
        super(0);
        Intrinsics.checkNotNullParameter(message, "message");
        this.f32284a = message;
        this.f32285b = i10;
        this.f32286c = th;
        HyprMXLog.d("Failure( code = " + i10 + ", message = " + message + " )");
    }
}
