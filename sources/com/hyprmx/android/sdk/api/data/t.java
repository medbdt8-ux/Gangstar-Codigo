package com.hyprmx.android.sdk.api.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.hyprmx.android.sdk.footer.b f31531c;

    public t(String title, String title_color, int i10, com.hyprmx.android.sdk.footer.b footer) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(title_color, "title_color");
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.f31529a = title;
        this.f31530b = i10;
        this.f31531c = footer;
    }
}
