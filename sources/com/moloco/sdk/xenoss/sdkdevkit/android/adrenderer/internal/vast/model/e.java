package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f51654b;

    public e(@NotNull String value, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f51653a = value;
        this.f51654b = bool;
    }

    @NotNull
    public final String a() {
        return this.f51653a;
    }

    @Nullable
    public final Boolean b() {
        return this.f51654b;
    }
}
