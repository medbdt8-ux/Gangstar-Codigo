package com.hyprmx.android.sdk.api.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class v implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.header.b f31534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.hyprmx.android.sdk.footer.b f31535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f31536c;

    public v(g ad2, com.hyprmx.android.sdk.header.b webTrafficHeader, com.hyprmx.android.sdk.footer.b footer) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        Intrinsics.checkNotNullParameter(webTrafficHeader, "webTrafficHeader");
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.f31534a = webTrafficHeader;
        this.f31535b = footer;
        this.f31536c = ad2;
    }

    @Override // com.hyprmx.android.sdk.api.data.a
    public final String a() {
        return this.f31536c.a();
    }

    @Override // com.hyprmx.android.sdk.api.data.a
    public final k b() {
        return this.f31536c.b();
    }

    @Override // com.hyprmx.android.sdk.api.data.a
    public final String getType() {
        return this.f31536c.getType();
    }
}
