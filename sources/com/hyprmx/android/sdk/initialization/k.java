package com.hyprmx.android.sdk.initialization;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31935b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String coreJSURL, int i10) {
        super(0);
        Intrinsics.checkNotNullParameter(coreJSURL, "coreJSURL");
        this.f31934a = coreJSURL;
        this.f31935b = i10;
    }
}
