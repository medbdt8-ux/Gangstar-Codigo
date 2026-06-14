package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Tc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final M3 f35823b;

    public Tc(long j10, @NotNull M3 unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.f35822a = j10;
        this.f35823b = unit;
    }

    public final long a() {
        return this.f35822a;
    }

    @NotNull
    public final M3 b() {
        return this.f35823b;
    }

    @NotNull
    public String toString() {
        return "PacingCappingConfig(timeInterval=" + this.f35822a + " unit=" + this.f35823b + ")";
    }

    public /* synthetic */ Tc(long j10, M3 m32, int i10, kotlin.jvm.internal.l lVar) {
        this(j10, (i10 & 2) != 0 ? M3.Second : m32);
    }
}
