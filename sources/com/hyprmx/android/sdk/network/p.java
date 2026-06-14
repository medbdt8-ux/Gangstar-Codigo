package com.hyprmx.android.sdk.network;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f32012c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(int i10, Object obj, Map headers) {
        super(0);
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f32010a = i10;
        this.f32011b = obj;
        this.f32012c = headers;
    }

    @Override // com.hyprmx.android.sdk.network.q
    public final int a() {
        return this.f32010a;
    }
}
