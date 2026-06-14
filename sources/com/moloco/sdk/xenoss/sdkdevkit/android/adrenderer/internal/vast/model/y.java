package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f51758b;

    public y(@NotNull String resource, @NotNull i creativeType) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(creativeType, "creativeType");
        this.f51757a = resource;
        this.f51758b = creativeType;
    }

    @NotNull
    public final i a() {
        return this.f51758b;
    }

    @NotNull
    public final String b() {
        return this.f51757a;
    }
}
