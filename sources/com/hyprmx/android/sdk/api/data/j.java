package com.hyprmx.android.sdk.api.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31516c;

    public j(String title, int i10, String titleColor) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleColor, "titleColor");
        this.f31514a = title;
        this.f31515b = titleColor;
        this.f31516c = i10;
    }
}
