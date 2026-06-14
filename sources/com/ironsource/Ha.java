package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ha implements Oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Ea f35061a;

    public Ha(@NotNull Ea strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.f35061a = strategy;
    }

    @Override // com.ironsource.L0
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f35061a.a("Received load success on a destroyed ad");
    }

    @Override // com.ironsource.Oa
    public void b() {
        this.f35061a.a("Loading a destroyed ad");
    }

    @Override // com.ironsource.Oa
    public void c() {
        this.f35061a.a("Destroying a destroyed ad");
    }

    @Override // com.ironsource.Oa
    public void d() {
        this.f35061a.a("Pausing auto refresh on a destroyed ad");
    }

    @Override // com.ironsource.Oa
    public void f() {
        this.f35061a.a("Resuming auto refresh on a destroyed ad");
    }

    @Override // com.ironsource.L0
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f35061a.a("Received load failed on a destroyed ad");
    }
}
