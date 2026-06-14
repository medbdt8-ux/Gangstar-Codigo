package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51693b;

    public p(@Nullable String str, @NotNull String impressionUrl) {
        Intrinsics.checkNotNullParameter(impressionUrl, "impressionUrl");
        this.f51692a = str;
        this.f51693b = impressionUrl;
    }

    @Nullable
    public final String a() {
        return this.f51692a;
    }

    @NotNull
    public final String b() {
        return this.f51693b;
    }
}
