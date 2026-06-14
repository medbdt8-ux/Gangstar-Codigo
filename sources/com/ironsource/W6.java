package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class W6 implements X6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final EnumC3396a7 f35959b;

    public W6(long j10, @NotNull EnumC3396a7 recoveryStrategy) {
        Intrinsics.checkNotNullParameter(recoveryStrategy, "recoveryStrategy");
        this.f35958a = j10;
        this.f35959b = recoveryStrategy;
    }

    @Override // com.ironsource.X6
    public long a() {
        return this.f35958a;
    }

    @Override // com.ironsource.X6
    @NotNull
    public EnumC3396a7 b() {
        return this.f35959b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W6(@NotNull Z6 feature) {
        this(feature.a(), feature.c());
        Intrinsics.checkNotNullParameter(feature, "feature");
    }
}
