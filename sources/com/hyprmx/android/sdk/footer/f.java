package com.hyprmx.android.sdk.footer;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31801d;

    public f(String portraitUrl, int i10, int i11, String link) {
        Intrinsics.checkNotNullParameter(portraitUrl, "portraitUrl");
        Intrinsics.checkNotNullParameter(link, "link");
        this.f31798a = portraitUrl;
        this.f31799b = i10;
        this.f31800c = i11;
        this.f31801d = link;
    }

    public final int c() {
        return this.f31799b;
    }

    public final int d() {
        return this.f31800c;
    }
}
