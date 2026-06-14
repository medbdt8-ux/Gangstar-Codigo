package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f51634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f51635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f51636c;

    public a(@Nullable b0 b0Var, @NotNull List<b0> clickTrackingList, @NotNull List<b0> customClickList) {
        Intrinsics.checkNotNullParameter(clickTrackingList, "clickTrackingList");
        Intrinsics.checkNotNullParameter(customClickList, "customClickList");
        this.f51634a = b0Var;
        this.f51635b = clickTrackingList;
        this.f51636c = customClickList;
    }

    @Nullable
    public final b0 a() {
        return this.f51634a;
    }

    @NotNull
    public final List<b0> b() {
        return this.f51635b;
    }

    @NotNull
    public final List<b0> c() {
        return this.f51636c;
    }
}
