package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f51649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f51650c;

    public c(@Nullable String str, @Nullable Integer num, @NotNull d child) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.f51648a = str;
        this.f51649b = num;
        this.f51650c = child;
    }

    @NotNull
    public final d a() {
        return this.f51650c;
    }

    @Nullable
    public final String b() {
        return this.f51648a;
    }

    @Nullable
    public final Integer c() {
        return this.f51649b;
    }
}
