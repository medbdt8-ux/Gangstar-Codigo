package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51647b;

    public b0(@Nullable String str, @NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f51646a = str;
        this.f51647b = url;
    }

    @Nullable
    public final String a() {
        return this.f51646a;
    }

    @NotNull
    public final String b() {
        return this.f51647b;
    }
}
