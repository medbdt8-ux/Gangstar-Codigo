package com.moloco.sdk.internal.publisher;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Float f48579b;

    public e0(@NotNull String burl, @Nullable Float f10) {
        Intrinsics.checkNotNullParameter(burl, "burl");
        this.f48578a = burl;
        this.f48579b = f10;
    }

    @NotNull
    public final String a() {
        return this.f48578a;
    }

    @Nullable
    public final Float b() {
        return this.f48579b;
    }
}
