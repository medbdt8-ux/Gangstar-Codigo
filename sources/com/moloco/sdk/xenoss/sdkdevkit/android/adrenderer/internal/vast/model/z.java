package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f51759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51761c;

    public z(@NotNull List<c> ads, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(ads, "ads");
        this.f51759a = ads;
        this.f51760b = str;
        this.f51761c = str2;
    }

    @NotNull
    public final List<c> a() {
        return this.f51759a;
    }

    @Nullable
    public final String b() {
        return this.f51760b;
    }

    @Nullable
    public final String c() {
        return this.f51761c;
    }
}
