package com.moloco.sdk.internal.services;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49053c;

    public a0(@NotNull String applicationName, @NotNull String packageName, @NotNull String version) {
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(version, "version");
        this.f49051a = applicationName;
        this.f49052b = packageName;
        this.f49053c = version;
    }

    @NotNull
    public final String a() {
        return this.f49051a;
    }

    @NotNull
    public final String b() {
        return this.f49052b;
    }

    @NotNull
    public final String c() {
        return this.f49053c;
    }
}
