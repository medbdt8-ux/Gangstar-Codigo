package com.hyprmx.android.sdk.api.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f31508a;

    public h(g ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        this.f31508a = ad2;
    }

    @Override // com.hyprmx.android.sdk.api.data.a
    public final String a() {
        return this.f31508a.a();
    }

    @Override // com.hyprmx.android.sdk.api.data.a
    public final k b() {
        return this.f31508a.b();
    }

    @Override // com.hyprmx.android.sdk.api.data.a
    public final String getType() {
        return this.f31508a.getType();
    }
}
