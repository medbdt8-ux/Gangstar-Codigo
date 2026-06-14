package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Sa implements Va {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Qa f35754a;

    public Sa(@NotNull Qa strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.f35754a = strategy;
    }

    @Override // com.ironsource.Va
    public void a(@NotNull C3696s0 adUnitCallback) {
        Intrinsics.checkNotNullParameter(adUnitCallback, "adUnitCallback");
        this.f35754a.a("Received load success on a destroyed ad");
    }

    @Override // com.ironsource.Va
    public void b() {
        this.f35754a.a("Loading a destroyed ad");
    }

    @Override // com.ironsource.Va
    public void c() {
        this.f35754a.a("Destroying a destroyed ad");
    }

    @Override // com.ironsource.Va
    public void a(@Nullable IronSourceError ironSourceError) {
        this.f35754a.a("Received load failed on a destroyed ad");
    }
}
