package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3439cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final M3 f36873b;

    public C3439cf(int i10, @NotNull M3 unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.f36872a = i10;
        this.f36873b = unit;
    }

    public final int a() {
        return this.f36872a;
    }

    @NotNull
    public final M3 b() {
        return this.f36873b;
    }

    @NotNull
    public String toString() {
        return "ShowCountCappingConfig(maxImpressions=" + this.f36872a + ", unit=" + this.f36873b + ")";
    }
}
